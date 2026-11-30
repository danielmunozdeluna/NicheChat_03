# Prototipo de Interfaz 

Prototipo de interfaz en **Kotlin** y **Jetpack Compose**. Incluye navegación entre pantallas, tarjetas resumidas en el menú principal, cabecera de usuario personal y búsqueda/filtrado dinámico sobre listas de usuarios y grupos.

---

## Cómo funciona la aplicación
- **Inicio (`PantallaInicio`):** muestra la cabecera del usuario (`TarjetaUsuarioPersonal`) y dos tarjetas (`TarjetaUsuarios` y `TarjetaGrupos`) para entrar a los listados.
- **Navegación (`NavegacionPrincipal`):** gestiona el paso entre el inicio y las pantallas de detalle de usuarios y grupos con `NavHost` y `popBackStack()`.
- **Listados y búsqueda (`PantallaDetalleUsu`, `PantallaDetalleGrup` y `Buscador`):** muestran los elementos en una `LazyColumn` y filtran en tiempo real por `nombre` (mediante `I_ElementoBuscable` y `TextFieldState`) al escribir o elegir una sugerencia.
---

## Estructura del proyecto

La organización bajo `com.example.nichechat_03` es la siguiente:

```text
com.example.nichechat_03/
├── MainActivity.kt                  # Actividad principal y tema de la aplicación
├── Buscador/
│   └── Buscador.kt                  # Componente genérico con SearchBar y TextFieldState
├── Detalles/
│   ├── PantallaDetalleGrup.kt       # Listado filtrable de grupos y botón de volver
│   └── PantallaDetalleUsu.kt        # Listado filtrable de usuarios y botón de volver
├── Informacion/
│   ├── InfoGrup.kt                  # Modelo de datos de grupo (implementa I_ElementoBuscable)
│   ├── InfoTarjetaGrup.kt           # Datos resumen para la tarjeta de grupos
│   ├── InfoTarjetaUsu.kt            # Datos resumen para la tarjeta de usuarios
│   └── InfoUsu.kt                   # Modelo de datos de usuario (implementa I_ElementoBuscable)
├── Inicio/
│   └── PantallaInicio.kt            # Pantalla principal con perfil y tarjetas de acceso
├── Interfaces/
│   └── I_ElementoBuscable.kt        # Interfaz común para elementos filtrables por nombre
└── Tarjetas/
    ├── NavegacionPrincipal.kt       # Grafo de navegación (NavHost) y datos de prueba
    ├── TarjetaGrupos.kt             # Card de acceso a grupos
    ├── TarjetaUsuarioPersonal.kt    # Cabecera de usuario personal y configuración
    └── TarjetaUsuarios.kt           # Card de acceso a usuarios

