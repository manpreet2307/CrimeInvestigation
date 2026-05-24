# Compile all Java files in the Crime Investigation project
$binPath = Join-Path $PSScriptRoot "bin"

# Ensure bin directory exists
if (-not (Test-Path $binPath)) {
    New-Item -ItemType Directory -Path $binPath | Out-Null
}

# Get all Java files as a list
$javaFiles = @(Get-ChildItem -Path $PSScriptRoot -Recurse -Filter "*.java" | Select-Object -ExpandProperty FullName)

if ($javaFiles.Count -gt 0) {
    Write-Host "Compiling $($javaFiles.Count) Java files..."
    
    # Compile all files together
    javac -cp . -d "$binPath" $javaFiles
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Compilation successful! All files compiled." -ForegroundColor Green
    } else {
        Write-Host "Compilation completed with errors. Check output above." -ForegroundColor Yellow
    }
} else {
    Write-Host "No Java files found to compile."
}
