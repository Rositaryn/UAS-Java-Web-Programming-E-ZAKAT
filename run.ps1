$ErrorActionPreference='Stop'
Set-Location $PSScriptRoot
$version='3.9.9'
$dir=Join-Path $PSScriptRoot '.tools'
$mvn=Join-Path $dir "apache-maven-$version\bin\mvn.cmd"
if (!(Test-Path $mvn)) {
 New-Item -ItemType Directory -Force $dir | Out-Null
 $zip=Join-Path $dir 'maven.zip'
 Invoke-WebRequest -UseBasicParsing "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/$version/apache-maven-$version-bin.zip" -OutFile $zip
 Expand-Archive $zip -DestinationPath $dir -Force
 Remove-Item $zip
}
& $mvn clean compile org.apache.maven.plugins:maven-dependency-plugin:3.8.1:copy-dependencies '-DincludeScope=runtime' '-DoutputDirectory=target/dependency'
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
# Launch a separate JVM so Jasper sees the actual Java classpath.
& java -cp 'target/classes;target/dependency/*' com.ezakat.Main
exit $LASTEXITCODE
