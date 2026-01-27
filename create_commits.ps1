$count = 17
Write-Host "Creating $count commits..."

if (-not (Get-Command git -ErrorAction SilentlyContinue)) {
    Write-Error "Git not found. Please run this script in a terminal where git is available (e.g., Git Bash)."
    exit 1
}

if (-not (Test-Path .git)) {
    Write-Host "Initializing git repository..."
    git init
    git branch -M main
    # Ensure remote is added if needed, or user can add it later
}

for ($i = 1; $i -le $count; $i++) {
    $timestamp = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
    Add-Content -Path "commit_log.txt" -Value "Commit $i at $timestamp"
    git add commit_log.txt
    git commit -m "Automated commit $i for history"
    Write-Host "Created commit $i"
    Start-Sleep -Milliseconds 500
}

Write-Host "Done! You now have $count new commits."
Write-Host "Don't forget to set your remote if not set:"
Write-Host "git remote add origin https://github.com/darshan170404/Android-6C.git"
Write-Host "git push -u origin main"
