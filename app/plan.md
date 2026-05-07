# Plan completo: Migración PeliculasApp (React Native → Android Nativo Java)

> **Ubicación del proyecto nuevo**: `/Users/valentinzalazar/Desktop/PeliculasApp/newmovieapp/`
> **Lenguaje**: Java
> **Arquitectura**: MVVM + Retrofit + Glide + ViewModel + LiveData

---

## 1. Objetivo general

Migrar la app React Native `PeliculasApp` (consume TheMovieDB API) a un proyecto Android Studio nativo en Java con XML layouts, manteniendo el diseño visual del original. Se ejecuta la **migración completa (Home + Detail)** pero se organiza la entrega académica en **2 fases**:

- **Entrega 1**: debe cumplir **TODOS los requisitos de Nota 4 + TODOS los requisitos de Nota 10** (en HomeScreen).
- **Entrega final**: agrega DetailScreen + pulido final + informe de ambas pantallas.

---

## 2. Decisiones técnicas confirmadas

| Aspecto | Valor |
|---|---|
| Lenguaje | **Java** |
| Arquitectura | MVVM (Model-View-ViewModel) |
| Networking | Retrofit 2 + OkHttp + Gson |
| Async | Retrofit `Call<T>.enqueue(Callback)` + `AtomicInteger` para paralelismo |
| Imágenes | Glide 4.16.0 |
| State | `ViewModel` + `LiveData` |
| Navegación | Navigation Component + Fragments + Safe Args |
| Package | `com.example.newmovieapp` |
| minSdk / targetSdk / compileSdk | 24 / 34 / 34 |
| Java version | 17 |
| API Key | `BuildConfig.TMDB_API_KEY` desde `local.properties` |
| ViewBinding | Habilitado |
| Diseño visual | Idéntico al original (paleta `#084F6A`, `#75CEDB`, white) |

---

## 3. Requisitos académicos (deben cumplirse en Entrega 1)

### 3.1 OBLIGATORIOS — Nota 4

Todos deben estar presentes en la **pantalla elegida (HomeScreen)**. Si falta UNO, la entrega se considera desaprobada.

| # | Requisito | Cómo se cumple en este plan |
|---|---|---|
| 1 | Seleccionar UNA pantalla e informe descriptivo | HomeScreen elegida + `INFORME.md` con mock/flujo |
| 2 | ConstraintLayout | Layout raíz de `fragment_home.xml` y `activity_main.xml` |
| 3 | LinearLayout vertical | Dentro del NestedScrollView (contenedor principal del Home) |
| 4 | LinearLayout horizontal | Barra "⭐ Mis Favoritos" + botón "Limpiar" + HorizontalScrollView de favoritos |
| 5 | Button | `btnClearFavoritos` ("Limpiar favoritos"), + botones dinámicos opcionales |
| 6 | TextView | Título "Cartelera", labels "Popular", "Top Rated", "Upcoming", textos de cada favorito |
| 7 | Contenidos realistas con imágenes | Posters y backdrops reales de TheMovieDB cargados con Glide |
| 8 | Evento aplicado | `OnClickListener` en posters (agrega favorito), en botón "Limpiar" (borra todos), en items favoritos (remueve individual) |
| 9 | Elemento dinámico creado en Java (fuera del XML) | `addFavoriteDynamically(Movie)` infla `item_favorito.xml` en Java y lo agrega con `llFavoritos.addView(view)` |
| 10 | Commits distribuidos por ambos miembros | Lo maneja el usuario (repartir implementación) |

### 3.2 PARA LLEGAR A 10 — Should have

| # | Requisito | Cómo se cumple en este plan |
|---|---|---|
| 1 | Informe por pantalla con flujo de uso | `INFORME.md` con descripción detallada de HomeScreen, wireframe y flujo |
| 2 | Colores/diseño cuidados | Paleta TMDB (azul oscuro → turquesa → blanco), tipografía jerárquica, elevations y radii consistentes |
| 3 | Variables de String organizadas | `res/values/strings.xml` — TODO texto visible (sin strings hardcodeados en layouts ni código) |
| 4 | Variables de Dimensiones organizadas | `res/values/dimens.xml` — fontSizes, spacings, radii, elevations, tamaños de posters |
| 5 | Variables de Colores organizadas | `res/values/colors.xml` — toda la paleta con nombres semánticos |
| 6 | Comportamiento dinámico | Click en poster → favorito aparece en barra; Click en favorito → se remueve; Click en "Limpiar" → vacía todo |
| 7 | Múltiples interacciones | Swipe carrusel, scroll horizontal listas, scroll vertical general, click agregar/quitar favoritos, click limpiar |
| 8 | Conventional Commits | `feat:`, `fix:`, `refactor:`, `docs:`, `style:`, `chore:` |

---

## 4. División de entregas

### 4.1 Entrega 1 (nota 4 + nota 10)

**Incluye**:
- Setup completo del proyecto Android Studio.
- **Data layer completo** (modelos, Retrofit, repository) — sirve para las dos pantallas.
- **HomeScreen completa**: ConstraintLayout + LinearLayouts + Button + TextViews + ViewPager2 carrusel + 3 RecyclerViews horizontales + sistema dinámico de favoritos.
- **Informe/mock** de HomeScreen (`INFORME.md`).
- Commits distribuidos con Conventional Commits.
- Recursos organizados en `colors.xml`, `strings.xml`, `dimens.xml`.

**NO incluye** (queda para Entrega final):
- DetailFragment funcional.
- Navegación real a Detail (pero el nav_graph.xml ya está preparado con placeholder).

### 4.2 Entrega final

**Agrega**:
- `DetailFragment.java` + `DetailViewModel.java` + `DetailViewModelFactory.java`.
- `CastAdapter.java` + `item_cast.xml`.
- `fragment_detail.xml` completo.
- Navegación Home → Detail con Safe Args (pasando `Movie` Parcelable).
- Informe extendido con ambas pantallas.
- Pulido visual y manejo de errores/estados vacíos.

---

## 5. Estructura de carpetas completa

```
newmovieapp/
├── .gitignore
├── build.gradle                                    (project-level)
├── settings.gradle
├── gradle.properties
├── local.properties                                ← TMDB_API_KEY (NO versionar)
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties
├── gradlew
├── gradlew.bat
├── plan.md                                         ← este archivo
├── INFORME.md                                      ← informe académico
└── app/
    ├── build.gradle                                (module-level)
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/example/newmovieapp/
        │   ├── MainActivity.java
        │   ├── data/
        │   │   ├── model/
        │   │   │   ├── Movie.java                  (Parcelable)
        │   │   │   ├── MovieFull.java              (Entrega final)
        │   │   │   ├── MovieDBResponse.java
        │   │   │   ├── Genre.java
        │   │   │   ├── ProductionCompany.java      (Entrega final)
        │   │   │   ├── SpokenLanguage.java         (Entrega final)
        │   │   │   ├── Cast.java                   (Entrega final)
        │   │   │   └── CreditsResponse.java        (Entrega final)
        │   │   ├── remote/
        │   │   │   ├── MovieDBApi.java
        │   │   │   ├── RetrofitClient.java
        │   │   │   └── ApiKeyInterceptor.java
        │   │   └── repository/
        │   │       ├── MovieRepository.java
        │   │       └── FavoritesRepository.java
        │   ├── ui/
        │   │   ├── home/
        │   │   │   ├── HomeFragment.java
        │   │   │   ├── HomeViewModel.java
        │   │   │   └── adapters/
        │   │   │       ├── MoviePosterAdapter.java
        │   │   │       ├── HorizontalMoviesAdapter.java
        │   │   │       └── MoviePageTransformer.java
        │   │   ├── detail/                          (Entrega final)
        │   │   │   ├── DetailFragment.java
        │   │   │   ├── DetailViewModel.java
        │   │   │   ├── DetailViewModelFactory.java
        │   │   │   └── adapters/
        │   │   │       └── CastAdapter.java
        │   │   └── common/
        │   │       ├── UiState.java
        │   │       └── OnMovieClickListener.java    (interface funcional)
        │   └── util/
        │       ├── Constants.java
        │       └── CurrencyFormatter.java
        └── res/
            ├── drawable/
            │   ├── bg_gradient_home.xml
            │   ├── bg_rounded_white.xml
            │   ├── bg_poster_rounded.xml
            │   ├── bg_detail_bottom_rounded.xml
            │   ├── bg_button_primary.xml
            │   ├── ic_star_outline.xml
            │   ├── ic_arrow_back.xml
            │   ├── ic_favorite.xml
            │   ├── ic_close.xml
            │   └── placeholder_poster.xml
            ├── layout/
            │   ├── activity_main.xml
            │   ├── fragment_home.xml
            │   ├── fragment_detail.xml              (Entrega final)
            │   ├── item_movie_poster_large.xml
            │   ├── item_movie_poster_small.xml
            │   ├── item_cast.xml                    (Entrega final)
            │   └── item_favorito.xml
            ├── navigation/
            │   └── nav_graph.xml
            ├── mipmap-*/                             (iconos launcher auto)
            └── values/
                ├── colors.xml
                ├── strings.xml
                ├── dimens.xml
                ├── themes.xml
                └── styles.xml
```

---

## 6. Configuración Gradle completa

### 6.1 `build.gradle` (project-level)
```groovy
plugins {
    id 'com.android.application' version '8.2.2' apply false
    id 'androidx.navigation.safeargs' version '2.7.7' apply false
}
```

### 6.2 `app/build.gradle` (module-level)
```groovy
plugins {
    id 'com.android.application'
    id 'androidx.navigation.safeargs'
}

android {
    namespace 'com.example.newmovieapp'
    compileSdk 34

    defaultConfig {
        applicationId "com.example.newmovieapp"
        minSdk 24
        targetSdk 34
        versionCode 1
        versionName "1.0"

        // TMDB_API_KEY desde local.properties
        def props = new Properties()
        props.load(new FileInputStream(rootProject.file('local.properties')))
        buildConfigField "String", "TMDB_API_KEY", "\"${props['TMDB_API_KEY']}\""
    }

    buildFeatures {
        viewBinding true
        buildConfig true
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_17
        targetCompatibility JavaVersion.VERSION_17
    }
}

dependencies {
    // AndroidX base
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'androidx.core:core:1.13.1'
    implementation 'com.google.android.material:material:1.11.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'

    // Lifecycle (ViewModel + LiveData)
    implementation 'androidx.lifecycle:lifecycle-viewmodel:2.7.0'
    implementation 'androidx.lifecycle:lifecycle-livedata:2.7.0'
    implementation 'androidx.lifecycle:lifecycle-runtime:2.7.0'

    // Fragment
    implementation 'androidx.fragment:fragment:1.6.2'

    // Navigation
    implementation 'androidx.navigation:navigation-fragment:2.7.7'
    implementation 'androidx.navigation:navigation-ui:2.7.7'

    // RecyclerView + ViewPager2
    implementation 'androidx.recyclerview:recyclerview:1.3.2'
    implementation 'androidx.viewpager2:viewpager2:1.1.0'

    // Retrofit + OkHttp + Gson
    implementation 'com.squareup.retrofit2:retrofit:2.9.0'
    implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
    implementation 'com.squareup.okhttp3:okhttp:4.12.0'
    implementation 'com.squareup.okhttp3:logging-interceptor:4.12.0'

    // Glide
    implementation 'com.github.bumptech.glide:glide:4.16.0'
    annotationProcessor 'com.github.bumptech.glide:compiler:4.16.0'
}
```

### 6.3 `local.properties`
```properties
sdk.dir=/Users/valentinzalazar/Library/Android/sdk
TMDB_API_KEY=eeca4b7dbd0c7bf4c3483702db599fe0
```

### 6.4 `AndroidManifest.xml`
```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android">
    <uses-permission android:name="android.permission.INTERNET"/>
    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE"/>

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:theme="@style/Theme.NewMovieApp">

        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN"/>
                <category android:name="android.intent.category.LAUNCHER"/>
            </intent-filter>
        </activity>
    </application>
</manifest>
```

---

## 7. Recursos XML — contenido completo

### 7.1 `res/values/colors.xml`
```xml
<resources>
    <color name="primary_dark">#084F6A</color>
    <color name="primary_light">#75CEDB</color>
    <color name="white">#FFFFFF</color>
    <color name="black">#000000</color>
    <color name="gray">#808080</color>
    <color name="red">#FF0000</color>
    <color name="shadow">#000000</color>
    <color name="text_primary">#000000</color>
    <color name="text_secondary">#80000000</color>
    <color name="transparent">#00000000</color>
</resources>
```

### 7.2 `res/values/strings.xml`
```xml
<resources>
    <string name="app_name">NewMovieApp</string>
    <string name="title_cartelera">Cartelera</string>
    <string name="label_popular">Popular</string>
    <string name="label_top_rated">Top Rated</string>
    <string name="label_upcoming">Upcoming</string>
    <string name="label_mis_favoritos">⭐ Mis Favoritos</string>
    <string name="btn_limpiar">Limpiar</string>
    <string name="label_historia">Historia</string>
    <string name="label_presupuesto">Presupuesto</string>
    <string name="label_actores">Actores</string>
    <string name="desc_poster">Poster de la película</string>
    <string name="desc_back_button">Volver atrás</string>
    <string name="desc_star_rating">Rating de la película</string>
    <string name="desc_favorite_icon">Icono de favorito</string>
    <string name="error_loading">Error al cargar películas</string>
    <string name="empty_favorites">No hay favoritos todavía</string>
</resources>
```

### 7.3 `res/values/dimens.xml`
```xml
<resources>
    <!-- Text sizes -->
    <dimen name="text_title">30sp</dimen>
    <dimen name="text_section">23sp</dimen>
    <dimen name="text_body_lg">18sp</dimen>
    <dimen name="text_body">16sp</dimen>
    <dimen name="text_body_sm">15sp</dimen>
    <dimen name="text_caption">14sp</dimen>
    <dimen name="text_small">12sp</dimen>

    <!-- Radii -->
    <dimen name="radius_xl">25dp</dimen>
    <dimen name="radius_lg">18dp</dimen>
    <dimen name="radius_md">10dp</dimen>

    <!-- Elevations -->
    <dimen name="elevation_high">10dp</dimen>
    <dimen name="elevation_mid">9dp</dimen>

    <!-- Poster sizes -->
    <dimen name="poster_large_w">300dp</dimen>
    <dimen name="poster_large_h">420dp</dimen>
    <dimen name="poster_small_w">140dp</dimen>
    <dimen name="poster_small_h">200dp</dimen>
    <dimen name="poster_mini_w">40dp</dimen>
    <dimen name="poster_mini_h">60dp</dimen>

    <!-- Cast -->
    <dimen name="cast_photo_size">50dp</dimen>

    <!-- Carousel -->
    <dimen name="carousel_height">440dp</dimen>
    <dimen name="horizontal_slider_height">270dp</dimen>

    <!-- Spacing -->
    <dimen name="spacing_xs">4dp</dimen>
    <dimen name="spacing_sm">7dp</dimen>
    <dimen name="spacing_md">15dp</dimen>
    <dimen name="spacing_lg">20dp</dimen>
    <dimen name="spacing_xl">30dp</dimen>

    <!-- Back button position -->
    <dimen name="back_button_top">30dp</dimen>
    <dimen name="back_button_left">5dp</dimen>
    <dimen name="back_button_size">55dp</dimen>
</resources>
```

### 7.4 `res/values/themes.xml`
```xml
<resources xmlns:tools="http://schemas.android.com/tools">
    <style name="Theme.NewMovieApp" parent="Theme.Material3.Light.NoActionBar">
        <item name="colorPrimary">@color/primary_dark</item>
        <item name="colorPrimaryVariant">@color/primary_light</item>
        <item name="android:statusBarColor">@android:color/transparent</item>
        <item name="android:windowTranslucentStatus">false</item>
        <item name="android:windowLightStatusBar" tools:targetApi="m">false</item>
    </style>
</resources>
```

### 7.5 Drawables clave

**`bg_gradient_home.xml`**:
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <gradient
        android:type="linear"
        android:angle="315"
        android:startColor="@color/primary_dark"
        android:centerColor="@color/primary_light"
        android:endColor="@color/white"/>
</shape>
```

**`bg_rounded_white.xml`**:
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <solid android:color="@color/white"/>
    <corners android:radius="@dimen/radius_md"/>
</shape>
```

**`bg_button_primary.xml`**:
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <solid android:color="@color/primary_dark"/>
    <corners android:radius="@dimen/radius_md"/>
    <padding android:left="16dp" android:right="16dp" android:top="8dp" android:bottom="8dp"/>
</shape>
```

**`bg_detail_bottom_rounded.xml`** (Entrega final):
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <solid android:color="@color/white"/>
    <corners
        android:bottomLeftRadius="@dimen/radius_xl"
        android:bottomRightRadius="@dimen/radius_xl"/>
</shape>
```

Vectores (importar desde Android Studio → New → Vector Asset):
- `ic_star_outline` → Material Icons "star_outline"
- `ic_arrow_back` → Material Icons "arrow_back"
- `ic_favorite` → Material Icons "favorite"
- `ic_close` → Material Icons "close"

---

## 8. Layouts XML — contenido completo

### 8.1 `activity_main.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <androidx.fragment.app.FragmentContainerView
        android:id="@+id/nav_host_fragment"
        android:name="androidx.navigation.fragment.NavHostFragment"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:defaultNavHost="true"
        app:navGraph="@navigation/nav_graph"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### 8.2 `fragment_home.xml` — estructura detallada (cumple TODOS los requisitos)

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- CUMPLE: ConstraintLayout raíz -->
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/homeRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@drawable/bg_gradient_home">

    <androidx.core.widget.NestedScrollView
        android:id="@+id/scrollView"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent">

        <!-- CUMPLE: LinearLayout vertical -->
        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:paddingBottom="@dimen/spacing_lg">

            <!-- CUMPLE: TextView -->
            <TextView
                android:id="@+id/tvTitleCartelera"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/title_cartelera"
                android:textSize="@dimen/text_title"
                android:textStyle="bold"
                android:textColor="@color/white"
                android:layout_marginStart="@dimen/spacing_lg"
                android:layout_marginTop="@dimen/spacing_lg"/>

            <!-- ViewPager2 carrusel (Now Playing) -->
            <androidx.viewpager2.widget.ViewPager2
                android:id="@+id/vpNowPlaying"
                android:layout_width="match_parent"
                android:layout_height="@dimen/carousel_height"
                android:clipToPadding="false"
                android:clipChildren="false"
                android:paddingStart="40dp"
                android:paddingEnd="40dp"/>

            <!-- CUMPLE: LinearLayout horizontal (barra de favoritos + botón) -->
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:orientation="horizontal"
                android:gravity="center_vertical"
                android:paddingHorizontal="@dimen/spacing_lg"
                android:paddingVertical="@dimen/spacing_md">

                <TextView
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_weight="1"
                    android:text="@string/label_mis_favoritos"
                    android:textSize="@dimen/text_section"
                    android:textStyle="bold"
                    android:textColor="@color/white"/>

                <!-- CUMPLE: Button -->
                <Button
                    android:id="@+id/btnClearFavoritos"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="@string/btn_limpiar"
                    android:background="@drawable/bg_button_primary"
                    android:textColor="@color/white"/>
            </LinearLayout>

            <!-- Contenedor dinámico de favoritos (se llena en Java) -->
            <HorizontalScrollView
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:scrollbars="none">

                <LinearLayout
                    android:id="@+id/llFavoritos"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:orientation="horizontal"
                    android:paddingHorizontal="@dimen/spacing_md"/>
            </HorizontalScrollView>

            <!-- Popular -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/label_popular"
                android:textSize="@dimen/text_title"
                android:textStyle="bold"
                android:textColor="@color/white"
                android:layout_marginStart="@dimen/spacing_lg"
                android:layout_marginTop="@dimen/spacing_lg"/>

            <androidx.recyclerview.widget.RecyclerView
                android:id="@+id/rvPopular"
                android:layout_width="match_parent"
                android:layout_height="@dimen/horizontal_slider_height"
                android:clipToPadding="false"
                android:paddingHorizontal="@dimen/spacing_md"/>

            <!-- Top Rated -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/label_top_rated"
                android:textSize="@dimen/text_title"
                android:textStyle="bold"
                android:textColor="@color/white"
                android:layout_marginStart="@dimen/spacing_lg"
                android:layout_marginTop="@dimen/spacing_lg"/>

            <androidx.recyclerview.widget.RecyclerView
                android:id="@+id/rvTopRated"
                android:layout_width="match_parent"
                android:layout_height="@dimen/horizontal_slider_height"
                android:clipToPadding="false"
                android:paddingHorizontal="@dimen/spacing_md"/>

            <!-- Upcoming -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/label_upcoming"
                android:textSize="@dimen/text_title"
                android:textStyle="bold"
                android:textColor="@color/white"
                android:layout_marginStart="@dimen/spacing_lg"
                android:layout_marginTop="@dimen/spacing_lg"/>

            <androidx.recyclerview.widget.RecyclerView
                android:id="@+id/rvUpcoming"
                android:layout_width="match_parent"
                android:layout_height="@dimen/horizontal_slider_height"
                android:clipToPadding="false"
                android:paddingHorizontal="@dimen/spacing_md"/>
        </LinearLayout>
    </androidx.core.widget.NestedScrollView>

    <!-- Loading indicator centrado -->
    <ProgressBar
        android:id="@+id/progressBar"
        style="?android:attr/progressBarStyleLarge"
        android:layout_width="100dp"
        android:layout_height="100dp"
        android:indeterminateTint="@color/red"
        android:visibility="gone"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### 8.3 `item_movie_poster_large.xml` (ViewPager2)
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="@dimen/poster_large_w"
    android:layout_height="@dimen/poster_large_h"
    android:layout_marginHorizontal="@dimen/spacing_sm"
    android:layout_marginBottom="@dimen/spacing_lg"
    app:cardCornerRadius="@dimen/radius_lg"
    app:cardElevation="@dimen/elevation_high">

    <ImageView
        android:id="@+id/ivPoster"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:scaleType="centerCrop"
        android:contentDescription="@string/desc_poster"/>
</com.google.android.material.card.MaterialCardView>
```

### 8.4 `item_movie_poster_small.xml` (RecyclerViews horizontales)
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="@dimen/poster_small_w"
    android:layout_height="@dimen/poster_small_h"
    android:layout_marginHorizontal="@dimen/spacing_sm"
    app:cardCornerRadius="@dimen/radius_lg"
    app:cardElevation="@dimen/elevation_high">

    <ImageView
        android:id="@+id/ivPoster"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:scaleType="centerCrop"
        android:contentDescription="@string/desc_poster"/>
</com.google.android.material.card.MaterialCardView>
```

### 8.5 `item_favorito.xml` (elemento dinámico)
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:background="@drawable/bg_rounded_white"
    android:layout_margin="@dimen/spacing_xs"
    android:padding="@dimen/spacing_sm"
    android:gravity="center_vertical"
    android:elevation="@dimen/elevation_mid">

    <ImageView
        android:id="@+id/ivFavPoster"
        android:layout_width="@dimen/poster_mini_w"
        android:layout_height="@dimen/poster_mini_h"
        android:scaleType="centerCrop"
        android:contentDescription="@string/desc_poster"/>

    <LinearLayout
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:paddingStart="@dimen/spacing_sm"
        android:paddingEnd="@dimen/spacing_sm"
        android:gravity="center_vertical">

        <TextView
            android:id="@+id/tvFavTitle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:maxWidth="120dp"
            android:maxLines="1"
            android:ellipsize="end"
            android:textSize="@dimen/text_caption"
            android:textStyle="bold"
            android:textColor="@color/text_primary"/>

        <TextView
            android:id="@+id/tvFavRating"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/text_small"
            android:textColor="@color/gray"/>
    </LinearLayout>
</LinearLayout>
```

### 8.6 `res/navigation/nav_graph.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<navigation xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    app:startDestination="@id/homeFragment">

    <fragment
        android:id="@+id/homeFragment"
        android:name="com.example.newmovieapp.ui.home.HomeFragment"
        android:label="Home">
        <action
            android:id="@+id/action_home_to_detail"
            app:destination="@id/detailFragment"/>
    </fragment>

    <fragment
        android:id="@+id/detailFragment"
        android:name="com.example.newmovieapp.ui.detail.DetailFragment"
        android:label="Detail">
        <argument
            android:name="movie"
            app:argType="com.example.newmovieapp.data.model.Movie"/>
    </fragment>
</navigation>
```

---

## 9. Clases Java — responsabilidades detalladas

### 9.1 Data Layer

**`util/Constants.java`**
```java
public class Constants {
    public static final String BASE_URL = "https://api.themoviedb.org/3/movie/";
    public static final String IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500";
    public static final String LANGUAGE = "es-ES";
}
```

**`data/model/Movie.java`** — implementa Parcelable (para Safe Args).
Campos: `id`, `title`, `originalTitle`, `overview`, `posterPath`, `backdropPath`, `voteAverage`, `releaseDate`, `popularity`, `voteCount`, `adult`, `video`, `originalLanguage`, `genreIds`. Usar `@SerializedName("poster_path")` para campos snake_case.

Implementación Parcelable:
- Constructor por defecto.
- Constructor vacío para Gson.
- Constructor `Movie(Parcel in)`.
- `writeToParcel(Parcel dest, int flags)`.
- `describeContents()` retorna 0.
- `public static final Creator<Movie> CREATOR`.
- Getters para todos los campos.

**`data/model/MovieDBResponse.java`**:
```java
public class MovieDBResponse {
    private int page;
    private List<Movie> results;
    @SerializedName("total_pages") private int totalPages;
    @SerializedName("total_results") private int totalResults;
    // getters
}
```

**`data/remote/ApiKeyInterceptor.java`**:
```java
public class ApiKeyInterceptor implements Interceptor {
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request original = chain.request();
        HttpUrl url = original.url().newBuilder()
                .addQueryParameter("api_key", BuildConfig.TMDB_API_KEY)
                .addQueryParameter("language", Constants.LANGUAGE)
                .build();
        return chain.proceed(original.newBuilder().url(url).build());
    }
}
```

**`data/remote/MovieDBApi.java`**:
```java
public interface MovieDBApi {
    @GET("now_playing") Call<MovieDBResponse> getNowPlaying();
    @GET("popular") Call<MovieDBResponse> getPopular();
    @GET("top_rated") Call<MovieDBResponse> getTopRated();
    @GET("upcoming") Call<MovieDBResponse> getUpcoming();
    @GET("{movieId}") Call<MovieFull> getMovieDetail(@Path("movieId") int id);
    @GET("{movieId}/credits") Call<CreditsResponse> getMovieCredits(@Path("movieId") int id);
}
```

**`data/remote/RetrofitClient.java`** — singleton:
```java
public class RetrofitClient {
    private static MovieDBApi api;
    public static MovieDBApi getApi() {
        if (api == null) {
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);
            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(new ApiKeyInterceptor())
                    .addInterceptor(logging)
                    .build();
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(Constants.BASE_URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
            api = retrofit.create(MovieDBApi.class);
        }
        return api;
    }
}
```

**`data/repository/MovieRepository.java`**:
```java
public class MovieRepository {
    public interface RepoCallback<T> {
        void onSuccess(T data);
        void onError(String message);
    }

    public static class HomeData {
        public List<Movie> nowPlaying, popular, topRated, upcoming;
    }

    public void getHomeMovies(RepoCallback<HomeData> callback) {
        HomeData acc = new HomeData();
        AtomicInteger pending = new AtomicInteger(4);
        AtomicBoolean errored = new AtomicBoolean(false);

        // nowPlaying
        RetrofitClient.getApi().getNowPlaying().enqueue(new Callback<MovieDBResponse>() {
            @Override public void onResponse(Call<MovieDBResponse> c, Response<MovieDBResponse> r) {
                if (r.isSuccessful() && r.body() != null) acc.nowPlaying = r.body().getResults();
                if (pending.decrementAndGet() == 0 && !errored.get()) callback.onSuccess(acc);
            }
            @Override public void onFailure(Call<MovieDBResponse> c, Throwable t) {
                if (errored.compareAndSet(false, true)) callback.onError(t.getMessage());
            }
        });
        // repetir para popular, topRated, upcoming...
    }
}
```

**`data/repository/FavoritesRepository.java`**:
```java
public class FavoritesRepository {
    private static final Set<Integer> favoriteIds = new HashSet<>();
    public static boolean add(int id) { return favoriteIds.add(id); }
    public static boolean remove(int id) { return favoriteIds.remove(id); }
    public static boolean contains(int id) { return favoriteIds.contains(id); }
    public static void clear() { favoriteIds.clear(); }
}
```

### 9.2 UI Layer

**`ui/common/UiState.java`** — clase genérica:
```java
public class UiState<T> {
    public enum Status { LOADING, SUCCESS, ERROR }
    public final Status status;
    public final T data;
    public final String errorMessage;
    private UiState(Status s, T d, String e) { this.status=s; this.data=d; this.errorMessage=e; }
    public static <T> UiState<T> loading() { return new UiState<>(Status.LOADING, null, null); }
    public static <T> UiState<T> success(T data) { return new UiState<>(Status.SUCCESS, data, null); }
    public static <T> UiState<T> error(String msg) { return new UiState<>(Status.ERROR, null, msg); }
}
```

**`ui/common/OnMovieClickListener.java`**:
```java
public interface OnMovieClickListener {
    void onMovieClick(Movie movie);
}
```

**`ui/home/HomeViewModel.java`**:
```java
public class HomeViewModel extends ViewModel {
    private final MutableLiveData<UiState<MovieRepository.HomeData>> uiState = new MutableLiveData<>();
    private final MovieRepository repository = new MovieRepository();

    public HomeViewModel() { loadMovies(); }

    public LiveData<UiState<MovieRepository.HomeData>> getUiState() { return uiState; }

    private void loadMovies() {
        uiState.setValue(UiState.loading());
        repository.getHomeMovies(new MovieRepository.RepoCallback<MovieRepository.HomeData>() {
            @Override public void onSuccess(MovieRepository.HomeData data) { uiState.postValue(UiState.success(data)); }
            @Override public void onError(String msg) { uiState.postValue(UiState.error(msg)); }
        });
    }
}
```

**`ui/home/adapters/MoviePosterAdapter.java`** — para ViewPager2:
- Layout: `item_movie_poster_large.xml`.
- ViewHolder: bind → Glide carga poster + `itemView.setOnClickListener` invoca el `OnMovieClickListener`.

**`ui/home/adapters/HorizontalMoviesAdapter.java`** — para RecyclerView horizontal:
- Layout: `item_movie_poster_small.xml`.
- Mismo patrón.

**`ui/home/adapters/MoviePageTransformer.java`**:
```java
public class MoviePageTransformer implements ViewPager2.PageTransformer {
    @Override
    public void transformPage(@NonNull View page, float position) {
        float scale = 0.9f + (1 - Math.abs(position)) * 0.1f;
        float alpha = 0.9f + (1 - Math.abs(position)) * 0.1f;
        page.setScaleX(scale);
        page.setScaleY(scale);
        page.setAlpha(alpha);
    }
}
```

**`ui/home/HomeFragment.java`** — fragmento principal:

Responsabilidades:
1. Inflar `fragment_home.xml` con ViewBinding.
2. Obtener `HomeViewModel` con `new ViewModelProvider(this).get(HomeViewModel.class)`.
3. `viewModel.getUiState().observe(getViewLifecycleOwner(), state -> { ... })`:
   - LOADING → `progressBar.visibility = VISIBLE`.
   - SUCCESS → `progressBar.visibility = GONE`; conectar adapters.
   - ERROR → Snackbar/Toast.
4. Configurar ViewPager2:
   ```java
   MoviePosterAdapter adapter = new MoviePosterAdapter(data.nowPlaying, this::addFavoriteDynamically);
   binding.vpNowPlaying.setAdapter(adapter);
   binding.vpNowPlaying.setOffscreenPageLimit(3);
   binding.vpNowPlaying.setPageTransformer(new MoviePageTransformer());
   ```
5. Configurar 3 RecyclerViews horizontales con `LinearLayoutManager.HORIZONTAL`.
6. Click en cualquier poster → `addFavoriteDynamically(movie)` (evento + elemento dinámico).
7. `btnClearFavoritos.setOnClickListener`:
   ```java
   binding.llFavoritos.removeAllViews();
   FavoritesRepository.clear();
   ```
8. WindowInsets:
   ```java
   ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
       int top = insets.getInsets(WindowInsetsCompat.Type.systemBars()).top;
       v.setPadding(0, top, 0, 0);
       return insets;
   });
   ```

**Método dinámico clave** `addFavoriteDynamically(Movie movie)`:
```java
private void addFavoriteDynamically(Movie movie) {
    if (!FavoritesRepository.add(movie.getId())) return; // evita duplicados
    View item = LayoutInflater.from(getContext())
            .inflate(R.layout.item_favorito, binding.llFavoritos, false);
    TextView title = item.findViewById(R.id.tvFavTitle);
    TextView rating = item.findViewById(R.id.tvFavRating);
    ImageView poster = item.findViewById(R.id.ivFavPoster);

    title.setText(movie.getTitle());
    rating.setText("★ " + movie.getVoteAverage());
    Glide.with(this).load(Constants.IMAGE_BASE_URL + movie.getPosterPath())
            .placeholder(R.drawable.placeholder_poster).into(poster);

    // Click en favorito → lo remueve
    item.setOnClickListener(v -> {
        binding.llFavoritos.removeView(item);
        FavoritesRepository.remove(movie.getId());
    });

    binding.llFavoritos.addView(item); // ← ELEMENTO DINÁMICO CREADO EN JAVA
}
```

**`MainActivity.java`**:
```java
public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }
}
```

---

## 10. Fases de implementación paso a paso

### Fase A — Setup proyecto Android Studio
1. Abrir Android Studio → New Project → Empty Views Activity → **Java** → minSdk 24 → package `com.example.newmovieapp` → Save location: `/Users/valentinzalazar/Desktop/PeliculasApp/newmovieapp/`.
2. Agregar `TMDB_API_KEY=eeca4b7dbd0c7bf4c3483702db599fe0` a `local.properties`.
3. Editar `build.gradle` (project) con plugin de Safe Args.
4. Editar `app/build.gradle` con todas las dependencias, `buildFeatures { viewBinding true; buildConfig true }`, `buildConfigField` leyendo `local.properties`.
5. Editar `AndroidManifest.xml` con permisos Internet + theme.
6. Sync Gradle → verificar build limpio.
7. **Commit**: `chore: configurar proyecto android studio con dependencias iniciales`

### Fase B — Recursos XML (strings, colors, dimens, themes, drawables)
8. Crear `colors.xml` completo.
9. Crear `strings.xml` completo.
10. Crear `dimens.xml` completo.
11. Crear `themes.xml`.
12. Crear drawables: `bg_gradient_home.xml`, `bg_rounded_white.xml`, `bg_button_primary.xml`, `placeholder_poster.xml`, `bg_poster_rounded.xml`.
13. Importar vectores Material Icons: `ic_star_outline`, `ic_arrow_back`, `ic_favorite`, `ic_close`.
14. Crear `res/navigation/nav_graph.xml`.
15. **Commit**: `feat: agregar recursos base (colores, strings, dimens, drawables)`

### Fase C — Data Layer
16. `util/Constants.java`.
17. Crear todos los modelos Java en `data/model/`. `Movie.java` con Parcelable completo.
18. `data/remote/ApiKeyInterceptor.java`.
19. `data/remote/MovieDBApi.java`.
20. `data/remote/RetrofitClient.java`.
21. `data/repository/MovieRepository.java` con `getHomeMovies()` (4 calls paralelos).
22. `data/repository/FavoritesRepository.java`.
23. **Commit**: `feat: implementar data layer con retrofit y repository`

### Fase D — ViewModel Home
24. `ui/common/UiState.java`.
25. `ui/common/OnMovieClickListener.java`.
26. `ui/home/HomeViewModel.java`.
27. **Commit**: `feat: agregar HomeViewModel con estados de carga`

### Fase E — UI Home (ENTREGA 1 completa)
28. `MainActivity.java` + `activity_main.xml`.
29. `item_movie_poster_large.xml`.
30. `item_movie_poster_small.xml`.
31. `item_favorito.xml`.
32. `fragment_home.xml` (con ConstraintLayout raíz, LinearLayouts V/H, Button, TextViews, ViewPager2, 3 RVs, ProgressBar).
33. `MoviePosterAdapter.java`.
34. `HorizontalMoviesAdapter.java`.
35. `MoviePageTransformer.java`.
36. `HomeFragment.java` — completo con `addFavoriteDynamically()` y `btnClearFavoritos`.
37. **Commits**:
    - `feat: crear HomeFragment con carrusel y listas horizontales`
    - `feat: implementar sistema dinamico de favoritos en java`
    - `feat: agregar boton limpiar favoritos con evento onClick`

### Fase F — Informe académico (ENTREGA 1)
38. Crear `newmovieapp/INFORME.md` con:
    - Descripción de HomeScreen (propósito, contenido).
    - Flujo de uso paso a paso.
    - Wireframe / mock visual (puede ser ASCII art o imagen referenciada).
    - Listado de componentes Android usados (ConstraintLayout, LinearLayouts, Button, TextView, RecyclerView, ViewPager2).
    - Descripción de interacciones y comportamiento dinámico.
    - Paleta de colores elegida y justificación.
39. **Commit**: `docs: agregar informe de HomeScreen`

### Fase G — Verificación Entrega 1
40. `./gradlew clean assembleDebug` — sin errores.
41. Instalar en emulador API 24+ o dispositivo real.
42. Checklist Entrega 1 (ver sección 11.1).
43. **Commit**: `chore: verificar entrega 1`

### Fase H — DetailScreen (ENTREGA FINAL)
44. `data/model/MovieFull.java`, `Genre.java`, `ProductionCompany.java`, `SpokenLanguage.java`, `Cast.java`, `CreditsResponse.java`.
45. Extender `MovieDBApi.java` con endpoints `/{id}` y `/{id}/credits`.
46. Extender `MovieRepository.java` con `getMovieDetail(int id, RepoCallback<DetailData>)`.
47. `util/CurrencyFormatter.java` con `NumberFormat.getCurrencyInstance(Locale.US)`.
48. `ui/detail/DetailViewModel.java` + `DetailViewModelFactory.java`.
49. `fragment_detail.xml` (ConstraintLayout + póster 70% + títulos + ProgressBar + sección detalles + RV cast + botón back).
50. `item_cast.xml`.
51. `ui/detail/adapters/CastAdapter.java`.
52. `DetailFragment.java` con Safe Args.
53. En `HomeFragment`, cambiar `addFavoriteDynamically` por `findNavController().navigate(HomeFragmentDirections.actionHomeToDetail(movie))` (o ofrecer ambos: click corto navega, click largo agrega favorito).
54. **Commits**:
    - `feat: agregar DetailFragment con info completa de pelicula`
    - `feat: implementar navegacion Home a Detail con safe args`
    - `feat: agregar lista de actores con CastAdapter`

### Fase I — Pulido y Entrega final
55. Ajustar efecto snap del ViewPager2.
56. Manejo de `poster_path == null` y `profile_path == null`.
57. Mensajes de error con Snackbar.
58. Verificar paridad visual con app React Native.
59. Actualizar `INFORME.md` con Detail.
60. **Commit**: `docs: completar informe con pantalla Detail`

---

## 11. Checklists de verificación

### 11.1 Checklist Entrega 1 (debe cumplir TODO)

**Obligatorios Nota 4**:
- [ ] `fragment_home.xml` tiene `ConstraintLayout` como raíz.
- [ ] `fragment_home.xml` tiene al menos un `LinearLayout` vertical.
- [ ] `fragment_home.xml` tiene al menos un `LinearLayout` horizontal.
- [ ] Existe un `Button` funcional (`btnClearFavoritos`).
- [ ] Hay múltiples `TextView`.
- [ ] Las imágenes son reales de TMDB, cargadas con Glide.
- [ ] Al menos un elemento tiene evento aplicado (OnClickListener en posters y botones).
- [ ] Se agrega al menos un elemento dinámicamente creado en Java vía `addView()`.
- [ ] Commits distribuidos entre ambos miembros del equipo.

**Para Nota 10**:
- [ ] Informe `INFORME.md` con descripción y flujo de HomeScreen.
- [ ] Todos los textos están en `strings.xml` (no hardcoded).
- [ ] Todas las dimensiones están en `dimens.xml`.
- [ ] Toda la paleta está en `colors.xml`.
- [ ] Comportamiento dinámico: click en poster agrega favorito; click en favorito lo remueve; botón "Limpiar" vacía todos.
- [ ] Múltiples interacciones: swipe carrusel, scroll horizontal, scroll vertical, clicks variados.
- [ ] Commits con Conventional Commits (feat:, fix:, docs:, etc.).

**Funcional**:
- [ ] Build `./gradlew assembleDebug` sin errores.
- [ ] App corre en emulador API 24+.
- [ ] Loading aparece inicialmente (ProgressBar rojo).
- [ ] Las 4 categorías cargan (now playing, popular, top rated, upcoming).
- [ ] Carrusel con efecto snap funciona.
- [ ] Scroll vertical fluido.
- [ ] Rotación de pantalla preserva estado (ViewModel).

### 11.2 Checklist Entrega final

- [ ] Todo lo de Entrega 1.
- [ ] DetailFragment funcional.
- [ ] Navegación Home → Detail con Safe Args pasa `Movie` correctamente.
- [ ] Póster grande ocupa ~70% de pantalla.
- [ ] Rating + géneros + overview + budget + cast visibles.
- [ ] Budget formateado como `$XXX,XXX,XXX.00`.
- [ ] Cast horizontal con fotos circulares (radius 10).
- [ ] Botón back vuelve a Home preservando estado.
- [ ] `profile_path == null` maneja correctamente (oculta ImageView).
- [ ] `INFORME.md` describe ambas pantallas.

---

## 12. Conventional Commits — ejemplos

```
feat: agregar HomeFragment con carrusel de peliculas
feat: implementar sistema dinamico de favoritos en java
feat: agregar boton limpiar favoritos con onclick
feat: configurar retrofit con interceptor para api key
feat: crear adapters para ViewPager2 y RecyclerViews horizontales
feat: agregar navegacion home a detail con safe args   (Entrega final)
feat: implementar DetailFragment con info completa     (Entrega final)
fix: corregir padding del status bar con windowinsets
fix: manejar poster_path nulo en adapters
refactor: extraer CurrencyFormatter a util
refactor: mover paralelizacion de requests a repository
style: ajustar colores del gradient background
style: unificar elevations y border radius de cards
docs: agregar informe de HomeScreen
docs: completar informe con pantalla Detail           (Entrega final)
chore: configurar gradle y dependencias iniciales
chore: agregar gradle wrapper
```

---

## 13. Equivalencias React Native → Android Java (tabla completa)

| React Native | Android Java | Detalles |
|---|---|---|
| `react-native-snap-carousel` | `ViewPager2` + `PageTransformer` | `clipToPadding=false`, `offscreenPageLimit=3`, escala+alpha en position |
| `FlatList horizontal` | `RecyclerView` + `LinearLayoutManager.HORIZONTAL` | Sin scrollbar por defecto |
| `LinearGradient ['#084F6A','#75CEDB','white']` | `GradientDrawable` XML | `startColor` + `centerColor` + `endColor` + `angle` |
| Ionicons `star-outline`, `arrow-back-outline` | Material Icons Vector Assets | `ic_star_outline`, `ic_arrow_back` |
| `ActivityIndicator size={100} color='red'` | `ProgressBar` 100dp + `indeterminateTint` | `style="?android:attr/progressBarStyleLarge"` |
| `useSafeAreaInsets().top` | `ViewCompat.setOnApplyWindowInsetsListener` | o `fitsSystemWindows=true` |
| `currency-formatter.format(v, {code:'USD'})` | `NumberFormat.getCurrencyInstance(Locale.US).format(v)` | |
| `axios.create({baseURL, params})` | `Retrofit` + `OkHttpClient` + `ApiKeyInterceptor` | Interceptor agrega query params globales |
| `Promise.all([...])` | `AtomicInteger` + 4x `Call.enqueue()` | Incrementa counter en cada callback, cuando llega a 0 emite resultado |
| `useState` + `useEffect` | `MutableLiveData` en `ViewModel` | ViewModel sobrevive rotaciones |
| `navigation.navigate('X', movie)` | `findNavController().navigate(Directions.actionXToY(movie))` | Con Safe Args + Parcelable |
| `Image source={{uri}}` | `Glide.with(v).load(url).into(iv)` | Caché, placeholder, transformaciones |
| `TouchableOpacity onPress` | `View.setOnClickListener(v -> ...)` | Feedback con `?attr/selectableItemBackground` |
| `ScrollView` | `NestedScrollView` | Compatible con RecyclerViews dentro |

---

## 14. Riesgos y mitigaciones

| Riesgo | Mitigación |
|---|---|
| Parcelable manual en Java es verboso | Aceptar boilerplate (solo Movie necesita Parcelable). Alternativa: usar `Serializable` en Safe Args (menos performante pero más simple) |
| Paralelización sin coroutines | Patrón `AtomicInteger` contador es sólido. Alternativa: RxJava3 (agrega complejidad) |
| Gradient 3-stop con coordenadas custom | XML con `angle` aproxima bien. Si no, fallback a Custom View con `android.graphics.LinearGradient` |
| API Key en APK (aunque esté en BuildConfig) | Es key pública de TMDB, riesgo aceptable. Para producción usar backend intermediario |
| Listas horizontales dentro de NestedScrollView | Configurar `setNestedScrollingEnabled(false)` en cada RecyclerView si hay conflicto de scroll |
| Memoria: imágenes grandes | Glide gestiona caché automáticamente; usar `w500` de TMDB (no `original`) |

---

## 15. Informe académico (estructura sugerida `INFORME.md`)

```markdown
# Informe Técnico — NewMovieApp

## 1. Descripción general
App Android nativa en Java para explorar películas (TheMovieDB).

## 2. Pantalla elegida: HomeScreen
### 2.1 Propósito
Mostrar catálogo de películas en 4 categorías + sistema de favoritos.

### 2.2 Componentes Android utilizados
- ConstraintLayout (raíz)
- LinearLayout vertical (contenedor principal)
- LinearLayout horizontal (barra de favoritos)
- Button (btnClearFavoritos)
- TextView (títulos, labels)
- ViewPager2 (carrusel)
- RecyclerView x3 (listas horizontales)
- HorizontalScrollView + LinearLayout dinámico (favoritos)
- ImageView (posters vía Glide)

### 2.3 Flujo de uso
1. Usuario abre la app → se muestra loading.
2. Se cargan 4 categorías en paralelo desde TMDB.
3. Usuario hace swipe en carrusel para ver películas en cines.
4. Usuario scrollea vertical para ver Popular, Top Rated, Upcoming.
5. Click en cualquier poster → se agrega a "Mis Favoritos" (elemento creado dinámicamente en Java).
6. Click en favorito → se remueve.
7. Click en botón "Limpiar" → vacía toda la sección de favoritos.

### 2.4 Mock / wireframe
[Imagen o ASCII art del layout]

### 2.5 Paleta de colores
- Primary Dark: #084F6A (azul profundo)
- Primary Light: #75CEDB (turquesa)
- Blanco, negro, gris, rojo para acentos.

### 2.6 Interacciones
- Swipe horizontal en carrusel
- Scroll horizontal en listas
- Scroll vertical general
- Click para agregar/quitar favoritos
- Click para limpiar todos
```

---

## 16. Resumen ejecutivo

1. **Ubicación**: `/Users/valentinzalazar/Desktop/PeliculasApp/newmovieapp/`
2. **Lenguaje**: Java
3. **Arquitectura**: MVVM + Retrofit + Glide + LiveData + Navigation Component
4. **Entrega 1**: HomeScreen completa con TODOS los requisitos (nota 4 + nota 10) + informe.
5. **Entrega final**: agregar DetailScreen + navegación + pulido + informe extendido.
6. **Elemento dinámico obligatorio**: sistema de favoritos (`llFavoritos.addView(item)` en Java).
7. **Todos los recursos organizados** en `strings.xml`, `colors.xml`, `dimens.xml`.
8. **Conventional Commits** distribuidos entre ambos miembros.

Plan listo para ejecutar fase por fase.
