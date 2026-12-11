# Workshop 2 — Arquitetura Hexagonal com Spring Boot

## Resolução da Atividade para Casa (W#2.3 · Grupo #2.3) — Dois exemplares de Shrek

**Disciplina:** Modelagem de Domínio (FACOM33505) — UFU, 2026/2
**Professor:** Victor Sobreira
**Autor:** Matheus Antonio Mendes
**Base:** enunciado `Atividade_Dois_Exemplares.pdf`, instruções pré-workshop e projeto `Locadora_Turma` (Spring Boot 3.5.7 · JUnit 5 · JDK 21).

---

## 1. A regra e o que o enunciado pede

A locadora passa a ter **duas cópias de Shrek** — dois exemplares com o mesmo título e IDs `1` e `2`. A regra de negócio incide **por exemplar (ID), não por título**: alugar o exemplar 1 não pode bloquear o exemplar 2. O pedido: um método de teste JUnit mostrando esse comportamento, usando o repositório em memória, e uma resposta curta sobre como o teste verifica a regra sem abrir a página.

O projeto da turma já trazia a correção da **Atividade 1** do workshop (a verificação de disponibilidade em `RegistrarLocacao`), sem a qual o segundo aluguel do mesmo exemplar seria aceito — ela é pré-requisito deste comportamento e consta no código entregue.

## 2. Método de teste acrescentado (`RegistrarLocacaoTest.java`)

```java
// Atividade para casa (W#2.3): dois exemplares de Shrek — aluguel por exemplar, não por título.
@Test
void alugaSegundoExemplarQuandoPrimeiroEstaAlugado() {
    RepositorioDeFilmes repositorio = new RepositorioEmMemoria();
    repositorio.salvar(new Filme(1, "Shrek", false));
    repositorio.salvar(new Filme(2, "Shrek", false));
    AlugarFilme alugar = new RegistrarLocacao(repositorio);

    // 1) aluga o exemplar 1
    assertDoesNotThrow(() -> alugar.executar(1));
    assertTrue(repositorio.buscar(1).estaAlugado(), "exemplar 1 deve ficar alugado");
    assertFalse(repositorio.buscar(2).estaAlugado(), "exemplar 2 deve continuar disponível");

    // 2) o sistema recusa alugar o exemplar 1 novamente
    assertThrows(FilmeJaAlugadoException.class, () -> alugar.executar(1));
    assertFalse(repositorio.buscar(2).estaAlugado(), "recusa do 1 não pode afetar o exemplar 2");

    // 3) alugar o exemplar 2 funciona
    assertDoesNotThrow(() -> alugar.executar(2));
    assertTrue(repositorio.buscar(2).estaAlugado(), "exemplar 2 alugado com sucesso");
}
```

O teste segue exatamente a sequência do enunciado: cadastra os dois exemplares disponíveis (IDs 1 e 2), aluga o 1, confirma que ele ficou alugado e que o 2 **continua disponível**, tenta alugar o 1 de novo e conferirá que a recusa (`FilmeJaAlugadoException`) acontece — e que a recusa **não afetou** o exemplar 2 — e, por fim, aluga o 2 com sucesso.

## 3. Resposta curta (como o teste verifica a regra sem abrir a página)

O teste chama **diretamente a porta `AlugarFilme`** do núcleo (`alugar.executar(1)`), como o controller faria, e inspeciona o estado do repositório por `buscar(id).estaAlugado()` — sem servidor no ar, sem HTTP e sem navegador. Como a arquitetura é hexagonal, o núcleo não depende de Spring nem de interface Web: o que o teste valida é a mesma regra que a página exercita, num nível em que a verificação é automática e determinística.

## 4. Execução real

```
mvn test  →  Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
             BUILD SUCCESS   (método novo + teste original da turma, JDK 21)
```

![Captura dos testes no terminal](captura_dos_testes.png)

**Controle (o teste não é vago):** com a versão original de `RegistrarLocacao` — sem a verificação da Atividade 1 — o método novo **falha** (`Tests run: 1, Failures: 1`), porque o segundo aluguel do exemplar 1 é aceito e as asserções de recusa e de disponibilidade do 2 não se sustentam. Restaurada a correção, a suíte volta a 2/2 verdes.

## 5. Por que esse comportamento é natural no desenho hexagonal

O núcleo trabalha com a entidade `Filme(id, titulo, estaAlugado)`: a identidade de um exemplar é o **ID**; o título repetido é apenas um atributo, transparente para `RegistrarLocacao`. Com a regra da Atividade 1 no lugar, `executar(1)` recusa por estar alugado **aquele** exemplar e `executar(2)` consulta o estado **do outro** — a independência entre cópias decorre do desenho, e o teste apenas a evidencia. O mesmo teste roda sem alteração com o adaptador `RepositorioEmArquivo` (Atividade 2 do workshop), pois só depende da porta `RepositorioDeFilmes` (pasta `Locadora_Turma_Matheus` no zip, pronta para rodar com `mvn test`).

---

## Glossário rápido

- **Núcleo (hexágono):** regras de negócio livres de frameworks; `RegistrarLocacao` implementa a porta `AlugarFilme` sem importar Spring.
- **Adaptador:** implementação da porta de saída `RepositorioDeFilmes` (em memória ou em arquivo) — o teste troca o adaptador sem tocar na regra.
- **Exemplar vs. título:** a identidade alugável é o `id` do `Filme`; duas cópias de "Shrek" são duas entidades independentes.
