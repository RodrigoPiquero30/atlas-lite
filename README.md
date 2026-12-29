# AtlasLite

Aplicación móvil Android para la exploración, comparación y aprendizaje sobre países mediante un modo quiz interactivo, desarrollada bajo una arquitectura **MVVM** con patrón **Repository**. Desarrollada para la asignatura **Programación de Sistemas Móviles (PSM)** — Universidad de Valladolid.

## Funcionalidades principales

- **Exploración y detalle:** Listado de países con consumo de API REST externa (`CountryAPIService`) y vista detallada de cada país (`DetailScreen`).
- **Comparador de países:** Pantalla dedicada para comparar información entre distintos países (`CompareScreen`).
- **Gestión de favoritos:** Guardado y consulta de países favoritos mediante su propio estado (`FavoritesViewModel`).
- **Modo Quiz interactivo:** Juego de preguntas sobre países con gestión de estado y lógica independiente (`QuizScreen`, `QuizViewModel`).
- **Arquitectura estructurada:** Separación clara en capas `model/` (`data`, `networkservice`, `repository`), `view/` (`screens`, `navigation`, `theme`) y `viewmodel/` con fábrica de ViewModels (`AppViewModelFactory`).

## Stack tecnológico

- **Lenguaje:** Kotlin
- **Plataforma:** Android
- **UI:** Jetpack Compose y Material Design (`Theme`, `Color`, `Type`)
- **Arquitectura:** MVVM + Repository Pattern

## Estructura del repositorio

- `app/src/main/java/es/uva/inf5g/psm/atlaslite/model/` — Modelos de datos (`Country.kt`), servicio de red (`CountryAPIService.kt`) y repositorio (`CountryRepository.kt`)
- `app/src/main/java/es/uva/inf5g/psm/atlaslite/view/` — Pantallas (`ExploreScreen`, `DetailScreen`, `CompareScreen`, `FavoritesScreen`, `QuizScreen`), navegación (`routes.kt`) y tema
- `app/src/main/java/es/uva/inf5g/psm/atlaslite/viewmodel/` — Gestión de estado de la API, favoritos y quiz
- `app/build.gradle.kts` — Configuración y dependencias del proyecto

---

## Arranque rápido

- Nota: por seguridad, el archivo app/google-services.json no se incluye en el repositorio. Para compilar el proyecto en Android Studio, añade tu propio google-services.json de Firebase dentro de la carpeta app/.

### 1. Requisitos previos

- **Android Studio** instalado.
- Emulador de Android o dispositivo físico con depuración USB activada.

### 2. Ejecución

1. Abre la carpeta del proyecto en **Android Studio**.
2. Espera a que **Gradle** sincronice las dependencias.
3. Pulsa **Run** (`▶`) para compilar e instalar la aplicación en el emulador o dispositivo.

---

## Autor

**Rodrigo Piquero Esteban**
- GitHub: [RodrigoPiquero30](https://github.com/RodrigoPiquero30)
- LinkedIn: [rodrigo-piquero-esteban](https://www.linkedin.com/in/rodrigo-piquero-esteban)
