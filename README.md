# TP6 – Colecciones (NetBeans Ant)

Proyecto de práctica para Programación II (Colecciones en Java). Incluye tres módulos con **menús interactivos**:

- **Stock** (`ar.edu.tup.tp6.stock`): gestión de productos con `ArrayList` y `enum`.
- **Biblioteca** (`ar.edu.tup.tp6.biblioteca`): libros, autores y consultas (usa `ArrayList` y `HashSet`).
- **Universidad** (`ar.edu.tup.tp6.universidad`): profesores ↔ cursos (relación bidireccional 1–N; usa `ArrayList` y `HashMap` para reporte).

> Versión sin acentos (ASCII) para evitar problemas de consola en Windows.

## Requisitos
- **NetBeans** (cualquier versión que soporte proyectos Java Ant).
- **JDK 17** (recomendado). Si usás JDK 8, avisá para generar una variante con `--release 8`.

## Estructura
```
TP6-Colecciones-NetBeans-Ant/
├── build.xml
├── nbproject/
├── src/
│   └── ar/edu/tup/tp6/
│       ├── Main.java
│       ├── MenuPrincipal.java
│       ├── util/
│       │   └── Input.java
│       ├── stock/
│       │   ├── CategoriaProducto.java
│       │   ├── Inventario.java
│       │   ├── MenuStock.java
│       │   └── Producto.java
│       ├── biblioteca/
│       │   ├── Autor.java
│       │   ├── Biblioteca.java
│       │   ├── Libro.java
│       │   └── MenuBiblioteca.java
│       └── universidad/
│           ├── Curso.java
│           ├── MenuUniversidad.java
│           ├── Profesor.java
│           └── Universidad.java
└── README.txt
```

## Cómo ejecutar
1. **Archivo → Abrir proyecto…** y seleccioná la carpeta del proyecto.
2. Asegurate que el **JDK** apuntado por NetBeans sea **17** (o el que uses).
3. Ejecutá con **F6**. El `Main` abre el **menú principal**.

## Menú principal
- **1) Stock** – ABM, búsquedas, filtros, totales.
- **2) Biblioteca** – ABM de libros, filtros por año, autores únicos.
- **3) Universidad** – ABM de profesores/cursos, asignación y reporte.
- **0) Salir**.

## Puntos clave técnicos
- **Colecciones**: `ArrayList`, `HashSet`, `HashMap`.
- **Enum** (Stock): `CategoriaProducto` con `descripcion`.
- **Composición** (Biblioteca): `Biblioteca` contiene `Libro`.
- **Asociación bidireccional** (Universidad): `Profesor` ↔ `Curso` (sincroniza `setProfesor`).
- **Utilidad de entrada**: `Input` (lee `int`, `double`, `String` validando).

## Ejemplos de uso
**Stock → Filtrar por categoria**
```
Categorias:
1) ALIMENTOS - Productos comestibles
2) ELECTRONICA - Dispositivos electronicos
3) ROPA - Prendas de vestir
4) HOGAR - Articulos para el hogar
Elija categoria (1-4): 1
Producto{id='P001', ...}
Producto{id='P005', ...}
```

**Biblioteca → Autores disponibles**
```
Julio Cortazar (Argentina)
Gabriel Garcia Marquez (Colombia)
Isabel Allende (Chile)
```

**Universidad → Reporte**
```
Reporte: cantidad de cursos por profesor
 - Ana Torres: 2
 - Luis Gomez: 1
 - Maria Lopez: 1
```

## Notas
- Se incluyeron **datos de ejemplo** en cada menú para probar rápidamente.
- La salida por consola se mantuvo **ASCII** para evitar problemas de encoding en Windows.
- Si necesitás **JDK 8**, puedo dejar el proyecto configurado con `--release 8`.

## Autor

- Matias Ariel Deluca
