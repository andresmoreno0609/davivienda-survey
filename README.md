SURVEY API — DAVIVIENDA (QUARKUS + MYSQL)
================================================

API para crear, gestionar y responder encuestas. Implementada con Quarkus 3 / Java 17
y arquitectura hexagonal (puertos/adaptadores + casos de uso). Diseñada para correr
localmente con MySQL.

------------------------------------------------
TECNOLOGÍAS
------------------------------------------------
- Java 17
- Quarkus 3.28.x
  - quarkus-rest (Jakarta REST, Reactive)
  - quarkus-rest-jackson (JSON)
  - quarkus-hibernate-orm-panache (JPA + Panache)
  - quarkus-jdbc-mysql (Driver MySQL)
  - quarkus-hibernate-validator (validaciones)
  - quarkus-smallrye-openapi (Swagger UI)
- Lombok (getters/setters/builders)
- MapStruct (mapeo opcional)

------------------------------------------------
ESTRUCTURA DE CARPETAS
------------------------------------------------
src/
 └─ main/
    ├─ docker/                          (opcional, contenedores)
    └─ java/
       ├─ application/
       │  ├─ adapter/                   Interfaces de entrada (puertos) + impls
       │  ├─ dto/                       DTOs de requests/responses
       │  ├─ usecase/                   Lógica de negocio (casos de uso)
       │  └─ util/                      Utilidades (p.ej., RatingLabelResolver)
       ├─ domain/
       │  ├─ enums/                     Enums del dominio
       │  └─ model/                     Modelos puros (si aplica)
       └─ infrastructure/
          ├─ adapter/                   Adaptadores concretos que llaman UseCases
          ├─ persistence/               Entities JPA + Repositorios (Panache)
          └─ rest/                      Controladores REST (delgados)

Idea clave: los controladores REST delegan en Adapters y éstos ejecutan UseCases.
La lógica de negocio vive en UseCases, no en los controladores.

------------------------------------------------
ENDPOINTS PRINCIPALES
------------------------------------------------
ADMIN / Encuestas (/api/v1/surveys)
- POST   /api/v1/surveys                       Crear encuesta (con preguntas opcional)
- PUT    /api/v1/surveys/{id}                  Modificar (título/visibilidad/códigos)
- DELETE /api/v1/surveys/{id}                  Eliminar encuesta
- GET    /api/v1/surveys?page=&size=           Listar paginado
- GET    /api/v1/surveys?q=&page=&size=        Buscar por título
- GET    /api/v1/surveys/{id}                  Detalle de encuesta (con preguntas)
- POST   /api/v1/surveys/{id}/questions        Agregar pregunta a encuesta
- DELETE /api/v1/questions/{id}                Eliminar pregunta

PÚBLICO / Responder (/public/surveys)
- GET    /public/surveys/{id}                  Abrir encuesta pública por ID
- POST   /public/surveys/{id}/responses        Enviar respuestas
  - RATING: enviar valueNumber; el sistema guarda número + etiqueta (snapshot)
  - TEXT: enviar valueText (obligatorio si la pregunta es requerida)
