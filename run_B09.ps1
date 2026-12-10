# run_B09.ps1 – COMP1307 Buổi 9: chạy TH 9.1 (JUnit + cài 3 lỗi + JaCoCo) và TH 9.2 (NUnit + cài lỗi + bao phủ)
# Cách chạy: chuột phải file này -> "Run with PowerShell"  (hoặc nhấp đúp CHAY_B09.bat)
# Mọi kết quả ghi vào thư mục logs\ ; mã nguồn luôn được khôi phục sau mỗi lần cài lỗi.

$ErrorActionPreference = 'Continue'
$Root = $PSScriptRoot
$Logs = Join-Path $Root 'logs'
New-Item -ItemType Directory -Force -Path $Logs | Out-Null
$Utf8 = New-Object System.Text.UTF8Encoding $false
$Summary = Join-Path $Logs '00_TOM_TAT.txt'
[IO.File]::WriteAllText($Summary, "COMP1307 - Buoi 9 - $(Get-Date -Format 'dd/MM/yyyy HH:mm')`r`n", $Utf8)
function Note($s) { Write-Host $s -ForegroundColor Cyan; [IO.File]::AppendAllText($Summary, "$s`r`n", $Utf8) }

function Replace-InFile($file, $old, $new) {
    $s = [IO.File]::ReadAllText($file)
    if (-not $s.Contains($old)) { throw "Khong tim thay '$old' trong $file" }
    [IO.File]::WriteAllText($file, $s.Replace($old, $new), $Utf8)
}

# ---------------- JAVA ----------------
# Chạy trong bản sao ở thư mục TEMP (đường dẫn không dấu, không dấu cách) để tránh lỗi đường dẫn tiếng Việt
$JavaSrc = Join-Path $Root 'java\edureg-java'
$JavaDir = Join-Path $env:TEMP 'comp1307_b09_java'
if (Test-Path $JavaDir) { Remove-Item $JavaDir -Recurse -Force }
New-Item -ItemType Directory -Force -Path $JavaDir | Out-Null
Copy-Item (Join-Path $JavaSrc 'pom.xml') $JavaDir
Copy-Item (Join-Path $JavaSrc 'src') $JavaDir -Recurse

# 1) Chọn JDK: ưu tiên JDK 17/21 trong ~\.jdks, rồi JAVA_HOME
$jdk = $null
$cands = @()
foreach ($base in @("$env:USERPROFILE\.jdks", "C:\Program Files\Java", "C:\Program Files\Eclipse Adoptium", "C:\Program Files\Microsoft")) {
    if (Test-Path $base) { $cands += Get-ChildItem $base -Directory | Where-Object { Test-Path (Join-Path $_.FullName 'bin\javac.exe') } }
}
$withVer = foreach ($c in $cands) { if ($c.Name -match '(\d+)') { [pscustomobject]@{ Dir = $c.FullName; Ver = [int]$Matches[1] } } }
$pick = $withVer | Where-Object { $_.Ver -ge 17 } | Sort-Object Ver | Select-Object -First 1
if ($pick) { $jdk = $pick.Dir } elseif ($env:JAVA_HOME) { $jdk = $env:JAVA_HOME }
if ($jdk) { $env:JAVA_HOME = $jdk; $env:Path = "$jdk\bin;$env:Path" }
Note "JDK: $jdk"

# 2) Tìm Maven: mvn trên PATH, nếu không có thì dùng Maven đi kèm IntelliJ
$mvn = (Get-Command mvn -ErrorAction SilentlyContinue).Source
if (-not $mvn) {
    $globs = @("C:\Program Files\JetBrains\*\plugins\maven\lib\maven3\bin\mvn.cmd",
               "$env:LOCALAPPDATA\Programs\*\plugins\maven\lib\maven3\bin\mvn.cmd",
               "$env:LOCALAPPDATA\JetBrains\Toolbox\apps\*\*\*\plugins\maven\lib\maven3\bin\mvn.cmd")
    $mvn = Get-ChildItem $globs -ErrorAction SilentlyContinue | Sort-Object LastWriteTime -Descending | Select-Object -First 1 -ExpandProperty FullName
}
Note "Maven: $mvn"

function Run-Mvn($label) {
    $log = Join-Path $Logs "$label.txt"
    Write-Host "`n=== $label ===" -ForegroundColor Yellow
    Push-Location $JavaDir
    & $mvn -B test 2>&1 | ForEach-Object { "$_" } | Out-File -FilePath $log -Encoding utf8
    Pop-Location
    $lines = Get-Content $log -Encoding UTF8
    $tot = $lines | Where-Object { $_ -match '^\[(INFO|ERROR|WARNING)\] Tests run: \d+, Failures: \d+, Errors: \d+, Skipped: \d+$' } | Select-Object -Last 1
    Note "$label  ->  $tot"
    $lines | Where-Object { $_ -match '^\[ERROR\]   \S' } | ForEach-Object { Note "     $_" }
    if ($lines -match 'BUILD SUCCESS') { Note '     BUILD SUCCESS' }
    elseif (-not $tot) { Note '     (Khong thay dong tong ket - xem log de biet loi bien dich/tai thu vien)' }
}

if ($mvn -and $jdk) {
    $XepLoai = Join-Path $JavaDir 'src\main\java\edu\hcmue\edureg\XepLoai.java'
    $DangKy  = Join-Path $JavaDir 'src\main\java\edu\hcmue\edureg\DangKyService.java'
    $bugs = @(
        @{ L = 'java_1_ma_goc' },
        @{ L = 'java_2_loi1_diem_gt_8.5';  F = $XepLoai; O = 'diem >= 8.5';              N = 'diem > 8.5' },
        @{ L = 'java_3_loi2_bo_diem_gt_10'; F = $XepLoai; O = ' || diem > 10';           N = '' },
        @{ L = 'java_4_loi3_lt_TIN_CHI';    F = $DangKy;  O = '<= TIN_CHI_TOI_DA';      N = '< TIN_CHI_TOI_DA' }
    )
    foreach ($b in $bugs) {
        if ($b.F) {
            $orig = [IO.File]::ReadAllText($b.F)
            try { Replace-InFile $b.F $b.O $b.N; Run-Mvn $b.L }
            finally { [IO.File]::WriteAllText($b.F, $orig, $Utf8) }
        } else { Run-Mvn $b.L }
    }
    Run-Mvn 'java_6_khoi_phuc'
    $csv = Join-Path $JavaDir 'target\site\jacoco\jacoco.csv'
    if (Test-Path $csv) {
        Copy-Item $csv (Join-Path $Logs 'jacoco.csv') -Force
        $html = Join-Path $Logs 'jacoco_html'
        if (Test-Path $html) { Remove-Item $html -Recurse -Force }
        Copy-Item (Join-Path $JavaDir 'target\site\jacoco') $html -Recurse
        Note 'JaCoCo: bao cao HTML o logs\jacoco_html\index.html'
    }
} else { Note 'BO QUA JAVA: khong tim thay JDK hoac Maven.' }

# ---------------- .NET ----------------
$NetDir = Join-Path $Root 'dotnet'
$sdks = & dotnet --list-sdks 2>$null
if ($LASTEXITCODE -eq 0 -and $sdks) {
    $major = ($sdks | ForEach-Object { [int]($_.Split('.')[0]) } | Sort-Object | Select-Object -Last 1)
    $tfm = "net$major.0"
    Note "`n.NET SDK: $($sdks -join ' | ')  -> dung $tfm"
    foreach ($p in @('EduReg.Core\EduReg.Core.csproj', 'EduReg.Tests\EduReg.Tests.csproj')) {
        $f = Join-Path $NetDir $p
        $s = [IO.File]::ReadAllText($f) -replace '<TargetFramework>net\d+\.0</TargetFramework>', "<TargetFramework>$tfm</TargetFramework>"
        [IO.File]::WriteAllText($f, $s, $Utf8)
    }
    foreach ($ci in @((Join-Path $Root '.github\workflows\ci.yml'), (Join-Path $Root 'ci.yml'))) {
        if (Test-Path $ci) {
            $s = [IO.File]::ReadAllText($ci) -replace "dotnet-version: '\d+\.0\.x'", "dotnet-version: '$major.0.x'"
            [IO.File]::WriteAllText($ci, $s, $Utf8)
        }
    }

    function Run-Dotnet($label, [string[]]$extra) {
        $log = Join-Path $Logs "$label.txt"
        Write-Host "`n=== $label ===" -ForegroundColor Yellow
        Push-Location $NetDir
        & dotnet test EduReg.sln @extra 2>&1 | ForEach-Object { "$_" } | Out-File -FilePath $log -Encoding utf8
        Pop-Location
        $lines = Get-Content $log -Encoding UTF8
        $lines | Where-Object { $_ -match '(Passed!|Failed!)\s+-' -or $_ -match 'Test summary:' -or $_ -match '^\s+Failed \S' -or $_ -match 'error CS\d+' } |
            Select-Object -First 30 | ForEach-Object { Note "$label  ->  $($_.Trim())" }
    }

    Run-Dotnet 'dotnet_1_ma_goc' @()
    $HocPhiCs = Join-Path $NetDir 'EduReg.Core\HocPhi.cs'
    $orig = [IO.File]::ReadAllText($HocPhiCs)
    try { Replace-InFile $HocPhiCs 'hocPhi * 0.7m' 'hocPhi * 0.3m'; Run-Dotnet 'dotnet_2_loi_0.7m_thanh_0.3m' @() }
    finally { [IO.File]::WriteAllText($HocPhiCs, $orig, $Utf8) }

    foreach ($set in @(@{ L = 'cov_tat_ca'; F = @() },
                       @{ L = 'cov_HP01_HP10'; F = @('--filter', 'FullyQualifiedName~HocPhiGocTests') },
                       @{ L = 'cov_AI'; F = @('--filter', 'FullyQualifiedName~HocPhiAiTests') })) {
        $rd = Join-Path $Logs $set.L
        if (Test-Path $rd) { Remove-Item $rd -Recurse -Force }
        Run-Dotnet "dotnet_$($set.L)" ($set.F + @('--collect:XPlat Code Coverage', '--results-directory', $rd))
        $x = Get-ChildItem $rd -Recurse -Filter coverage.cobertura.xml -ErrorAction SilentlyContinue | Select-Object -First 1
        if ($x) { Copy-Item $x.FullName (Join-Path $Logs "$($set.L).cobertura.xml") -Force }
    }
} else { Note 'BO QUA .NET: chua cai .NET SDK (tai .NET 8 SDK tai https://dotnet.microsoft.com/download).' }

Note "`nXONG. Bao Claude: 'chay xong roi' de Claude doc thu muc logs."
Read-Host 'Nhan Enter de dong cua so'
