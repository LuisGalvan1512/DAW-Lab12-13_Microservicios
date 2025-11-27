# DAW-Lab12-13_Microservicios

Sistema de gestión de Categorías y Productos usando arquitectura de microservicios.

## Tecnologías

### Backend
- Spring Boot 3.x
- Spring Cloud (Eureka, Gateway, OpenFeign)
- MySQL 8
- Maven/Gradle

### Frontend
- React 18
- Vite
- React Router
- Axios
- Bootstrap 5

## Estructura del Proyecto

### microservicios-app/
- **eureka-server** (puerto 8761): Registro y descubrimiento de servicios
- **api-gateway** (puerto 8080): Gateway de API
- **categoria-service** (puerto 8081): Microservicio de categorías
- **producto-service** (puerto 8082): Microservicio de productos

### frontend-microservices/
- Frontend React con Vite

## Ejecutar el proyecto

### Backend
1. Iniciar MySQL
2. Ejecutar Eureka Server
3. Ejecutar categoria-service
4. Ejecutar producto-service
5. Ejecutar api-gateway (opcional)

### Frontend
- cd frontend-microservices
- npm install
- npm run dev

Acceder a: http://localhost:5173

## Autor
Luis Enrique Galvan Morales
