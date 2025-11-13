# Postman workspace for Demo API

This folder contains a Postman collection and environment to test the Demo API (UserController). It also includes a `package.json` so you can run the collection with Newman.

Files included
- `collection-demo-api.json` — Postman collection with requests and tests for `/user` endpoint.
- `environment-demo-api.json` — Postman environment defining `baseUrl` (default: `http://localhost:8080`).
- `package.json` — npm metadata with a `test` script that runs Newman.

How to use

Prerequisites
- Java + Maven: to run the API locally (see project root instructions).
- Postman desktop app (optional, to import and run the collection interactively).
- Node.js + npm (optional, to run with Newman from the command line).

Run via Postman (interactive)
1. Open Postman.
2. Import the collection: File -> Import -> Choose `postman/collection-demo-api.json`.
3. Import the environment: File -> Import -> Choose `postman/environment-demo-api.json`.
4. Select the imported environment (top-right) and make sure `baseUrl` is `http://localhost:8080` (change if your server runs on a different host/port).

Notes about test expectations
- The collection includes two requests:
  - `Get user by id - exists` (asserts status 200 and fields for user `Ida`).
  - `Get user by id - not found` (now asserts status 404 when the user id does not exist).

Run via Newman (automation)
1. From the `postman` folder open a terminal (cmd.exe) and install dev dependency:

```cmd
cd postman
npm install
```

2. Run the collection via the script in `package.json`:

```cmd
npm run test
```

This runs: `newman run collection-demo-api.json -e environment-demo-api.json --reporters cli,json --reporter-json-export reports/newman-report.json`.

Notes and tips
- If your API runs on a different host or port, update `baseUrl` in `environment-demo-api.json` or in Postman's environment.
- You can extend the collection with more endpoints or add authorization headers if needed.

PowerShell users (avoid the '&&' token error)
- Windows PowerShell (versions earlier than PowerShell 7) does not support the shell chaining operator `&&`. Use one of the alternatives below when working in PowerShell:

1) Use `Set-Location` and the call operator `&` (recommended, PowerShell-native):

```powershell
Set-Location -Path 'C:\Users\jcola\Pictures\A3 GQS\demo'
& .\mvnw.cmd spring-boot:run
```

Or as a one-liner:

```powershell
Set-Location -Path 'C:\Users\jcola\Pictures\A3 GQS\demo'; & .\mvnw.cmd spring-boot:run
```

If you prefer to preserve the current folder and restore it after running:

```powershell
Push-Location 'C:\Users\jcola\Pictures\A3 GQS\demo'
& .\mvnw.cmd spring-boot:run
Pop-Location
```

2) Use `cmd.exe /c` to run a cmd-style command (keeps the `&&` semantics):

```powershell
cmd.exe /c "cd /d "C:\Users\jcola\Pictures\A3 GQS\demo" && mvnw.cmd spring-boot:run"
```

3) Short-circuit-like behavior in PowerShell:

If you want to run the second command only when the first succeeded, check `$?` or `$LASTEXITCODE`:

```powershell
Set-Location -Path 'C:\Users\jcola\Pictures\A3 GQS\demo'
if ($?) { & .\mvnw.cmd spring-boot:run }
```

4) Check PowerShell version (PowerShell 7+ supports `&&`):

```powershell
$PSVersionTable.PSVersion
```

If `Major` >= 7, `&&` works natively; otherwise use one of the options above.

Tip for JetBrains IDEs
- If you prefer using cmd.exe in the integrated terminal instead of PowerShell, change the terminal shell path in Settings > Tools > Terminal to `cmd.exe`.

Want me to update any other docs or scripts to be cross-shell friendly? I can also add a small helper script (`run.bat` and `run.ps1`) to the repo so contributors can start the app with the right command for their shell.

Want me to add helper scripts now (a `run.bat` and `run.ps1`)?
