# Check if Az module is installed
if (Get-InstalledModule -Name "Az") {
    Write-Host "Module exists" -ForegroundColor Green
} 
else {
    Write-Host "Module does not exist" -ForegroundColor Yellow
    Install-Module -Name "Az"
}

# Login
Connect-AzAccount | Out-Null

# Get token
$token = (Get-AzAccessToken -ResourceUrl "https://ossrdbms-aad.database.windows.net").Token

# Provide MySQL login instructions
Write-Host "To sign in to MySQL, follow the instructions below:"
Write-Host "1. Ensure that MySQL Workbench is installed. If it is not installed, it can be downloaded here: https://dev.mysql.com/downloads/workbench/"
Write-Host "2. In MySQL Workbench, add a new connection"
Write-Host "3. Set the Connection Name to 'FDM MySQL Course'"
Write-Host "4. Set the Connection Method to 'Standard (TCP/IP)'"
Write-Host "5. In the Parameters tab, set the Hostname to 'fdmt-mysql-uks-mysqlcourse-001.mysql.database.azure.com'"
Write-Host "6. In the Parameters tab, set the Username to your account e.g. 'example@fdmgroup.com'. Please note that the username is case sensitive"
Write-Host "7. In the Parameters tab, set the Password to the following value by clicking 'Store in Vault':"
Write-Host ""
Write-Host $token
Write-Host ""
Write-Host "8. In the Advanced tab, tick the 'Enable Cleartext Authentication Plugin' box"
Write-Host "9. Click Close"