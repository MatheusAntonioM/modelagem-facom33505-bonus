# Relatório de Atividades Propostas em Aula (Bônus)

**Disciplina:** FACOM33505 — Modelagem de Domínio (UFU, campus Monte Carmelo) — 2026/2
**Professor:** Victor Sobreira
**Estudante:** Matheus Antonio Pereira Mendes
**GitHub:** [github.com/MatheusAntonioM](https://github.com/MatheusAntonioM)

---

## Como este repositório está organizado

Um diretório por aula/tema, com um subdiretório por atividade específica (o mesmo padrão aplicado aos workshops):

```
Relatorio
├── aulas/
│   ├── aula-1.1/ … aula-7.2/          # respostas às atividades dos slides (11 aulas)
├── eventstorming-cantina/             # EventStorming Big Picture (Cantina Universitária)
├── workshops/
│   ├── w1-telefone-sem-fio/           # respostas às atividades proposta pelo grupo 1.1 (W1)
│   ├── w1-mapa-mental/                # atividade individual de mapa mental (W1)
│   ├── w1-domain-storytelling/        # atividade de casa — Domain Storytelling (W1)
│   ├── w1-g1.3/, w1-g1.5/, w1-g1.6/   # entregas do grupo nos workshops 1 (dia 14/10 e 27/10)
│   ├── w2-g2.2/, w2-g2.3/, w2-g2.4/, w2-g2.6/, w2-cqrs/  # entregas dos workshops 2
├── autoavaliacao.csv                  # planilha de autoavaliação
├── roteiro-video.md                   # roteiro do vídeo de apresentação
└── (este README)
```

> **Nota:** as aulas 4.2 e 7.1 não constam com registro próprio porque, na verificação dos slides dessas aulas, **não há blocos de atividade formal** ("Atividade::" / "Exercício" / "Tente") — ver justificativa na tabela para a 4.2. A 7.2 remete aos mesmos temas da 7.1 e inclui as análises feitas.

---

## Tabela de Autoavaliação

| Aula | Atividade | Autoavaliação | Justificativa | Data/Hora completada | Link para o registro |
|------|-----------|:---:|---------------|----------------------|----------------------|
| 1.1 — Introdução à Modelagem | 6 atividades do slide (modelos que usei, propósito, Merge Sort, Quick Sort em 4 representações, análise de propósito, modelo mental de entrega de comida) | 5 | 100% das atividades resolvidas e documentadas no .md | 07/09/2026 14:46 | [aulas/aula-1.1](aulas/aula-1.1/respostas-aula-1.1.md) |
| 1.2 — Modelos Mentais | 7 atividades (Netflix, Uber, metroviário, ferramentas de modelagem) | 5 | 100% das atividades resolvidas (8 blocos documentados) | 16/09/2026 21:34 | [aulas/aula-1.2](aulas/aula-1.2/respostas-aula-1.2.md) |
| 1.3 — Histórico da Modelagem | Atividade: técnicas por década + exemplos + ferramentas | 5 | Atividade única resolvida com as 4 perguntas do slide | 20/10/2026 10:49 | [aulas/aula-1.3](aulas/aula-1.3/respostas-aula-1.3.md) |
| 2.1 — Introdução ao DDD | 6 atividades (analogia das estradas, exemplos, falhas, domínio central, linguagem ubíqua, caso Scrum) | 5 | 100% das atividades resolvidas e documentadas | 20/10/2026 10:50 | [aulas/aula-2.1](aulas/aula-2.1/respostas-aula-2.1.md) |
| 3.2 — EventStorming P1 | Big Picture: aquecimento (Cinderela), sessão completa nas 9 fases, síntese | 5 | 100% — as 3 atividades resolvidas | 20/10/2026 10:50 | [aulas/aula-3.2](aulas/aula-3.2/respostas-aula-3.2.md) |
| 3.3 — EventStorming P3 | 6 atividades: pedido de pizza com Gramática de Cores, e-commerce, pontos críticos, envolvidos, primeiros movimentos, movimentos intermediários | 5 | 100% — todas com narrativa completa elemento a elemento | 20/10/2026 10:51 | [aulas/aula-3.3](aulas/aula-3.3/respostas-aula-3.3.md) |
| 4.1 — Contextos Delimitados | 4 atividades: diferencial competitivo, cenários Gigmaster e BusVNext, pedaço de papelão | 5 | 100% — os 3 cenários completos com subdomínios classificados | 20/10/2026 10:51 | [aulas/aula-4.1](aulas/aula-4.1/respostas-aula-4.1.md) |
| 4.2 — Delimitando Contextos (P2) | Aula conceitual — sem blocos de atividade | — | Verificação dupla dos 134 slides (textual + visual): zero "Atividade::" — aula 4.2 é conceitual (9 sintomas, 3 pistas, 6 heurísticas). Conteúdo estudado como material de prova, registrado no .md | 07/12/2026 08:36 | [aulas/aula-4.2](aulas/aula-4.2/respostas-aula-4.2.md) |
| 5.1 — Mapa de Contextos | 5 atividades: ContextMapper, P/SK, CF/ACL, ACL/OHS/PL, C/S-SW-SK (cada uma com exercício de cenário) | 5 | 100% — todos os padrões respondidos + exercícios de cenário completos | 07/12/2026 08:32 | [aulas/aula-5.1](aulas/aula-5.1/respostas-aula-5.1.md) |
| 6.1 — Design Tático I | 6 atividades: implementações Java de VO (CPF, GPS, Senha, Email, Temperatura), Entidades (Livro, ReservaHotel, ISBN/ISSN/DOI), Agregados (Reserva, ContaBancaria, Biblioteca) | 5 | 100% — todos os blocos com código Java e invariantes | 07/12/2026 08:33 | [aulas/aula-6.1](aulas/aula-6.1/respostas-aula-6.1.md) |
| 6.2 — Design Tático II | 8 atividades: Serviços (Emprestimo, ConversorMoeda, AnaliseCredito), Eventos (ReservaConfirmada, EstoqueAbaixoDoMinimo), Fábricas (Folha, NotaFiscal), Repositórios (ContaBancaria + 2 implementações) | 5 | 100% — todos os blocos com código Java | 07/12/2026 08:33 | [aulas/aula-6.2](aulas/aula-6.2/respostas-aula-6.2.md) |
| 7.2 — Arquitetura P2 | 2 atividades: estilos citados nos artigos da turma + projeto próprio (LexGestão) e melhorias | 5 | 100% — as 2 atividades resolvidas com base nos artigos + projeto real | 07/12/2026 08:34 | [aulas/aula-7.2](aulas/aula-7.2/respostas-aula-7.2.md) |
| — | EventStorming Big Picture (Cantina Universitária) — dinâmica da aula 4.2 aplicada | 5 | Diagrama completo (Excalidraw exportado em PNG) com eventos, políticas e contextos | 14/10/2026 08:34 | [eventstorming-cantina](eventstorming-cantina/event-storming-cantina.png) |
| WS1 (grupo 1.1) | Telefone sem fio — EventStorming por times | 5 | Resposta completa às dinâmicas propostas pelo grupo 1.1 | 08/10/2026 13:38 | [workshops/w1-telefone-sem-fio](workshops/w1-telefone-sem-fio/respostas-workshop-telefone-sem-fio.md) |
| WS1 | Atividade individual — Mapa mental (tema livre) | 5 | Mapa mental completo com justificativa do tema | 08/10/2026 13:43 | [workshops/w1-mapa-mental](workshops/w1-mapa-mental/respostas-atividade-mapa-mental.md) |
| WS1 (grupo 1.3, casa) | Domain Storytelling (atividade p/ casa do G1.3) | 5 | Atividade p/ casa resolvida conforme enunciado | 08/10/2026 13:24 | [workshops/w1-domain-storytelling](workshops/w1-domain-storytelling/atividade_casa_domain_storytelling.pdf) |
| WS1 (grupo 1.3) | Entrega do grupo (Big Picture) — apresentação 14/10 | 5 | Diagrama Excalidraw + PDF de apresentação | 14/10/2026 12:55 | [workshops/w1-g1.3](workshops/w1-g1.3/) |
| WS1 (grupo 1.5) | Entrega do grupo (Domain Storytelling Cantina + Biblioteca) | 5 | 3 diagramas Egon.IO + HTML de diagramas corrigidos + PDF | 13/10/2026 21:58 | [workshops/w1-g1.5](workshops/w1-g1.5/) |
| WS1 (grupo 1.6) | Entrega do grupo (UX do pedido + board) — 27/10 | 5 | Board JSON + tela de pedido Excalidraw/HTML/PNG + PDF | 27/10/2026 16:11 | [workshops/w1-g1.6](workshops/w1-g1.6/) |
| WS2 (grupo 2.2) | DDD Tático com Spring Data JPA (aula 26/11) | 5 | Entrega .md/.pdf + código-fonte + captura dos testes | 02/12/2026 20:36 | [workshops/w2-g2.2](workshops/w2-g2.2/Workhop_2_Grupo_2_2_Matheus_Mendes.md) |
| WS2 (grupo 2.3) | Locadora (Kafka/CQRS) — dois exemplares | 5 | Projeto Maven completo + testes + captura | 08/12/2026 19:08 | [workshops/w2-g2.3](workshops/w2-g2.3/Workhop_2_Grupo_2_3_Matheus_Mendes.md) |
| WS2 (grupo 2.4) | Arquitetura Orientada a Eventos com Apache Kafka (fidelidade) | 5 | Código Python + zip da entrega + captura do terminal | 08/12/2026 19:18 | [workshops/w2-g2.4](workshops/w2-g2.4/Workhop_2_Grupo_2_4_Matheus_Mendes.md) |
| WS2 (grupo 2.6) | CQRS com Axon (entrega final) | 5 | Código Kotlin/Java + print do console H2 + PDF | 10/12/2026 15:39 | [workshops/w2-g2.6](workshops/w2-g2.6/Workhop_2_Grupo_2_6_Matheus_Mendes.md) |
| WS2 (casa) | Tarefa de casa — Entregar um pedido com CQRS e Event Sourcing | 5 | Documento com solução + console H2 | 10/12/2026 15:21 | [workshops/w2-cqrs](workshops/w2-cqrs/entrega_cqrs_matheus_mendes.md) |
| WS2 | Relatório de participação no Workshop 2 | 5 | Relatório com as 4 perguntas (o que fez/pendência/impediu/sequência) | 10/12/2026 15:44 | [relatorio-participacao-workshop-2.md](relatorio-participacao-workshop-2.md) |

**Resumo:** 12 aulas com atividades formais → 11 documentadas (aula 7.1 não incluída por não ter atividades; aula 4.2 documentada como conceitual, sem atividade formal). **24 registros totais**, todos com autoavaliação 5 (100% das atividades da respectiva aula/evento realizadas), justificativa, data/hora e link para o registro no repositório.

---

## Nota

- As atividades individuais de aula foram **realizadas individualmente** (não houve colaboração além das dinâmicas coletivas com orientação explícita de colaboração nos workshops/grupos, onde a entrega é do grupo).
- Todas as datas/horas refletem o momento de conclusão do arquivo de registro (data de criação do .md/PDF).
- Link do repositório: **https://github.com/MatheusAntonioM/modelagem-facom33505-bonus**
