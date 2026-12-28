param(
    [string]$Destination = (Join-Path $env:USERPROFILE 'Downloads\DSIA - Referencias academicas')
)

$ErrorActionPreference = 'Stop'
$ProgressPreference = 'SilentlyContinue'

# Open-access PDFs and author manuscripts from the bibliography of the DSIA course.
# No credentials are required. No existing valid PDF is overwritten.
$items = @(
    @{ Name='01 - Hassan et al (2025) - Agentic Software Engineering - Foundational Pillars'; Arxiv='2509.06216' }
    @{ Name='02 - Liu et al (2026) - Large Language Model-Based Agents for Software Engineering - Survey'; Arxiv='2409.02977' }
    @{ Name='03 - Wang et al (2026) - From Code Completion to Agentic Development'; Urls=@('https://link.springer.com/content/pdf/10.1007/s41019-026-00371-9.pdf') }
    @{ Name='04 - Yao et al (2023) - ReAct'; Arxiv='2210.03629'; Urls=@('https://openreview.net/pdf?id=WE_vluYUL-X') }
    @{ Name='05 - Yang et al (2024) - SWE-agent'; Arxiv='2405.15793'; Urls=@('https://proceedings.neurips.cc/paper_files/paper/2024/file/5a7c947568c1b1328ccc5230172e1e7c-Paper-Conference.pdf') }
    @{ Name='06 - Liu et al (2026) - Dive into Claude Code'; Arxiv='2604.14228' }
    @{ Name='07 - Diaz et al (2026) - Spec-Driven Development for Agentic Software Engineering'; Arxiv='2609.00252' }
    @{ Name='08 - Kapoor et al (2025) - AI Agents That Matter'; Arxiv='2407.01502'; Urls=@('https://openreview.net/pdf?id=Zy4uFzMviZ') }
    @{ Name='09 - Cemri et al (2025) - Why Do Multi-Agent LLM Systems Fail'; Arxiv='2503.13657' }
    @{ Name='10 - Hassan et al (2026) - The Software Engineering Factory'; Arxiv='2611.21623' }
    @{ Name='11 - Hassan (2026) - Agentic Software Engineering (Book)'; Urls=@('https://agenticse-book.github.io/pdf/AgenticSE_Book.pdf') }
    @{ Name='12 - Wang et al (2025) - OpenHands'; Arxiv='2407.16741'; Urls=@('https://proceedings.iclr.cc/paper_files/paper/2025/file/a4b6ad6b48850c0c331d1259fc66a69c-Paper-Conference.pdf') }
    @{ Name='13 - Liu et al (2024) - Lost in the Middle'; Urls=@('https://aclanthology.org/2024.tacl-1.9.pdf') }
    @{ Name='14 - Zhang et al (2026) - Agentic Context Engineering'; Arxiv='2510.04618'; Urls=@('https://openreview.net/pdf?id=eC4ygDs02R') }
    @{ Name='15 - Gloaguen et al (2026) - Evaluating AGENTS.md'; Arxiv='2602.11988'; Urls=@('https://openreview.net/pdf?id=pLi3A8bscP') }
    @{ Name='16 - Barbaste et al (2026) - Harness Engineering - Anatomy Architecture and Evolution'; Arxiv='2609.00006' }
    @{ Name='17 - Edwards and Schuster (2026) - Ask or Assume'; Arxiv='2603.26233' }
    @{ Name='18 - Richter et al (2026) - ClarifySDK'; Arxiv='2612.04314' }
    @{ Name='19 - Xia et al (2025) - Agentless - Demystifying LLM-Based Software Engineering Agents'; Arxiv='2407.01489'; Urls=@('https://lingming.cs.illinois.edu/publications/fse2025.pdf') }
    @{ Name='20 - Bouzenia et al (2025) - RepairAgent'; Arxiv='2403.17134'; Urls=@('https://software-lab.org/publications/icse2025_RepairAgent.pdf') }
    @{ Name='21 - Hu et al (2026) - Beyond the Model - Demystifying Harness Effects'; Arxiv='2609.32459' }
    @{ Name='22 - Rondon et al (2025) - Evaluating Agent-based Program Repair at Google'; Arxiv='2501.07531' }
    @{ Name='23 - Alshahwan et al (2024) - Automated Unit Test Improvement at Meta'; Arxiv='2402.09171' }
    @{ Name='24 - Hong et al (2024) - MetaGPT'; Arxiv='2308.00352' }
    @{ Name='25 - Qian et al (2024) - ChatDev'; Arxiv='2307.07924'; Urls=@('https://aclanthology.org/2024.acl-long.810.pdf') }
    @{ Name='26 - He Treude and Lo (2025) - LLM-Based Multi-Agent Systems for Software Engineering'; Arxiv='2404.04834' }
    @{ Name='27 - Jimenez et al (2024) - SWE-bench'; Arxiv='2310.06770'; Urls=@('https://proceedings.iclr.cc/paper_files/paper/2024/file/edac78c3e300629acfe6cbe9ca88fb84-Paper-Conference.pdf') }
    @{ Name='28 - Deng et al (2025) - SWE-Bench Pro'; Arxiv='2509.16941' }
    @{ Name='29 - Kwa et al (2025) - Measuring AI Ability to Complete Long Software Tasks'; Arxiv='2503.14499'; Urls=@('https://proceedings.neurips.cc/paper_files/paper/2025/file/85069585133c4c168c865e65d72e9775-Paper-Conference.pdf') }
    @{ Name='30 - Debenedetti et al (2024) - AgentDojo'; Arxiv='2406.13352'; Urls=@('https://papers.neurips.cc/paper_files/paper/2024/file/97091a5177d8dc64b1da8bf3e1f6fb54-Paper-Datasets_and_Benchmarks_Track.pdf') }
    @{ Name='31 - Li et al (2025) - We Urgently Need Privilege Management in MCP'; Arxiv='2507.06250' }
    @{ Name='32 - Becker et al (2025) - Measuring the Impact of AI on Experienced Open-Source Developer Productivity'; Arxiv='2507.09089'; Urls=@('https://metr.org/Early_2025_AI_Experienced_OS_Devs_Study-paper.pdf') }
    @{ Name='33 - Cui et al (2026) - The Effects of Generative AI on High-Skilled Work'; Urls=@('https://www.mertdemirer.com/Papers/Demirer_AI_productivity.pdf','https://economics.mit.edu/sites/default/files/inline-files/draft_copilot_experiments.pdf') }
    @{ Name='34 - Li Zhang and Hassan (2026) - AIDev'; Arxiv='2602.09185'; Urls=@('https://sailresearch.github.io/sail-website/data/pdfs/2026_AIDev_Studying_AI_Coding_Agents_on_GitHub.pdf') }
    @{ Name='35 - Agarwal He and Vasilescu (2026) - AI IDEs or Autonomous Agents'; Arxiv='2601.13597' }
    @{ Name='36 - Robbes et al (2026) - Agentic Much'; Arxiv='2601.18341'; Urls=@('https://andrehora.github.io/pub/2026-tosem-agentic-much.pdf') }
)

function Test-Pdf([string]$Path) {
    if (-not (Test-Path -LiteralPath $Path -PathType Leaf)) { return $false }
    $stream = [IO.File]::OpenRead($Path)
    try {
        if ($stream.Length -lt 100) { return $false }
        $header = New-Object byte[] 5
        [void]$stream.Read($header, 0, 5)
        if ([Text.Encoding]::ASCII.GetString($header) -ne '%PDF-') { return $false }
        $len = [int][Math]::Min(8192, $stream.Length)
        $tail = New-Object byte[] $len
        [void]$stream.Seek(-$len, [IO.SeekOrigin]::End)
        [void]$stream.Read($tail, 0, $len)
        return ([Text.Encoding]::ASCII.GetString($tail).Contains('%%EOF'))
    }
    finally { $stream.Dispose() }
}

if (-not (Get-Command curl.exe -ErrorAction SilentlyContinue)) {
    throw 'curl.exe nao foi encontrado. Execute o script no Windows 10/11 com curl disponivel.'
}

New-Item -ItemType Directory -Force -Path $Destination | Out-Null
$Destination = (Resolve-Path -LiteralPath $Destination).Path
$results = @()
$index = 0

foreach ($item in $items) {
    $index++
    $target = Join-Path $Destination ($item.Name + '.pdf')
    Write-Host "[$index/$($items.Count)] $($item.Name)"
    if (Test-Pdf $target) {
        $results += [pscustomobject]@{ File=(Split-Path -Leaf $target); Status='Already exists'; Source=''; Bytes=(Get-Item -LiteralPath $target).Length; Error='' }
        continue
    }

    # Preserve an existing file that is not a verified PDF; use a new filename.
    if (Test-Path -LiteralPath $target) {
        $target = Join-Path $Destination ($item.Name + ' - ' + [Guid]::NewGuid().ToString('N').Substring(0,8) + '.pdf')
    }
    $urls = @($item.Urls | Where-Object { $_ })
    if ($item.Arxiv) {
        $urls += @("https://arxiv.org/pdf/$($item.Arxiv)", "https://export.arxiv.org/pdf/$($item.Arxiv)")
    }
    $success = $false
    $lastError = ''
    foreach ($url in $urls) {
        $temp = Join-Path $Destination ('.download-' + [Guid]::NewGuid().ToString('N') + '.tmp')
        try {
            & curl.exe --location --fail --silent --show-error --connect-timeout 15 --max-time 180 --retry 1 --retry-delay 1 --user-agent 'Mozilla/5.0' --output $temp -- $url
            if ($LASTEXITCODE -ne 0) { throw "curl exit code $LASTEXITCODE" }
            if (-not (Test-Pdf $temp)) { throw 'Response is not a complete PDF' }
            Move-Item -LiteralPath $temp -Destination $target -ErrorAction Stop
            $results += [pscustomobject]@{ File=(Split-Path -Leaf $target); Status='Downloaded'; Source=$url; Bytes=(Get-Item -LiteralPath $target).Length; Error='' }
            $success = $true
            Write-Host '  OK' -ForegroundColor Green
            break
        }
        catch {
            $lastError = "$url : $($_.Exception.Message)"
            Write-Warning $lastError
        }
        finally {
            if (Test-Path -LiteralPath $temp -PathType Leaf) { Remove-Item -LiteralPath $temp -Force }
        }
    }
    if (-not $success) {
        $results += [pscustomobject]@{ File=(Split-Path -Leaf $target); Status='Failed'; Source=($urls -join '; '); Bytes=0; Error=$lastError }
    }
}

$report = Join-Path $Destination ('resultado-download-' + (Get-Date -Format 'yyyyMMdd-HHmmss') + '.csv')
$results | Export-Csv -LiteralPath $report -NoTypeInformation -Encoding UTF8
$counts = $results | Group-Object Status | Select-Object Name,Count
$counts | Format-Table -AutoSize
Write-Host "Pasta: $Destination"
Write-Host "Relatorio: $report"
if ($results.Status -contains 'Failed') { Write-Warning 'Alguns PDFs falharam; consulte o relatorio para os links e erros. Execute novamente para tentar apenas os restantes.' }
