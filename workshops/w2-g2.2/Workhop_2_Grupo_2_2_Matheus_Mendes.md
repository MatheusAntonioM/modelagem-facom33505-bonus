# Workshop 2 — DDD Tático com Spring Modulith

## Resolução da Atividade Externa (W#2.2 · Grupo #2.2) — Notificar uma devolução

**Disciplina:** Modelagem de Domínio (FACOM33505) — UFU, 2026/2
**Professor:** Victor Sobreira
**Autor:** Matheus Antonio Mendes
**Base:** enunciado `02_Atividade_Para_Casa.pdf` e projeto `03_Atividade_Externa` (Spring Boot 3.4.5 · JDK 21 · Spring Modulith 1.3.5).

---

## 1. Diagnóstico (etapas 1–3 do enunciado)

O projeto já realiza empréstimo e devolução com as regras de negócio intactas (`PoliticaEmprestimo`, `Livro.devolver()`), mas os módulos **emprestimos** e **notificacoes** estão desconectados na devolução: o `NotificarDevolucao.aoDevolver(...)` existe, porém ninguém publica o evento `LivroDevolvido` e o método não está registrado como listener. Rodando `mvn -Dtest=DevolucaoTest test` no estado original, a falha confirmou exatamente o diagnóstico:

```
[ERROR] DevolucaoTest.publicaEventoApenasNaDevolucaoValida:25
Expected size: 1 but was: 0 in: []
[ERROR] BUILD FAILURE
```

A verificação que falha é a contagem de eventos `LivroDevolvido` publicados — era 0 porque a publicação ainda não existia.

## 2. Correção 1 — publicar o evento (EmprestimoService.java)

No método `devolver(Long emprestimoId)`, o comentário `// Publicar o evento de devolução aqui.` foi substituído pela publicação, no mesmo padrão já usado por `emprestrar()`:

```java
// antes
repositorio.save(emprestimo);
// Publicar o evento de devolução aqui.

// depois
repositorio.save(emprestimo);
publisher.publishEvent(new LivroDevolvido(emprestimo.getId()));
```

Detalhes: o `ApplicationEventPublisher publisher` já vinha injetado no construtor; foi adicionado apenas o `import br.edu.ufu.biblioteca.emprestimos.LivroDevolvido;`. A publicação fica **depois** de `repositorio.save(...)` e de `catalogo.liberar(...)`, preservando a ordem das regras (o evento só sai de uma devolução válida e concluída).

## 3. Correção 2 — listener após a transação (NotificarDevolucao.java)

O método `aoDevolver` já era implementado; faltava apenas a anotação do Spring Modulith que agenda sua execução **após a confirmação da transação** que publicou o evento — a mesma usada por `NotificarEmprestimo`:

```java
// antes
public void aoDevolver(LivroDevolvido evento) {

// depois
@ApplicationModuleListener
public void aoDevolver(LivroDevolvido evento) {
```

Detalhes: adicionado o `import org.springframework.modulith.events.ApplicationModuleListener;`. Nenhuma linha do corpo foi alterada e **nenhum teste foi modificado**.

## 4. Validação (etapa 6)

```
mvn -Dtest=DevolucaoTest test   →  Tests run: 1, Failures: 0, Errors: 0   BUILD SUCCESS
mvn test                        →  Tests run: 7, Failures: 0, Errors: 0   BUILD SUCCESS
```

Os 7 testes cobrem: disponibilidade do exemplar, recusa de livro indisponível, limite de 3 empréstimos, publicação de **um único** evento por devolução (segunda devolução levanta `IllegalStateException` e não publica), reação do listener, notificação pós-empréstimo e os **limites entre módulos** (`ArquiteturaTest` — `ApplicationModules.of(...).verify()`). O log da execução mostra a notificação disparada pelo listener: `Notificação: devolução 1`.

![Captura dos testes no terminal](captura_dos_testes.png)

## 5. Publicar evento × chamar diretamente outro módulo

**Chamada direta** (ex.: `EmprestimoService` chamar um método de `Notificacoes`) acoplaria os módulos em tempo de código e de transação: o empréstimo passaria a conhecer notificações, o teste `ArquiteturaTest` reprovou essa dependência indevida (ela cruza a fronteira do módulo apontando para um pacote `internal` de outro módulo), e qualquer falha ou lentidão do chamado passaria a interromper a operação de negócio — tudo dentro da mesma transação, invertendo a responsabilidade entre quem gera o fato e quem reage a ele.

**Publicar o evento** inverte esse acoplamento: o módulo de empréstimos apenas anuncia o fato de domínio `LivroDevolvido` (o "o que aconteceu"), sem saber quem reage ou como; o de notificações se inscreve no evento com `@ApplicationModuleListener` (o "quem se importa"). O Spring Modulith entrega o evento aos listeners **somente depois que a transação de origem é confirmada** — então a notificação jamais trata de um empréstimo que foi revertido. Os módulos evoluem e são testados separadamente (`@ApplicationModuleTest` com `BootstrapMode.DIRECT_DEPENDENCIES`), a reação pode ocorrer de forma assíncrona e o mesmo evento poderá ter outros ouvintes no futuro (auditoria, estatísticas) sem tocar no módulo de empréstimos.

## 6. Ambiente

- JDK 21 (`openjdk@21` 21.0.13.1) e Maven 3.10.2, com `JAVA_HOME` apontado ao 21 (o enunciado exige o Java 21 no Maven).
- A primeira execução baixou as dependências (internet), como previsto; H2 em memória, sem banco instalado.

---

## Glossário rápido

- **Evento de domínio (`record LivroDevolvido`):** representação imutável de um fato relevante do domínio, publicado por `ApplicationEventPublisher`.
- **`@ApplicationModuleListener`:** registra um método como listener de eventos entre módulos, executado após a confirmação da transação de origem.
- **Spring Modulith:** conjunto de ferramentas que estrutura módulos por pacote, valida suas fronteiras (`ArquiteturaTest`) e orquestra eventos entre eles.
