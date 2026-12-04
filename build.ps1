# Fordítás mit Java-25-Sprachlevel (--release 25); nötig für _ (ab Java 22), sealed und Pattern-switch (ab 21)
$ErrorActionPreference = "Stop"
New-Item -ItemType Directory -Force bin | Out-Null
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName
javac --release 25 -encoding UTF-8 -d bin $files
Write-Host "OK: kompiliert mit --release 25"
# Start: java -cp bin fos.gui.Main
