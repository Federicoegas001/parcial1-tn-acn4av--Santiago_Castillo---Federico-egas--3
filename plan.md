# Plan completo: Migración PeliculasApp (React Native → Android Nativo Java)

> **Ubicación del proyecto**: `/Users/valentinzalazar/AndroidStudioProjects/MovieApp/`
> **Lenguaje**: Java
> **Arquitectura**: MVVM + Retrofit + Glide + ViewModel + LiveData
> **Package**: `com.example.movieapp`
> **Estado**: ✅ COMPLETADO

---

## Estado del proyecto

### ✅ COMPLETADO - Entrega 1

| Fase | Estado | Descripción |
|------|--------|-------------|
| Fase A | ✅ | Setup proyecto con Gradle (Kotlin DSL + Version Catalog) |
| Fase B | ✅ | Recursos XML (colors, strings, dimens, drawables, layouts) |
| Fase C | ✅ | Data Layer (modelos, Retrofit, repository) |
| Fase D | ✅ | ViewModel Home con estados de carga |
| Fase E | ✅ | UI Home (adapters, HomeFragment, favoritos dinámicos) |
| Fase F | ✅ | Informe académico (app/INFORME.md) |

### ✅ COMPLETADO - Entrega Final

| Fase | Estado | Descripción |
|------|--------|-------------|
| Fase H | ✅ | DetailScreen completo |
| Fase I | ✅ | Navegación Home → Detail |
| Fase J | ✅ | Pulido visual y manejo de errores |

---

## 1. Objetivo general

Migrar la app React Native `PeliculasApp` (consume TheMovieDB API) a un proyecto Android Studio nativo en Java con XML layouts, manteniendo el diseño visual del original.

- **Entrega 1** ✅: HomeScreen completa con TODOS los requisitos académicos (Nota 4 + Nota 10).
- **Entrega Final** ✅: DetailScreen + navegación + pulido final.

---

## 2. Decisiones técnicas

| Aspecto | Valor |
|---------|-------|
| Lenguaje | **Java** |
| Arquitectura | MVVM (Model-View-ViewModel) |
| Networking | Retrofit 2 + OkHttp + Gson |
| Async | Retrofit `Call<T>.enqueue(Callback)` + `AtomicInteger` para paralelismo |
| Imágenes | Glide 4.16.0 |
| State | `ViewModel` + `LiveData` |
| Navegación | Navigation Component + Fragments (Bundle manual) |
| Package | `com.example.movieapp` |
| minSdk / targetSdk / compileSdk | 24 / 34 / 34 |
| Java version | 17 |
| API Key | `BuildConfig.TMDB_API_KEY` desde `local.properties` |
| ViewBinding | Habilitado |
| Gradle | Kotlin DSL + Version Catalog (`libs.versions.toml`) |
| AGP | 8.7.3 (compatible con Gradle 9.x) |

> Safe Args fue removido por incompatibilidad con Gradle 9.x. La navegación a Detail usa Bundle manual.

---

## 3. Requisitos académicos cumplidos

### 3.1 OBLIGATORIOS — Nota 4 ✅

| # | Requisito | Estado | Implementación |
|---|-----------|--------|----------------|
| 1 | Pantalla + informe | ✅ | HomeScreen + DetailScreen + `app/INFORME.md` |
| 2 | ConstraintLayout | ✅ | Raíz de `fragment_home.xml` y `fragment_detail.xml` |
| 3 | LinearLayout vertical | ✅ | Dentro del NestedScrollView |
| 4 | LinearLayout horizontal | ✅ | Barra "Mis Favoritos" + botón "Limpiar" |
| 5 | Button | ✅ | `btnClearFavoritos` |
| 6 | TextView | ✅ | Títulos de secciones |
| 7 | Imágenes reales | ✅ | Posters de TMDB con Glide |
| 8 | Evento aplicado | ✅ | OnClickListener, OnLongClickListener |
| 9 | Elemento dinámico en Java | ✅ | `addFavoriteDynamically()` con `addView()` |
| 10 | Commits distribuidos | ⏳ | Pendiente (usuario debe hacer commits) |

### 3.2 PARA NOTA 10 ✅

| # | Requisito | Estado | Implementación |
|---|-----------|--------|----------------|
| 1 | Informe con flujo | ✅ | `app/INFORME.md` completo con 2 pantallas |
| 2 | Diseño cuidado | ✅ | Paleta TMDB, gradientes, elevations |
| 3 | Strings organizados | ✅ | `res/values/strings.xml` |
| 4 | Dimensiones organizadas | ✅ | `res/values/dimens.xml` |
| 5 | Colores organizados | ✅ | `res/values/colors.xml` |
| 6 | Comportamiento dinámico | ✅ | Agregar/quitar favoritos, limpiar |
| 7 | Múltiples interacciones | ✅ | Swipe, scroll, click, long press |
| 8 | Conventional Commits | ⏳ | Pendiente (usuario debe hacer commits) |

---

## 4. Estructura del proyecto

```
MovieApp/
├── build.gradle.kts                          (project-level)
├── settings.gradle.kts
├── gradle.properties                         ← android.useAndroidX=true
├── local.properties                          ← TMDB_API_KEY
├── plan.md                                   ← este archivo
├── gradle/
│   └── libs.versions.toml                    ← version catalog (AGP 8.7.3)
└── app/
    ├── build.gradle.kts                      (module-level)
    ├── INFORME.md                            ← informe académico
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/example/movieapp/
        │   ├── MainActivity.java             ✅
        │   ├── data/
        │   │   ├── model/
        │   │   │   ├── Movie.java            ✅ (Parcelable)
        │   │   │   ├── MovieDBResponse.java  ✅
        │   │   │   ├── MovieFull.java        ✅
        │   │   │   ├── Genre.java            ✅
        │   │   │   ├── Cast.java             ✅
        │   │   │   └── CreditsResponse.java  ✅
        │   │   ├── remote/
        │   │   │   ├── ApiKeyInterceptor.java ✅
        │   │   │   ├── MovieDBApi.java       ✅ (6 endpoints)
        │   │   │   └── RetrofitClient.java   ✅
        │   │   └── repository/
        │   │       ├── MovieRepository.java  ✅
        │   │       └── FavoritesRepository.java ✅
        │   ├── ui/
        │   │   ├── common/
        │   │   │   ├── UiState.java          ✅
        │   │   │   └── OnMovieClickListener.java ✅ (click + long click)
        │   │   ├── home/
        │   │   │   ├── HomeFragment.java     ✅
        │   │   │   ├── HomeViewModel.java    ✅
        │   │   │   └── adapters/
        │   │   │       ├── MoviePosterAdapter.java ✅
        │   │   │       ├── HorizontalMoviesAdapter.java ✅
        │   │   │       └── MoviePageTransformer.java ✅
        │   │   └── detail/
        │   │       ├── DetailFragment.java   ✅
        │   │       ├── DetailViewModel.java  ✅
        │   │       ├── DetailViewModelFactory.java ✅
        │   │       └── adapters/
        │   │           └── CastAdapter.java  ✅
        │   └── util/
        │       └── Constants.java            ✅
        └── res/
            ├── drawable/
            │   ├── bg_gradient_home.xml      ✅
            │   ├── bg_gradient_poster_bottom.xml ✅
            │   ├── bg_rounded_white.xml      ✅
            │   ├── bg_button_primary.xml     ✅
            │   ├── bg_button_back.xml        ✅
            │   ├── ic_arrow_back.xml         ✅
            │   ├── placeholder_poster.xml    ✅
            │   └── placeholder_cast.xml      ✅
            ├── layout/
            │   ├── activity_main.xml         ✅
            │   ├── fragment_home.xml         ✅
            │   ├── fragment_detail.xml       ✅
            │   ├── item_movie_poster_large.xml ✅
            │   ├── item_movie_poster_small.xml ✅
            │   ├── item_favorito.xml         ✅
            │   └── item_cast.xml             ✅
            ├── navigation/
            │   └── nav_graph.xml             ✅ (2 fragments + action)
            └── values/
                ├── colors.xml                ✅
                ├── strings.xml               ✅
                ├── dimens.xml                ✅
                └── themes.xml                ✅
```

---

## 5. Configuración Gradle

### `gradle/libs.versions.toml`
```toml
[versions]
agp = "8.7.3"
appcompat = "1.6.1"
material = "1.11.0"
constraintlayout = "2.1.4"
lifecycle = "2.7.0"
navigation = "2.7.7"
retrofit = "2.9.0"
okhttp = "4.12.0"
glide = "4.16.0"

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
```

### `gradle.properties`
```properties
android.useAndroidX=true
android.enableJetifier=true
```

### `app/build.gradle.kts`
- ViewBinding habilitado
- BuildConfig habilitado (para TMDB_API_KEY)
- Java 17
- Dependencias: AppCompat, Material, ConstraintLayout, Lifecycle, Navigation, Retrofit, Glide

---

## 6. Funcionalidades implementadas

### HomeScreen
- Carrusel de películas "Now Playing" (ViewPager2)
- Listas horizontales: Popular, Top Rated, Upcoming (RecyclerView)
- Sistema de favoritos dinámico (addView() en Java)
- Botón "Limpiar" para vaciar favoritos
- **Click** en poster → Navega a DetailScreen
- **Long press** en poster → Agrega a favoritos

### DetailScreen
- Poster grande (~70% de pantalla)
- Título y título original
- Rating con estrella (★ 8.5)
- Lista de géneros
- Sinopsis/Historia
- Presupuesto formateado ($XXX,XXX,XXX.00)
- Lista horizontal de actores con fotos circulares
- Botón back flotante

---

## 7. Checklist Entrega 1 ✅

### Obligatorios Nota 4:
- [x] `fragment_home.xml` tiene `ConstraintLayout` como raíz
- [x] `fragment_home.xml` tiene `LinearLayout` vertical
- [x] `fragment_home.xml` tiene `LinearLayout` horizontal
- [x] Existe `Button` funcional (`btnClearFavoritos`)
- [x] Hay múltiples `TextView`
- [x] Imágenes reales de TMDB con Glide
- [x] Eventos aplicados (OnClickListener, OnLongClickListener)
- [x] Elemento dinámico creado en Java (`addView()`)
- [ ] Commits distribuidos (pendiente usuario)

### Para Nota 10:
- [x] Informe `INFORME.md` con descripción y flujo
- [x] Todos los textos en `strings.xml`
- [x] Todas las dimensiones en `dimens.xml`
- [x] Toda la paleta en `colors.xml`
- [x] Comportamiento dinámico de favoritos
- [x] Múltiples interacciones
- [ ] Conventional Commits (pendiente usuario)

### Funcional:
- [x] Build exitoso
- [x] App corre en emulador
- [x] Loading aparece (ProgressBar rojo)
- [x] 4 categorías cargan correctamente
- [x] Carrusel funciona
- [x] Scroll vertical fluido

---

## 8. Checklist Entrega Final ✅

- [x] Todo lo de Entrega 1
- [x] DetailFragment funcional
- [x] Navegación Home → Detail
- [x] Póster grande ~70% pantalla
- [x] Rating + géneros + overview + budget + cast
- [x] Budget formateado ($XXX,XXX,XXX.00)
- [x] Cast horizontal con fotos circulares
- [x] Botón back funcional
- [x] Manejo de paths nulos (poster_path, profile_path)
- [x] INFORME.md actualizado con ambas pantallas

---

## 9. Conventional Commits sugeridos

```bash
# Entrega 1
git add . && git commit -m "feat: configurar proyecto android con gradle y dependencias"
git commit -m "feat: agregar recursos base (colores, strings, dimens, drawables)"
git commit -m "feat: implementar data layer con retrofit y repository"
git commit -m "feat: agregar HomeViewModel con estados de carga"
git commit -m "feat: crear HomeFragment con carrusel y listas horizontales"
git commit -m "feat: implementar sistema dinamico de favoritos en java"
git commit -m "docs: agregar informe de HomeScreen"

# Entrega Final
git commit -m "feat: agregar modelos para detalle de pelicula (MovieFull, Genre, Cast)"
git commit -m "feat: implementar DetailFragment con info completa"
git commit -m "feat: agregar navegacion home a detail con bundle"
git commit -m "feat: implementar lista de actores con CastAdapter"
git commit -m "fix: manejar poster_path y profile_path nulos"
git commit -m "fix: corregir ViewPager2 match_parent requirement"
git commit -m "docs: completar informe con pantalla Detail"
```

---

## 10. Paleta de colores

| Color | Código | Uso |
|-------|--------|-----|
| Primary Dark | `#084F6A` | Color principal, botones |
| Primary Light | `#75CEDB` | Gradiente |
| White | `#FFFFFF` | Fondos, texto sobre oscuro |
| Black | `#000000` | Texto principal |
| Gray | `#808080` | Texto secundario |
| Red | `#FF0000` | ProgressBar |

---

## 11. Resumen ejecutivo

| Aspecto | Valor |
|---------|-------|
| Ubicación | `/Users/valentinzalazar/AndroidStudioProjects/MovieApp/` |
| Lenguaje | Java 17 |
| Arquitectura | MVVM + Retrofit + Glide + LiveData |
| Entrega 1 | ✅ HomeScreen completa + informe |
| Entrega Final | ✅ DetailScreen + navegación |
| Elemento dinámico | `addFavoriteDynamically()` con `addView()` |
| Recursos | Organizados en strings.xml, colors.xml, dimens.xml |
| AGP | 8.7.3 (compatible con Gradle 9.x) |

---

## 12. Notas técnicas

### Navegación sin Safe Args
Safe Args no es compatible con Gradle 9.x. La navegación usa Bundle manual:
```java
Bundle args = new Bundle();
args.putInt("movieId", movie.getId());
Navigation.findNavController(requireView())
    .navigate(R.id.action_home_to_detail, args);
```

### API Key
La API key de TMDB está en `local.properties`:
```
TMDB_API_KEY=eeca4b7dbd0c7bf4c3483702db599fe0
```
Se accede via `BuildConfig.TMDB_API_KEY`.

### Gradle Version Catalog
El proyecto usa `libs.versions.toml` para gestionar versiones de dependencias de forma centralizada.

### ViewPager2 fix
Los items del ViewPager2 deben tener un root con `match_parent`. Se resolvió envolviendo el MaterialCardView en un FrameLayout.

---

## 13. Cómo ejecutar

1. Abrir en Android Studio
2. Sync Gradle
3. Run ▶️ en emulador o dispositivo

O desde terminal:
```bash
./gradlew installDebug
~/Library/Android/sdk/platform-tools/adb shell am start -n com.example.movieapp/.MainActivity
```
