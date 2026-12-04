# Posts

Android-приложение со списком публикаций из [JSONPlaceholder](https://jsonplaceholder.typicode.com).

- Список публикаций: заголовок и короткий текст (`GET /posts`).
- Экран деталей публикации (`GET /posts/{id}`).
- Индикатор загрузки, обработка сетевых ошибок с кнопкой повтора.
- Светлая и тёмная тема, анимации переходов между экранами.

## APK

Готовый APK лежит в [Releases](https://github.com/Ivasilev5/posts-app/releases/latest).

## Стек

- Kotlin, Coroutines, StateFlow
- Jetpack Compose, Material 3
- Retrofit, OkHttp, kotlinx.serialization
- Navigation Compose (type-safe маршруты)
- Koin
- JUnit 5, AssertK, kotlinx-coroutines-test
- ktlint

## Архитектура

MVVM + UDF, слои по Clean Architecture в одном модуле:

```
com.ivasilev.posts
├── data          Retrofit API, DTO, мапперы, реализация репозитория, safeCall
├── domain        модели, интерфейс репозитория, Result и DataError
├── presentation  экраны, ViewModel, UiState, навигация, дизайн-система
└── di            Koin-модули
```

- У каждого экрана один `UiState`, ViewModel отдаёт его через `StateFlow`.
- Сетевые вызовы оборачиваются в `safeCall`: исключения превращаются в типизированный `Result<T, DataError.Network>`, а ошибки на экране показываются через `UiText` из строковых ресурсов.
- `Root`-композабл получает ViewModel, `Screen`-композабл принимает только состояние и лямбды, поэтому для него есть превью всех состояний.

## Запуск

Требования: Android Studio с поддержкой AGP 9.4, JDK 17, Android SDK 37. Минимальная версия Android — 8.0 (API 26).

```bash
git clone https://github.com/Ivasilev5/posts-app.git
```

Открыть проект в Android Studio, дождаться синхронизации Gradle и запустить конфигурацию `app`.

Или из командной строки:

```bash
./gradlew installDebug
```

## Тесты и проверки

```bash
./gradlew testDebugUnitTest
```

```bash
./gradlew ktlintCheck
```

Юнит-тесты покрывают `safeCall` (маппинг исключений и HTTP-кодов в ошибки) и обе ViewModel (загрузка, ошибка, повтор).
