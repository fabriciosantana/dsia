# Estado atual — 28/12/2026

## Concluído
- [x] Dia 1 — diagramas de [classes](lectures/coding-agent-java/doc/classes.svg) e [sequência](lectures/coding-agent-java/doc/sequencia.svg) do agente Java, com fontes PlantUML na mesma pasta.
- [x] Dia 1 — [agente em Java 25 e Maven](lectures/coding-agent-java/README.md) portado de `lectures/coding-agent-python/coding_agent_from_scratch.py`. Configuração via `System.getenv`. Escrita automática, caminhos livres e ciclo sem limite de rodadas como no Python. Chamadas com texto após o parêntese são reconhecidas. OpenAI (padrão) ou Ollama via argumento. Ollama local com bonsai-2:4b por padrão. Dez testes aprovados. O Bonsai solicitou `list_files`, mas o Ollama retornou HTTP 500 na segunda chamada durante o encerramento do servidor. Integração real com a OpenAI pendente de validação.
- [x] Definição do nome, calendário, público, pré-requisitos, tese, valores transversais, sequência de dez dias e pesos de avaliação pelo professor.
- [x] Definição do fio condutor: projeto único e incremental por aluno ou dupla.
- [x] Seleção de 36 referências acadêmicas (35 artigos/preprints e um livro).
- [x] Execução do script de download pelo professor: log de 36 baixados com sucesso.
- [x] Fichamentos preliminares por referência, com síntese acadêmica e aplicações curriculares.
- [x] Pacote de handoff com instruções permanentes, catálogo, fichamentos, estrutura de trabalho e scripts.

## A validar
- [ ] Importar os 36 PDFs da pasta Downloads na pasta referencias/ e conferir o relatório/hashes.
- [ ] Conferir títulos, autoria, ano, venue, tipo de publicação e versões dos PDFs; não equiparar preprint a artigo revisado por pares.
- [ ] Revisar os resultados quantitativos e limites no texto integral, identificando páginas/tabelas/seções.
- [ ] Confirmar com IDP a convenção de carga de 40 horas e horários de aula/intervalo.
- [ ] Aprovar a seleção de leituras obrigatórias e complementares, prevista como proposta em PLANO_ENSINO.md.
- [ ] Definir tamanho da turma, recursos disponíveis, licenças, custos e alternativas de agentes gratuitos.
- [ ] Confirmar regras de projeto individual/dupla, de entrega e política institucional de IA.

## Backlog proposto (ordem recomendada)
1. Validar a matriz de objetivos e evidências, a ementa e a bibliografia no formato IDP.
2. Definir enunciado e rubrica detalhada do projeto final (50%) e rubricas dos laboratórios e participação (30% + 20%).
3. Selecionar projeto demonstrativo do professor e preparar repositório inicial, ambiente e pré-aula.
4. Elaborar os vinte roteiros completos (tempos, falas-chave, demos, lab passo a passo, entregáveis e avaliação).
5. Criar slides editáveis e exercícios de cada encontro, com citações verificadas.
6. Implementar e testar laboratórios: contexto, spec, skill/MCP, TDD/harness/CI, SDLC, paralelismo, caçador de premissas, factory e defesa.
7. Ensaiar instruções em ferramentas diferentes, testar limites de segurança, revisar tempo de execução e alternativas para falhas de rede/crédito.
8. Preparar materiais do aluno e professor, calendário de entregas, checklist final e formulário de feedback.

## Decisões pendentes
Não criar obrigações de ferramenta/linguagem, subpesos de nota, número mínimo de PRs ou regras de presença sem confirmação. Não transformar resultados de benchmarks em promessas de ganho universal.

## Registro de mudanças
- 24/12/2026 — Dez casos de codificação com IA e 16 links em [Notícias e comunicados](REFERENCIAS.md#notícias-e-comunicados), com perguntas para discussão e atividade proposta para o encontro 9.
- 24/12/2026 — Incluídos quatro links em [Notícias e comunicados](REFERENCIAS.md#notícias-e-comunicados). A matéria do Yahoo Lifestyle aguarda conferência.
- 24/12/2026 — [Agente Python](lectures/coding-agent-python/README.md) com configuração e lock do Poetry na própria pasta. Instalação e três ferramentas verificadas com respostas simuladas em Python 3.14.
- 24/12/2026 — Instruções unificadas em [AGENTS.md](AGENTS.md), com regras de atribuição e verificação bibliográfica. O [plano de ensino](PLANO_ENSINO.md) concentra os detalhes curriculares.
- 24/12/2026 — [Plano de ensino único](PLANO_ENSINO.md) consolidado com objetivos, evidências, programa dos dez encontros, avaliação, leituras e fontes de desenho. Mantidos o calendário e os pesos definidos.
- 23/12/2026: bibliografia, downloads informados e sínteses; estrutura de handoff gerada. Os PDFs não foram copiados neste ambiente; executar importação local conforme README.

- 28/12/2026 — [Livro de Tantithamthavorn](https://book.agentic-swe.dev/) incluído para consulta complementar. Consulta ao prefácio confirmou declaração de assistência de IA e documento vivo.
- 28/12/2026 — Estrutura vigente com 20 encontros, dez marcos e uma leitura principal por dia. Revisão do PR #7 detalhou conteúdo, prática e evidência por encontro, alinhou nomes e preservou o histórico anterior.
- 28/12/2026 — Faixa dos materiais de aulas corrigida para E01 a E20 após revisão do Copilot.
- 28/12/2026 — [Rubricas propostas](avaliacoes/README.md), com cumulatividade, dez competências, matriz diária, agregação proposta e decisões docentes pendentes.
- 28/12/2026 — [Modo seguro opcional nos agentes Java](lectures/coding-agent-java/README.md) e [Python](lectures/coding-agent-python/README.md), com confirmação de escrita, limites por turno e registro sem conteúdo sensível. 16 testes Java e 7 Python passaram no workflow do PR #11.

### Estado da auditoria em 28/12/2026

Foram conferidos metadados e fontes de 36 fichamentos. Classificação confirmada nesta passada: 8 publicados em veículos com revisão por pares, 1 livro sem comprovação de revisão e 27 com situação editorial ainda pendente. Manuscritos no arXiv com publicação pendente estão identificados como tais. A ausência de registro no Crossref não prova ausência de publicação.

A extração de números encontrou 28 fichamentos com passagens candidatas à conferência. Há liberações pontuais para dois fichamentos: o total de 124 estudos no resumo e seleção da referência 02 (PDF v2, páginas 1 e 5) e os percentuais medido e percebido no resumo da referência 32 (página 1). As outras passagens aguardam localização no original. A leitura integral e a correspondência de cada síntese a cada edição permanecem pendentes.

A referência 33 cita o manuscrito de junho de 2025, conservando seu ID e o nome histórico do arquivo. A auditoria permanece incompleta: 27 situações editoriais aguardam classificação final e 26 fichamentos ainda têm passagens quantitativas sem localização confirmada no original. O PR #9 foi integrado, mas essas pendências precisam de atualização posterior.

### Atualização da auditoria em 30/12/2026

- [x] Referência 01 — edição final da ACM conferida no PDF local `referencias/3861334.pdf` (33 páginas); título, sete autores, copyright 2026 e DOI 10.1145/3861334 registrados. Volume, número e identificador de artigo não constam no PDF.
- [x] Referência 01 — alegações quantitativas da edição final registradas no fichamento com páginas e citações internas; números não liberados para slides até conferência nas fontes primárias.
- [ ] Referência 01 — conferir nos estudos citados as alegações quantitativas das páginas 2, 7 e 8 e registrar páginas/tabelas/figuras das fontes originais.
- [x] Referência 02 — versão final do survey consultada na página de coautor: ACM TOSEM, v. 36, n. 1, artigo 4, 88 páginas, publicação indicada para janeiro de 2027; DOI 10.1145/3796507. A v2 do arXiv informa aceitação pelo TOSEM.
- [x] Referência 02 — número de 124 trabalhos conferido no resumo e na introdução da edição final; registrado que a v1 do arXiv informa 106 e a v2/final, 124.
- [x] Referência 02 — cópia da edição final importada para `referencias/02 - Liu et al (2027) - Large Language Model-Based Agents for Software Engineering - Survey.pdf`; SHA-256 registrado no fichamento.
- [x] Referência 03 — metadados conferidos na Springer: *Data Science and Engineering*, survey publicado on-line em 13/11/2026, recebido em 28/03, revisado em 11/08 e aceito em 19/08/2026; PDF final local de 30 páginas e DOI registrados.
- [x] Referência 03 — escopo descrito com precisão como *structured scoping survey*, com 154 fontes no corpus final; contagens metodológicas localizadas na página 3 e resultados de estudos citados marcados como evidência secundária.
- [x] Referência 04 — PDF arXiv v3 conferido e preservado localmente; cabeçalho confirma publicação em ICLR 2023. Metadados e autores conferidos; não foi localizado DOI editorial.
- [x] Referência 04 — afirmações de melhora absoluta de 34% em ALFWorld e 10% em WebShop verificadas no resumo (PDF p. 3); tabelas e qualificadores conferidos na p. 8. Fichamento diferencia melhora absoluta de ganho relativo e limita a interpretação aos benchmarks originais.
- [x] Referência 05 — edição final baixada dos anais oficiais do NeurIPS e salva em `referencias/05 - Yang et al (2024) - SWE-agent.pdf`; metadados, autores, revisão por pares e DOI de anais registrados no fichamento.
- [x] Referência 05 — 12,47% (286/2.294) no SWE-bench completo conferido na p. 5/tabela 1, e 18,00% (54/300) no Lite. HumanEvalFix: 87,7% Python, 89,7% JavaScript, 87,9% Java na tabela 2, p. 6. Registrada a frase “88.3%” na p. 5 e sua falta de alinhamento claro com os valores discriminados da tabela.
- [x] Referência 06 — versão arXiv v3 (10/10/2026), título, quatro autores e situação de relatório técnico/preprint confirmados. Não foi localizado aceite ou publicação revisada por pares; o DOI encontrado é o DOI do registro arXiv.
- [x] Referência 06 — treze princípios conferidos na tabela 1, p. 4. Percentuais 1,6%/98,4% localizados nas pp. 6 e 33 e corrigidos como estimativa de análise comunitária (Tier C), sem método reproduzível descrito; não liberados como medição estabelecida. PDF v3 local e SHA-256 registrados.
- [x] Referência 07 — PDF arXiv v1, autores e método conferidos. O manuscrito traz “submitted to ACM”, mas não há aceite/publicação confirmado; mantido como preprint.
- [x] Referência 07 — as cinco categorias de interação (pp. 23–24) foram registradas como tipologia conceitual; a seção de síntese (p. 10) declara que não são frequências empiricamente validadas. Contagens de seleção (36 Scopus, 48 arXiv, nove duplicatas) localizadas e qualificadas como dados do método.
- [ ] Referência 07 — verificar diretamente os relatórios citados para os números secundários da p. 2 antes de qualquer uso didático. O DOI do pacote Zenodo citado pelo manuscrito (22151221) diverge do registro público localizado com o mesmo título (22151222); confirmar o link correto.
- [x] Decisão do professor — artigo de Rashina Hoda, *Toward Agentic Software Engineering Beyond Code*, registrado em [Leituras de apoio do professor](REFERENCIAS.md#leituras-de-apoio-do-professor-fora-da-bibliografia-curricular) para estudo pessoal; permanece fora da bibliografia curricular de 36 referências.
- [x] Referência 08 — situação editorial conferida: artigo publicado no TMLR em maio de 2025; autores e título conferidos. Distinguido o DOI do arXiv (10.48550/arXiv.2407.01502) de um DOI editorial, que não foi identificado.
- [x] Referência 08 — HumanEval, HotPotQA, NovelQA, holdouts e estudo WebArena/STeP conferidos na edição final; números anotados com página, versão, configuração e limites. A edição final ampliou a auditoria de benchmarks de 17 na v1 do arXiv para 33; contagens de holdout da v1 não foram reaproveitadas como se fossem da edição final.
- [x] Referência 08 — PDF local substituído pelo usuário e confirmado como edição final TMLR (38 páginas, cabeçalho Published in TMLR 05/2025); hash SHA-256 18038b6c27700657711c6ec00e345355bf9ab68e4ad87104ce4985f0f0139750 registrado no fichamento. A v1 arXiv permanece identificada como versão anterior.
