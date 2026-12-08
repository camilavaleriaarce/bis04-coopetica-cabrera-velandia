# Sistema de gestión CoopeTica R.L.

**Curso:** BIS04 - Programación II · Universidad Latina de Costa Rica · C3-2026

## Integrantes
- Camila Valeria Cabrera Arce - 2026012138419
- Fabiola Valentina Velandia Badilla - 2026012133440

## Descripción
Sistema de escritorio en Java Swing para la cooperativa CoopeTica R.L. Centraliza sucursales, asociados, aportes, cuentas de ahorro y corrientes, préstamos con cuotas mensuales generadas automáticamente y reportes. La información se guarda en archivos de texto dentro de la carpeta `datos/` y se recupera al abrir el programa.

## Requisitos
- JDK 26
- Apache NetBeans 31 (o una versión reciente compatible con JDK 26)
- Git, para clonar el repositorio

## Cómo ejecutarlo
1. Clonar el repositorio:
   ```
   git clone https://github.com/camilavaleriaarce/bis04-coopetica-cabrera-velandia.git
   ```
2. Abrir NetBeans y elegir **File → Open Project**. Seleccionar la carpeta `bis04-coopetica-cabrera-velandia` y presionar **Open Project**.
3. Compilar con **Clean and Build** (Shift + F11).
4. Ejecutar con **Run** (F6). Se abre la ventana principal con el menú de 8 módulos.
5. (Opcional) Para empezar con datos de prueba, copiar los archivos de `datos/ejemplo/` a `datos/` antes de ejecutar.
6. Para correr las pruebas unitarias: clic derecho en el proyecto → **Test** (Alt + F6).

## Estado del proyecto
| Módulo | Responsable | Estado |
|---|---|---|
| Sucursales | Camila | Completo |
| Asociados | Camila | Completo |
| Aportes | Camila | Completo |
| Guardado de datos (archivos de texto) | Camila y Fabiola | Completo para sucursales y asociados; cuentas y préstamos: en proceso |
| Cuentas | Fabiola | En proceso |
| Préstamos | Fabiola | En proceso |
| Cuotas | Fabiola | En proceso |
| Reportes | Fabiola | En proceso |

Pruebas unitarias: 3 pruebas JUnit de asociados y aportes, todas pasan.

## Documentación
- `docs/manual-usuario.pdf`
- `docs/manual-tecnico.pdf`
- `docs/modelo.puml` (diagrama de clases)
