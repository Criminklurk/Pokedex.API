<p align="center">
  <img src="docs/banner.svg" alt="Pokedex.API" width="100%">
</p>

<p align="center">
  <a href="https://crimsondex-api.onrender.com/api/swagger-ui.html"><img src="https://img.shields.io/badge/demo-Render-E5383B?style=flat-square&labelColor=010409&logo=render&logoColor=C9D1D9" alt="Demo"></a>
  <img src="https://img.shields.io/badge/Java-21-E5383B?style=flat-square&labelColor=010409&logo=openjdk&logoColor=C9D1D9" alt="Java 21">
  <img src="https://img.shields.io/badge/Spring_Boot-4.1-E5383B?style=flat-square&labelColor=010409&logo=springboot&logoColor=C9D1D9" alt="Spring Boot">
  <img src="https://img.shields.io/badge/PostgreSQL-15-E5383B?style=flat-square&labelColor=010409&logo=postgresql&logoColor=C9D1D9" alt="PostgreSQL">
  <img src="https://img.shields.io/badge/cobertura-80%25-E5383B?style=flat-square&labelColor=010409" alt="Cobertura 80%">
</p>

<p align="center">
  <a href="#español">Español</a> · <a href="#english">English</a>
</p>

---

<a id="español"></a>

## Español

### Sobre el proyecto

**CrimsonDex** es una API REST de Pokédex: catálogo de Pokémon con filtros, cuentas de entrenador con favoritos y un panel de administración. Proyecto de la materia *Desarrollo y Operaciones de Software (DOSW)*, 2026.

- **Catálogo paginado** con búsqueda por nombre y filtros por región, tipo, generación, mega evolución y rango de estadísticas.
- **Registro e inicio de sesión** con JWT.
- **Favoritos** por entrenador.
- **Administración**: crear, editar y eliminar Pokémon, y listar usuarios.
- **Arquitectura hexagonal**: el núcleo no depende de Spring ni de la base de datos.
- **Documentación interactiva** con Swagger (OpenAPI 3).
- **50 pruebas** con 80 % de cobertura (JaCoCo) y Checkstyle.
- **CI/CD**: GitHub Actions compila, prueba y publica la imagen Docker en GitHub Container Registry. Desplegado en Render.

> La demo está en el plan gratuito de Render: la primera petición puede tardar hasta un minuto mientras el servidor despierta.

### Capturas

| Swagger | Métricas |
| --- | --- |
| ![Swagger](docs/images/swagger1.png) | ![Métricas](docs/images/metricas.png) |

<details>
<summary><b>Diagramas (contexto, componentes, clases, entidades y casos de uso)</b></summary>

| Contexto | Componentes generales |
| --- | --- |
| ![Contexto](docs/images/contexto.svg) | ![Componentes generales](docs/images/componentes-generales.svg) |
| **Componentes específicos** | **Clases** |
| ![Componentes específicos](docs/images/componentes-especificos.svg) | ![Clases](docs/images/clases.svg) |
| **Entidades** | **Cobertura** |
| ![Entidades](docs/images/entidad.svg) | ![Cobertura](docs/images/cobertura.png) |
| **Casos de uso: entrenador** | **Casos de uso: administrador** |
| ![Entrenador](docs/images/casos_uso_entrenador.png) | ![Administrador](docs/images/casos_uso_administrador.png) |

</details>

### Stack

| Capa | Tecnología |
| --- | --- |
| API | Java 21 · Spring Boot 4.1 (Web, Validation, Security, Actuator) |
| Datos | PostgreSQL 15 · Spring Data JPA · Flyway · MongoDB 7 (configurado para registro de vistas) |
| Seguridad | Spring Security · JWT (jjwt) |
| Mapeo | MapStruct · Lombok |
| Documentación | springdoc-openapi (Swagger UI) |
| Calidad | JUnit · JaCoCo · Checkstyle |
| Infraestructura | Docker · Docker Compose · GitHub Actions · GHCR · Render |

### Arquitectura

```mermaid
flowchart LR
    C[Cliente] -->|HTTP + JWT| CT[Controllers<br/>controller/impl]
    CT --> SV[Servicios<br/>core/service]
    SV --> PT[Puertos<br/>core/port]
    PT --> AD[Adaptadores<br/>persistence/adapter]
    AD --> PG[(PostgreSQL)]
    AD -.-> MG[(MongoDB)]
```

| Método | Ruta | Descripción |
| --- | --- | --- |
| `POST` | `/api/v1/auth/register` | Registro de entrenador |
| `POST` | `/api/v1/auth/login` | Inicio de sesión |
| `GET` | `/api/v1/pokemon` | Lista y filtra Pokémon |
| `GET` | `/api/v1/pokemon/{id}` | Detalle de un Pokémon |
| `POST` / `PUT` / `DELETE` | `/api/v1/pokemon[/{id}]` | Gestión del catálogo (admin) |
| `GET` / `POST` / `DELETE` | `/api/v1/favorites[/{pokemonId}]` | Favoritos del entrenador |
| `GET` | `/api/v1/admin/users` | Lista de usuarios (admin) |

<details>
<summary><b>Estructura de carpetas</b></summary>

```
src/main/java/com/pokedex/pokedex_api/
├── controller/    # API (interfaces + Swagger), implementaciones, DTOs, mappers
├── core/          # Modelo, puertos, servicios y excepciones (sin Spring)
├── persistence/   # Adaptadores, entidades JPA y documentos Mongo
├── security/      # Filtro y servicio JWT
└── config/        # Configuración de la aplicación
src/main/resources/
└── db/migration/  # Migraciones Flyway
```

</details>

### Cómo ejecutarlo

Requisitos: Java 21 y Docker.

```sh
git clone https://github.com/Criminklurk/Pokedex.API.git
cd Pokedex.API
docker compose up -d        # PostgreSQL y MongoDB
./mvnw spring-boot:run      # Windows: mvnw.cmd spring-boot:run
```

Swagger queda en http://localhost:8080/api/swagger-ui.html. Pruebas y cobertura: `./mvnw clean verify`.

<p align="right"><a href="#español">↑ Arriba</a></p>

---

<a id="english"></a>

## English

### About

**CrimsonDex** is a Pokédex REST API: a Pokémon catalog with filters, trainer accounts with favorites, and an admin panel. Built for the *Software Development and Operations (DOSW)* course, 2026.

- **Paginated catalog** with name search and filters by region, type, generation, mega evolution and stat range.
- **Sign-up and login** with JWT.
- **Favorites** per trainer.
- **Admin**: create, edit and delete Pokémon, and list users.
- **Hexagonal architecture**: the core does not depend on Spring or the database.
- **Interactive docs** with Swagger (OpenAPI 3).
- **50 tests** with 80 % coverage (JaCoCo) and Checkstyle.
- **CI/CD**: GitHub Actions builds, tests and publishes the Docker image to GitHub Container Registry. Deployed on Render.

> The demo runs on Render's free plan: the first request can take up to a minute while the server wakes up.

### Screenshots

| Swagger | Metrics |
| --- | --- |
| ![Swagger](docs/images/swagger1.png) | ![Metrics](docs/images/metricas.png) |

<details>
<summary><b>Diagrams (context, components, classes, entities and use cases)</b></summary>

| Context | General components |
| --- | --- |
| ![Context](docs/images/contexto.svg) | ![General components](docs/images/componentes-generales.svg) |
| **Specific components** | **Classes** |
| ![Specific components](docs/images/componentes-especificos.svg) | ![Classes](docs/images/clases.svg) |
| **Entities** | **Coverage** |
| ![Entities](docs/images/entidad.svg) | ![Coverage](docs/images/cobertura.png) |
| **Use cases: trainer** | **Use cases: admin** |
| ![Trainer](docs/images/casos_uso_entrenador.png) | ![Admin](docs/images/casos_uso_administrador.png) |

</details>

### Stack

| Layer | Technology |
| --- | --- |
| API | Java 21 · Spring Boot 4.1 (Web, Validation, Security, Actuator) |
| Data | PostgreSQL 15 · Spring Data JPA · Flyway · MongoDB 7 (set up for view tracking) |
| Security | Spring Security · JWT (jjwt) |
| Mapping | MapStruct · Lombok |
| Docs | springdoc-openapi (Swagger UI) |
| Quality | JUnit · JaCoCo · Checkstyle |
| Infrastructure | Docker · Docker Compose · GitHub Actions · GHCR · Render |

### Architecture

```mermaid
flowchart LR
    C[Client] -->|HTTP + JWT| CT[Controllers<br/>controller/impl]
    CT --> SV[Services<br/>core/service]
    SV --> PT[Ports<br/>core/port]
    PT --> AD[Adapters<br/>persistence/adapter]
    AD --> PG[(PostgreSQL)]
    AD -.-> MG[(MongoDB)]
```

| Method | Route | Description |
| --- | --- | --- |
| `POST` | `/api/v1/auth/register` | Trainer sign-up |
| `POST` | `/api/v1/auth/login` | Login |
| `GET` | `/api/v1/pokemon` | List and filter Pokémon |
| `GET` | `/api/v1/pokemon/{id}` | Pokémon detail |
| `POST` / `PUT` / `DELETE` | `/api/v1/pokemon[/{id}]` | Catalog management (admin) |
| `GET` / `POST` / `DELETE` | `/api/v1/favorites[/{pokemonId}]` | Trainer favorites |
| `GET` | `/api/v1/admin/users` | User list (admin) |

<details>
<summary><b>Folder structure</b></summary>

```
src/main/java/com/pokedex/pokedex_api/
├── controller/    # API (interfaces + Swagger), implementations, DTOs, mappers
├── core/          # Model, ports, services and exceptions (no Spring)
├── persistence/   # Adapters, JPA entities and Mongo documents
├── security/      # JWT filter and service
└── config/        # Application config
src/main/resources/
└── db/migration/  # Flyway migrations
```

</details>

### Run locally

Requires Java 21 and Docker.

```sh
git clone https://github.com/Criminklurk/Pokedex.API.git
cd Pokedex.API
docker compose up -d        # PostgreSQL and MongoDB
./mvnw spring-boot:run      # Windows: mvnw.cmd spring-boot:run
```

Swagger is at http://localhost:8080/api/swagger-ui.html. Tests and coverage: `./mvnw clean verify`.

<p align="right"><a href="#english">↑ Top</a></p>
