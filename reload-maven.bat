@echo off
echo ========================================
echo FIXING INTELLIJ IDEA - RELOAD MAVEN
echo ========================================
echo.
echo This will clean and rebuild all Maven projects
echo.
pause

echo.
echo Step 1: Cleaning all projects...
call mvn clean

echo.
echo Step 2: Installing parent POM...
call mvn clean install -N

echo.
echo Step 3: Building Eureka Server...
cd eureka-server
call mvn clean install -DskipTests
cd ..

echo.
echo Step 4: Building API Gateway...
cd api-gateway
call mvn clean install -DskipTests
cd ..

echo.
echo Step 5: Building User Service...
cd user-service
call mvn clean install -DskipTests
cd ..

echo.
echo Step 6: Building Event Service...
cd event-service
call mvn clean install -DskipTests
cd ..

echo.
echo Step 7: Building Payment Service...
cd payment-service
call mvn clean install -DskipTests
cd ..

echo.
echo Step 8: Building Booking Service...
cd booking-service
call mvn clean install -DskipTests
cd ..

echo.
echo Step 9: Building Notification Service...
cd notification-service
call mvn clean install -DskipTests
cd ..

echo.
echo ========================================
echo BUILD COMPLETE!
echo ========================================
echo.
echo NOW DO THIS IN INTELLIJ IDEA:
echo 1. Right-click on project root 'NM_pro'
echo 2. Select Maven - Reload Project
echo 3. Wait for indexing to complete
echo.
echo After that, all Application files should show
echo Spring Boot icon and be runnable!
echo.
echo ========================================
pause

