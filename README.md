# Rick & Morty Explorer

App Android nativa en **Kotlin + Jetpack Compose** que consume la [API de Rick and Morty](https://rickandmortyapi.com/) y muestra el listado de personajes con scroll infinito.

## Lo implementado

- Listado de personajes con **nombre, especie, estado (indicador de color) y foto**.
- **Scroll infinito** con Paging 3: las páginas se piden a la API conforme el usuario baja.
- Estados de **carga**, **error con reintento** y carga de la siguiente página.
- **Cuadrícula adaptable**: 2 columnas en vertical y más en horizontal o tablet. Los datos sobreviven a la rotación gracias al ViewModel.
- Manejo del **404** de la API como lista vacía (la API responde 404 cuando no hay resultados).

## Arquitectura

**Clean Architecture + MVVM**, con inyección de dependencias con **Hilt**.

```
ui      → CharactersScreen (Compose) observa → CharactersViewModel
domain  → GetCharactersUseCase → CharacterRepository (interfaz) + modelo Character
data    → CharacterRepositoryImpl → CharacterPagingSource → RickAndMortyApi (Retrofit)
di      → NetworkModule (@Provides) · RepositoryModule (@Binds)
```

- **domain** no depende de Android ni de Retrofit: define *qué* necesita la app.
- **data** implementa los contratos del dominio: define *de dónde* salen los datos.
- **ui** solo dibuja el estado que expone el ViewModel.
- Los **DTOs** reflejan el JSON de la API y un **mapper** los convierte en modelos de dominio.

**Stack:** Kotlin · Jetpack Compose (Material 3) · Hilt · Retrofit + Gson · OkHttp · Paging 3 · Coil · Coroutines/Flow

## Cómo ejecutar

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/osoriopalma/RickAndMortyExplorer.git
   ```
2. Abrir la carpeta en **Android Studio** y esperar a que termine el *Gradle Sync*.
3. Ejecutar en un emulador o dispositivo con **Android 8.0 (API 26)** o superior y conexión a internet.

## Pendientes y cómo los implementaría

Por tiempo prioricé una base sólida y bien estructurada. Lo que falta encaja en la misma arquitectura:

| Funcionalidad | Cómo la implementaría |
|---|---|
| Login y registro local | Tabla de usuarios en **Room** con contraseña hasheada (PBKDF2 + sal), validaciones en casos de uso (`LoginUseCase`, `RegisterUseCase`) y sesión guardada con **DataStore**. |
| Filtros y búsqueda | `CharacterFilter` y el `PagingSource` **ya aceptan** nombre, estado y especie. Falta la UI: barra de búsqueda con *debounce* y chips de filtro en el ViewModel. |
| Pull to refresh | `PullToRefreshBox` de Material 3 llamando a `refresh()` de Paging. |
| Detalle del personaje | Nuevo endpoint `character/{id}` + episodios con `episode/1,2,3`, en un nuevo ViewModel. |
| Favoritos y episodios vistos | Tablas en **Room** con DAOs que devuelven `Flow`, para que la UI se actualice sola. |
| Acceso con huella | `BiometricPrompt` de AndroidX antes de navegar a favoritos. |
| Pruebas | Unitarias del `PagingSource` y del caso de uso con **MockK**; prueba de UI con Compose Test. |