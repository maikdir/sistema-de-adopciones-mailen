Sistema de Gestión de Adopciones - Patitas Felices

Descripción

Este proyecto corresponde al trabajo final de la materia y permite gestionar el proceso de adopción de mascotas de una veterinaria.

El sistema fue desarrollado en Java utilizando el patrón MVC y persistencia en base de datos H2 mediante el patrón DAO.

Entre las funcionalidades implementadas se encuentran:

* Inicio de sesión de empleados.
* Registro de nuevas adopciones.
* Creación y búsqueda de adoptantes mediante DNI.
* Modificación de adopciones existentes.
* Eliminación de adopciones.
* Generación de tickets de adopción.
* Historial de adopciones.
* Persistencia de empleados, mascotas, adoptantes y adopciones.

Tecnologías utilizadas

* Java
* Maven
* Swing
* Base de datos H2
* JDBC

Patrones utilizados

* MVC
* DAO
* Singleton
* Factory Method
* State

Cómo ejecutar el proyecto

1. Clonar o descargar el proyecto.
2. Abrir el proyecto con IntelliJ IDEA.
3. Esperar a que Maven descargue las dependencias.
4. Ejecutar la clase `Main.java`.

Base de datos

CONEXIÓN A BASE DE DATOS H2

El sistema utiliza una base de datos H2 embebida. Al ejecutar la aplicación, se crea automáticamente un archivo "veterinaria.mv.db" en el home del usuario.

Para visualizar la base de datos:
1. Ejecutar la aplicación ( o correr el MAIN).
2. Abrir el navegador e ingresar a "http://localhost:8082".
3. En la consola de H2, usar los siguientes datos:
- Driver: "org.h2.Driver"
- URL: "jdbc:h2:./veterinariaDB"
- Usuario : "mai"
- Contraseña: "123"


Interfaz

La aplicación cuenta con interfaz gráfica desarrollada en Java Swing.

Permite:

* Registrar adopciones.
* Buscar adoptantes por DNI.
* Crear nuevos adoptantes.
* Editar adopciones.
* Eliminar adopciones.
* Visualizar el historial.
* Generar tickets de adopción.

## Capturas

Agregar aquí capturas de pantalla de:

* Menú principal.
* Registro de adopción.
* Historial de adopciones.
* Edición de adopciones.
* Ticket de adopción.



