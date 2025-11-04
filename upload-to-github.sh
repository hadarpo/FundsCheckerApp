#!/bin/bash

echo "Uploading files to GitHub using API..."

TOKEN="YOUR_TOKEN_HERE"
REPO="hadarpo/FundsCheckerApp"

# Function to upload a file
upload_file() {
    local file_path="$1"
    local github_path="$2"
    local content=$(base64 -w 0 "$file_path" 2>/dev/null || base64 "$file_path")
    
    curl -X PUT \
        -H "Authorization: token $TOKEN" \
        -H "Content-Type: application/json" \
        -d "{\"message\":\"Add $github_path\",\"content\":\"$content\"}" \
        "https://api.github.com/repos/$REPO/contents/$github_path"
    
    echo "Uploaded: $github_path"
}

# Upload key files
upload_file "build.gradle" "build.gradle"
upload_file "app/build.gradle" "app/build.gradle"
upload_file "app/src/main/AndroidManifest.xml" "app/src/main/AndroidManifest.xml"
upload_file "app/src/main/java/com/fundschecker/MainActivity.kt" "app/src/main/java/com/fundschecker/MainActivity.kt"

echo "Upload complete!"