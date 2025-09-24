# 🚀 Simple Food Delivery Microservices (No Kafka)

A clean, simple microservices setup that works without Kafka or complex dependencies.

## ⚡ **Quick Start**

Just run this one command:

```bash
start-simple.bat
```

That's it! 🎉

## 🎯 **What You Get**

### **Services:**
- **Eureka Server** (8761) - Service Discovery
- **Restaurant Service** (8081) - Event Sourcing
- **Order Service** (8082) - Saga Orchestration  
- **Delivery Service** (8083) - Delivery Management
- **React Frontend** (3000) - Interactive UI

### **Design Patterns:**
✅ **Event Sourcing** - Restaurant events stored and logged
✅ **Saga Pattern** - Order processing with async steps
✅ **Service Discovery** - Eureka registration
✅ **CQRS** - Command/Query separation

## 🔄 **How It Works**

### **Event Flow (No Kafka):**
```
Order Created → In-Memory Events → Console Logs
             → HTTP Calls → Service Coordination
             → Async Processing → Saga Complete
```

### **Saga Steps:**
1. **Validate Order** ✅
2. **Reserve Restaurant** 🍽️ (2s simulation)
3. **Assign Delivery** 🚚 (2s simulation) 
4. **Process Payment** 💳 (3s simulation)
5. **Confirm Order** 🎉

## 📱 **Test the System**

### 1. **Create Demo Data:**
```bash
demo-data.bat
```

### 2. **Use the Frontend:**
- Open http://localhost:3000
- Go to "Order Service" tab
- Create an order and watch the saga!

### 3. **Monitor Console:**
Watch the console windows for:
```
🚀 Starting Saga: saga-123 for Order: 1
✅ Order validated for saga: saga-123
🍽️ Restaurant reserved for saga: saga-123
🚚 Delivery assigned for saga: saga-123
💳 Payment processed for saga: saga-123
🎉 Saga completed successfully: saga-123
```

## 🎭 **What's Different**

### **Removed:**
❌ Kafka dependencies
❌ Complex event listeners
❌ External message brokers
❌ Topic configurations

### **Added:**
✅ Simple event logging
✅ HTTP-based coordination
✅ Async saga processing
✅ Console-based monitoring

## 📊 **Architecture**

```
Frontend → Order Service → SimpleSagaOrchestrator
                        → Restaurant Service (Event Sourcing)
                        → Delivery Service (HTTP calls)
                        → Payment Simulation
```

## 🛠️ **Manual Setup**

If you prefer manual startup:

```bash
# Terminal 1 - Eureka
cd eureka-server
mvn spring-boot:run

# Terminal 2 - Restaurant Service  
cd restaurant-service
mvn spring-boot:run

# Terminal 3 - Order Service
cd order-service
mvn spring-boot:run

# Terminal 4 - Delivery Service
cd delivery-service 
mvn spring-boot:run

# Terminal 5 - Frontend
cd food-delivery-frontend
npm start
```

## 🎯 **Benefits**

✅ **No external dependencies** - Just Java + Maven + Node
✅ **Fast startup** - No Kafka setup required
✅ **Easy debugging** - All logs in console windows
✅ **Simple architecture** - Easy to understand and modify
✅ **Full patterns demo** - All design patterns still implemented

## 🔍 **What You'll See**

### **Restaurant Service Console:**
```
🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔🔔
📢 EVENT PUBLISHED (Simple Mode)
Event Type: RestaurantCreated
Aggregate ID: 1
Correlation ID: corr-123
```

### **Order Service Console:**
```
🚀 Starting Saga: saga-456 for Order: 1
✅ Order validated for saga: saga-456
🍽️ Restaurant reserved for saga: saga-456
🚚 Delivery assigned for saga: saga-456
💳 Payment processed for saga: saga-456
🎉 Saga completed successfully: saga-456
```

### **Delivery Service Console:**
```
🚚 Delivery assigned: Order 1 to driver John Doe
📋 Delivery status changed: PENDING → ASSIGNED for order 1
```

## 🎉 **Perfect for:**

- Learning microservices patterns
- Demo and presentation purposes  
- Development and testing
- Understanding saga orchestration
- Event sourcing exploration

No complexity, just pure microservices goodness! 🚀
