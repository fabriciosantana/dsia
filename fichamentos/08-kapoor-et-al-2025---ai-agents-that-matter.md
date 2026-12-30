# 08 — AI Agents That Matter

**Referência:** Kapoor, Sayash; Stroebl, Benedikt; Siegel, Zachary S.; Nadgir, Nitya; Narayanan, Arvind (2025). *AI Agents That Matter*. **Transactions on Machine Learning Research (TMLR)**, publicação em maio de 2025. Sayash Kapoor e Benedikt Stroebl são coautores de igual contribuição.
**Situação editorial:** artigo publicado em periódico com revisão por pares. A página final do artigo está no [OpenReview/TMLR](https://openreview.net/forum?id=Zy4uFzMviZ). O manuscrito também está no [arXiv:2407.01502](https://arxiv.org/abs/2407.01502); seu registro tem DOI arXiv 10.48550/arXiv.2407.01502, que não é DOI editorial do TMLR. Não localizei DOI separado para a publicação no TMLR.
**Versão local:** edição final publicada no TMLR, identificada no cabeçalho do PDF como maio de 2025; 38 páginas; SHA-256 18038b6c27700657711c6ec00e345355bf9ab68e4ad87104ce4985f0f0139750. O preprint arXiv v1, submetido em 1º de julho de 2024, é uma versão anterior e não corresponde ao PDF local atual.
**Dias e encontros sugeridos:** D8 (E15–16), D10 (E19–20). A seleção como leitura principal ainda depende de confirmação docente.

## Problema e objetivo

Os autores examinam como benchmarks e práticas de avaliação de agentes podem superestimar progresso quando privilegiam acurácia, omitem custo, confundem avaliação de modelos com avaliação de aplicações, permitem atalhos/overfitting ou não documentam procedimentos de forma reproduzível. O objetivo é melhorar a avaliação de agentes para que ela informe tanto pesquisa quanto decisões de engenharia e uso.

## Principais ideias e conceitos

- Comparar acurácia junto com custo de inferência e, quando pertinente, latência; apresentar compromissos entre critérios, por exemplo por uma fronteira de Pareto.
- Estabelecer baselines simples e controlar o orçamento de inferência para separar ganho arquitetural de ganho obtido por mais chamadas ou amostragens.
- Distinguir avaliação de modelos (pergunta de pesquisa, em que proxies de compute podem ser adequados) de avaliação downstream (escolha de sistema para uma aplicação, em que custo monetário real importa).
- Fazer o nível do conjunto de teste reservado (holdout) corresponder à generalidade alegada: amostras, condições/tarefas ou domínios não vistos.
- Padronizar e documentar benchmarks e scripts para que resultados possam ser reproduzidos; incluir também a supervisão humana quando ela fizer parte do uso real.

## Contribuições e evidências no artigo final

1. **HumanEval e custo (seção 2, pp. 3–4; figura 1 e apêndice A):** os autores reavaliam três agentes de programação publicados e com código disponível, junto a baselines simples, em 164 tarefas, com cinco execuções por agente. Reportam diferença de custo de quase duas ordens de magnitude entre agentes de acurácia semelhante; Reflexion e LDB custaram mais de 50% acima de warming, e LATS mais de 50 vezes o custo de warming. Os modelos, preços e configurações são os disponíveis na avaliação de abril de 2024; não são preços nem uma comparação de agentes atuais.
2. **HotPotQA e otimização conjunta (seção 3, pp. 5–6; figura 2 e apêndice B):** em uma configuração DSPy com 100 amostras de treino e 200 de avaliação, cinco arquiteturas e os modelos GPT-3.5 e Llama-3-70B, a otimização proposta reduziu em 53% o custo variável para GPT-3.5, com acurácia semelhante, e em 41% para Llama-3-70B, mantendo acurácia. A figura usa a média de cinco execuções. O ponto de equilíbrio do custo total frente ao DSPy padrão ocorreu após cerca de 1.350 tarefas. São resultados de uma tarefa, modelos e preços de maio de 2024, não uma garantia geral.
3. **Benchmark e aplicação downstream (seção 4, pp. 6–8):** no estudo de caso NovelQA, os autores relatam acurácia aproximadamente igual entre RAG e modelo de contexto longo; no cenário downstream modelado, RAG custou mais de 20 vezes menos, enquanto o benchmark indicava diferença de custo de apenas cerca de duas vezes. Usam o caso para mostrar que benchmarks destinados à avaliação de modelos podem não representar a decisão de implantação. O número depende da configuração descrita no artigo.
4. **Holdouts e generalidade (seção 5, pp. 8–9; tabela 1 e apêndice C):** na edição final, os autores classificaram 33 benchmarks: distribuição específica, 1/2 com holdout apropriado; tarefa específica, 4/10; domínio geral, 3/18; geral, 0/3. O texto acrescenta que 17 benchmarks não tinham holdout nem indicação de que um seria incluído futuramente. Os autores reconhecem que a generalidade pretendida nem sempre era clara e que parte da classificação exigiu julgamento dos próprios autores. Estes números são uma auditoria da amostra e do período estudados, não um inventário atual de benchmarks.
5. **WebArena/STeP (seção 5.1, pp. 9–10):** o artigo reporta 35,8% de acurácia para STeP e descreve políticas codificadas para tarefas específicas do benchmark, como uma regra de URL para abrir perfis do Reddit. Os autores usam o caso para ilustrar fragilidade a mudanças e limites de interpretação de leaderboard sem tarefas reservadas. O resultado é contextual: o próprio artigo distingue o objetivo do STeP — resolver tarefas fixas conhecidas — da generalidade que um usuário downstream poderia inferir do benchmark.
6. **Reprodutibilidade (seção 6 e tabelas 6–7):** os autores documentam discrepâncias em avaliações de HumanEval e WebArena relacionadas a scripts, pressupostos e detalhes de execução, argumentando que escolhas diferentes podem alterar resultados publicados.

## Limitações e cuidados de interpretação

- Os experimentos principais são delimitados: HumanEval, HotPotQA, NovelQA e estudos de caso de benchmarks específicos. Não demonstram que agentes complexos sejam sempre piores ou que uma arquitetura simples seja sempre preferível.
- Preços, APIs e versões de modelos usados em 2024 envelhecem; reutilizar percentuais ou custos em aulas exige explicitar a data e reproduzir a comparação em contexto atual.
- A classificação dos 33 benchmarks depende da interpretação dos autores sobre a generalidade pretendida. O artigo reconhece casos ambíguos.
- “Holdout apropriado” é definido em relação ao nível de generalidade alegado e também pode contar intenção declarada de criar holdout; essa definição deve acompanhar qualquer apresentação dos números.
- O artigo recomenda práticas de avaliação, mas não oferece uma suíte universal que substitua avaliação específica da aplicação.

## Aplicação na disciplina (proposta didática)

No produto incremental do aluno/dupla, comparar uma solução inicial com pelo menos um baseline simples sob um orçamento definido. Versionar um protocolo curto com tarefa, conjunto de desenvolvimento e teste reservado, número de execuções, critérios de sucesso, custo/latência e registro de falhas. Verificar que o resultado possa ser reproduzido por outra dupla e que a conclusão limite suas alegações ao escopo testado. A atividade é uma aplicação didática das recomendações do artigo, não um experimento dos autores.

## Verificação acadêmica em 30/12/2026

- Metadados e situação editorial conferidos na página final do OpenReview/TMLR e em registro bibliográfico institucional; edição final identificada como *Transactions on Machine Learning Research*, maio de 2025.
- Autores e título conferidos no PDF final local e no registro arXiv. O histórico arXiv disponível é v1, de 01/07/2024; o PDF local atual é a edição final publicada no TMLR, não a v1.
- Resultados acima foram conferidos no PDF final publicado localmente, páginas/seções indicadas; a versão final expandiu a análise de benchmarks de 17 (arXiv v1) para 33 (TMLR 2025). O PDF local atual contém a tabela final de holdouts.
- O DOI 10.48550/arXiv.2407.01502 pertence ao registro arXiv. Nenhum DOI próprio para a publicação TMLR foi identificado nesta consulta.
- A síntese acima resume as evidências verificadas, mas não substitui leitura integral e conferência de todos os detalhes experimentais e fontes que o artigo cita.
