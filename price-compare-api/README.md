# price-compare-api

Spring Boot backend for the price comparison app. Uses sample data held in one HashMap per store.

Run: open in STS as an existing Maven project, then Run As -> Spring Boot App.

Endpoints (port 8080):
- GET /api/categories
- GET /api/products/popular?category=watches
- GET /api/products/search?q=casio&category=watches&page=1&size=4
- GET /api/products/{id}/compare
