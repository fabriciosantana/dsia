# 27 — SWE-bench: Can Language Models Resolve Real-World GitHub Issues?

**Referência:** Jimenez et al. (2024) — SWE-bench: Can Language Models Resolve Real-World GitHub Issues?  
**Tipo/situação verificada:** Publicado em ICLR 2024, com revisão por pares.  
**Fonte primária/manuscrito:** https://arxiv.org/abs/2310.06770  
**PDF esperado:** `27 - Jimenez et al (2024) - SWE-bench.pdf`  
**Dias e encontros sugeridos:** D8 (E15–16), D10 (E19–20)

## Problema e objetivo

Avaliar resolução de issues reais de repositórios, com mudanças verificadas por execução de testes.

## Principais ideias e conceitos

2.294 issues de 12 repositórios Python; ambiente reproduzível; testes de comportamento/regressão.

## Contribuições e evidências

Benchmark tornou comparação de resolução de problemas reais mais concreta; baseline histórico Claude 2 resolveu 1,96% na avaliação original.

## Limitações e cuidados

Restrição de linguagens/repositórios e confiança em testes; possibilidade de contaminação; não mede todo SDLC.

## Aplicação na disciplina (proposta didática)

Criar mini-benchmark com tickets, testes reservados e critérios de aceitação; não comparar percentuais de versões diferentes como equivalentes.

## Verificação acadêmica antes da publicação

- [ ] Conferir versão, autoria e dados bibliográficos no PDF local.
- [ ] Confirmar resultados, comparadores e contexto no texto integral; registrar páginas/seções.
- [ ] Distinguir resultados dos autores e aplicações propostas pelo professor.

Síntese preliminar em paráfrase, reconstruída da pesquisa anterior com os originais disponíveis online, resumos e seções selecionadas. Não é transcrição nem atestado de leitura integral.

## Verificação em 28/12/2026

- Fonte primária consultada: https://arxiv.org/abs/2310.06770v3
- Edição consultada: v3 (edição fixada nesta auditoria).
- Histórico de submissão e revisão exibido na fonte: Tue, 10 Oct 2023 16:47:29 UTC (2,003 KB); Fri, 5 Apr 2024 18:16:29 UTC (2,258 KB); Mon, 11 Nov 2024 23:05:04 UTC (2,398 KB).
- Primeira submissão, sem equivalência com a revisão consultada: 2023/10/10.
- Título conferido: SWE-bench: Can Language Models Resolve Real-World GitHub Issues?.
- Autores conferidos: Jimenez, Carlos E.; Yang, John; Wettig, Alexander; Yao, Shunyu; Pei, Kexin; Press, Ofir; Narasimhan, Karthik.
- Situação editorial: Publicado em veículo com revisão por pares.
- Veículo ou referência editorial informada: ICLR 2024. Conferência da publicação em https://openreview.net/pdf/c2a76eb44300a738cbd7cb95f5bc04df621f4d25.pdf
- DOI editorial: não identificado nos metadados consultados.
- Leitura integral e correspondência da síntese à edição consultada: pendentes.

### Auditoria dos resultados quantitativos

- 2.294 issues de 12 repositórios Python; ambiente reproduzível; testes de comportamento/regressão.
- Benchmark tornou comparação de resolução de problemas reais mais concreta; baseline histórico Claude 2 resolveu 1,96% na avaliação original.

Todos os resultados quantitativos listados aguardam localização de página, tabela ou figura no original antes do uso em slides. Nenhum número está liberado por este selo.
