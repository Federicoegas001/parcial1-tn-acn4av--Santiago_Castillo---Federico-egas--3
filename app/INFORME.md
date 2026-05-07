# Informe Tecnico - MovieApp

## 1. Descripcion general

MovieApp es una aplicacion Android nativa desarrollada en **Java** que permite explorar peliculas utilizando la API de TheMovieDB (TMDB). La app muestra un catalogo de peliculas organizadas en categorias (Now Playing, Popular, Top Rated, Upcoming) y permite al usuario gestionar una lista de favoritos de manera dinamica.

**Arquitectura utilizada**: MVVM (Model-View-ViewModel)
- **Model**: Clases de datos y repositorios
- **View**: Fragments con XML layouts
- **ViewModel**: Gestiona el estado de la UI con LiveData

## 2. Pantallas implementadas

### 2.1 HomeScreen

#### Proposito

La HomeScreen es la pantalla principal de la aplicacion. Su objetivo es mostrar al usuario un catalogo completo de peliculas organizadas por categorias, permitiendo:
- Visualizar peliculas en cartelera (carrusel principal)
- Explorar categorias: Popular, Top Rated, Upcoming
- Agregar peliculas a favoritos con long press
- Gestionar favoritos (remover individual o limpiar todos)
- Navegar a la pantalla de detalle con un click

#### Componentes Android utilizados

| Componente | Ubicacion | Proposito |
|------------|-----------|-----------|
| **ConstraintLayout** | Raiz de `fragment_home.xml` | Layout principal que cumple requisito obligatorio |
| **LinearLayout vertical** | Dentro de NestedScrollView | Contenedor principal del contenido scrolleable |
| **LinearLayout horizontal** | Barra de favoritos | Contiene titulo "Mis Favoritos" + boton "Limpiar" |
| **Button** | `btnClearFavoritos` | Boton para limpiar todos los favoritos |
| **TextView** | Multiples | Titulos de secciones (Cartelera, Popular, Top Rated, etc.) |
| **ViewPager2** | Carrusel principal | Muestra peliculas "Now Playing" con efecto snap |
| **RecyclerView** | x3 | Listas horizontales para Popular, Top Rated, Upcoming |
| **HorizontalScrollView** | Contenedor de favoritos | Permite scroll horizontal de favoritos |
| **ImageView** | Items de posters | Muestra imagenes de peliculas cargadas con Glide |
| **ProgressBar** | Centro de pantalla | Indicador de carga (rojo, 100dp) |

#### Flujo de uso

1. **Inicio**: Usuario abre la app
2. **Carga**: Se muestra ProgressBar mientras se cargan datos de TMDB (4 requests paralelos)
3. **Visualizacion**: Se muestran las 4 categorias de peliculas
4. **Interaccion carrusel**: Usuario hace swipe horizontal para ver peliculas en cartelera
5. **Ver detalle**: Click en cualquier poster navega a DetailScreen
6. **Agregar favorito**: Long press en poster agrega la pelicula a "Mis Favoritos"
   - Se crea dinamicamente un elemento en Java usando `LayoutInflater.inflate()`
   - Se agrega al `LinearLayout llFavoritos` usando `addView()`
7. **Remover favorito**: Click en un favorito lo remueve de la lista
8. **Limpiar favoritos**: Click en boton "Limpiar" vacia toda la seccion

#### Wireframe / Estructura visual

```
+------------------------------------------+
|  Cartelera                               |
+------------------------------------------+
|    +--------+  +--------+  +--------+    |
|    |        |  |  NOW   |  |        |    |
|    | POSTER |  |PLAYING |  | POSTER |    |
|    |        |  | POSTER |  |        |    |
|    +--------+  +--------+  +--------+    |
|         <-- ViewPager2 carrusel -->      |
+------------------------------------------+
|  Mis Favoritos            [Limpiar]      |
+------------------------------------------+
|  +------+ +------+ +------+              |
|  |Fav 1 | |Fav 2 | |Fav 3 | <-- scroll   |
|  +------+ +------+ +------+              |
+------------------------------------------+
|  Popular                                 |
+------------------------------------------+
|  +----+ +----+ +----+ +----+             |
|  |    | |    | |    | |    | <-- scroll  |
|  +----+ +----+ +----+ +----+             |
+------------------------------------------+
|  Top Rated                               |
+------------------------------------------+
|  +----+ +----+ +----+ +----+             |
|  |    | |    | |    | |    | <-- scroll  |
|  +----+ +----+ +----+ +----+             |
+------------------------------------------+
|  Upcoming                                |
+------------------------------------------+
|  +----+ +----+ +----+ +----+             |
|  |    | |    | |    | |    | <-- scroll  |
|  +----+ +----+ +----+ +----+             |
+------------------------------------------+
```

### 2.2 DetailScreen

#### Proposito

La DetailScreen muestra informacion completa de una pelicula seleccionada, incluyendo:
- Poster grande (~70% de la pantalla)
- Titulo y titulo original
- Rating con estrella
- Generos de la pelicula
- Sinopsis/Historia
- Presupuesto formateado
- Lista horizontal de actores con fotos

#### Componentes Android utilizados

| Componente | Ubicacion | Proposito |
|------------|-----------|-----------|
| **ConstraintLayout** | Raiz de `fragment_detail.xml` | Layout principal |
| **NestedScrollView** | Contenedor scrolleable | Permite scroll vertical del contenido |
| **LinearLayout vertical** | Dentro del scroll | Organiza el contenido verticalmente |
| **FrameLayout** | Contenedor del poster | Agrupa poster + gradiente overlay |
| **ImageView** | Poster grande | Muestra imagen de la pelicula |
| **ImageButton** | Boton back | Permite volver a HomeScreen |
| **TextView** | Multiples | Titulo, rating, generos, overview, budget |
| **RecyclerView** | Lista de cast | Muestra actores horizontalmente |
| **ProgressBar** | Centro de pantalla | Indicador de carga |

#### Flujo de uso

1. **Llegada**: Usuario toca una pelicula en HomeScreen
2. **Navegacion**: Navigation Component navega a DetailFragment con movieId
3. **Carga**: Se muestran ProgressBar mientras se cargan datos (2 requests paralelos: detalle + creditos)
4. **Visualizacion**: Se muestra toda la informacion de la pelicula
5. **Scroll**: Usuario puede hacer scroll para ver mas informacion
6. **Cast**: Usuario puede hacer scroll horizontal para ver mas actores
7. **Volver**: Click en boton back regresa a HomeScreen

#### Wireframe / Estructura visual

```
+------------------------------------------+
| [<]                                      |
|                                          |
|         +------------------+             |
|         |                  |             |
|         |                  |             |
|         |    POSTER        |             |
|         |    GRANDE        |             |
|         |    (~70%)        |             |
|         |                  |             |
|         +------------------+             |
|                                          |
|  Titulo de la Pelicula                   |
|  Titulo Original                         |
|  ★ 8.5                                   |
|  Accion, Aventura, Sci-Fi                |
|                                          |
|  Historia                                |
|  Lorem ipsum dolor sit amet...           |
|                                          |
|  Presupuesto                             |
|  $150,000,000.00                         |
|                                          |
|  Actores                                 |
|  +----+ +----+ +----+ +----+             |
|  |foto| |foto| |foto| |foto| <-- scroll  |
|  |name| |name| |name| |name|             |
|  +----+ +----+ +----+ +----+             |
+------------------------------------------+
```

## 3. Interacciones implementadas

| Interaccion | Componente | Pantalla | Accion |
|-------------|------------|----------|--------|
| Swipe horizontal | ViewPager2 | Home | Navegar entre peliculas del carrusel |
| Scroll horizontal | RecyclerViews | Home/Detail | Explorar listas de peliculas/actores |
| Scroll vertical | NestedScrollView | Home/Detail | Navegar entre secciones |
| Click en poster | Cualquier poster | Home | Navegar a DetailScreen |
| Long press en poster | Cualquier poster | Home | Agregar pelicula a favoritos |
| Click en favorito | Item favorito | Home | Remover de favoritos |
| Click en "Limpiar" | Button | Home | Vaciar todos los favoritos |
| Click en back | ImageButton | Detail | Volver a HomeScreen |

## 4. Elemento dinamico (Requisito obligatorio)

El elemento dinamico se implementa en el metodo `addFavoriteDynamically()` de `HomeFragment.java`:

```java
private void addFavoriteDynamically(Movie movie) {
    // Inflar el layout dinamicamente
    View item = LayoutInflater.from(getContext())
            .inflate(R.layout.item_favorito, binding.llFavoritos, false);

    // Configurar datos...

    // ELEMENTO DINAMICO - Agregar al LinearLayout en Java
    binding.llFavoritos.addView(item);
}
```

Este metodo:
1. Infla `item_favorito.xml` usando `LayoutInflater`
2. Configura el titulo, rating e imagen usando Glide
3. Agrega un `OnClickListener` para remover el favorito
4. Agrega la vista al `LinearLayout` usando `addView()`

## 5. Paleta de colores

| Color | Codigo | Uso |
|-------|--------|-----|
| Primary Dark | `#084F6A` | Color principal, fondo de botones |
| Primary Light | `#75CEDB` | Color secundario, parte del gradiente |
| White | `#FFFFFF` | Texto sobre fondos oscuros, fondos de cards |
| Black | `#000000` | Texto principal |
| Gray | `#808080` | Texto secundario, placeholders |
| Red | `#FF0000` | ProgressBar de carga |

El gradiente de fondo (`bg_gradient_home.xml`) va de Primary Dark → Primary Light → White en angulo 315 grados, replicando el diseno original de la app React Native.

## 6. Tecnologias utilizadas

| Tecnologia | Version | Proposito |
|------------|---------|-----------|
| Java | 17 | Lenguaje de programacion |
| Android SDK | 34 | Target SDK |
| Retrofit | 2.9.0 | Comunicacion con API REST |
| Glide | 4.16.0 | Carga y cache de imagenes |
| ViewModel | 2.7.0 | Gestion de estado |
| LiveData | 2.7.0 | Observables reactivos |
| Navigation | 2.7.7 | Navegacion entre fragments |
| ViewBinding | - | Binding seguro de vistas |
| Material Design 3 | 1.11.0 | Componentes UI |

## 7. Estructura del proyecto

```
app/src/main/
├── java/com/example/movieapp/
│   ├── MainActivity.java
│   ├── data/
│   │   ├── model/
│   │   │   ├── Movie.java (Parcelable)
│   │   │   ├── MovieDBResponse.java
│   │   │   ├── MovieFull.java
│   │   │   ├── Genre.java
│   │   │   ├── Cast.java
│   │   │   └── CreditsResponse.java
│   │   ├── remote/
│   │   │   ├── ApiKeyInterceptor.java
│   │   │   ├── MovieDBApi.java
│   │   │   └── RetrofitClient.java
│   │   └── repository/
│   │       ├── MovieRepository.java
│   │       └── FavoritesRepository.java
│   ├── ui/
│   │   ├── common/
│   │   │   ├── UiState.java
│   │   │   └── OnMovieClickListener.java
│   │   ├── home/
│   │   │   ├── HomeFragment.java
│   │   │   ├── HomeViewModel.java
│   │   │   └── adapters/
│   │   │       ├── MoviePosterAdapter.java
│   │   │       ├── HorizontalMoviesAdapter.java
│   │   │       └── MoviePageTransformer.java
│   │   └── detail/
│   │       ├── DetailFragment.java
│   │       ├── DetailViewModel.java
│   │       ├── DetailViewModelFactory.java
│   │       └── adapters/
│   │           └── CastAdapter.java
│   └── util/
│       └── Constants.java
└── res/
    ├── drawable/
    │   ├── bg_gradient_home.xml
    │   ├── bg_gradient_poster_bottom.xml
    │   ├── bg_rounded_white.xml
    │   ├── bg_button_primary.xml
    │   ├── bg_button_back.xml
    │   ├── ic_arrow_back.xml
    │   ├── placeholder_poster.xml
    │   └── placeholder_cast.xml
    ├── layout/
    │   ├── activity_main.xml
    │   ├── fragment_home.xml
    │   ├── fragment_detail.xml
    │   ├── item_movie_poster_large.xml
    │   ├── item_movie_poster_small.xml
    │   ├── item_favorito.xml
    │   └── item_cast.xml
    ├── navigation/
    │   └── nav_graph.xml
    └── values/
        ├── colors.xml
        ├── strings.xml
        ├── dimens.xml
        └── themes.xml
```

## 8. Checklist de requisitos cumplidos

### Obligatorios (Nota 4)
- [x] ConstraintLayout como raiz
- [x] LinearLayout vertical
- [x] LinearLayout horizontal
- [x] Button funcional (`btnClearFavoritos`)
- [x] Multiples TextView
- [x] Imagenes reales de TMDB con Glide
- [x] Eventos aplicados (OnClickListener, OnLongClickListener)
- [x] Elemento dinamico creado en Java (`addView()`)

### Para Nota 10
- [x] Informe con descripcion y flujo
- [x] Textos en `strings.xml`
- [x] Dimensiones en `dimens.xml`
- [x] Colores en `colors.xml`
- [x] Comportamiento dinamico (agregar/quitar favoritos)
- [x] Multiples interacciones (swipe, scroll, clicks, long press)

### Entrega Final
- [x] DetailScreen funcional
- [x] Navegacion Home → Detail con Navigation Component
- [x] Poster grande (~70% pantalla)
- [x] Rating + generos + overview + budget + cast
- [x] Budget formateado ($XXX,XXX,XXX.00)
- [x] Cast horizontal con fotos circulares
- [x] Boton back funcional
- [x] Manejo de paths nulos (poster_path, profile_path)

## 9. Conclusiones

La migracion de la app React Native a Android nativo en Java se realizo exitosamente, manteniendo la paridad visual y funcional con el diseno original. La arquitectura MVVM permite una clara separacion de responsabilidades y facilita el testing y mantenimiento del codigo.

El sistema de favoritos dinamico demuestra el uso de elementos creados programaticamente en Java, cumpliendo con el requisito academico de agregar vistas fuera del XML.

La navegacion entre pantallas se implemento usando Navigation Component con Bundle manual (sin Safe Args debido a incompatibilidades con Gradle 9.x), permitiendo pasar el ID de la pelicula entre HomeFragment y DetailFragment.

La pantalla de detalle consume dos endpoints adicionales de TMDB (detalle y creditos) de manera paralela, mostrando informacion completa de la pelicula incluyendo generos, sinopsis, presupuesto formateado y lista de actores con fotos.
