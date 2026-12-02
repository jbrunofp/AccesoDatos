# MAPEO OBJETO RELACIONAL (ORM)
## INDICE
1. <span></span>Desfase objeto-relacional.
2. ORM.
3. Especificacion JPA.
4. Hibernate (Implementación JPA).
5. EntityManager y UNidad de Persistencia.
6. Entidades y Anotaciones.
7. Ciclo de vida de una entidad.
8. Operaciones CRUD (JPA).
9. Relaciones entre entidades.
10. Consultas JPQL y Criteria API.

## DESFASE OBJETO-RELACIONAL
Las BBDD Relacionales y la POO tienen diferente manera de manejar los datos. Mientras en las BBDD Relacionales usamos tablas (filas, columnas) y las relacionamos con claves foráneas, en POO trabajamos con clases, objetos, herencia, relaciones mediante referencias etc...

Estas diferencias causan un problema llamado **desfase objeto-relacional**, que hace que el programador tenga que gestionar y realizar manualmente las conversiones entre los diferentes modelos de tratar los datos.

Se puede resolver con herramientas de mapeo objeto-relacional.

[Volver al inicio](#indice)

## ORM
1. <span></span> Introducción.
2. Ventajas.
3. Desventajas.

[Volver al inicio](#indice)

### ¿ Que és ?
Un **ORM** (Object-Relational Mapping) es lo que nos permite relacionar los objetos de una app con las tablas de una BBDD Relacional, falicitándonos la persistencia de datos.

Permite realizar operaciones varias como:
* inserción
* eliminación
* actualización
* consultas

Las podemos hacer trabajando con objetos directamente, ya que es el ORM quién se encarga de hacer las operaciones SQL necesarias para que se lleven a cabo las operaciones.

[Volver al inicio de sección](#-que-és-)

### Ventajas
* menos código repetitivo: 