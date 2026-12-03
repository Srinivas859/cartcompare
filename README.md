# cartcompare
Price comparison app that shows the same product's prices across Amazon, Flipkart, Snapdeal and Meesho, with a React front end and a Spring Boot backend.
Status
Work in progress. Product data is currently sample data held in one in-memory map per store. Real store sources (affiliate APIs or feeds) will replace it later.
Features
• Category buttons: Watches, Shoes, Mobiles
• Search by brand or model
• Paginated results
• Compare screen with prices from every store, lowest first
• Buy on store link for each offer
Tech stack
• Front end: React with Vite and React Router
• Back end: Spring Boot 3 with Java 21 and Maven
• Data: in-memory sample data, no database yet
Project structure
cartcompare
  price-compare        React front end
  price-compare-api    Spring Boot backend
API endpoints
Base address: http://localhost:8080/api
• GET /categories
• GET /products/popular?category=watches
• GET /products/search?q=casio&category=watches&page=1&size=4
• GET /products/{id}/compare
How to run
Start the backend first.
1.  Open price-compare-api in STS or Eclipse as an existing Maven project.
2.  Right-click the project, choose Run As, then Spring Boot App.
3.  Wait for the Started message. It listens on port 8080.
Then start the front end.
cd price-compare
npm install
npm run dev
Open http://localhost:5173 in the browser.
How the pieces connect
• Each store has its own connector class in the backend that returns its sample items.
• The service groups the same product across stores and sorts the offers by price.
• The controller exposes the endpoints above.
• The React screens call these endpoints through src/api/mockApi.js.
Roadmap
• Match products across stores by brand and model code
• Replace sample data with real store sources
• Price history and price drop alerts
• Cab fare comparison as a possible second module
