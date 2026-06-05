# Compile the project and run one Java main class by fully qualified class name.

param(
    [Parameter(Mandatory = $true)]
    [string]$MainClass
)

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
$java = Join-Path (Split-Path $javac) "java.exe"
if (-not (Test-Path $java)) {
    Write-Error "Found javac at $javac, but could not find matching java.exe beside it."
    exit 1
}

$javacHelp = & $javac --help 2>&1 | Out-String
$compileOptions = if ($javacHelp -match "--release") { @("--release", "8") } else { @("-source", "8", "-target", "8") }

$sources = Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName }
& $javac $compileOptions -Xlint:-options -d out $sources
if ($LASTEXITCODE -ne 0) {
    exit $LASTEXITCODE
}

& $java -cp out $MainClass

