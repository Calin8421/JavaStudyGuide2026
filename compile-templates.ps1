# Compile generated external-library study templates.
# Run .\run-demo.ps1 exam-external-libs first to generate them.

function Resolve-Javac {
    if ($env:JAVA_HOME) {
        $fromJavaHome = Join-Path $env:JAVA_HOME "bin\javac.exe"
        if (Test-Path $fromJavaHome) {
            return $fromJavaHome
        }
    }

    $fromPath = Get-Command javac -ErrorAction SilentlyContinue
    if ($fromPath) {
        return $fromPath.Source
    }

    $intellijFallback = "C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2024.3.4\jbr\bin\javac.exe"
    if (Test-Path $intellijFallback) {
        return $intellijFallback
    }

    Write-Error "Could not find javac. Install a JDK and set JAVA_HOME or add the JDK bin folder to PATH."
    exit 1
}

$javac = Resolve-Javac
$javacHelp = & $javac --help 2>&1 | Out-String
$compileOptions = if ($javacHelp -match "--release") { @("--release", "8") } else { @("-source", "8", "-target", "8") }

$templateFolder = "generated-data\templates"
if (-not (Test-Path $templateFolder)) {
    Write-Error "Template folder not found. Run .\run-demo.ps1 exam-external-libs first."
    exit 1
}

$sources = Get-ChildItem -Filter *.java $templateFolder | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force generated-data\template-out | Out-Null
& $javac $compileOptions -Xlint:-options -d generated-data\template-out $sources
