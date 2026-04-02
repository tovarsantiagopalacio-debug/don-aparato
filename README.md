# Don Aparato — Sistema de Ventas con Descuentos

Aplicación de escritorio en Java que implementa el patrón **MVC (Modelo-Vista-Controlador)** para gestionar ventas con descuentos diferenciados según el tipo de cliente.

## Descripción

Don Aparato es un sistema CRUD completo que permite registrar, consultar, actualizar y eliminar ventas. Aplica descuentos automáticos según la categoría del cliente y persiste los datos en una base de datos MySQL.

## Características

- CRUD completo de ventas (Registrar, Consultar, Actualizar, Eliminar)
- Cálculo automático de descuentos por tipo de cliente (A, B, C)
- Listado de ventas en tabla interactiva
- Interfaz gráfica con Java Swing
- Conexión a MySQL vía JDBC

## Arquitectura MVC

```
src/
├── Principal.java                  # Punto de entrada
├── controlador/
│   ├── Coordinador.java            # Orquesta modelo y vistas
│   └── Relaciones.java             # Inyección de dependencias
├── modelo/
│   ├── Procesos.java               # Lógica de negocio (cálculo de descuentos)
│   ├── conexion/
│   │   └── ConexionBD.java         # Conexión JDBC a MySQL
│   └── dao/
│       └── VentaDAO.java           # Acceso a datos (CRUD)
│   └── dto/
│       └── VentaDTO.java           # Objeto de transferencia de datos
└── vista/
    ├── VentanaPrincipal.java       # Menú principal
    ├── VentanaRegistro.java        # Formulario de registro
    ├── VentanaConsultar.java       # Búsqueda por ID
    ├── VentanaActualizar.java      # Edición de ventas
    └── VentanaLista.java           # Tabla con todos los registros
```

## Tecnologías

| Tecnología | Versión |
|---|---|
| Java | 8+ |
| MySQL | 8.x |
| MySQL Connector/J | 8.4.0 |
| IDE recomendado | Eclipse |

## Requisitos previos

- Java JDK 8 o superior instalado
- MySQL Server corriendo en `localhost:3306`
- Eclipse IDE (u otro IDE Java con soporte de Build Path)

## Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/tovarsantiagopalacio-debug/don-aparato.git
cd don-aparato
```

### 2. Crear la base de datos

Ejecutar el script SQL incluido en el proyecto:

```bash
mysql -u root -p < sql/don_aparato.sql
```

O desde MySQL Workbench, abrir y ejecutar `sql/don_aparato.sql`.

### 3. Configurar la conexión

Si tu MySQL usa usuario o contraseña distinta, editar `src/modelo/conexion/ConexionBD.java`:

```java
private final String usuario  = "root";   // tu usuario
private final String password = "";       // tu contraseña
```

### 4. Agregar el conector JDBC al Build Path (Eclipse)

1. Clic derecho en el proyecto → **Build Path → Configure Build Path**
2. Pestaña **Libraries → Add External JARs**
3. Seleccionar `lib/mysql-connector-j-8.4.0.jar`
4. Aplicar y cerrar

### 5. Ejecutar

Correr `Principal.java` como aplicación Java.

## Estructura de la base de datos

```sql
CREATE TABLE venta (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    apellido       VARCHAR(100) NOT NULL,
    edad           INT NOT NULL,
    telefono       VARCHAR(20) NOT NULL,
    tipo           CHAR(1),           -- A, B, C o NULL = sin tipo
    producto       VARCHAR(150) NOT NULL,
    valor_unitario DOUBLE NOT NULL,
    cantidad       INT NOT NULL,
    descuento      DOUBLE NOT NULL DEFAULT 0,
    total_final    DOUBLE NOT NULL
);
```

## Lógica de descuentos

| Tipo de cliente | Descuento |
|---|---|
| A | Mayor descuento |
| B | Descuento intermedio |
| C | Descuento menor |
| Sin tipo | Sin descuento |

El cálculo se realiza en `modelo/Procesos.java` antes de persistir cada venta.

## Instructor

**Cristian David Henao Hoyos** — SENA ADSO
