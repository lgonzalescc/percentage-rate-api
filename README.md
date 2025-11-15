# Challenge API – Spring Boot (Java 21)

API REST que realiza cálculos con un porcentaje dinámico, implementa caché, registra historial de llamadas de manera asíncrona y maneja errores de forma profesional.  
Incluye Docker, Swagger, JPA/Hibernate, MapStruct y pruebas unitarias con Jacoco.

## Tecnologías utilizadas
- Java 21
- Spring Boot 3.5.x
- Spring Web
- Spring Data JPA
- Spring Cache (Caffeine)
- PostgreSQL
- MapStruct
- H2 para pruebas
- Swagger (SpringDoc OpenAPI)
- JUnit + Mockito
- Jacoco Coverage
- Docker & Docker Compose

## Requerimientos del challenge
1. Endpoint que suma num1 + num2 y aplica un porcentaje dinámico.
2. Caché por 30 minutos.
3. Historial de llamadas con registro asíncrono.
4. Manejo profesional de errores.

## Estructura
Controller → Service → Repository → DTO → Mapper → Config → Exception → Model.

## Instalación
```
git clone https://github.com/usuario/challenge-api.git
cd challenge-api
```

## Compilar JAR
```
./gradlew clean build
```

## Docker
```
docker-compose up --build
```

### Prueba caida de servicio de porcentaje

Modificar valores en application.yml:
- fixed-value: valor porcentaje fijo (ej. 10 = 10%)
- failure-rate: probabilidad de falla (ej. 0.5 = 50%)

Servicios:
- API → http://localhost:8080  
- Swagger → http://localhost:8080/swagger-ui.html  
- PostgreSQL → puerto 5432



## Endpoints

### 1. Cálculo
GET /api/v1/calculate?num1=10&num2=20

### 2. Historial paginado  
GET /api/v1/history?page=0&size=20

### 🔹 Calcular suma con porcentaje dinámico
**GET** `/api/v1/calculate`

#### Request with Parameters
http://localhost:8080/api/v1/calculate?num1=10&num2=20

#### Response 200 - OK
```json
{
  "num1": 10.0,
  "num2": 20.0,
  "rate": 10.0,
  "result": 33.0
}
```

### 🔹 Mostrar historial paginado
**GET** `/api/v1/history`

#### Response 200 - OK
```json
{
  "content": [
    {
      "id": 1,
      "endpoint": "/api/v1/calculate",
      "params": {
        "num1": 10.0,
        "num2": 20.0
      },
      "response": {
        "num1": 10.0,
        "num2": 20.0,
        "rate": 10.0,
        "result": 33.0
      },
      "error": null,
      "createdAt": "2025-11-15T01:54:16.294391"
    }
  ],
  "page": 0,
  "size": 20,
  "totalElements": 1,
  "totalPages": 1
}
```

## Swagger
http://localhost:8080/swagger-ui.html

## Pruebas
```
./gradlew test
```

## Jacoco
```
./gradlew clean test jacocoTestReport
```
Reporte: build/jacocoHtml/index.html

## Porcentaje dinámico (fallback)
- Si falla → usa valor cacheado
- Si no hay cache → error 503

## Base de datos
Tabla `history` creada automáticamente por JPA.



Archivo generado en:  
build/libs/challenge-api-0.0.1-SNAPSHOT.jar

## Conclusión
Sistema con:
- Caché
- Historial paginado
- Manejo de errores
- Swagger
- Docker
- Jacoco
- Pruebas unitarias
- Arquitectura limpia



## 👨‍💻 Autor

**Luis Miguel Gonzales Ccallohuanca**  
Backend Java Developer  
📧 luisgonzacc@yahoo.com
🏷️ Proyecto de evaluación técnica Tekton – Reto Java Spring Boot 2025
