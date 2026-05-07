# MovieApp - Guía del Proyecto

App Android nativa en **Java** que consume la API de [TheMovieDB](https://www.themoviedb.org/) para mostrar películas. Arquitectura **MVVM** con Retrofit, Glide, ViewModel y LiveData. Layouts en XML.

---

## Estructura y qué hace cada archivo

### Raíz del módulo `app/`

| Archivo | Qué hace |
|---------|----------|
| `AndroidManifest.xml` | Declara permisos de internet, la Activity principal y la orientación portrait. |
| `MainActivity.java` | Punto de entrada. Infla el layout con ViewBinding y configura la ventana edge-to-edge. |

### `data/model/` — Modelos de datos

| Archivo | Qué hace |
|---------|----------|
| `Movie.java` | Modelo básico de película (id, título, poster, rating). Implementa `Parcelable` para pasar datos entre fragments. |
| `MovieDBResponse.java` | Envuelve la respuesta paginada de la API (lista de `Movie`). |
| `MovieFull.java` | Modelo extendido con presupuesto, runtime, géneros y tagline. Se usa en la pantalla de detalle. |
| `Genre.java` | Modelo de género (id + nombre). |
| `Cast.java` | Modelo de actor (nombre, personaje, foto). |
| `CreditsResponse.java` | Envuelve la respuesta de créditos de la API (lista de `Cast`). |

### `data/remote/` — Networking

| Archivo | Qué hace |
|---------|----------|
| `RetrofitClient.java` | Singleton que configura Retrofit con OkHttp, Gson y el interceptor de API key. |
| `MovieDBApi.java` | Interfaz Retrofit con los 6 endpoints: now_playing, popular, top_rated, upcoming, detalles y créditos. |
| `ApiKeyInterceptor.java` | Interceptor OkHttp que inyecta la API key y el idioma en cada request. |

### `data/repository/` — Repositorios

| Archivo | Qué hace |
|---------|----------|
| `MovieRepository.java` | Orquesta 4 llamadas paralelas a la API (now playing, popular, top rated, upcoming) y notifica cuando todas terminan. Usa `AtomicInteger` para sincronizar. |
| `FavoritesRepository.java` | Maneja un `Set` en memoria con los IDs de películas favoritas (agregar, quitar, limpiar). |

### `ui/common/` — Componentes compartidos

| Archivo | Qué hace |
|---------|----------|
| `UiState.java` | Clase genérica con 3 estados: LOADING, SUCCESS, ERROR. Se usa con LiveData para manejar estados de UI. |
| `OnMovieClickListener.java` | Interfaz con callbacks de click y long-click sobre una película. La implementan los fragments. |

### `ui/home/` — Pantalla principal

| Archivo | Qué hace |
|---------|----------|
| `HomeFragment.java` | Fragment principal. Muestra el carrusel Now Playing (ViewPager2), 3 listas horizontales (RecyclerView), la sección de favoritos dinámicos (`addView()`) y el botón "Limpiar". Maneja click → detalle y long press → agregar favorito. |
| `HomeViewModel.java` | ViewModel que dispara la carga de películas y expone el estado via `LiveData<UiState>`. |

### `ui/home/adapters/` — Adaptadores del Home

| Archivo | Qué hace |
|---------|----------|
| `MoviePosterAdapter.java` | Adapter del ViewPager2 (carrusel). Muestra posters grandes con Glide. |
| `HorizontalMoviesAdapter.java` | Adapter de los RecyclerView horizontales (Popular, Top Rated, Upcoming). Posters chicos con Glide. |
| `MoviePageTransformer.java` | Aplica animación de escala y opacidad a las páginas del carrusel al hacer swipe. |

### `ui/detail/` — Pantalla de detalle

| Archivo | Qué hace |
|---------|----------|
| `DetailFragment.java` | Muestra poster grande, título, rating, géneros, sinopsis, presupuesto y lista de actores. Tiene botón back flotante. |
| `DetailViewModel.java` | ViewModel que ejecuta 2 llamadas paralelas (detalle + créditos) y expone el resultado. |
| `DetailViewModelFactory.java` | Factory para crear `DetailViewModel` con el `movieId` como parámetro. |

### `ui/detail/adapters/`

| Archivo | Qué hace |
|---------|----------|
| `CastAdapter.java` | Adapter del RecyclerView de actores. Muestra foto circular (Glide CircleCrop), nombre y personaje. |

### `util/`

| Archivo | Qué hace |
|---------|----------|
| `Constants.java` | Constantes: URL base de la API, URL base de imágenes y idioma. |

---

## Layouts XML

| Archivo | Qué hace |
|---------|----------|
| `activity_main.xml` | Contenedor raíz con `NavHostFragment` para la navegación entre fragments. Usa **ConstraintLayout**. |
| `fragment_home.xml` | Layout del Home. Usa **ConstraintLayout** como raíz, **LinearLayout vertical** para el scroll de secciones, **LinearLayout horizontal** para la barra de favoritos + botón "Limpiar", **ViewPager2**, 3 **RecyclerView** y **ProgressBar**. |
| `fragment_detail.xml` | Layout del Detalle. **ConstraintLayout** raíz, **LinearLayout vertical** para el contenido, **ImageView** del poster, **RecyclerView** del cast, **ImageButton** back y **ProgressBar**. |
| `item_movie_poster_large.xml` | Item del carrusel: poster grande en un `MaterialCardView`. |
| `item_movie_poster_small.xml` | Item de las listas horizontales: poster chico en un `MaterialCardView`. |
| `item_favorito.xml` | Item de favorito: poster miniatura + título + rating en **LinearLayout horizontal**. |
| `item_cast.xml` | Item de actor: foto circular + nombre + personaje en **LinearLayout vertical**. |

## Recursos XML

| Archivo | Qué hace |
|---------|----------|
| `colors.xml` | Paleta de colores de la app (primary dark `#084F6A`, primary light `#75CEDB`, blanco, negro, gris, rojo). |
| `strings.xml` | Todos los textos de la UI centralizados. |
| `dimens.xml` | Todas las dimensiones (tamaños de texto, radios, elevaciones, espaciados). |
| `themes.xml` | Tema Material3 Light sin ActionBar, con colores primarios custom. |
| `nav_graph.xml` | Grafo de navegación: HomeFragment → DetailFragment con argumento `movieId`. |

## Drawables XML

| Archivo | Qué hace |
|---------|----------|
| `bg_gradient_home.xml` | Gradiente diagonal de fondo (teal oscuro → cyan claro → blanco). |
| `bg_gradient_poster_bottom.xml` | Gradiente superpuesto en la base del poster para legibilidad del texto. |
| `bg_rounded_white.xml` | Rectángulo blanco redondeado para las cards de favoritos. |
| `bg_button_primary.xml` | Fondo del botón principal (teal oscuro, bordes redondeados). |
| `bg_button_back.xml` | Fondo circular semi-transparente para el botón back flotante. |
| `placeholder_poster.xml` | Placeholder gris mientras cargan los posters. |
| `placeholder_cast.xml` | Placeholder circular gris mientras cargan las fotos de actores. |
| `ic_arrow_back.xml` | Ícono de flecha blanca para el botón back. |

---

## Primera Entrega — Qué se necesita para cada nota

### Requisitos para Nota 4 (obligatorios)

Todos estos se cumplen exclusivamente con la **HomeScreen** (`HomeFragment` + `fragment_home.xml`):

| # | Requisito | Dónde está |
|---|-----------|------------|
| 1 | Una pantalla + informe | `HomeFragment.java` + `fragment_home.xml` + `INFORME.md` |
| 2 | Usar `ConstraintLayout` | `fragment_home.xml` → es el layout raíz |
| 3 | Usar `LinearLayout` vertical | `fragment_home.xml` → contenedor de secciones dentro del `NestedScrollView` |
| 4 | Usar `LinearLayout` horizontal | `fragment_home.xml` → barra "Mis Favoritos" + botón "Limpiar" |
| 5 | Un `Button` | `fragment_home.xml` → `btnClearFavoritos` (botón "Limpiar") |
| 6 | Un `TextView` | `fragment_home.xml` → títulos de secciones ("Mis Favoritos", "Popular", etc.) |
| 7 | Imágenes reales | `HomeFragment.java` → carga posters de TMDB con Glide |
| 8 | Un evento aplicado | `HomeFragment.java` → `OnClickListener` en botón limpiar + `OnLongClickListener` para agregar favorito |
| 9 | Elemento dinámico creado en Java | `HomeFragment.java` → método `addFavoriteDynamically()` que usa `addView()` para agregar cards de favoritos al `LinearLayout` en runtime |
| 10 | Commits distribuidos | Responsabilidad del alumno |

**Archivos involucrados para el 4:**
- `HomeFragment.java`, `HomeViewModel.java`
- `fragment_home.xml`
- `MoviePosterAdapter.java`, `HorizontalMoviesAdapter.java`, `MoviePageTransformer.java`
- `item_movie_poster_large.xml`, `item_movie_poster_small.xml`, `item_favorito.xml`
- Toda la capa de datos (`data/model/`, `data/remote/`, `data/repository/`)
- `UiState.java`, `OnMovieClickListener.java`, `Constants.java`
- `MainActivity.java`, `activity_main.xml`, `AndroidManifest.xml`

### Requisitos adicionales para Nota 10

Estos se suman a lo anterior y también se cumplen con la HomeScreen:

| # | Requisito | Dónde está |
|---|-----------|------------|
| 1 | Informe con descripción y flujo | `app/INFORME.md` |
| 2 | Diseño visual cuidado | Paleta TMDB en `colors.xml`, gradientes (`bg_gradient_home.xml`), elevaciones, `themes.xml` |
| 3 | Strings organizados | `strings.xml` → todos los textos externalizados |
| 4 | Dimensiones organizadas | `dimens.xml` → todos los tamaños centralizados |
| 5 | Colores organizados | `colors.xml` → paleta completa definida |
| 6 | Comportamiento dinámico | `HomeFragment.java` → agregar/quitar favoritos dinámicamente con `addView()`/`removeView()`, botón limpiar con `removeAllViews()` |
| 7 | Múltiples interacciones | Click (navegar a detalle), long press (agregar favorito), swipe (carrusel ViewPager2), scroll vertical y horizontal |
| 8 | Conventional Commits | Responsabilidad del alumno |

**Archivos adicionales que aportan al 10:**
- `colors.xml`, `strings.xml`, `dimens.xml` → recursos organizados
- `bg_gradient_home.xml`, `bg_rounded_white.xml`, `bg_button_primary.xml` → diseño visual
- `themes.xml` → tema custom
- `MoviePageTransformer.java` → animación del carrusel (interacción swipe)
- `INFORME.md` → informe académico

---

## Entrega Final (fuera de la primera entrega)

Todo lo relacionado con la pantalla de **detalle** corresponde a la entrega final:

- `DetailFragment.java`, `DetailViewModel.java`, `DetailViewModelFactory.java`
- `fragment_detail.xml`
- `CastAdapter.java`, `item_cast.xml`
- `MovieFull.java`, `Genre.java`, `Cast.java`, `CreditsResponse.java`
- `bg_button_back.xml`, `bg_gradient_poster_bottom.xml`, `ic_arrow_back.xml`, `placeholder_cast.xml`
- Navegación Home → Detail (`nav_graph.xml`)
