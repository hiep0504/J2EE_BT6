$resp = Invoke-WebRequest 'http://localhost:8000/login' -UseBasicParsing -SessionVariable sess
$content = $resp.Content
# Try to extract CSRF token via regex
$csrf = ''
$m = [regex]::Match($content, '<input[^>]*name="_csrf"[^>]*value="(?<v>[^"]+)"')
if ($m.Success) { $csrf = $m.Groups['v'].Value }
$fields = @{
    '_csrf' = $csrf
}
$fields['username'] = 'admin'
$fields['password'] = 'admin123'
try {
    $post = Invoke-WebRequest 'http://localhost:8000/login' -Method Post -Body $fields -WebSession $sess -UseBasicParsing -MaximumRedirection 0 -ErrorAction Stop
} catch [System.Net.WebException] {
    $post = $_.Exception.Response
}
if ($post -ne $null) {
    Write-Output "StatusCode: $($post.StatusCode)"
    Write-Output "Headers:"
    $post.Headers.GetEnumerator() | ForEach-Object { Write-Output ("$($_.Name): $($_.Value)") }
    if ($post.Content) {
        Write-Output "ContentSnippet:"
        Write-Output $post.Content.Substring(0,[Math]::Min(200,$post.Content.Length))
    }
} else {
    Write-Output 'No response object'
}
