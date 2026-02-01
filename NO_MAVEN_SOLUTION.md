# ⚠️ MAVEN NOT INSTALLED - ALTERNATIVE SOLUTION

## Problem Detected
Maven is not installed on your system or not in PATH.

## ✅ SOLUTION: Use IntelliJ IDEA's Built-in Maven

IntelliJ IDEA comes with Maven bundled, so you can build and run without installing Maven separately.

---

## 🚀 STEP-BY-STEP FIX (No Maven Installation Required!)

### **STEP 1: Open Project in IntelliJ**

1. Open IntelliJ IDEA
2. Click **"Open"** or **"Import Project"**
3. Navigate to: `D:\gateway\NM_pro`
4. Select the **`pom.xml`** file in the root directory
5. Click **"Open as Project"**
6. Choose **"Open as Project"** (not "Open File")

---

### **STEP 2: Wait for IntelliJ to Import**

IntelliJ will automatically:
- ✅ Detect this is a Maven project
- ✅ Download all dependencies
- ✅ Index the project
- ✅ Set up the module structure

**This will take 2-5 minutes.** Watch the progress bar at the bottom.

---

### **STEP 3: Trust the Project**

If prompted about Maven auto-import:
- ✅ Click **"Trust Project"**
- ✅ Enable **"Auto-import Maven projects"**

---

### **STEP 4: Let IntelliJ Build the Project**

After import completes:
1. Go to **Build** → **Build Project**
2. Or press **Ctrl+F9**
3. Wait for build to complete

---

### **STEP 5: Verify Application Files**

Check these files - they should now show **Spring Boot icon** 🍃:

1. `eureka-server/src/main/java/com/ticketing/eureka/EurekaServerApplication.java`
2. `api-gateway/src/main/java/com/ticketing/gateway/ApiGatewayApplication.java`
3. `user-service/src/main/java/com/ticketing/user/UserServiceApplication.java`
4. `event-service/src/main/java/com/ticketing/event/EventServiceApplication.java`
5. `booking-service/src/main/java/com/ticketing/booking/BookingServiceApplication.java`
6. `payment-service/src/main/java/com/ticketing/payment/PaymentServiceApplication.java`
7. `notification-service/src/main/java/com/ticketing/notification/NotificationServiceApplication.java`

All should have:
- ✅ Spring Boot icon (green leaf) 🍃
- ✅ Green play button ▶️ next to main method
- ✅ No red error underlines

---

### **STEP 6: Run the Services**

**Important: Start in this order!**

#### 1. Start Eureka Server First
- Open `EurekaServerApplication.java`
- Click green play button ▶️ next to `main` method
- Wait 30-40 seconds for startup
- Check: http://localhost:8761

#### 2. Start API Gateway Second
- Open `ApiGatewayApplication.java`
- Click green play button ▶️
- Wait until it registers with Eureka

#### 3. Start Other Services (any order)
- `UserServiceApplication` (Port 8081)
- `EventServiceApplication` (Port 8082)
- `BookingServiceApplication` (Port 8083)
- `PaymentServiceApplication` (Port 8084)
- `NotificationServiceApplication` (Port 8085)

#### 4. Verify All Services Running
- Open http://localhost:8761 (Eureka Dashboard)
- All 6 services should be listed

---

## 🐘 ALTERNATIVE: Install PostgreSQL, Redis, RabbitMQ Locally

The services need these to run properly:

### Option A: Install Locally (More Complex)
1. Install PostgreSQL 15
2. Install Redis 7
3. Install RabbitMQ 3
4. Create databases: userdb, eventdb, bookingdb

### Option B: Use Docker (Recommended)
If you have Docker Desktop installed:

```bash
# Start only the backing services
docker-compose up -d userdb eventdb bookingdb redis rabbitmq zipkin
```

Then run the Java services from IntelliJ.

---

## 🐳 EASIEST SOLUTION: Use Docker for Everything

If you have Docker Desktop:

```bash
cd D:\gateway\NM_pro
docker-compose up -d
```

This will:
- ✅ Build all services
- ✅ Start all databases
- ✅ Start all microservices
- ✅ Configure networking
- ✅ Everything works together

Then just visit:
- Eureka: http://localhost:8761
- API Gateway: http://localhost:8080

---

## 📋 What Each Approach Needs

### Approach 1: IntelliJ Only
**Needs:**
- ✅ IntelliJ IDEA (already have)
- ✅ Java 21 (check: `java -version`)
- ❌ PostgreSQL, Redis, RabbitMQ (must install separately)

**Best for:** Development and debugging

### Approach 2: Docker Desktop
**Needs:**
- ✅ Docker Desktop installed
- ❌ Nothing else!

**Best for:** Running complete system quickly

---

## 🔍 Troubleshooting

### Problem: Still showing errors in code after IntelliJ import

**Solution:**
1. File → Invalidate Caches → Invalidate and Restart
2. Right-click project → Maven → Reload Project
3. Build → Rebuild Project

### Problem: Cannot connect to database

**Error:** `Connection refused to localhost:5432`

**Solution:** You need PostgreSQL running. Either:
- Install PostgreSQL locally, OR
- Use Docker: `docker-compose up -d userdb`

### Problem: Port already in use

**Error:** `Port 8761 is already in use`

**Solution:** Stop the conflicting process or change port in `application.properties`

---

## ✅ RECOMMENDED APPROACH

Since Maven is not installed, here's what I recommend:

### **For Quick Testing:** Use Docker
```bash
# Install Docker Desktop first (https://www.docker.com/products/docker-desktop/)
cd D:\gateway\NM_pro
docker-compose up -d
```

### **For Development:** Use IntelliJ + Docker
1. Start backing services with Docker:
   ```bash
   docker-compose up -d userdb eventdb bookingdb redis rabbitmq zipkin
   ```

2. Open project in IntelliJ IDEA

3. Run services individually from IntelliJ for debugging

---

## 📦 Quick Check: Do You Have These?

Run these commands to check:

```bash
# Check Java
java -version
# Should show: Java 21

# Check Docker (if installed)
docker --version
# Should show: Docker version

# Check IntelliJ
# Just open IntelliJ IDEA
```

---

## 🎯 NEXT STEPS

### If you have Docker Desktop installed:
1. Run `docker-compose up -d`
2. Wait 2-3 minutes
3. Open http://localhost:8761
4. Done! ✅

### If you DON'T have Docker:
1. Open project in IntelliJ IDEA
2. Let it download dependencies (5 minutes)
3. Install PostgreSQL, Redis, RabbitMQ locally
4. Update connection strings in application.properties
5. Run services from IntelliJ

---

## 💡 EASIEST PATH TO SUCCESS

**Download and Install:**
1. **Docker Desktop** (https://www.docker.com/products/docker-desktop/)
   - One-time install, ~5 minutes
   - Includes everything you need

2. **Then run:**
   ```bash
   cd D:\gateway\NM_pro
   docker-compose up -d
   ```

**That's it!** Everything will be running in 2-3 minutes.

---

## 📞 Summary

**Current Status:**
- ✅ All code files created
- ✅ All POM files configured correctly
- ❌ Maven not in PATH (but IntelliJ has it)
- ❌ Dependencies not downloaded yet

**What to do:**
1. **Open project in IntelliJ IDEA** (it will auto-download dependencies)
2. **Install Docker Desktop** (for databases)
3. **Run** `docker-compose up -d`
4. **Access** http://localhost:8761

**Or alternatively:**
1. Open in IntelliJ
2. Install PostgreSQL, Redis, RabbitMQ manually
3. Run services from IntelliJ

---

**Status:** Ready to run once dependencies are resolved! 🚀

Choose your approach and follow the steps above!

