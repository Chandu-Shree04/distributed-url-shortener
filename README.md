
# Distributed URL Shortener

A scalable URL shortening service built with Spring Boot, REST API, and MySQL.

## Features
- Convert long URLs into short links
- Redirect users to the original URL
- RESTful API endpoints
- Database persistence using MySQL

## Tech Stack
- Java
- Spring Boot
- MySQL
- Maven

## API Endpoints

POST /shorten  
Creates a short URL

GET /{shortCode}  
Redirects to the original URL
