# 05 — SWE-agent: Agent-Computer Interfaces Enable Automated Software Engineering

**Referência:** Yang et al. (2024) — SWE-agent: Agent-Computer Interfaces Enable Automated Software Engineering
**Tipo/situação verificada:** Publicado em NeurIPS 2024, com revisão por pares.
**Fonte primária:** edição final nos anais do NeurIPS: https://proceedings.neurips.cc/paper_files/paper/2024/file/5a7c947568c1b1328ccc5230172e1e7c-Paper-Conference.pdf; registro editorial: https://proceedings.neurips.cc/paper_files/paper/2024/hash/5a7c947568c1b1328ccc5230172e1e7c-Abstract-Conference.html. **Preprint:** https://arxiv.org/abs/2405.15793v3.
**PDF local consultado:** [`05 - Yang et al (2024) - SWE-agent.pdf`](../referencias/05%20-%20Yang%20et%20al%20(2024)%20-%20SWE-agent.pdf)
**Dias e encontros sugeridos:** D1 (E1–2), D5 (E9–10)

## Problema e objetivo

A interface entre agente e computador afeta substancialmente sua capacidade de editar, navegar e testar software.

## Principais ideias e conceitos

Agent-computer interface (ACI): ferramentas desenhadas para explorar arquivos, editar, executar e observar; retorno estruturado ao modelo.

## Contribuições e evidências

Com GPT-4 Turbo, o agente resolveu 12,47% (286/2.294) do conjunto completo do SWE-bench (PDF p. 5; tabela 1, p. 6). Na tabela 2 (p. 6), o pass@1 do HumanEvalFix é discriminado por linguagem: 87,7% em Python, 89,7% em JavaScript e 87,9% em Java. Esses resultados históricos apoiam a análise dos autores sobre a interface agente-computador (ACI), nas configurações e benchmarks estudados.

## Limitações e cuidados

Comparações dependem dos modelos, benchmarks e época. Não usar valores como capacidade atual universal.

## Aplicação na disciplina (proposta didática)

Comparar como um agente se comporta com comandos brutos e ferramentas de edição/teste mais adequadas.

## Verificação em 30/12/2026

- Fontes primárias consultadas: PDF final nos anais oficiais do NeurIPS e versão arXiv v3. PDF final salvo localmente. SHA-256: `0116614120ddfaa37e7c944b7205b4f05523a2415e11846081c08dd0d848ea05`.
- A edição final apresenta o artigo como trabalho da 38ª Conferência NeurIPS (2024); os anais são *Advances in Neural Information Processing Systems 37*. DOI de anais informado pelo registro oficial: `10.52202/079017-1601`.
- Histórico de submissão e revisão exibido na fonte: Mon, 6 May 2024 17:41:33 UTC (3,254 KB); Thu, 30 May 2024 19:09:01 UTC (4,708 KB); Mon, 11 Nov 2024 20:01:15 UTC (4,713 KB).
- Primeira submissão, sem equivalência com a revisão consultada: 2024/05/06.
- Título conferido: SWE-agent: Agent-Computer Interfaces Enable Automated Software Engineering.
- Autores conferidos: Yang, John; Jimenez, Carlos E.; Wettig, Alexander; Lieret, Kilian; Yao, Shunyu; Narasimhan, Karthik; Press, Ofir.
- Situação editorial: artigo publicado em NeurIPS 2024, com revisão por pares. O arXiv v3 é preprint da versão publicada.
- Autores conferidos no PDF final: John Yang; Carlos E. Jimenez; Alexander Wettig; Kilian Lieret; Shunyu Yao; Karthik Narasimhan; Ofir Press. Yang e Jimenez são indicados como contribuição igual.
- O registro oficial identifica DOI de anais `10.52202/079017-1601`; não tratei esse identificador como DOI exclusivo do artigo.
- A conferência deste turno cobre metadados, resumo, configuração experimental e tabelas de resultados. Não equivale a uma leitura crítica integral dos apêndices.

### Auditoria dos resultados quantitativos

- PDF p. 5, seção 5: com GPT-4 Turbo, SWE-agent resolve 12,47% (286/2.294) no SWE-bench completo e 18,00% (54/300) no SWE-bench Lite. O resumo arredonda o primeiro resultado para 12,5%.
- PDF p. 6, tabela 1: no SWE-bench Lite, a comparação GPT-4 Turbo é 18,00% com SWE-agent contra 11,00% com o agente Shell-only; o texto da p. 5 descreve a diferença como aumento relativo de 64%. Não confundir com aumento de 64 pontos percentuais.
- PDF p. 6, tabela 2: HumanEvalFix apresenta pass@1 separado por linguagem: Python 87,7%, JavaScript 89,7% e Java 87,9%, com GPT-4 Turbo. Portanto, a afirmação resumida de 87,7% refere-se à coluna Python, não a um resultado agregado das três linguagens.
- A seção 5, PDF p. 5, também diz “88.3% pass@1” sem explicitar nessa frase a agregação; a tabela 2 informa os três resultados por linguagem, cuja média aritmética é aproximadamente 88,4%. Registrar a discrepância e preferir a tabela com o escopo das linguagens explícito.
- Contexto e limites: SWE-bench completo tem 2.294 tarefas de 12 repositórios Python; Lite contém 300 instâncias. HumanEvalFix avalia depuração curta. A avaliação usou GPT-4 Turbo e Claude 3 Opus, versões identificadas na p. 5. Os valores são resultados históricos das configurações do artigo, não medidas de capacidade atual universal.

**Selo:** metadados e resultados acima localizados no PDF final (pp. 1, 5 e 6; tabelas 1 e 2). Podem ser usados em aula com os recortes de benchmark, modelo, linguagem e data explicitados. A leitura crítica integral e a conferência de todos os resultados do apêndice continuam pendentes.
