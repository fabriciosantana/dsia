# 22 — Evaluating Agent-Based Program Repair at Google

**Referência:** Rondon et al. (2025) — Evaluating Agent-Based Program Repair at Google  
**Tipo/situação na pesquisa anterior:** ICSE 2025  
**Fonte primária/manuscrito:** https://arxiv.org/abs/2501.07531  
**PDF esperado:** `22 - Rondon et al (2025) - Evaluating Agent-based Program Repair at Google.pdf`  
**Dias e encontros sugeridos:** D5 (E9–10), D9 (E17–18)

## Problema e objetivo

Investigar reparo agentic em bugs industriais reais e distinguir plausibilidade de correção semântica.

## Principais ideias e conceitos

Passerine; geração de candidatos e execução de testes, comparação de patches e avaliação humana.

## Contribuições e evidências

178 bugs, até 20 trajetórias e Gemini 1.5 Pro na avaliação. Resultados relatados distinguem subconjuntos de bugs: aproximadamente 73% versus 25,6% de patches plausíveis e 43% versus 17,9% de equivalência semântica; confirmar recortes e métricas no original.

## Limitações e cuidados

Passar em testes não implica resolver a intenção; números dependem do tipo de bug e do orçamento de execução.

## Aplicação na disciplina (proposta didática)

Comparar patch que passa em testes com critério de comportamento/review, evitando testes fracos.

## Verificação acadêmica antes da publicação

- [ ] Conferir versão, autoria e dados bibliográficos no PDF local.
- [ ] Confirmar resultados, comparadores e contexto no texto integral; registrar páginas/seções.
- [ ] Distinguir resultados dos autores e aplicações propostas pelo professor.

Síntese preliminar em paráfrase, reconstruída da pesquisa anterior com os originais disponíveis online, resumos e seções selecionadas. Não é transcrição nem atestado de leitura integral.

## Verificação em 28/12/2026

- Fonte primária consultada: https://arxiv.org/abs/2501.07531v1
- Edição consultada: v1 (edição fixada nesta auditoria).
- Histórico de submissão e revisão exibido na fonte: Mon, 13 Jan 2025 18:09:25 UTC (260 KB).
- Primeira submissão, sem equivalência com a revisão consultada: 2025/01/13.
- Título conferido: Evaluating Agent-based Program Repair at Google.
- Autores conferidos: Rondon, Pat; Wei, Renyao; Cambronero, José; Cito, Jürgen; Sun, Aaron; Sanyam, Siddhant; Tufano, Michele; Chandra, Satish.
- Situação editorial: Publicação editorial pendente de confirmação.
- Veículo ou referência editorial informada: arXiv; apenas o manuscrito foi confirmado nesta consulta.
- DOI editorial: não identificado nos metadados consultados.
- Leitura integral e correspondência da síntese à edição consultada: pendentes.

### Auditoria dos resultados quantitativos

- 178 bugs, até 20 trajetórias e Gemini 1.5 Pro na avaliação. Resultados relatados distinguem subconjuntos de bugs: aproximadamente 73% versus 25,6% de patches plausíveis e 43% versus 17,9% de equivalência semântica; confirmar recortes e métricas no original.

Todos os resultados quantitativos listados aguardam localização de página, tabela ou figura no original antes do uso em slides. Nenhum número está liberado por este selo.
