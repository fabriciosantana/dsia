# DSIA — Desenvolvimento de Software Orientado a Agentes de IA

Pacote de transferência de contexto (context handoff) do projeto [IDP] DSIA, consolidado em 23/12/2026. Destina-se ao professor Fabrício Santana e a agentes de apoio à preparação da disciplina. Não é ainda o material oficial entregue aos alunos.

## Comece aqui

1. Extraia este ZIP em uma pasta permanente (por exemplo, `D:\Users\ffsant\Documents\DSIA`).
2. Abra o terminal PowerShell na pasta extraída, onde está este README.
3. Para copiar os PDFs já baixados, execute:

```powershell
powershell -NoProfile -ExecutionPolicy RemoteSigned -File ".\scripts\importar_referencias.ps1" -Origem "D:\Users\ffsant\Downloads\DSIA - Referencias academicas"
```

   O script apenas copia os arquivos esperados, não altera os originais, não substitui arquivos existentes e gera um relatório de importação. Se os PDFs estiverem em outro lugar, ajuste a origem. Se algum estiver ausente e você quiser baixá-lo novamente, consulte `referencias/README.md`.
4. Abra a pasta extraída como projeto no Codex. Inicie uma conversa colando o conteúdo de `PROMPT_INICIAL.md`. O Codex utiliza `AGENTS.md` como instrução local.
5. Use Git para versionar instruções, decisões e artefatos autorais; por padrão, os PDFs locais não serão incluídos no Git. Se desejar, execute `git init`, revise `git status` e faça o primeiro commit manualmente.

## Mapa do projeto

| Arquivo ou pasta | Função |
|---|---|
| AGENTS.md | Instruções permanentes do professor |
| PROJECT_CONTEXT.md | Contexto consolidado, decisões e tese |
| PLANO_ENSINO.md | Currículo, cronograma, metodologia e avaliação |
| STATUS.md | Trabalho concluído, pendências e próximos passos |
| REFERENCIAS.md | Catálogo numerado, links, temas e associação curricular |
| fichamentos/ | 36 fichamentos individuais; síntese bibliográfica preliminar |
| referencias/ | PDFs acadêmicos locais e instruções de importação |
| aulas/ | Roteiros e slides a desenvolver |
| laboratorios/ | Atividades e entregáveis a desenvolver |
| avaliacoes/ | Rubricas e instrumentos a desenvolver |
| scripts/ | Importação local e downloader original |
| PROMPT_INICIAL.md | Mensagem inicial para o Codex |

## Natureza e limites

- Este pacote contém uma reconstrução estruturada do contexto relevante da conversa, não uma exportação literal de todo o histórico.
- Inclui os 36 registros bibliográficos recomendados (35 artigos/preprints e um livro) e seus fichamentos preliminares, com referências primárias quando disponíveis. Os PDFs não estão embutidos; a execução anterior do downloader informou 36 downloads bem-sucedidos, mas os arquivos não foram acessíveis no ambiente de montagem.
- Os fichamentos são paráfrases da pesquisa anterior, que utilizou originais disponíveis online, resumos e seções selecionadas. Não certificam leitura integral dos 36 PDFs nem citações textuais. Se houver divergência, a versão local do artigo prevalece após verificação.
- Datas, temas e avaliação abaixo vêm das instruções já fornecidas. Sugestões didáticas, ordem de leitura e estrutura de arquivos são propostas de trabalho; não representam aprovação institucional adicional.
- Não há dados pessoais ou materiais de outros projetos, e nenhum conteúdo protegido dos cursos pagos foi reproduzido.

## Manutenção

Ao concluir uma atividade, revise STATUS.md. Registre decisões duráveis no arquivo responsável (não duplique tudo em AGENTS.md). Mantenha o ID numérico de cada referência e cite-o nos materiais enquanto valida a bibliografia final. Não afirme que um artigo comprova uma tese sem examinar seu método, seu contexto e seus limites.
