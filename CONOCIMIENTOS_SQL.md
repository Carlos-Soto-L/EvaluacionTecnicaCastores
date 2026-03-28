[← Volver al README](README.md)

# 1. CONOCIMIENTOS SQL

## 1.1) Funcionamiento general de JOIN

Esta sentencia se utiliza para combinar registros de dos o más tablas en una sola consulta, estas deben tener columnas en común, las cuales normalmente son llaves primarias y foráneas.

## 1.2) Tipos de JOIN

- **INNER JOIN:** Retorna solo la información que tienen coincidencias en ambas tablas de acuerdo con la condición de unión.
- **LEFT JOIN (LEFT OUTER JOIN):** Devuelve todas las filas de la tabla izquierda y las coincidencias de la derecha. Si no hay coincidencia, los campos de la tabla derecha aparecen como NULL.
- **RIGHT JOIN (RIGHT OUTER JOIN):** Lo opuesto a LEFT JOIN: devuelve todas las filas de la tabla derecha y las coincidencias de la izquierda.
- **FULL OUTER JOIN:** Devuelve todas las filas de ambas tablas, poniendo NULL donde no haya coincidencia en cualquiera de los dos lados.
- **CROSS JOIN:** Combina cada fila de una tabla con todas las filas de la otra, sin necesidad de una condición ON.

## 1.3) Funcionamiento de TRIGGER

Un TRIGGER es un bloque de código SQL que se ejecuta automáticamente cuando ocurre un evento específico en una tabla (INSERT, UPDATE o DELETE). Su propósito es automatizar acciones como validar datos antes de insertarlos, mantener auditoría de cambios, actualizar tablas relacionadas automáticamente, o aplicar reglas de negocio sin depender de la aplicación.

## 1.4) ¿Qué es un STORED PROCEDURE?

Un Stored Procedure es un conjunto de instrucciones SQL almacenadas en el servidor de base de datos que se pueden ejecutar con una sola llamada. Sirve para encapsular lógica de negocio reutilizable, mejorar el rendimiento (se compila una vez), centralizar operaciones complejas y controlar el acceso a los datos.

---

## Consultas

### 1.5) Traer todos los productos que tengan una venta

```sql
SELECT DISTINCT p.idProducto, p.nombre, p.precio
FROM productos p
INNER JOIN ventas v ON p.idProducto = v.idProducto;
```

### 1.6) Traer todos los productos que tengan ventas y la cantidad total de productos vendidos

```sql
SELECT p.idProducto, p.nombre, SUM(v.cantidad) AS totalVendido
FROM productos p
INNER JOIN ventas v ON p.idProducto = v.idProducto
GROUP BY p.idProducto, p.nombre;
```

### 1.7) Traer todos los productos (independientemente de si tienen ventas o no) y la suma total ($) vendida por producto

```sql
SELECT p.idProducto, p.nombre, p.precio,
       COALESCE(SUM(v.cantidad), 0) AS totalVendido,
       COALESCE(SUM(v.cantidad * p.precio), 0) AS sumaTotal
FROM productos p
LEFT JOIN ventas v ON p.idProducto = v.idProducto
GROUP BY p.idProducto, p.nombre, p.precio;
```
