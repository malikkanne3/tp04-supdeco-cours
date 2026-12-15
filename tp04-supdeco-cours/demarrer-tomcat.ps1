$ErrorActionPreference = 'Stop'

$jdk = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.18.8-hotspot'
$archive = Join-Path (Split-Path (Split-Path $PSScriptRoot -Parent) -Parent) 'apache-tomcat-11.0.29.zip'
$tomcat = Join-Path $PSScriptRoot 'tomcat-11.0.29'
$war = Join-Path $PSScriptRoot 'target\cours.war'

if (-not (Test-Path (Join-Path $jdk 'bin\java.exe'))) {
    throw "JDK 17 introuvable : $jdk"
}
if (-not (Test-Path $archive)) {
    throw "Archive Tomcat introuvable : $archive"
}
if (-not (Test-Path $war)) {
    throw "WAR absent. Lancez d'abord : mvn clean package"
}

$env:JAVA_HOME = $jdk
$env:CATALINA_HOME = $tomcat
$env:CATALINA_BASE = $tomcat
$env:PATH = "$jdk\bin;$env:PATH"

if (-not (Test-Path (Join-Path $tomcat 'bin\catalina.bat'))) {
    New-Item -ItemType Directory -Path $tomcat -Force | Out-Null
    Expand-Archive -LiteralPath $archive -DestinationPath $tomcat -Force
    $extracted = Join-Path $tomcat 'apache-tomcat-11.0.29'
    Get-ChildItem -LiteralPath $extracted -Force | Move-Item -Destination $tomcat
    Remove-Item -LiteralPath $extracted -Force
}

Copy-Item -LiteralPath $war -Destination (Join-Path $tomcat 'webapps\cours.war') -Force
$catalina = Join-Path $tomcat 'bin\catalina.bat'
$command = '"{0}" run' -f $catalina
Start-Process -FilePath $env:ComSpec -ArgumentList @('/c', $command) `
    -WorkingDirectory (Join-Path $tomcat 'bin') -WindowStyle Hidden
Write-Host 'Tomcat démarre en arrière-plan sur http://localhost:8080/cours/'
