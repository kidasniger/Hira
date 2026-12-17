# Cree la cle de signature de Hira UNE SEULE FOIS et l'enregistre dans les secrets GitHub.
# Usage (PowerShell) : powershell -ExecutionPolicy Bypass -File scripts\creer-cle.ps1
$ErrorActionPreference = "Stop"
$repo = "kidasniger/Hira"
$dir  = Join-Path $HOME "Documents\hira-cle"
$jks  = Join-Path $dir "hira.jks"

New-Item -ItemType Directory -Force -Path $dir | Out-Null
if (Test-Path $jks) { throw "La cle existe deja : $jks . Ne jamais la remplacer (les mises a jour casseraient)." }

# 1. Trouver keytool
$keytool = $null
$cmd = Get-Command keytool -ErrorAction SilentlyContinue
if ($cmd) { $keytool = $cmd.Source }
if (-not $keytool) {
  $paths = @()
  if ($env:JAVA_HOME) { $paths += (Join-Path $env:JAVA_HOME "bin\keytool.exe") }
  $paths += "C:\Program Files\Android\Android Studio\jbr\bin\keytool.exe"
  $paths += (Get-ChildItem "C:\Program Files\Eclipse Adoptium\*\bin\keytool.exe" -ErrorAction SilentlyContinue | ForEach-Object { $_.FullName })
  $paths += (Get-ChildItem "C:\Program Files\Java\*\bin\keytool.exe" -ErrorAction SilentlyContinue | ForEach-Object { $_.FullName })
  $keytool = $paths | Where-Object { $_ -and (Test-Path $_) } | Select-Object -First 1
}
if (-not $keytool) {
  throw "keytool introuvable. Installe Java : winget install EclipseAdoptium.Temurin.17.JDK  puis ferme et rouvre PowerShell."
}

# 2. Mot de passe aleatoire
$bytes = New-Object byte[] 18
[Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($bytes)
$pass = [Convert]::ToBase64String($bytes).Replace("+","A").Replace("/","B")

# 3. Generer la cle
& $keytool -genkeypair -keystore $jks -alias hira -keyalg RSA -keysize 2048 -validity 10000 -storetype PKCS12 -storepass $pass -keypass $pass -dname "CN=Hira, O=Hira"
if ($LASTEXITCODE -ne 0) { throw "Echec de keytool" }
Set-Content -Path (Join-Path $dir "mot-de-passe.txt") -Value $pass -NoNewline

# 4. Enregistrer dans les secrets GitHub
$b64 = [Convert]::ToBase64String([IO.File]::ReadAllBytes($jks))
if (Get-Command gh -ErrorAction SilentlyContinue) {
  gh secret set HIRA_KEYSTORE_B64 --repo $repo --body $b64
  if ($LASTEXITCODE -ne 0) { throw "Echec gh secret set (B64). Es-tu connecte : gh auth status ?" }
  gh secret set HIRA_KEYSTORE_PASSWORD --repo $repo --body $pass
  if ($LASTEXITCODE -ne 0) { throw "Echec gh secret set (mot de passe)" }
  Write-Host "Secrets enregistres dans $repo."
} else {
  $url = "https://github.com/$repo/settings/secrets/actions/new"
  Set-Clipboard -Value $b64
  Write-Host "1/2 Cle copiee. Ouvre $url"
  Write-Host "    Nom : HIRA_KEYSTORE_B64   Valeur : colle (Ctrl+V)   puis Add secret"
  Read-Host "Appuie sur Entree quand c'est fait"
  Set-Clipboard -Value $pass
  Write-Host "2/2 Mot de passe copie. Ouvre $url"
  Write-Host "    Nom : HIRA_KEYSTORE_PASSWORD   Valeur : colle (Ctrl+V)   puis Add secret"
  Read-Host "Appuie sur Entree quand c'est fait"
}

Write-Host ""
Write-Host "TERMINE. SAUVEGARDE ce dossier hors du PC (Drive, cle USB) :"
Write-Host "  $dir"
Write-Host "Les secrets GitHub ne se relisent jamais : sans cette sauvegarde, la cle est perdue."
