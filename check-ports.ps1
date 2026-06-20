# ============================================================
# check-ports.ps1
# Verifica que los puertos requeridos por el stack estén libres
# Uso: .\check-ports.ps1
# ============================================================

$ErrorActionPreference = "SilentlyContinue"

$puertos = @(
    [PSCustomObject]@{ Puerto = 8080;  Servicio = "Quarkus API"            },
    [PSCustomObject]@{ Puerto = 4200;  Servicio = "Angular Frontend"       },
    [PSCustomObject]@{ Puerto = 5433;  Servicio = "PostgreSQL (Docker)"    }
)

Write-Host ""
Write-Host "  ┌────────────────────────────────────────────────────┐" -ForegroundColor DarkCyan
Write-Host "  │   Quarkus Clean Arch — Verificador de Puertos      │" -ForegroundColor DarkCyan
Write-Host "  └────────────────────────────────────────────────────┘" -ForegroundColor DarkCyan
Write-Host ""

$hayConflicto = $false

foreach ($item in $puertos) {
    $puerto   = $item.Puerto
    $servicio = $item.Servicio

    # Busca conexiones activas en ese puerto
    $lineas = netstat -ano 2>$null | Where-Object { $_ -match ":$puerto\s" }

    if ($lineas) {
        $hayConflicto = $true

        # Extrae el PID de la última columna
        $pid = ($lineas | Select-Object -First 1) -replace '.*\s+(\d+)\s*$', '$1'
        $pid = $pid.Trim()

        # Nombre del proceso
        $proceso = "desconocido"
        $proc = Get-Process -Id $pid -ErrorAction SilentlyContinue
        if ($proc) { $proceso = $proc.ProcessName }

        Write-Host "  [OCUPADO] " -ForegroundColor Red -NoNewline
        Write-Host ("Puerto {0,-5}" -f $puerto) -ForegroundColor White -NoNewline
        Write-Host "  $servicio" -ForegroundColor DarkRed -NoNewline
        Write-Host "  ->  $proceso  (PID $pid)" -ForegroundColor Yellow
    }
    else {
        Write-Host "  [LIBRE  ] " -ForegroundColor Green -NoNewline
        Write-Host ("Puerto {0,-5}" -f $puerto) -ForegroundColor White -NoNewline
        Write-Host "  $servicio" -ForegroundColor DarkGreen
    }
}

Write-Host ""
Write-Host "  ── Docker ──────────────────────────────────────────" -ForegroundColor DarkGray

# Verifica Docker Engine
$dockerInfo = docker info 2>$null
if ($LASTEXITCODE -eq 0) {
    $v = docker version --format "{{.Server.Version}}" 2>$null
    Write-Host "  [OK] Docker Engine $v activo" -ForegroundColor Green
} else {
    Write-Host "  [FALTA] Docker Engine no responde — abrelo e intenta de nuevo" -ForegroundColor Red
}

# Verifica Docker Compose
$dcv = docker compose version 2>$null
if ($LASTEXITCODE -eq 0) {
    Write-Host "  [OK] $dcv" -ForegroundColor Green
} else {
    Write-Host "  [FALTA] docker compose no disponible" -ForegroundColor Red
}

Write-Host ""

if (-not $hayConflicto) {
    Write-Host "  Todo libre. Puedes arrancar el stack:" -ForegroundColor Green
    Write-Host ""
    Write-Host "      docker compose up --build -d" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "  URLs al levantar:" -ForegroundColor DarkGray
    Write-Host "      Frontend  ->  http://localhost:4200" -ForegroundColor White
    Write-Host "      API       ->  http://localhost:8080/api" -ForegroundColor White
    Write-Host "      Swagger   ->  http://localhost:8080/swagger-ui" -ForegroundColor White
    Write-Host "      Postgres  ->  localhost:5433  (user/pass: postgres/postgres)" -ForegroundColor White
} else {
    Write-Host "  Hay puertos ocupados. Para liberar un proceso:" -ForegroundColor Yellow
    Write-Host ""
    Write-Host '      Stop-Process -Id <PID> -Force' -ForegroundColor Cyan
    Write-Host ""
    Write-Host "  Si es un contenedor Docker previo:" -ForegroundColor DarkGray
    Write-Host "      docker compose down" -ForegroundColor Cyan
}

Write-Host ""
