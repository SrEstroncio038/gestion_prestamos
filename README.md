# Gestión de préstamos

Aplicación Java de consola para gestionar el préstamo de material de un centro educativo
(portátiles, proyectores, cables...). Permite registrar material con su stock y prestarlo a un
solicitante durante un número de días. Al prestar se descuenta una unidad del stock y se calcula la
fecha límite de devolución. No se puede prestar material inexistente ni sin stock.

## Tecnologías
- Java 25 y Maven
- MySQL Connector/J (acceso real a MySQL)
- JUnit 5 (pruebas)
- GitHub Actions (integración continua)

## Requisitos
- Maven 3.9+
- Servidor MySQL con la base de datos `gestion_prestamos`

## Base de datos
```sql
CREATE DATABASE gestion_prestamos;
USE gestion_prestamos;

CREATE TABLE material (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL UNIQUE,
  stock INT NOT NULL
);

CREATE TABLE prestamo (
  id INT AUTO_INCREMENT PRIMARY KEY,
  material_id INT NOT NULL,
  solicitante VARCHAR(100) NOT NULL,
  fecha_prestamo DATE NOT NULL,
  fecha_limite DATE NOT NULL,
  fecha_devolucion DATE NULL,
  FOREIGN KEY (material_id) REFERENCES material(id)
);
```

## Compilar, probar y empaquetar
```bash
mvn clean package
```
Ejecuta las pruebas y genera el fat JAR `target/gestor-prestamos.jar`.

## Ejecutar
```bash
java -jar target/gestor-prestamos.jar
```