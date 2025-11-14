# Real Estate Microservices Docker Startup Script
# This script builds all services and starts the Docker Compose environment

Write-Host "Real Estate Microservices - Docker Startup" -ForegroundColor Green
Write-Host "=========================================" -ForegroundColor Green

# Check if Docker is running
Write-Host "Checking Docker status..." -ForegroundColor Yellow
$dockerStatus = docker info 2>$null
if ($LASTEXITCODE -ne 0) {
    Write-Host "Error: Docker is not running. Please start Docker Desktop and try again." -ForegroundColor Red
    exit 1
}
Write-Host "Docker is running ✓" -ForegroundColor Green

# Clean up previous containers and volumes
Write-Host "`nCleaning up previous containers..." -ForegroundColor Yellow
docker-compose down -v --remove-orphans 2>$null
docker system prune -f --volumes 2>$null

# Build all services
Write-Host "`nBuilding Maven projects..." -ForegroundColor Yellow
$services = @("Eureka_Server", "Auth-Service", "Customer_Service", "Agent-Service", "Property-Service", "Book-Service", "API-Gateway")

foreach ($service in $services) {
    Write-Host "Building $service..." -ForegroundColor Cyan
    Set-Location $service
    .\mvnw.cmd clean package -DskipTests -q
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Error: Failed to build $service" -ForegroundColor Red
        Set-Location ..
        exit 1
    }
    Set-Location ..
    Write-Host "$service built successfully ✓" -ForegroundColor Green
}

# Start Docker Compose
Write-Host "`nStarting Docker Compose environment..." -ForegroundColor Yellow
docker-compose up -d

# Wait for services to start
Write-Host "`nWaiting for services to start..." -ForegroundColor Yellow
Start-Sleep 10

# Check service health
Write-Host "`nChecking service health..." -ForegroundColor Yellow
$services = @(
    @{Name="Eureka Server"; Url="http://localhost:8761"; Expected="eureka"}
    @{Name="Auth Service"; Url="http://localhost:8084/actuator/health"; Expected="UP"}
    @{Name="Customer Service"; Url="http://localhost:8085/actuator/health"; Expected="UP"}
    @{Name="Agent Service"; Url="http://localhost:8082/actuator/health"; Expected="UP"}
    @{Name="Property Service"; Url="http://localhost:8081/actuator/health"; Expected="UP"}
    @{Name="Book Service"; Url="http://localhost:8083/actuator/health"; Expected="UP"}
    @{Name="API Gateway"; Url="http://localhost:8080/actuator/health"; Expected="UP"}
)

foreach ($service in $services) {
    $maxRetries = 30
    $retryCount = 0
    $healthy = $false
    
    while ($retryCount -lt $maxRetries -and -not $healthy) {
        try {
            $response = Invoke-WebRequest -Uri $service.Url -TimeoutSec 5 -UseBasicParsing 2>$null
            if ($response.Content -match $service.Expected) {
                Write-Host "$($service.Name) is healthy ✓" -ForegroundColor Green
                $healthy = $true
            }
        }
        catch {
            # Service not ready yet
        }
        
        if (-not $healthy) {
            Write-Host "Waiting for $($service.Name)..." -ForegroundColor Yellow
            Start-Sleep 2
            $retryCount++
        }
    }
    
    if (-not $healthy) {
        Write-Host "$($service.Name) failed to start properly ✗" -ForegroundColor Red
    }
}

Write-Host "`n=========================================" -ForegroundColor Green
Write-Host "Real Estate Microservices Started!" -ForegroundColor Green
Write-Host "=========================================" -ForegroundColor Green
Write-Host "Service URLs:" -ForegroundColor Cyan
Write-Host "• Eureka Server: http://localhost:8761" -ForegroundColor White
Write-Host "• API Gateway: http://localhost:8080" -ForegroundColor White
Write-Host "• Auth Service: http://localhost:8084" -ForegroundColor White
Write-Host "• Customer Service: http://localhost:8085" -ForegroundColor White
Write-Host "• Agent Service: http://localhost:8082" -ForegroundColor White
Write-Host "• Property Service: http://localhost:8081" -ForegroundColor White
Write-Host "• Book Service: http://localhost:8083" -ForegroundColor White
Write-Host "• Adminer (DB Admin): http://localhost:8090" -ForegroundColor White
Write-Host "`nDatabase Access via Adminer:" -ForegroundColor Cyan
Write-Host "• Server: auth-db:5432, customer-db:5433, agent-db:5434" -ForegroundColor White
Write-Host "• property-db:5435, book-db:5436" -ForegroundColor White
Write-Host "• Username: postgres, Password: password" -ForegroundColor White
Write-Host "`nTo stop all services: docker-compose down" -ForegroundColor Yellow