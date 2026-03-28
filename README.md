# Sistema de Gestión de Inventario

Evaluación Técnica de Programación — Grupo Castores

---

## Tabla de contenido

- [Conocimientos SQL](#conocimientos-sql)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Diagrama relacional de base de datos](#diagrama-relacional-de-base-de-datos)
- [Estructura del repositorio](#estructura-del-repositorio)
- [Requisitos previos](#requisitos-previos)
- [Video demostrativo](#video-demostrativo)
- [Pasos para correr la aplicación](#pasos-para-correr-la-aplicación)
  - [1. Base de datos](#1-base-de-datos)
  - [2. Backend](#2-backend)
  - [3. Frontend](#3-frontend)

---

## Conocimientos SQL

Las respuestas al cuestionario de conocimientos SQL (sección 1 de la evaluación) se encuentran en el archivo:

[CONOCIMIENTOS_SQL.md](CONOCIMIENTOS_SQL.md)

---

## Tecnologías utilizadas

### Backend
| Elemento | Detalle |
|---|---|
| **IDE** | IntelliJ IDEA |
| **Lenguaje** | Java 21 |
| **Framework** | Spring Boot 4.0.5 |
| **Seguridad** | Spring Security + JWT (jjwt 0.12.6) |
| **Gestor de dependencias** | Maven |

### Frontend
| Elemento | Detalle |
|---|---|
| **IDE** | Visual Studio Code |
| **Framework** | Angular 21.2 |
| **Lenguaje** | TypeScript |
| **Gestor de paquetes** | npm |

### Base de datos
| Elemento | Detalle |
|---|---|
| **DBMS** | MySQL 8.0 |

---

## Diagrama relacional de base de datos

![Diagrama relacional](DIAGRAM/Diagrama_relacional.jpeg)

---

## Estructura del repositorio

```
├── BACKEND/
│   └── gestion.inventario/       # API REST Spring Boot
├── FRONTEND/
│   └── gestion-inventario/       # Aplicación Angular
├── SCRIPTS/
│   └── script_batabase.sql       # Script de creación de base de datos
├── DIAGRAM/
│   └── Diagrama_relacional.jpeg  # Diagrama relacional de BD
├── CONOCIMIENTOS_SQL.md          # Respuestas al cuestionario SQL
└── README.md
```

---

## Requisitos previos

- Java 21 instalado
- Maven instalado
- Node.js 18+ y npm instalados
- MySQL 8.0 instalado y en ejecución
- Angular CLI instalado (`npm install -g @angular/cli`)

---

## Video demostrativo

[Ver video demostrativo en Google Drive](https://drive.google.com/file/d/1v4L7CzTHXF4JZHohFXrJEyrV2APghJF0/view?usp=sharing)

---

## Pasos para correr la aplicación

### 1. Base de datos

1. Abrir MySQL y ejecutar el script de creación:

```sql
SOURCE SCRIPTS/script_batabase.sql;
```

2. Verificar que la base de datos y las tablas se crearon correctamente.

### 2. Backend

1. Abrir la carpeta `BACKEND/gestion.inventario` en IntelliJ IDEA.

2. Configurar las credenciales de la base de datos en el archivo:
   ```
   src/main/resources/application.properties
   ```
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/db_inventario_cdsl?useSSL=false&serverTimezone=UTC
   spring.datasource.username=TU_USUARIO
   spring.datasource.password=TU_CONTRASEÑA
   ```

3. Ejecutar la aplicación con Maven:
   ```bash
   mvn spring-boot:run
   ```

4. La API quedará disponible en: `http://localhost:8080`

5. La documentación interactiva de la API (OpenAPI / Swagger UI) estará disponible en:
   `http://localhost:8080/swagger-ui/index.html`

### 3. Frontend

1. Abrir la carpeta `FRONTEND/gestion-inventario` en Visual Studio Code.

2. Instalar las dependencias:
   ```bash
   npm install
   ```

3. Verificar que la URL del backend esté configurada correctamente en:
   ```
   src/environments/environment.ts
   ```
   ```typescript
   export const environment = {
     production: false,
     apiUrl: 'http://localhost:8080'
   };
   ```

4. Iniciar la aplicación:
   ```bash
   ng serve
   ```

5. Abrir el navegador en: `http://localhost:4200`

6. Usar las siguientes credenciales para iniciar sesión:

   | Rol | Correo | Contraseña |
   |---|---|---|
   | Administrador | admin@castores.com | Admin123! |
   | Almacenista | almacen@castores.com | Almacenista123! |
