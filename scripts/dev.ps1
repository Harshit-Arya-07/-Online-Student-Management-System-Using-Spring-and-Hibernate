param(
  [ValidateSet('web-h2','web-mysql','docker','clean')] [string]$Mode = 'web-h2',
  [switch]$Debug
)

$ErrorActionPreference = 'Stop'

function Get-JavaHome() {
  $out = & java -XshowSettings:properties -version 2>&1 | Select-String 'java.home = '
  if (-not $out) { throw 'Java not found. Install JDK 11+ and ensure java is on PATH.' }
  $home = ($out -split '=' )[1].Trim()
  if (-not (Test-Path $home)) { throw "Computed JAVA_HOME not found: $home" }
  return $home
}

function Ensure-Maven() {
  $mvnDir = Join-Path $PSScriptRoot '..' | Resolve-Path | ForEach-Object { $_.Path }
  $tools = Join-Path $mvnDir '.tools'
  $mvnhome = Join-Path $tools 'apache-maven-3.9.9'
  $mvnCmd = Join-Path $mvnhome 'bin\mvn.cmd'
  if (-not (Test-Path $mvnCmd)) {
    New-Item -ItemType Directory -Force -Path $tools | Out-Null
    $zip = Join-Path $tools 'maven.zip'
    $url = 'https://archive.apache.org/dist/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.zip'
    Write-Host "Downloading Maven 3.9.9..." -ForegroundColor Cyan
    Invoke-WebRequest -UseBasicParsing -Uri $url -OutFile $zip
    Expand-Archive -Path $zip -DestinationPath $tools -Force
    Remove-Item $zip -Force
  }
  return $mvnCmd
}

function Build-App($mvnCmd) {
  Write-Host "Building project (skip tests)..." -ForegroundColor Cyan
  & $mvnCmd -q -DskipTests package
}

function Run-Web($dbUrl, $dbUser, $dbPass, $port, [switch]$Debug) {
  $target = Join-Path $PSScriptRoot '..\target'
  $jar = Get-ChildItem -Path $target -Filter '*-jar-with-dependencies.jar' | Select-Object -First 1
  if (-not $jar) { throw 'Jar not found. Build may have failed.' }
  $env:PORT = "$port"
  $env:DB_URL = "$dbUrl"
  $env:DB_USERNAME = "$dbUser"
  $env:DB_PASSWORD = "$dbPass"
  $env:HIBERNATE_DDL_AUTO = 'update'
  $env:HIBERNATE_SHOW_SQL = 'true'
  $jdwp = ''
  if ($Debug) { $jdwp = '-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005' }
  Write-Host "Starting Web UI on http://localhost:$port ..." -ForegroundColor Green
  & java $jdwp -jar $jar.FullName
}

try {
  if ($Mode -eq 'clean') { 
    $target = Join-Path $PSScriptRoot '..\target'
    if (Test-Path $target) { Remove-Item -Recurse -Force $target }
    Write-Host 'Clean complete.'; exit 0 
  }

  $env:JAVA_HOME = Get-JavaHome
  $env:Path = "$env:JAVA_HOME\bin;$env:Path"
  $mvn = Ensure-Maven
  Build-App $mvn

  switch ($Mode) {
    'web-h2'    { Run-Web 'jdbc:h2:mem:studentdb;DB_CLOSE_DELAY=-1;MODE=MySQL' 'sa' '' 8080 $Debug }
    'web-mysql' { Run-Web 'jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC' 'app' 'apppwd' 8080 $Debug }
    'docker'    { Write-Host 'Starting via Docker Compose...' -ForegroundColor Cyan; docker compose up -d --build; docker compose logs -f app }
  }
} catch {
  Write-Error $_.Exception.Message
  exit 1
}
