Write-Host "Compiling Java sources..."
# Ensure bin directory exists
if (-Not (Test-Path -Path "bin")) {
    New-Item -ItemType Directory -Path "bin" | Out-Null
}
# Compile all .java files under src
$sourceFiles = Get-ChildItem -Recurse -Filter *.java -Path "src" | ForEach-Object { $_.FullName }
if ($sourceFiles.Count -eq 0) {
    Write-Error "No Java source files found in src directory."
    exit 1
}
javac -d bin $sourceFiles
if ($LASTEXITCODE -ne 0) {
    Write-Error "Compilation failed with exit code $LASTEXITCODE"
    exit $LASTEXITCODE
}
Write-Host "Compilation succeeded. Launching application..."
# Run the main class
java -cp bin Project.MainApp
