# 📚 Módulo de Gestión de Multas – Sistema de Biblioteca

## 📌 Descripción

Este proyecto implementa un **módulo de gestión de multas** para un sistema de biblioteca.  
Permite registrar, visualizar, editar y eliminar multas asociadas a los lectores.

El módulo fue desarrollado utilizando **Spring Boot**, aplicando el patrón de arquitectura **MVC (Modelo - Vista - Controlador)** y utilizando **Thymeleaf** para las vistas.

El sistema permite administrar las multas generadas cuando un lector incumple con la devolución de libros dentro del plazo establecido.

---

# 🧩 Arquitectura del Proyecto

El sistema sigue el patrón **MVC**:

- **Model**
  Representa la entidad Multa y sus atributos.

- **Controller**
  Gestiona las solicitudes HTTP y coordina la lógica del sistema.

- **Repository**
  Maneja el acceso a la base de datos utilizando **Spring Data JPA**.

- **Service**
  Contiene la lógica de negocio.

- **View**
  Interfaces desarrolladas con **Thymeleaf + Bootstrap**.

---

# ⚙️ Tecnologías Utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Thymeleaf
- Lombok
- Bootstrap 5
- MySQL
- Maven

---

# 🗂️ Estructura del Proyecto
modulo-multas
│
├── controller
│ └── MultaController.java
│
├── model
│ └── Multa.java
│
├── repository
│ └── MultaRepository.java
│
├── service
│ └── MultaService.java
│
├── templates
│ ├── multas.html
│ └── for-multa.html
│
└── resources
└── application.properties
---

# 📋 Funcionalidades del Módulo

El sistema permite realizar las siguientes operaciones:

### 📌 Registrar Multa
Permite registrar una nueva multa indicando:

- Lector
- Monto
- Motivo
- Estado
- Fecha

---

### 📌 Listar Multas
Permite visualizar todas las multas registradas en el sistema.

---

### 📌 Editar Multa
Permite modificar la información de una multa existente.

---

### 📌 Eliminar Multa
Permite eliminar una multa del sistema.

---

# 🗃️ Modelo de Datos

Entidad principal:

**Multa**

Atributos:

- id
- lector
- monto
- motivo
- estado
- fecha

---

# 🖥️ Interfaces del Sistema

El módulo incluye las siguientes vistas:

### 📄 Lista de Multas

Permite visualizar todas las multas registradas.

Incluye opciones para:

- Editar
- Eliminar
- Registrar nueva multa

---

### 📝 Formulario de Multa

Permite:

- Registrar una nueva multa
- Editar una multa existente

Desarrollado utilizando **Bootstrap para mejorar la interfaz**.

---

# 🚀 Cómo Ejecutar el Proyecto

### 1️⃣ Clonar el repositorio
---

### 2️⃣ Configurar la base de datos

Crear la base de datos en MySQL:
CREATE DATABASE tarea2;

### 3️⃣ Configurar `application.properties`

---

### 4️⃣ Ejecutar la aplicación

Desde el IDE ejecutar:
---

### 5️⃣ Abrir el navegador
http://localhost:8080/multas
---

# 📊 UML Utilizado

Durante el desarrollo se utilizaron diagramas UML:

- **Diagrama de clases**
- **Diagrama de secuencia**
- **Arquitectura MVC**

Los diagramas fueron elaborados utilizando:

- Modelio
- Lucidchart

---

# 👨‍💻 Autor

Luis Pozo Gómez

Desarrollador de Sistemas de Información