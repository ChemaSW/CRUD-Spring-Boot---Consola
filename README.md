# 🏋️ Zona Fit - Sistema de Gestión de Gimnasio

Sistema CRUD por consola para la gestión de clientes de un gimnasio, desarrollado con Spring Boot y MySQL.

## 📋 Descripción

Aplicación de consola que permite administrar los clientes de un gimnasio mediante operaciones CRUD (Crear, Leer, Actualizar, Eliminar). Desarrollada como parte del aprendizaje de Spring Boot y JPA.

## ✨ Características

- ✅ Listar todos los clientes
- ✅ Buscar cliente por ID
- ✅ Agregar nuevos clientes
- ✅ Modificar información de clientes
- ✅ Eliminar clientes
- ✅ Persistencia de datos con MySQL
- ✅ Interfaz por consola interactiva

## 🛠️ Tecnologías

- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- MySQL
- Maven

## 🚀 Instalación

1. Clona el repositorio:
```bash
git clone https://github.com/ChemaSW/zona-fit.git
cd zona-fit
```

2. Configura la base de datos MySQL en `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/zona_fit_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

3. Ejecuta el proyecto:
```bash
mvn spring-boot:run
```

## 📖 Uso

Al ejecutar la aplicación, verás un menú con las siguientes opciones:
```
*** Zona Fit (GYM) ***
1. Listar Clientes
2. Buscar Cliente
3. Agregar Cliente
4. Modificar Cliente
5. Eliminar Cliente
6. Salir
Elige una opción:
```

## 📂 Estructura del Proyecto
```
zona_fit/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── gm/zona_fit/
│   │   │       ├── modelo/
│   │   │       ├── repositorio/
│   │   │       ├── servicio/
│   │   │       └── ZonaFitApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## 👨‍💻 Autor

**ChemaSW**
- GitHub: [@ChemaSW](https://github.com/ChemaSW)

## 📝 Licencia

Este proyecto fue creado con fines educativos.

---

⭐ Si te gustó este proyecto, dale una estrella en GitHub!
