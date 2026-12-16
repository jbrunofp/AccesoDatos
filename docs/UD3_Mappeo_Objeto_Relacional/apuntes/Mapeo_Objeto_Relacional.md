# MAPEO OBJETO RELACIONAL (ORM)
## INDICE
1. <span></span>[Desfase objeto-relacional.](#desfase-objeto-relacional)
2. [ORM.](#orm)
3. [Especificacion JPA.](#jpa)
4. [Hibernate (Implementación JPA).](#hibernate)
5. EntityManager y Unidad de Persistencia. (11)
6. Entidades y Anotaciones. (29)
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
### ¿ Que és ?
Un **ORM** (Object-Relational Mapping) es lo que nos permite relacionar los objetos de una app con las tablas de una BBDD Relacional, falicitándonos la persistencia de datos.

Permite realizar operaciones varias como:
* inserción
* eliminación
* actualización
* consultas

Las podemos hacer trabajando con objetos directamente, ya que es el ORM quién se encarga de hacer las operaciones SQL necesarias para que se lleven a cabo las operaciones.

### Ventajas
* menos código repetitivo.
* fcilita la persistencia.
* mayor portabilidad.
* mayor seguridad. Reduce la inserción SQL.

### Desventajas
* rendimiento poco eficiente si se configura mal.
* curva de aprendizaje. Requiere saberse la documentaciómn técnica del ORM.
* menor control sobre SQL y algunas consultas complejas pueden requerir SQL nativo.
* dependencia de la herramienta, complicando la migración a otro ORM.

[Volver al inicio](#indice)

## JPA
### ¿ Qué es ?
**JPA** (Jakarta Persistence API) es una especificaión estándar de Java para gestionar la persistencia de objetos en BBDD Relacionales mediante un ORM.

Define como deben realizarse las operaciones de persistencia pero no las implementa, por lo que debemos usar un proveedor de persistencia como **Hibernate** o EclipseLink

**Proporciona**:
* anotaciones para mapear objetos a tablas.
* interfaces para gestionar las entidades y poder hacer operaciones sobre ellas.
* lenguajes y mecanismo de consulta como **JPQL** y Criteria API

Aunque el proveedor ORM siga trabajando internamente con JDBC, nosotros no tenemos porque usar sus clases para poder trabajar con los objetos.

### Proveedores y Unidades de Persistencia
**Proveedor de persistencia** : es la implementación concreta de JPA que se encarga de gestionar la persistencia de los objetos y ejecutar las operaciones sobre la BBDD.

**Unidad de Persistencia** : es el conjunto de configuraciones que indican cómo se gestionan las entidades y como se gestionan en la BBDD. [continuación &rArr;](#unidad-de-persistencia)

[Volver al inicio](#indice)

## HIBERNATE
### ¿ Qué es ?
Es un framework ORM para Java y uno de los principales proveedores de persistencia que implementan las especificaciones JPA.

**Principales funciones** :
* mapear clases y objetos a tbalas y registros de una BBDD.
* interpretar las anotaciones y operaciones definidas por JPA.
* generar y ejecutar las consultas
* gestionar el ciclo de vida de las entidades y detectar sus modificaciones.

**Características propias** :
* **HQL** (Hibernate Query Languaje): amplia las posibilidades de JPQL.
* caché avanzada. Mecanismo con caché de segundo nivel.
* gestión de esquemas. Herramientas que nos permiten gestionar y cambiar la estructura de la BBDD.

Podemos hacer las consultas tanto con SQL nativo, como con JPA o con HQL (versión mejorada de JPQL).

## Documentación
**Documentación Oficial** :
* **JPA**:  [Jakarta EE](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2)
* **Hibernate** (implementación): [especificaciones](https://hibernate.org/orm/documentation/7.1/)
* **Hibernate** (implementación ORM): [especificaciones](https://central.sonatype.com/artifact/org.hibernate.orm/hibernate-core)
  * Hibernate-core ya incluye la API de JPA.

**Dependencia** :
```xml
    <dependencies>
        <dependency>
            <groupId>org.hibernate.orm</groupId>
            <artifactId>hibernate-core</artifactId>
            <version>7.4.17.Final</version>
        </dependency>
    </dependencies>
```

[Volver al inicio](#indice)

## UNIDAD DE PERSISTENCIA
* se identifica mediante un nombre único, que se usará para iniciar JPA.
* define cómo y con qué proveedor JPA se conectará a la BBDD.

**Funciones principales** :
* indicar el proveedor de persistencia.
* definir la conexión a la BBDD (url, user, password...).
* registrar las clases de entidad que se van a gestionar.
* establecer el tipo de transacciones.
* configurar propiedades adicionales del proveedor.

La Unidad de Persistencia se configura mediante el archivo **persistence.xml**
Ubicación del persistence: **.\src\main\resources\META-INF\persistence.xml**

**Etiquetas principales** :
* **`<persistence>`**: elemento raíz.Espacio de nombres y versión del Jakarta Persistence. Puede teenr varias Unidades de Persistencia.

* **`<persistence-unit>`**: define