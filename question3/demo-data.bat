@echo off
echo Creating demo data for Food Delivery system...
echo.
echo Make sure all services are running before proceeding!
echo.
pause

echo Creating restaurants...
curl -X POST http://localhost:8081/api/restaurants ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Pizza Palace\",\"address\":\"123 Main St\",\"phone\":\"+1234567890\",\"email\":\"info@pizzapalace.com\"}"

echo.
curl -X POST http://localhost:8081/api/restaurants ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Burger Barn\",\"address\":\"456 Oak Ave\",\"phone\":\"+1987654321\",\"email\":\"orders@burgerbarn.com\"}"

echo.
echo Activating restaurants...
curl -X PUT http://localhost:8081/api/restaurants/1/status ^
  -H "Content-Type: application/json" ^
  -d "{\"status\":\"ACTIVE\"}"

echo.
curl -X PUT http://localhost:8081/api/restaurants/2/status ^
  -H "Content-Type: application/json" ^
  -d "{\"status\":\"ACTIVE\"}"

echo.
echo Adding menu items...
curl -X POST http://localhost:8081/api/restaurants/1/menu-items ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Margherita Pizza\",\"description\":\"Classic pizza with tomato and mozzarella\",\"price\":12.99,\"preparationTime\":15}"

echo.
curl -X POST http://localhost:8081/api/restaurants/1/menu-items ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Pepperoni Pizza\",\"description\":\"Pizza with pepperoni and cheese\",\"price\":14.99,\"preparationTime\":18}"

echo.
curl -X POST http://localhost:8081/api/restaurants/2/menu-items ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Classic Burger\",\"description\":\"Beef burger with lettuce and tomato\",\"price\":9.99,\"preparationTime\":12}"

echo.
curl -X POST http://localhost:8081/api/restaurants/2/menu-items ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Cheese Burger\",\"description\":\"Beef burger with cheese\",\"price\":10.99,\"preparationTime\":12}"

echo.
echo Creating drivers...
curl -X POST http://localhost:8083/api/deliveries/drivers ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"John Doe\",\"email\":\"john@example.com\",\"phone\":\"+1555000001\",\"vehicleType\":\"Motorcycle\",\"licensePlate\":\"ABC123\"}"

echo.
curl -X POST http://localhost:8083/api/deliveries/drivers ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Jane Smith\",\"email\":\"jane@example.com\",\"phone\":\"+1555000002\",\"vehicleType\":\"Car\",\"licensePlate\":\"XYZ789\"}"

echo.
echo Demo data created successfully!
echo.
echo You can now:
echo 1. Visit http://localhost:3000 to see the frontend
echo 2. Create orders using the demo restaurants and menu items
echo 3. Watch the saga orchestration in action
echo.
pause