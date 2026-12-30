# 01 — Agentic Software Engineering: Foundational Pillars and a Research Roadmap

**Referência:** Hassan et al. (2025) — Agentic Software Engineering: Foundational Pillars and a Research Roadmap  
**Tipo/situação na pesquisa anterior:** Preprint / roteiro de pesquisa  
**Fonte primária/manuscrito:** https://arxiv.org/abs/2509.06216  
**PDF esperado:** `01 - Hassan et al (2025) - Agentic Software Engineering - Foundational Pillars.pdf`  
**Dias e encontros sugeridos:** D1 (E1–2), D6 (E11–12), D9 (E17–18)

## Problema e objetivo

Reformular a engenharia de software para equipes humano-agente, nas quais abundância de código não equivale a entrega confiável.

## Principais ideias e conceitos

Separar engenharia para humanos e engenharia para agentes; Agent Command Environment (ACE) e Agent Execution Environment (AEE); artefatos estruturados BriefingScript, LoopScript e MentorScript; pacotes de consulta (CRP) e prontidão de merge (MRP).

## Contribuições e evidências

Vocabulário e arquitetura para distribuir decisão, execução, consulta e aceitação. Roteiro de pesquisa, não demonstração definitiva de produtividade.

## Limitações e cuidados

A proposta é predominantemente conceitual. Não tratar os artefatos ou arquitetura como padrão consolidado.

## Aplicação na disciplina (proposta didática)

Mapear o projeto dos alunos em ambiente de comando e de execução; construir briefing e evidências de revisão. Relacionar à factory.

## Verificação acadêmica antes da publicação

- [ ] Conferir versão, autoria e dados bibliográficos no PDF local.
- [ ] Confirmar resultados, comparadores e contexto no texto integral; registrar páginas/seções.
- [ ] Distinguir resultados dos autores e aplicações propostas pelo professor.

Síntese preliminar em paráfrase, reconstruída da pesquisa anterior com os originais disponíveis online, resumos e seções selecionadas. Não é transcrição nem atestado de leitura integral.

## Verificação em 28/12/2026

- Fonte primária consultada: https://arxiv.org/abs/2509.06216v4
- Edição consultada: v4 (edição fixada nesta auditoria).
- Histórico de submissão e revisão exibido na fonte: Sun, 7 Sep 2025 21:40:10 UTC (1,512 KB); Tue, 23 Sep 2025 01:01:15 UTC (1,512 KB); Wed, 24 Jun 2026 17:45:50 UTC (1,511 KB); Mon, 2 Nov 2026 01:32:55 UTC (1,523 KB).
- Primeira submissão, sem equivalência com a revisão consultada: 2025/09/07.
- Título conferido: Agentic Software Engineering: Foundational Pillars and a Research Roadmap.
- Autores conferidos: Hassan, Ahmed E.; Li, Hao; Lin, Dayi; Adams, Bram; Chen, Tse-Hsun; Kashiwa, Yutaro; Qiu, Dong.
- Situação editorial: Publicação editorial pendente de confirmação.
- Veículo ou referência editorial informada: arXiv; apenas o manuscrito foi confirmado nesta consulta.
- DOI editorial: não identificado nos metadados consultados.
- Leitura integral e correspondência da síntese à edição consultada: pendentes.

### Auditoria dos resultados quantitativos

- Na síntese preliminar do fichamento não havia resultados quantitativos explícitos; a verificação posterior do manuscrito integral encontrou alegações quantitativas, listadas na atualização de 30/12/2026 abaixo.

Todos os resultados quantitativos listados aguardam localização de página, tabela ou figura no original antes do uso em slides. Nenhum número está liberado por este selo.

## Verificação atualizada em 30/12/2026

- **Status geral:** dados bibliográficos da edição ACM conferidos no PDF final; fontes primárias das alegações quantitativas pendentes.
- **Data:** 30/12/2026.
- **Edição ACM:** conferida em `referencias/3861334.pdf`, PDF de 33 páginas. A primeira página confirma título, sete autores — Ahmed E. Hassan, Hao Li, Dayi Lin, Bram Adams, Tse-Hsun Chen, Yutaro Kashiwa e Dong Qiu —, copyright ACM 2026 e DOI 10.1145/3861334. O rodapé identifica *ACM Transactions on Software Engineering and Methodology* (TOSEM). Volume, número e identificador de artigo não aparecem no PDF consultado; não foram inferidos.
- **Versão arXiv:** v4, revisada em 02/11/2026. O arXiv permanece útil como registro de preprint e histórico, mas a edição citável mais recente conferida é o PDF final da ACM.
- **Manuscrito anterior:** o PDF de 30 páginas hospedado na página do coautor identifica-se como manuscrito submetido à ACM em 2025. Não usar seus números quando a edição final os alterou ou removeu.
- **Fontes consultadas:** PDF final local `referencias/3861334.pdf`; [registro arXiv v4](https://arxiv.org/abs/2509.06216v4); [registro de publicação do coautor](https://leo-lihao.github.io/publication/P8).

### Alegações quantitativas na edição final da ACM

Na **edição final da ACM**, foram localizadas as alegações abaixo. Os números entre colchetes são identificadores da bibliografia interna do artigo, não os IDs do catálogo do curso.

- **Página 2:** “centenas de milhares” de PRs atribuídos a agentes [54]; relatos de produtividade de 100× ou 1.000×, sem citação imediatamente associada à afirmação. Tratar como relato/alegação, não como estimativa geral medida.
- **Página 7:** 29,6% de correções plausíveis com regressões ou incorreções [89]; queda de 12,47% para 3,97% na taxa real de resolução de patches GPT-4 após auditoria manual [4]; SWE-Bench Verified com 500 tarefas, GPT-4o resolvendo 33% no lançamento de agosto de 2024 e soluções líderes excedendo 70% em meados de 2025 [63]; 83,8% de PRs assistidos por agente integrados e mais da metade das contribuições aceitas integradas sem modificação adicional [90]; dataset AIDev com 932.791 PRs em 116.211 repositórios, corte em 01/08/2025 [55]; 15.451 casos de refatoração em 12.256 PRs [46]; 2.303 arquivos de contexto de agente em 1.925 repositórios [18].
- **Página 8:** estudo de 4.550 PRs produzidos por agentes [67].
- **Seção 4.1, página 8:** exemplo de fluxo com 7 tickets, 28 PRs candidatos, 4 por ticket e cerca de 1,5 hora de especificação. É cenário ilustrativo do artigo, não resultado empírico.

**Status:** não usar essas alegações quantitativas em slides até conferir cada uma no estudo original citado e registrar a página, tabela ou figura. O artigo final fornece a página e as referências, mas não substitui a conferência dessas fontes primárias. Os números 13,2, 49,5, 42,2, 9,1, 23,3 e 68% que constavam no manuscrito anterior não aparecem na edição final consultada e foram removidos do registro desta edição.
