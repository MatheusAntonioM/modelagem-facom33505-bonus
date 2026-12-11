# Relatório de Atividades Propostas nas Aulas (Bônus)

**Disciplina:** FACOM33505 — Modelagem de Domínio (UFU, campus Monte Carmelo) — 2026/2
**Professor:** Victor Sobreira
**Estudante:** Matheus Antonio Pereira Mendes
**Arquivo de referência:** [`referencia/_MD, Atividades.pdf`](referencia/_MD,%20Atividades.pdf) — tabela oficial de aulas × atividades (9 aulas). Este relatório segue exatamente essa estrutura: uma seção por aula e uma linha por atividade na tabela de autoavaliação.

---

## Como este repositório está organizado

```
Relatorio
├── aulas/
│   ├── aula-1.1/ … aula-7.2/            # respostas às atividades dos slides (12 aulas)
├── eventstorming-cantina/               # EventStorming Big Picture — Cantina Universitária
├── workshops/
│   ├── w1-telefone-sem-fio/             # atividades propostas pelo grupo 1.1 (W1)
│   ├── w1-mapa-mental/                  # atividade individual de mapa mental (W1)
│   ├── w1-domain-storytelling/          # atividade de casa — Domain Storytelling (W1)
│   ├── w1-g1.3/, w1-g1.5/, w1-g1.6/     # entregas do grupo nos workshops 1
│   ├── w2-g2.2/ … w2-g2.6/, w2-cqrs/    # entregas e tarefas do workshops 2
├── referencia/                          # arquivo de referência do professor
├── autoavaliacao.csv                    # planilha de autoavaliação (mesma tabela do README)
└── roteiro-video.md                     # roteiro do vídeo de apresentação (≤ 15 min)
```

Cada linha da tabela abaixo aponta para o registro dentro do arquivo de respostas da aula correspondente (âncoras `#` nos títulos das seções). As atividades realizadas **individualmente** são todas as de aula; as colaborativas (com orientação explícita de grupo) são as entregas/apresentações dos workshops.

---

## Tabela de Autoavaliação (formato do arquivo de referência)

| Aula | Atividade | Autoavaliação | Justificativa | Data/Hora completada | Link para o registro |
|------|-----------|:---:|---------------|----------------------|----------------------|
| **Aula 1.1: Introdução à Modelagem de Domínio** | Conceito de modelos | 5 | Respondida nos 3 itens (exemplos vividos, propósito e utilidade, características). | 07/09/2026 14:46 | [aulas/aula-1.1#atividade-1](aulas/aula-1.1/respostas-aula-1.1.md#atividade-1--conceito-de-modelos-slide-9) |
| Aula 1.1 | Exemplos de modelos gerais | 5 | 3 modelos marcantes + propósito + como ajudaram, com prós/contras. | 07/09/2026 14:46 | [aulas/aula-1.1#atividade-2](aulas/aula-1.1/respostas-aula-1.1.md#atividade-2--exemplos-de-modelos-gerais-slide-16) |
| Aula 1.1 | Representando modelos computacionais | 5 | Merge Sort explicado a partir do código + reflexão; Quick Sort em 4 representações com comparativo. | 07/09/2026 14:46 | [aulas/aula-1.1#atividade-3](aulas/aula-1.1/respostas-aula-1.1.md#atividade-3--entendendo-o-merge-sort-slide-24) |
| Aula 1.1 | Por que modelar? | 5 | 3 modelos analisados quanto aos propósitos + representações alternativas para falhas. | 07/09/2026 14:46 | [aulas/aula-1.1#atividade-5](aulas/aula-1.1/respostas-aula-1.1.md#atividade-5--como-os-exemplos-atendem-aos-propósitos-da-modelagem-slide-48) |
| Aula 1.1 | Conceitos básicos (1/2) | 5 | Modelo mental da entrega de comida: cenário de uso, atores/artefatos/ações/relacionamentos. | 07/09/2026 14:46 | [aulas/aula-1.1#atividade-6](aulas/aula-1.1/respostas-aula-1.1.md#atividade-6--modelo-mental-aplicação-de-entrega-de-comidas-slide-79) |
| Aula 1.1 | Conceitos básicos (2/2) | 5 | Diagrama ilustrativo do modelo mental + comparação entre modelos de estudantes diferentes. | 07/09/2026 14:46 | [aulas/aula-1.1#atividade-6-item-3](aulas/aula-1.1/respostas-aula-1.1.md#atividade-6--modelo-mental-aplicação-de-entrega-de-comidas-slide-79) |
| **Aula 1.2: Modelos Mentais e Conhecimento Compartilhado** | Como funciona a Netflix? (1) | 5 | Entendimento, explicação leiga e modelo em papel. | 16/09/2026 21:34 | [aulas/aula-1.2#atividade-1](aulas/aula-1.2/respostas-aula-1.2.md#atividade-1--como-funciona-a-netflix-slides-47) |
| Aula 1.2 | Como funciona a Netflix? (2) | 5 | Comparação de modelos de colegas (similaridades/diferenças) + modelo combinado melhorado. | 16/09/2026 21:34 | [aulas/aula-1.2#atividade-2](aulas/aula-1.2/respostas-aula-1.2.md#atividade-2--comparando-modelos-da-netflix-slides-812) |
| Aula 1.2 | Como funciona a Netflix? (3) | 5 | Os 5 modelos oficiais da Netflix: comparativo, propósito de cada e "qual o melhor/para quem". | 16/09/2026 21:34 | [aulas/aula-1.2#atividade-3](aulas/aula-1.2/respostas-aula-1.2.md#atividade-3--os-5-modelos-oficiais-da-netflix-slide-18) |
| Aula 1.2 | Como funciona a Uber? (1) | 5 | Entendimento, explicação e modelo em papel do Uber. | 16/09/2026 21:34 | [aulas/aula-1.2#atividade-4](aulas/aula-1.2/respostas-aula-1.2.md#atividade-4--como-funciona-o-uber-slides-2024) |
| Aula 1.2 | Como funciona a Uber? (2) | 5 | Comparação entre modelos de colegas + modelo combinado. | 16/09/2026 21:34 | [aulas/aula-1.2#atividade-5](aulas/aula-1.2/respostas-aula-1.2.md#atividade-5--comparando-modelos-do-uber-slides-2528) |
| Aula 1.2 | Modelos Mentais (1) | 5 | Sistema metroviário: modelo simples/conciso; tipo de modelo proposto (mapa esquemático). | 16/09/2026 21:34 | [aulas/aula-1.2#atividade-6](aulas/aula-1.2/respostas-aula-1.2.md#atividade-6--sistema-metroviário-slides-3741) |
| Aula 1.2 | Modelos Mentais (2) | 5 | O que abstrair (e por que fidelidade total atrapalha) + ferramentas de modelagem com reprodução dos diagramas. | 16/09/2026 21:34 | [aulas/aula-1.2#atividade-6-e-7](aulas/aula-1.2/respostas-aula-1.2.md#atividade-7--ferramentas-de-modelagem-slides-4547--48) |
| **Aula 1.3: Histórico e Evolução das Técnicas de Modelagem** | Origens e Evolução (1) | 5 | Técnicas por década (MER, CRC, UML, MDA…) com exemplo notável e recurso de explicação de cada uma. | 20/10/2026 10:49 | [aulas/aula-1.3#atividade](aulas/aula-1.3/respostas-aula-1.3.md#atividade--origens-e-evolução-slides-4041) |
| Aula 1.3 | Origens e Evolução (2) | 5 | Propósito/aplicação original e relevância hoje + exemplos de modelos e ferramentas por técnica. | 20/10/2026 10:49 | [aulas/aula-1.3#atividade](aulas/aula-1.3/respostas-aula-1.3.md#atividade--origens-e-evolução-slides-4041) |
| **Aula 2.1: Introdução ao Projeto Orientado pelo Domínio** | Analogia | 5 | Duas formas de construir estradas comparadas; qual modelos/projetos em cada; resultados e impactos. | 20/10/2026 10:50 | [aulas/aula-2.1#atividade-1](aulas/aula-2.1/respostas-aula-2.1.md#atividade-1--analogia-construção-de-estradas-slides-5863) |
| Aula 2.1 | Exemplos práticos | 5 | Casos Netflix/Uber resumidos + conceitos de DDD citados + 2 casos de sucesso (pesquisa própria). | 20/10/2026 10:50 | [aulas/aula-2.1#atividade-2](aulas/aula-2.1/respostas-aula-2.1.md#atividade-2--exemplos-práticos-de-ddd-slides-98101) |
| Aula 2.1 | Limitações | 5 | Casos de falha com DDD (pesquisa), causas apontadas e alternativas. | 20/10/2026 10:50 | [aulas/aula-2.1#atividade-3](aulas/aula-2.1/respostas-aula-2.1.md#atividade-3--limitações-casos-de-falha-slides-132135) |
| Aula 2.1 | Domínio Central | 5 | Domínio central de transporte por app + conceitos fora (justificados como genérico/suporte). | 20/10/2026 10:50 | [aulas/aula-2.1#atividade-4](aulas/aula-2.1/respostas-aula-2.1.md#atividade-4--domínio-central-slide-206) |
| Aula 2.1 | Linguagem Ubíqua | 5 | Termo "Voo" nos 4 contextos (controle, passagens, faturamento, manutenção) + domínios onde aplica. | 20/10/2026 10:50 | [aulas/aula-2.1#atividade-5](aulas/aula-2.1/respostas-aula-2.1.md#atividade-5--linguagem-ubíqua-termo-voo-slide-226) |
| Aula 2.1 | Reflexão (1) | 5 | Estudo de caso Scrum: armadilha conceitual; desvio dos conceitos originais; a linguagem. | 20/10/2026 10:50 | [aulas/aula-2.1#atividade-6](aulas/aula-2.1/respostas-aula-2.1.md#atividade-6--reflexão-sobre-o-estudo-de-caso-scrum-slides-265266) |
| Aula 2.1 | Reflexão (2) | 5 | "Mais conceitos de suporte a cada conceito nomeado…" + caminho para a Grande Bola de Lama. | 20/10/2026 10:50 | [aulas/aula-2.1#atividade-6](aulas/aula-2.1/respostas-aula-2.1.md#atividade-6--reflexão-sobre-o-estudo-de-caso-scrum-slides-265266) |
| Aula 2.1 | Aplicando DDD (1) | 5 | Elementos do domínio central de um serviço de mobilidade urbana + demais domínios relacionados. | 20/10/2026 10:50 | [aulas/aula-2.1#atividade-4](aulas/aula-2.1/respostas-aula-2.1.md#atividade-4--domínio-central-slide-206) |
| Aula 2.1 | Aplicando DDD (2) | 5 | Elementos ligados aos domínios do entorno; termos comuns com sentidos distintos ("Voo"); repetição com outro sistema. | 20/10/2026 10:50 | [aulas/aula-2.1#atividades-4-e-5](aulas/aula-2.1/respostas-aula-2.1.md#atividade-4--domínio-central-slide-206) |
| **Aula 4.1: Contextos Delimitados** | Diferencial Competitivo | 5 | Diferencial competitivo e subdomínio principal definidos e justificados. | 20/10/2026 10:51 | [aulas/aula-4.1#atividade-1](aulas/aula-4.1/respostas-aula-4.1.md#atividade-1--diferencial-competitivo-e-subdomínio-principal-slide-46) |
| Aula 4.1 | Identificar e Classificar Subdomínios (1) | 5 | Cenário Gigmaster: domínio, subdomínios classificados (núcleo/suporte/genérico) e decisões de design. | 20/10/2026 10:51 | [aulas/aula-4.1#atividade-2](aulas/aula-4.1/respostas-aula-4.1.md#atividade-2--cenário-gigmaster-slides-8894) |
| Aula 4.1 | Identificar e Classificar Subdomínios (2) | 5 | Cenário BusVNext: mesmo roteiro completo. | 20/10/2026 10:51 | [aulas/aula-4.1#atividade-3](aulas/aula-4.1/respostas-aula-4.1.md#atividade-3--cenário-busvnext-slides-95107) |
| **Aula 5.1: Design Estratégico e Mapeamento de Contextos** | ContextMapper | 5 | Instalação (Eclipse/VS Code/CLI) + exemplos de modelos do repositório oficial e como gerar o mapa. | 07/12/2026 08:32 | [aulas/aula-5.1#atividade-contextmapper](aulas/aula-5.1/respostas-aula-5.1.md#atividade--contextmapper-slide-294) |
| Aula 5.1 | Parceria e Núcleo Compartilhado (1) | 5 | Diferença principal P × SK com tabela comparativa. | 07/12/2026 08:32 | [aulas/aula-5.1#atividade-parceria](aulas/aula-5.1/respostas-aula-5.1.md#atividade--parceria-e-núcleo-compartilhado-slides-295297) |
| Aula 5.1 | Parceria e Núcleo Compartilhado (2) | 5 | Quando é benéfico combinar os dois + benefícios e riscos. | 07/12/2026 08:32 | [aulas/aula-5.1#atividade-parceria](aulas/aula-5.1/respostas-aula-5.1.md#atividade--parceria-e-núcleo-compartilhado-slides-295297) |
| Aula 5.1 | Parceria e Núcleo Compartilhado (3) | 5 | Exemplos de projetos + exercício de cenário completo. | 07/12/2026 08:32 | [aulas/aula-5.1#exercício-do-cenário](aulas/aula-5.1/respostas-aula-5.1.md#exercício-do-cenário-slides-296297) |
| Aula 5.1 | CF e ACL (1) | 5 | Diferença CF × ACL + quando usar cada. | 07/12/2026 08:32 | [aulas/aula-5.1#atividade-cf-e-acl](aulas/aula-5.1/respostas-aula-5.1.md#atividade--cf-e-acl-slides-298299) |
| Aula 5.1 | CF e ACL (2) | 5 | Benefícios/riscos + exercício de cenário. | 07/12/2026 08:32 | [aulas/aula-5.1#exercício-do-cenário-1](aulas/aula-5.1/respostas-aula-5.1.md#exercício-do-cenário-slides-298299) |
| Aula 5.1 | ACL, OHS e PL (1) | 5 | Diferença PL × OHS + ACL em conjunto com esses padrões. | 07/12/2026 08:32 | [aulas/aula-5.1#atividade-acl-ohs-e-pl](aulas/aula-5.1/respostas-aula-5.1.md#atividade--acl-ohs-e-pl-slides-300301) |
| Aula 5.1 | ACL, OHS e PL (2) | 5 | Benefícios/riscos de combinar + exercício de cenário. | 07/12/2026 08:32 | [aulas/aula-5.1#exercício-do-cenário-2](aulas/aula-5.1/respostas-aula-5.1.md#exercício-do-cenário-slides-300301) |
| Aula 5.1 | C/S, SW e SK (1) | 5 | Diferenças entre C/S, SW e SK + situações benéficas de cada. | 07/12/2026 08:32 | [aulas/aula-5.1#atividade-cs-sw-e-sk](aulas/aula-5.1/respostas-aula-5.1.md#atividade--cs-sw-e-sk-slides-302303) |
| Aula 5.1 | C/S, SW e SK (2) | 5 | Possibilidade de combiná-los no mesmo mapa, com explicação. | 07/12/2026 08:32 | [aulas/aula-5.1#atividade-cs-sw-e-sk](aulas/aula-5.1/respostas-aula-5.1.md#atividade--cs-sw-e-sk-slides-302303) |
| **Aula 6.1: Design Tático e Padrões de Modelos de Domínio** | Implementando um Value Object | 5 | CPF como VO clássico (validação, imutabilidade, igualdade por valor) + versão com `record`. | 07/12/2026 08:33 | [aulas/aula-6.1#implementando-vo](aulas/aula-6.1/respostas-aula-6.1.md#atividade--implementando-um-value-object-slide-48) |
| Aula 6.1 | Mais sobre Objetos de Valor (1) | 5 | CoordenadaGPS (com `distanceTo`), Senha (hash, sem texto puro). | 07/12/2026 08:33 | [aulas/aula-6.1#mais-sobre-vo](aulas/aula-6.1/respostas-aula-6.1.md#atividade--mais-sobre-objetos-de-valor-slides-5152) |
| Aula 6.1 | Mais sobre Objetos de Valor (2) | 5 | Email (formato restrito), Temperatura (zero absoluto + conversões). | 07/12/2026 08:33 | [aulas/aula-6.1#mais-sobre-vo](aulas/aula-6.1/respostas-aula-6.1.md#atividade--mais-sobre-objetos-de-valor-slides-5152) |
| Aula 6.1 | Implementando uma Entidade | 5 | Livro de biblioteca com ISBN validado como identidade + citação ABNT. | 07/12/2026 08:33 | [aulas/aula-6.1#implementando-entidade](aulas/aula-6.1/respostas-aula-6.1.md#atividade--implementando-uma-entidade-slide-86) |
| Aula 6.1 | Mais sobre Entidades | 5 | ReservaHotel (UUID, regra pós-check-in) + análise ISBN × ISSN × DOI. | 07/12/2026 08:33 | [aulas/aula-6.1#mais-sobre-entidades](aulas/aula-6.1/respostas-aula-6.1.md#atividade--mais-sobre-entidades-slides-9397) |
| Aula 6.1 | Implementando um Agregado | 5 | Reserva de passagens (Reserva, Voo, Passageiro) com invariante de lotação. | 07/12/2026 08:33 | [aulas/aula-6.1#implementando-agregado](aulas/aula-6.1/respostas-aula-6.1.md#atividade--implementando-um-agregado-slide-140) |
| Aula 6.1 | Mais sobre Agregados | 5 | Banco (saldo nunca negativo) + Biblioteca (emprestimão só pela raiz). | 07/12/2026 08:33 | [aulas/aula-6.1#mais-sobre-agregados](aulas/aula-6.1/respostas-aula-6.1.md#atividade--mais-sobre-agregados-slides-148149) |
| **Aula 6.2: Design Tático e Padrões de Modelos de Domínio** | Implementando um Serviço | 5 | ServicoEmprestimo com prazos por tipo de usuário e regras de disponibilidade. | 07/12/2026 08:33 | [aulas/aula-6.2#implementando-servico](aulas/aula-6.2/respostas-aula-6.2.md#atividade--implementando-um-serviço-slide-36) |
| Aula 6.2 | Mais sobre serviços | 5 | ConversorMoeda (taxas) + AnaliseCredito (histórico, dívidas, salário). | 07/12/2026 08:33 | [aulas/aula-6.2#mais-sobre-servicos](aulas/aula-6.2/respostas-aula-6.2.md#atividade--mais-sobre-serviços-slide-45) |
| Aula 6.2 | Implementando um Evento | 5 | ReservaConfirmada + agregado que confirma e dispara o evento. | 07/12/2026 08:33 | [aulas/aula-6.2#implementando-evento](aulas/aula-6.2/respostas-aula-6.2.md#atividade--implementando-um-evento-slide-78) |
| Aula 6.2 | Mais sobre Evento | 5 | EstoqueAbaixoDoMinimo (dados + regra de disparo). | 07/12/2026 08:33 | [aulas/aula-6.2#mais-sobre-evento](aulas/aula-6.2/respostas-aula-6.2.md#atividade--mais-sobre-evento-slides-85387) |
| Aula 6.2 | Implementando uma Fábrica | 5 | Folha de pagamento: funcionário + horas → salário, extras, impostos. | 07/12/2026 08:33 | [aulas/aula-6.2#implementando-fabrica](aulas/aula-6.2/respostas-aula-6.2.md#atividade--implementando-uma-fábrica-slide-119) |
| Aula 6.2 | Mais sobre Fábricas | 5 | NotaFiscalFabrica: itens não vazios + impostos automáticos. | 07/12/2026 08:33 | [aulas/aula-6.2#mais-sobre-fabricas](aulas/aula-6.2/respostas-aula-6.2.md#atividade--mais-sobre-fábricas-slide-126) |
| Aula 6.2 | Implementando um Repositório | 5 | ContaBancariaRepositorio + implementação Hibernate (busca por saldo negativo). | 07/12/2026 08:33 | [aulas/aula-6.2#implementando-repositorio](aulas/aula-6.2/respostas-aula-6.2.md#atividade--implementando-um-repositório-slide-153) |
| Aula 6.2 | Mais sobre Repositório | 5 | ProdutoRepositorio: interface + 2 implementações (Hibernate e arquivo serializado). | 07/12/2026 08:33 | [aulas/aula-6.2#mais-sobre-repositorio](aulas/aula-6.2/respostas-aula-6.2.md#atividade--mais-sobre-repositório-slides-159160) |
| **Aula 7.2: Arquitetura e Modelos de Domínio** | Arquitetura (1) | 5 | Estilos/padrões citados nos artigos da turma (etapas 1 e 2) com vantagens/desvantagens dos autores. | 07/12/2026 08:34 | [aulas/aula-7.2#arquitetura-1](aulas/aula-7.2/respostas-aula-7.2.md#atividade--arquitetura-1-slide-51) |
| Aula 7.2 | Arquitetura (2) | 5 | Projetos próprios: estilo usado, dificuldades, e como aplicar os padrões da aula para melhorar (LexGestão). | 07/12/2026 08:34 | [aulas/aula-7.2#arquitetura-2](aulas/aula-7.2/respostas-aula-7.2.md#atividade--arquitetura-2-slides-5152) |

---

### Registros adicionais (dinâmicas e workshops — além da tabela de referência)

| Aula/Evento | Atividade | Autoavaliação | Justificativa | Data/Hora | Link |
|---|---|---|---|---|---|
| Aula 4.2 | (sem atividade formal — registro da verificação) | — | Dupla verificação dos 134 slides: zero blocos "Atividade::" — aula conceitual (9 sintomas, 3 pistas, 6 heurísticas). Conteúdo estudado e registrado. | 07/12/2026 08:36 | [aulas/aula-4.2](aulas/aula-4.2/respostas-aula-4.2.md) |
| Dinâmica (aula 4.2 aplicada) | EventStorming Big Picture — Cantina Universitária | 5 | Diagrama completo em Excalidraw/PNG com eventos, políticas e regiões. | 14/10/2026 08:34 | [eventstorming-cantina](eventstorming-cantina/event-storming-cantina.png) |
| WS1 (g1.1) | Telefone sem Fio — EventStorming | 5 | Dinâmica respondida por completo. | 08/10/2026 13:38 | [workshops/w1-telefone-sem-fio](workshops/w1-telefone-sem-fio/respostas-workshop-telefone-sem-fio.md) |
| WS1 | Mapa mental individual (tema livre) | 5 | Enunciado + mapa justificado. | 08/10/2026 13:43 | [workshops/w1-mapa-mental](workshops/w1-mapa-mental/respostas-atividade-mapa-mental.md) |
| WS1 (g1.3, casa) | Domain Storytelling | 5 | Resolvida conforme enunciado. | 08/10/2026 13:24 | [workshops/w1-domain-storytelling](workshops/w1-domain-storytelling/atividade_casa_domain_storytelling.pdf) |
| WS1 (g1.3) | Entrega Big Picture (apresentação) | 5 | Diagrama + PDF. | 14/10/2026 12:55 | [workshops/w1-g1.3](workshops/w1-g1.3/) |
| WS1 (g1.5) | Entrega Domain Storytelling (Cantina + Biblioteca) | 5 | 3 diagramas Egon.IO + HTML corrigido + PDF. | 13/10/2026 21:58 | [workshops/w1-g1.5](workshops/w1-g1.5/) |
| WS1 (g1.6) | Entrega UX do pedido + board | 5 | Board + telas + PDF. | 27/10/2026 16:11 | [workshops/w1-g1.6](workshops/w1-g1.6/) |
| WS2 (g2.2) | DDD Tático com Spring Data JPA | 5 | Entrega + código + captura dos testes. | 02/12/2026 20:36 | [workshops/w2-g2.2](workshops/w2-g2.2/Workhop_2_Grupo_2_2_Matheus_Mendes.md) |
| WS2 (g2.3) | Locadora — dois exemplares | 5 | Projeto Maven + testes + captura. | 08/12/2026 19:08 | [workshops/w2-g2.3](workshops/w2-g2.3/Workhop_2_Grupo_2_3_Matheus_Mendes.md) |
| WS2 (g2.4) | Kafka — arquitetura orientada a eventos | 5 | Código executado + captura. | 08/12/2026 19:18 | [workshops/w2-g2.4](workshops/w2-g2.4/Workhop_2_Grupo_2_4_Matheus_Mendes.md) |
| WS2 (g2.6) + casa | CQRS com Axon + tarefa de casa | 5 | Entrega final + solução da tarefa. | 10/12/2026 15:39 | [workshops/w2-g2.6](workshops/w2-g2.6/Workhop_2_Grupo_2_6_Matheus_Mendes.md) · [w2-cqrs](workshops/w2-cqrs/entrega_cqrs_matheus_mendes.md) |
| WS2 | Relatório de participação | 5 | 4 perguntas (o que fez/pendência/impediu/sequência) respondidas. | 10/12/2026 15:44 | [relatorio-participacao-workshop-2.md](relatorio-participacao-workshop-2.md) |

**Resumo:** 54 atividades nomeadas na tabela de referência — 54 resolvidas (100%), todas com autoavaliação 5, justificativa, data/hora e link. `autoavaliacao.csv` replica esta tabela em formato planilha.
