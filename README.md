# Restaurant Review Platform

A Spring Boot REST API for restaurant review. This project has been instructed
by [Devtiro](https://www.youtube.com/@devtiro).

## Features

- User can create restaurants with basic info (name, cuisine type, address, contact, photos...)
- User can review restaurants (write text, add photos, rate)
- User can search for restaurant name and cuisine type. Nearby restaurants are shown.

## Key Technologies

- Java 21
- Spring Boot 4.0.0
- Keycloak 23.0
- Maven
- Docker 3.8
- Elasticsearch 8.12.0
- Kibana 8.12.0

## Getting Started

### Setup

1. **Create containers for Elasticsearch, Keycloak and Kibana**
   ```sh
   docker-compose up -d
   ```
2. **Build and Run:**
   ```sh
   ./mvnw clean install
   ./mvnw spring-boot:run
   ```
3. **Create a new Keycloak realm called restaurant-review, then create a new user to test the apis**
4. **Run RestaurantDataLoaderTest to populate test data**

### API Overview

#### Restaurants

- `GET /restaurants` - Search for restaurants with filters on name, minimum rating and/or distance.
- `POST /restaurants` - Create new restaurant
- `GET /restaurants/{restaurantId}` - Get detailed information about a restaurant
- `PUT /restaurants/{restaurantId}` - Update restaurant details
- `DELETE /restaurants/{restaurantId}` - Delete a restaurant

#### Reviews

- `GET /restaurants/{restaurantId}/reviews` - Get reviews for a restaurant
- `POST /restaurants/{restaurantId}/reviews` - Create a review
- `GET /restaurants/{restaurantId}/reviews/{reviewId}` - Get a review for a restaurant
- `PUT /restaurants/{restaurantId}/reviews/{reviewId}` - Update a review
- `DELETE /restaurants/{restaurantId}/reviews/{reviewId}` - Delete a review

#### Photos

- `POST /photos` - Upload a photo

