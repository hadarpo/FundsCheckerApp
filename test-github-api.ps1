# Simple script to push files via GitHub API
$TOKEN = "YOUR_TOKEN_HERE"
$REPO = "hadarpo/FundsCheckerApp"

# Check if we can create files
Write-Host "Testing GitHub API access..."

$headers = @{
    "Authorization" = "token $TOKEN"
    "Content-Type" = "application/json"
}

# Get current repository contents
try {
    $response = Invoke-RestMethod -Uri "https://api.github.com/repos/$REPO/contents" -Headers $headers
    Write-Host "✅ Can access repository"
    
    # Try to create a simple test file
    $content = [Convert]::ToBase64String([Text.Encoding]::UTF8.GetBytes("# FundsChecker App"))
    $body = @{
        message = "Initial commit via API"
        content = $content
    } | ConvertTo-Json
    
    $testResponse = Invoke-RestMethod -Uri "https://api.github.com/repos/$REPO/contents/README.md" -Method PUT -Headers $headers -Body $body
    Write-Host "✅ Successfully created file via API"
    Write-Host "Now triggering GitHub Actions build..."
    
} catch {
    Write-Host "❌ API Error: $($_.Exception.Message)"
    Write-Host ""
    Write-Host "Please check:"
    Write-Host "1. Your token has 'repo' and 'workflow' scopes"
    Write-Host "2. The repository exists and is accessible"
    Write-Host "3. Try creating a new token with full 'repo' permissions"
}

Read-Host "Press Enter to continue..."