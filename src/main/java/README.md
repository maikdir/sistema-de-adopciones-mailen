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

