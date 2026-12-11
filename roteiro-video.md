# Roteiro do Vídeo — Atividades Propostas nas Aulas (Bônus)

Roteiro pronto para leitura. Tempos estimados entre colchetes; total alvo: 13 a 14 minutos. Onde está escrito "mostrar", aja de acordo (compartilhe a tela do repositório), mas pode falar sem pausar longamente.

---

[0:00 — ABERTURA — ~1 min — mostrar a página inicial do repositório]

Olá! Eu sou Matheus Antonio Pereira Mendes, estudante do curso de Sistemas de Informação da UFU, campus Monte Carmelo, e este vídeo apresenta o relatório das atividades propostas nas aulas da disciplina de Modelagem de Domínio, do professor Victor Sobreira, no semestre dois mil e vinte e seis, período dois.

Todo o conteúdo está publicado neste repositório público no GitHub, no endereço github.com/MatheusAntonioM/Modelagem-de-Dominio. A organização segue exatamente o arquivo de referência da tarefa: uma pasta para cada aula, com o arquivo de respostas das atividades dos slides; a pasta de referência, com o arquivo do professor e os slides das aulas; a pasta de apresentação, com o material do artigo da etapa dois; e, na raiz, a planilha de autoavaliação em formato CSV. A tabela completa, com as justificativas e os links, está no README. Vou repassar aula por aula, sempre abrindo o registro correspondente.

[1:00 — AULA 1.1 — ~1 min e 30 s — abrir aulas/aula-1.1]

Começando pela aula um ponto um, de Introdução à Modelagem de Domínio, que completei no dia sete de setembro. Foram seis atividades. Na de conceito de modelos, citei modelos que uso no dia a dia, como mapas, a Lei de Ohm e a tabela periódica, e extrai o que eles têm em comum: todos trocam fidelidade por clareza em função de um propósito. Na de exemplos de modelos gerais, escolhi outros três marcantes e expliquei propósito, vantagens e limitações de cada um.

Na parte de modelos computacionais, expliquei o funcionamento do Merge Sort a partir do código e o Quick Sort em quatro representações diferentes — passo a passo, pseudocódigo, árvore de recursão e analogia — com a comparação entre elas. Mostro aqui no arquivo que cada representação está ilustrada. Na atividade "por que modelar", analisei três modelos contra os propósitos vistos em aula. E, por fim, na de conceitos básicos, construí o modelo mental de um aplicativo de entrega de comida, com cenário de uso, atores, artefatos, ações e o diagrama ilustrativo, além da comparação com modelos que outros estudantes fariam. Todas as seis estão respondidas: por isso a nota cinco.

[2:30 — AULA 1.2 — ~1 min e 30 s — rolar o arquivo da 1.2]

Na aula um ponto dois, sobre modelos mentais e conhecimento compartilhado, concluída em dezeseis de setembro, foram sete atividades em três blocos. O primeiro é a Netflix: como ela funciona explicado com as minhas palavras, o modelo em papel, a comparação com modelos de colegas e, por fim, os cinco modelos oficiais da Netflix apresentados nos slides, com o comparativo de propósito de cada um e a resposta de qual é o melhor — que depende do consumidor do modelo: um onboarding para novatos, a documentação técnica para engenheiros, a visão de alto nível para alinhamento com outras áreas.

O segundo bloco repete a dinâmica para o Uber, do entendimento até o modelo combinado, destacando o despacho como serviço central da plataforma. O terceiro trata do sistema metroviário: por que um modelo claro, simples e conciso salvou o metrô de Londres, que tipo de modelo proponho, o que deve ser abstrato e como reproduzir esses diagramas em ferramentas. Sete de sete resolvidas: nota cinco.

[4:00 — AULA 1.3 — ~40 s]

A aula um ponto três, de histórico e evolução das técnicas de modelagem, tem uma atividade com duas partes, concluída no dia vinte de outubro. Na primeira, montei a linha do tempo por década, da análise estruturada e o diagrama de fluxo de dados, passando pelo modelo entidade-relacionamento de Peter Chen, pelos cartões CRC de Cunningham e Beck, até a UML e o MDA, com um exemplo notável e a fonte que melhor explica cada técnica. Na segunda, avaliei o propósito original e a relevância atual de cada uma — por exemplo, o MDA não entregou a geração total de código prometida, mas as ideias vivem nas DSLs e no movimento low-code. Nota cinco.

[4:40 — AULA 2.1 — ~2 min — abrir aulas/aula-2.1]

A aula dois ponto um, de introdução ao DDD, também concluída no dia vinte de outubro, concentra nove atividades. Na analogia das estradas, comparei construir uma rodovia planejada com abrir trilhas de desejo no campinho: a primeira é o design up-front, a segunda é a evolução incremental, e expliquei qual tipo de projeto casa com cada uma e os impactos da escolha. Em exemplos práticos, resumi os casos de DDD em Netflix e Uber, os conceitos que aparecem neles e acrescentei dois casos de sucesso de pesquisa própria. Em limitações, trouxe casos de fracasso, as causas apontadas e alternativas de mitigação.

Na parte de aplicação, estão o Domínio Central de um aplicativo de transporte urbano — com o despacho de corridas, o cálculo dinâmico de preço, o ciclo de vida da viagem e a confiança mútua no núcleo, e mapas, pagamento e notificações fora, como subdomínios genéricos e de suporte — e a linguagem ubíqua, analisando o termo "voo" em quatro contextos: controle de tráfego, venda de passagens, faturamento e manutenção. É o mesmo fenômeno do exemplo da apólice visto em aula. Por fim, a reflexão sobre o estudo de caso do Scrum, mostrando a armadilha da grande bola de lama conceitual. As duas atividades "Aplicando DDD" da referência correspondem exatamente a estas respostas de domínio central e linguagem ubíqua. Nove de nove: nota cinco.

[6:40 — AULA 4.1 — ~1 min — abrir aulas/aula-4.1]

Na aula quatro ponto um, de contextos delimitados, concluída também no dia vinte de outubro, são três atividades. Primeiro, defini diferencial competitivo e subdomínio principal de um exemplo. Depois, os dois cenários completos: no Gigmaster, identifiquei os subdomínios e classifiquei cada um como núcleo, suporte ou genérico, com as decisões de design que derivam dessa classificação; no BusVNext, apliquei o mesmo roteiro. Como material extra, respondi também a metáfora do pedaço de papelão: um mesmo modelo limitado pode ser perfeito para um propósito e inútil para outro — a lição é escolher o modelo pelo uso que se vai dar a ele. Três de três: nota cinco.

[7:40 — AULA 5.1 — ~1 min e 30 s — abrir aulas/aula-5.1]

A aula cinco ponto um, de design estratégico e mapeamento de contextos, concluída no dia sete de dezembro, tem dez atividades. Começa pelo ContextMapper: instalei a ferramenta, indiquei os exemplos oficiais do repositório do projeto e mostrei como gerar o mapa. Depois, quatro rodadas de padrões de relacionamento entre contextos — Parceria e Núcleo Compartilhado, Cliente-Fornecedor e Camada Anticorrupção, ACL com Open Host Service e Linguagem Pública, e finalmente Consumidor-Fornecedor, Caminhos Separados e Núcleo Compartilhado. Cada rodada responde as mesmas perguntas do slide: a diferença principal entre os padrões, quando cada um é benéfico, os riscos de combiná-los e o exercício de cenário proposto. Todas as dez, com os cenários, estão resolvidas no arquivo: nota cinco.

[9:10 — AULAS 6.1 e 6.2 — ~2 min — abrir aulas/aula-6.1 e mudar para 6.2]

Nas duas aulas de design tático, também de sete de dezembro, são quinze atividades com implementação em Java. Na seis ponto um, sobre objetos de valor, entidades e agregados: implementei o CPF como objeto de valor na forma clássica e depois com record; a Coordenada G P S com cálculo de distância; a Senha, que guarda somente o hash; o E-mail com validação de formato; e a Temperatura, respeitando o zero absoluto e com conversões. Nas entidades, o Livro de biblioteca com o I S B N validado como identidade, a Reserva de hotel com regra após o check-in e a análise comparando I S B N, I S S N e D O I. Nos agregados, a Reserva de passagens com a invariante de só confirmar quando o voo não estiver lotado, a Conta Bancária com o saldo que nunca pode ser negativo, e a Biblioteca, em que o empréstimo de livro só acontece pela raiz do agregado.

Na seis ponto dois, sobre serviços, eventos, fábricas e repositórios: o Serviço de Empréstimo com prazos diferentes por tipo de usuário; o Conversor de Moeda e a Análise de Crédito como serviços de domínio sem estado; o evento Reserva Confirmada disparado pelo agregado no momento da confirmação; o evento Estoque Abaixo do Mínimo com sua regra de disparo; as fábricas de Folha de Pagamento e de Nota Fiscal, com impostos calculados automaticamente; e os repositórios, com a Conta Bancária e a implementação em Hibernate destacando a busca por contas com saldo negativo, e o Repositório de Produtos com duas implementações, uma em banco e outra em arquivo. Quinze de quinze com código: nota cinco nos dois arquivos.

[11:10 — AULA 7.2 — ~1 min — abrir aulas/aula-7.2]

Na aula sete ponto dois, de arquitetura e modelos de domínio, de sete de dezembro, são duas atividades. Na primeira, levantei os estilos e padrões arquiteturais citados nos artigos apresentados pela turma nas duas etapas — camadas, arquitetura limpa, hexagonal, microsserviços, C Q R S e orientação a eventos —, com as vantagens e desvantagens apontadas pelos próprios autores. Na segunda, apliquei ao meu caso: o LexGestão, sistema de gestão para escritórios de advocacia que desenvolvo em Next.js com Prisma e Postgres, descrevendo o estilo atual, as dificuldades enfrentadas e como aplicaria os padrões da aula para melhorar, principalmente nas fronteiras entre módulos e na separação de leitura e escrita. Duas de duas: nota cinco.

[12:10 — DINÂMICA DA AULA 4.2 — ~45 s — mostrar a verificação registrada]

Um registro especial: a aula quatro ponto dois aparece na tabela como sem atividade formal. Verifiquei os cento e trinta e quatro slides de duas formas, por busca textual dos marcadores de atividade e por inspeção visual das páginas sem texto, e a aula é conceitual: traz os sintomas da falha na delimitação de contextos, as três pistas do Big Picture e as seis heurísticas de Brandolini. Estudei esse conteúdo como material de prova e documentei a verificação no arquivo da aula — por honestidade, preferi declarar a ausência a inventar uma nota. O mesmo vale para a sete ponto um, que o arquivo de referência também não lista.

[12:55 — FECHAMENTO — ~1 min — voltar ao README e mostrar a tabela]

Fechando: foram cinquenta e quatro atividades nomeadas na referência do professor, e as cinquenta e quatro estão resolvidas e linkadas, todas com autoavaliação cinco pela regra de cem por cento, com data, hora e justificativa. As atividades individuais foram realizadas individualmente pelo próprio estudante, sem colaboração. O material de referência do professor está na pasta referência, junto com os slides de todas as aulas. A planilha em C S V na raiz replica a tabela. Obrigado!
