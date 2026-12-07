# MathSolver — Geometry Library in Java

A small, cleanly structured Java library for geometric shapes. It separates models, interfaces and exceptions into their own packages, and validates every dimension before it is used.

## What it does

- **Circle**: radius, area, circumference
- **Rectangle**: length, width, area, perimeter, diagonal
- Every shape validates its dimensions and throws `InvalidDimensionException` for invalid values (for example a zero or negative radius)
- `App.java` is a demo that builds a circle and a rectangle and prints their properties

## Design

| Package | Contents |
|---|---|
| `geometry.models` | `Shape` (abstract base class), `Circle`, `Rectangle` |
| `geometry.interfaces` | `TwoDimensionalShape` (area, perimeter) and `ThreeDimensionalShape` (volume, surface area), ready for 3D shapes |
| `geometry.exceptions` | `InvalidDimensionException` |

## Run

Requires JDK 11 or newer.

```bash
javac -d bin $(find src -name "*.java")
java -cp bin App
```

On Windows (PowerShell):

```powershell
javac -d bin (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp bin App
```

Or open the folder in VS Code with the Java extension and press **Run** on `App.java`.

## Structure

```
src/
├── App.java
└── geometry/
    ├── exceptions/InvalidDimensionException.java
    ├── interfaces/TwoDimensionalShape.java
    ├── interfaces/ThreeDimensionalShape.java
    └── models/Shape.java, Circle.java, Rectangle.java
```
