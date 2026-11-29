# Kivank  - Banca Digital

**Kivank** es una aplicación móvil de banca digital desarrollada en Android con **Jetpack Compose** y **Kotlin**. La aplicación permite a los usuarios gestionar sus finanzas personales de manera segura y eficiente, incluyendo transacciones, ahorros y perfil de usuario.

## Características Principales

*   **Autenticación:** Registro e inicio de sesión con número de documento.
*   **Home:** Visualización de saldo, tipo de cuenta e historial de movimientos en tiempo real.
*   **Gestión de Dinero:** Funcionalidades de Depósito y Retiro con validaciones.
*   **Transferencias:** Envío de dinero entre cuentas con transacciones atómicas (seguras).
*   **Cajas de Ahorro:** Creación de metas de ahorro con barra de progreso y abonos personalizados.
*   **Perfil:** Visualización de los datos personales del usuario.
*   **Seguridad UI:** Opción para ocultar/mostrar el saldo y confirmación antes de cerrar sesión.
*   **Historial:** Registro detallado de transacciones con fecha, hora y formato de moneda local.

## Tecnologías y Arquitectura

*   **Lenguaje:** Kotlin
*   **UI Toolkit:** Jetpack Compose (Material Design 3)
*   **Arquitectura:** Clean Architecture + MVVM (Model-View-ViewModel)
*   **Base de Datos:** Cloud Firestore (Firebase)
*   **Navegación:** Compose Navigation
*   **Manejo de Estado:** `mutableStateOf`

### Estructura del Proyecto
El proyecto sigue los principios de **Clean Architecture**, dividiéndose en capas:
*   `domain`: Modelos de datos (`User`, `Account`, `Transaction`, `SavingsBox`), interfaces de repositorios y casos de uso.
*   `data`: Implementaciones de repositorios, DataSources (conexión directa con Firestore) y modelos locales.
*   `presentation`: Vistas (Composables), ViewModels, componentes reutilizables y navegación.

##  Configuración del Proyecto

Para ejecutar este proyecto localmente, sigue estos pasos:

1. Clona el repositorio.
2. Abre el proyecto en **Android Studio**.
3. **Configuración de Firebase:**
   * Ve a la [consola de Firebase](https://console.firebase.google.com/).
   * Crea un nuevo proyecto.
   * Agrega una aplicación Android con el paquete `com.example.kivank`.
   * Descarga el archivo `google-services.json` y colócalo en la carpeta `app/` del proyecto.
   * En la consola, habilita **Firestore Database** y configura las reglas en "Modo de prueba".
4. Sincroniza Gradle y ejecuta la aplicación.

##  Nota sobre Seguridad
Las contraseñas se almacenan como texto plano en esta versión del proyecto con fines académicos. En un entorno de producción real, se debe implementar **Firebase Authentication** para garantizar la seguridad de las credenciales de los usuarios.

##  Autor(es)
*   [Tu Nombre / Tu Grupo]

##  Licencia
Este proyecto es de uso académico.
