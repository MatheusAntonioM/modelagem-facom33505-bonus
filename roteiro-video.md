# Roteiro do vídeo — Apresentação das Atividades (Bônus) — até 15 min

> Vídeo: repassar as atividades realizadas e registradas, comentando as justificativas da autoavaliação.
> Estrutura segue o arquivo de referência do professor (9 aulas, 54 atividades). Ritmo: ~1,5 min por aula nas aulas 1.1/1.2/2.1 (mais atividades), ~1 min nas demais, ~1,5 min nos workshops, 1 min de abertura/fechamento.

---

## 0. Abertura (1 min)

- Olá, sou Matheus Antonio Pereira Mendes — FACOM33505, Modelagem de Domínio, 2026/2, Monte Carmelo.
- Apresento o relatório das atividades propostas em aula (bônus), publicado neste repositório do GitHub.
- Organizei exatamente **na estrutura do arquivo de referência** (mostrar `referencia/_MD, Atividades.pdf`): 9 aulas, 54 atividades nomeadas, uma seção por aula e uma linha por atividade na tabela de autoavaliação (README + `autoavaliacao.csv`).
- Critério adotado: nota 5 quando 100% das atividades da aula foram realizadas — e a justificativa de cada linha aponta onde a resposta está.

## 1. Aula 1.1 — Introdução à Modelagem (1,5 min, 6 atividades)

- **Conceito de modelos** e **Exemplos de modelos gerais**: modelos que uso no dia a dia (mapas, Lei de Ohm, tabela periódica), com propósito, utilidade e características comuns — o padrão "trocam fidelidade por clareza".
- **Representando modelos computacionais**: Merge Sort explicado a partir do código e Quick Sort em 4 representações (passo a passo, código, árvore, analogia) com comparativo.
- **Por que modelar?**: 3 modelos analisados quanto aos propósitos + representações alternativas para falhas.
- **Conceitos básicos**: modelo mental completo de entrega de comida (cenário, atores, artefatos, relacionamentos) + diagrama + comparação com modelos de outros estudantes.

## 2. Aula 1.2 — Modelos Mentais (1,5 min, 7 atividades)

- **Netflix (1)(2)(3)**: do funcionamento e modelo em papel à comparação dos modelos de colegas e aos 5 modelos oficiais da Netflix — com o veredito "qual o melhor depende do consumidor do modelo" (onboarding × documentação técnica × evolução).
- **Uber (1)(2)**: mesma dupla dinâmica; destaque para o despacho como serviço central da "plataforma de movimento".
- **Modelos Mentais (1)(2)**: caso do metrô (por que o mapa do Harry Beck funciona: clareza > fidelidade geográfica), o que abstrair, e reprodução dos diagramas com ferramentas.

## 3. Aula 1.3 — Histórico (0,5 min, 2 atividades)

- Linha do tempo por década: MER (Chen, 1976), cartões CRC (Cunningham/Beck, ~1987), UML (1997), MDA (2001) — com exemplo notável, recurso que explica cada técnica e relevância hoje (ex.: MDA morreu como promessa, mas vive em DSLs e low-code).

## 4. Aula 2.1 — Introdução ao DDD (2 min, 9 atividades)

- **Analogia das estradas**: design up-front (rodovia planejada) vs evolutivo (trilhas de desejo) — quando cada um serve e os impactos.
- **Exemplos práticos** e **Limitações**: casos de sucesso e de falha com DDD, causas e alternativas.
- **Aplicando DDD (1)(2)** + **Domínio Central**: domínio central de um serviço de mobilidade urbana (despacho/matching, preço dinâmico, ciclo da viagem, confiança), o que fica de fora (mapas, pagamentos, notificação = genéricos/suporte) e os termos comuns com sentidos distintos.
- **Linguagem Ubíqua**: "Voo" em 4 contextos — exatamente o caso "Política" visto em aula.
- **Reflexão (1)(2)**: o estudo de caso Scrum caindo na Grande Bola de Lama conceitual.

## 5. Aula 4.1 — Contextos Delimitados (1 min, 3 atividades)

- **Diferencial Competitivo** definido e justificado; **Gigmaster** e **BusVNext** com subdomínios classificados (núcleo/suporte/genérico) e decisões de design derivadas da classificação.
- (Extra além do enunciado nomeado: a metáfora do pedaço de papelão — todo modelo tem limitação; registrar o registro completo.)

## 6. Aula 5.1 — Mapeamento de Contextos (1,5 min, 10 atividades)

- **ContextMapper**: instalação e exemplos oficiais gerando o mapa.
- Rodada completa de padrões, cada um com diferenças, quando usar, benefícios/riscos e o exercício de cenário: **Parceria × Núcleo Compartilhado**, **CF × ACL**, **ACL/OHS/PL**, **C/S, SW e SK**.
- Fecho mostrando uma resposta de cenário (ex.: quando ACL + OHS combinam).

## 7. Aulas 6.1 e 6.2 — Design Tático (2 min, 15 atividades)

- **6.1**: Value Objects (CPF clássico e com `record`; GPS, Senha, Email, Temperatura), Entidades (Livro com ISBN, ReservaHotel, ISBN × ISSN × DOI), Agregados (Reserva com invariante de lotação, ContaBancaria, Biblioteca) — mostrar um trecho de código no repositório.
- **6.2**: Serviços (ServicoEmprestimo com prazos por perfil; ConversorMoeda; AnaliseCredito), Eventos (ReservaConfirmada disparada pelo agregado; EstoqueAbaixoDoMinimo), Fábricas (Folha; NotaFiscal com impostos automáticos), Repositórios (Hibernate com busca por saldo negativo; ProdutoRepositorio com 2 implementações).
- Todas as 15 atividades com código Java documentado — nota 5 nos dois.

## 8. Aula 7.2 — Arquitetura (1 min, 2 atividades)

- **Arquitetura (1)**: estilos/padrões citados nos artigos da turma (camadas, Clean, hexagonal, microserviços, CQRS, orientação a eventos) com vantagens/desvantagens segundo os autores.
- **Arquitetura (2)**: análise dos meus projetos — uso atual no LexGestão (monólito modular Next.js/Prisma), dificuldades e o que eu aplicaria (fronteiras hexagonais, eventos de integração, leitura segregada por caso de uso).

## 9. Workshops e dinâmicas (1,5 min)

- **Workshop 1**: respondi às atividades dos outros grupos (Telefone sem Fio g1.1; Mapa Mental individual; Domain Storytelling de casa do g1.3) e entrego no repo as apresentações do meu grupo (Big Picture g1.3; Domain Storytelling Cantina+Biblioteca em Egon.IO g1.5; UX do pedido g1.6).
- **Dinâmica da 4.2**: EventStorming Big Picture da Cantina Universitária em Excalidraw (mostrar o PNG — eventos, políticas, regiões delimitadas).
- **Workshop 2**: DDD Tático com Spring JPA (g2.2, testes verdes), Locadora dois exemplares (g2.3, projeto Maven + testes), Kafka fidelidade (g2.4, executado com captura), CQRS com Axon (g2.6 + tarefa de casa com CQRS/Event Sourcing) e o relatório de participação com as 4 perguntas do planejamento.
- **Justificativa da 4.2 na tabela** (linha "sem atividade formal"): verifiquei os slides com busca textual e inspeção visual — zero blocos "Atividade::"; por transparência registro a verificação em vez de inventar nota.

## 10. Fechamento (1 min)

- Abrir a tabela: 54/54 atividades da referência resolvidas — autoavaliação 5 em todas, com data/hora de conclusão (setembro a dezembro) e link direto para cada registro.
- Atividades individuais realizadas individualmente; as colaborativas são exatamente as dos workshops/grupos com orientação explícita.
- Planoilha `autoavaliacao.csv` replica a tabela; roteiro deste vídeo em `roteiro-video.md`.
- Obrigado!

---

### Dicas de gravação

- Compartilhe a tela do GitHub (aba Code) e as pastas conforme fala; abra 2–3 arquivos (README, 6.1, CSV) — aponte tópicos, não leia.
- Precisou cortar? Reduza detalhes das seções 1–3 (os registros estão no repo) e mantenha integrais 5.1/6.x/7.2 e workshops.
- Mire 12–14 min para sobrar folga.
