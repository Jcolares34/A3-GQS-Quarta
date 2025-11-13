<#
run.ps1 — Start the Spring Boot app using the Maven Wrapper (PowerShell-friendly)
Usage:
  - From PowerShell (recommended):
      .\run.ps1
  - If your execution policy blocks scripts, run:
      powershell -ExecutionPolicy Bypass -File .\run.ps1
This script changes to the script folder and runs mvnw.cmd using the call operator (&)
#>

Set-Location -Path $PSScriptRoot
Write-Host "Starting Spring Boot app using mvnw.cmd (PowerShell)..."

# Call the Maven wrapper (mvnw.cmd) with arguments
& .\mvnw.cmd spring-boot:run

