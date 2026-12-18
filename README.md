# Sistema Bancario en Java

Aplicación de escritorio que simula la gestión de un banco, desarrollada en **Java con Swing**. Tiene dos tipos de usuario (empleado y cliente) y guarda los datos con **estructuras de datos implementadas desde cero**: un árbol AVL, una lista enlazada y una pila.

Es el proyecto final del curso **Algoritmos y Estructuras de Datos** de la carrera de Ingeniería de Sistemas e Informática (Universidad Tecnológica del Perú).

![Pantallas del sistema](docs/pantallas.png)

## Funcionalidades

**Empleado**
- Registrar clientes nuevos, con validación de DNI (8 dígitos) y de contraseña.
- Abrir cuentas de ahorros o corrientes, sin números de cuenta repetidos.
- Buscar un cliente por DNI y ver sus cuentas.
- Listar todos los clientes, ordenados por DNI.
- Dar de baja a un cliente; un cliente inactivo ya no puede iniciar sesión.

**Cliente**
- Ver sus cuentas, el saldo de cada una y el saldo total.
- Realizar depósitos y retiros, con control de saldo insuficiente.
- Consultar el historial de movimientos de cada cuenta.

## Estructuras de datos

| Estructura | Dónde se usa | Por qué |
|---|---|---|
| **Árbol AVL** | Clientes del banco, ordenados por DNI | Se balancea solo con rotaciones, así que buscar un cliente cuesta O(log n). El recorrido inorden devuelve los clientes ya ordenados. |
| **Lista enlazada** | Cuentas de cada cliente | Un cliente puede tener cualquier cantidad de cuentas, y se agregan sin tamaño fijo. |
| **Pila (LIFO)** | Historial de transacciones de cada cuenta | El último movimiento queda en la cima, así que el historial se muestra del más reciente al más antiguo. |

## Arquitectura

El proyecto está organizado en capas. La interfaz solo se comunica con la clase `Banco`, que funciona como fachada de toda la lógica.

```
igu            → Pantallas (Swing): login, menús y formularios
 └─ logica
     ├─ servicio     → Banco: punto de entrada de todas las operaciones
     ├─ modelo       → Persona, Cliente, Empleado, Cuenta, Transaccion, Deposito, Retiro
     ├─ estructuras  → ArbolAVL, ListaEnlazada, PilaTransacciones y sus nodos
     └─ seguridad    → Usuario, UsuarioCliente, UsuarioEmpleado
persistencia   → (pendiente) guardado de datos
```

Conceptos de POO aplicados: herencia (`Persona` → `Cliente` / `Empleado`), clases abstractas (`Transaccion`, `Usuario`), polimorfismo (`procesar()`, `obtenerRol()`) y encapsulamiento.

## Tecnologías

- Java 17 o superior
- Swing (interfaz gráfica)
- Maven

## Cómo ejecutarlo

**Con NetBeans**
1. Clonar el repositorio o descargarlo como ZIP.
2. *File → Open Project* y seleccionar la carpeta del proyecto.
3. Ejecutar con **F6**.

**Desde la terminal**
```bash
git clone https://github.com/Thwfrosty/SistemaBancario.git
cd SistemaBancario
mvn compile exec:java
```

**Usuario de prueba**

| Rol | Usuario | Contraseña |
|---|---|---|
| Empleado | `admin` | `1234` |

Los clientes inician sesión con su DNI y la contraseña que se les asignó al registrarlos.

## Próximas mejoras

- Guardar los datos en una base de datos (por ahora se pierden al cerrar el programa).
- Guardar las contraseñas con hash en lugar de texto plano.
- Transferencias entre cuentas.

## Autor

**Jhomar Gabriel Saavedra Alva**: estudiante de Ingeniería de Sistemas e Informática.
GitHub: [@Thwfrosty](https://github.com/Thwfrosty)
