# Roteiro do vídeo — Apresentação das Atividades (Bônus) — 15 min

> Vídeo: repassar as atividades registradas e comentar as justificativas da autoavaliação.
> Ritmo sugerido: ~1 min por aula nas aulas 1.1–4.1 (mais simples), ~1,5 min nas 5.1/6.1/6.2/7.2 (mais densas), ~2 min nos workshops. Deixar 1 min de folga para abertura/fechamento.

---

## 0. Abertura (1 min)

- Olá, sou Matheus Antonio Pereira Mendes, FACOM33505 — Modelagem de Domínio, 2026/2, Monte Carmelo.
- Este é o relatório das atividades propostas nas aulas, organizado no repositório (mostrar README): uma pasta por aula e por atividade, tabela de autoavaliação no README e planilha `autoavaliacao.csv`, além de `roteiro-video.md`.
- Critério da autoavaliação: 5 = 100% das atividades da aula; expliquei a justificativa de cada nota na tabela.

## 1. Bloco de Modelagem Geral e DDD — aulas 1.1 a 2.1 (3,5 min)

**Aula 1.1 (07/09, nota 5):** seis atividades — modelos que já usei, propósito/características, Merge Sort explicado pelo código, Quick Sort em 4 representações distintas, análise de como os exemplos atendem aos propósitos da modelagem e modelo mental de entrega de comida. Comment: cada bloco está numerado exatamente como no slide — abrir o .md e mostrar a seção do Quick Sort.

**Aula 1.2 (16/09, nota 5):** Netflix (funcionamento + 5 modelos oficiais comparados), Uber (idem + modelo combinado), sistema metroviário (modelo proposto, o que abstrair) e ferramentas de modelagem. Ponto forte: comparação entre modelos de colegas e síntese do "melhor modelo".

**Aula 1.3 (20/10, nota 5):** atividade única com 4 perguntas — técnicas de modelagem por década (MER de Chen 1976, cartões CRC 1987, UML 1997, MDA 2001), com exemplos, ferramentas e relevância atual.

**Aula 2.1 (20/10, nota 5):** seis atividades — analogia das estradas (design up-front vs evolutivo), casos Netflix/Uber/pesquisa própria de DDD, casos de falha e alternativas, Domínio Central de app de transporte, usos do termo "Voo" (linguagem ubíqua) e a reflexão sobre o caso Scrum (Grande Bola de Lama).

## 2. Bloco de EventStorming e Contextos — aulas 3.2, 3.3, 4.1, 4.2 (4 min)

**Aula 3.2 (20/10, nota 5):** Big Picture — aquecimento com a Cinderela (modelagem coletiva de história conhecida), simulação completa da sessão nas 9 fases do checklist e síntese do porquê o EventStorming funciona.

**Aula 3.3 (20/10, nota 5):** 6 atividades — fluxo do pedido de pizza com a Gramática de Cores (comando/evento/política/regra externa), caminhos alternativos no e-commerce, tratamento de pontos críticos, meta de envolvidos satisfeitos, estratégias de primeiros movimentos e movimentos intermediários.

**Aula 4.1 (20/10, nota 5):** 4 atividades — subdomínio principal de app de transporte, cenários Gigmaster e BusVNext (subdomínios classificados + decisões de design) e a metáfora do pedaço de papelão (todo modelo tem limitação; escolher o modelo pelo propósito).

**Dinâmica prática (14/10, nota 5):** EventStorming Big Picture da Cantina Universitária, que eu produzi em Excalidraw (mostrar PNG) — eventos pivô, políticas, problemas e delimitação das regiões.

**Aula 4.2 (07/12):** aqui a justificativa é diferente — não há nota porque **não há atividade formal**: verifiquei os 134 slides duas vezes (busca textual pelos marcadores "Atividade::"/"Exercício"/"Tente" + inspeção visual dos slides de seção) e a aula é conceitual: 9 sintomas da delimitação falha, 3 pistas do Big Picture e 6 heurísticas do Brandolini. Estudei o conteúdo como material de prova e registrei a verificação no .md — por honestidade, preferi registrar "sem atividade" a engessar uma autoavaliação.

## 3. Bloco de Design Estratégico, Tático e Arquitetura — aulas 5.1 a 7.2 (4,5 min)

**Aula 5.1 (07/12, nota 5):** 5 atividades — instalação/exemplos do ContextMapper e os padrões de mapeamento: Parceria × Núcleo Compartilhado, CF × ACL, ACL/OHS/PL e C/S/SW/SK, cada um com diferenças, quando usar, benefícios/riscos e o exercício de cenário do slide.

**Aula 6.1 (07/12, nota 5):** 6 atividades em Java — Value Objects (CPF clássico e com record, CoordenadaGPS, Senha com hash, Email, Temperatura), Entidades (Livro com ISBN, ReservaHotel, análise ISBN/ISSN/DOI) e Agregados (Reserva de passagens com invariante de lotação, ContaBancaria com saldo, Biblioteca). Mostrar um trecho do código.

**Aula 6.2 (07/12, nota 5):** 8 atividades — Serviços (ServicoEmprestimo, ConversorMoeda, AnaliseCredito), Eventos (ReservaConfirmada + agregado que dispara, EstoqueAbaixoDoMinimo), Fábricas (Folha de pagamento, NotaFiscal com impostos automáticos) e Repositórios (ContaBancaria com Hibernate + busca por saldo negativo, ProdutoRepositorio com 2 implementações).

**Aula 7.2 (07/12, nota 5):** 2 atividades — estilos/padrões arquiteturais citados nos artigos apresentados pela turma (vantagens/desvantagens segundo os autores) e análise do projeto que eu mesmo desenvolvi (LexGestão, Next.js/Prisma/Postgres): estilo atual, dificuldades e como eu aplicaria os padrões da aula.

## 4. Workshops — participações e entregas (2 min, 30s se precisar cortar)

**Workshop 1:** respondi às atividades propostas pelos grupos — Telefone sem Fio (g1.1), Mapa Mental individual (tema livre, com enunciado em anexo) e a atividade de casa de Domain Storytelling (g1.3). Nas entregas do próprio grupo: Big Picture (g1.3, 14/10), Domain Storytelling Cantina+Biblioteca em Egon.IO (g1.5, 13/10) e UX do pedido com board (g1.6, 27/10) — todos com fonte editável + PDF.

**Workshop 2:** participante/entregador nas rodadas do DDD Tático com Spring JPA (g2.2, 02/12 — com captura dos testes), Locadora com dois exemplares (g2.3, 08/12 — projeto Maven com testes de reserva), Kafka fidelidade (g2.4, 08/12 — código Python rodado, captura do terminal) e CQRS com Axon (g2.6 + tarefa de casa, 10/12 — print do console H2). Fecho com o relatório de participação do Workshop 2 respondendo as 4 perguntas do planejamento (o que fiz, o que ficou pendente, o que impediu, o que faria na sequência).

## 5. Fechamento (0,5 min)

- Total: 24 registros, 12 aulas (11 com atividades formais + 4.2 registrada como conceitual) + 12 registros de workshops/dinâmicas.
- Todos com data/hora de conclusão e link direto para o arquivo no repositório.
- As atividades individuais foram feitas individualmente; as colaborativas são exatamente as dos workshops com orientação explícita de trabalho em grupo.
- Encerro reabrindo a tabela do README e a planilha CSV.

---

### Dicas de gravação

- Compartilhar a tela do GitHub (repo aberto na aba Code) e alternar para as pastas conforme fala; abrir 2–3 arquivos (6.1, README, CSV) — não ler o texto, apontar tópicos.
- Se o vídeo estourar ~13 min, cortar detalhes das aulas 1.1/1.2 e do W1 (os registros estão no repositório).
