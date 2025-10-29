# GitHub Repository Watchers - Android App

Applicazione Android per la ricerca di repository GitHub, visualizzazione degli osservatori e
consultazione degli avatar.

## Architettura

L'applicazione segue l'architettura **MVVM (Model-View-ViewModel)** con separazione in layer:

- **Data Layer**: gestione delle chiamate API e modelli dati
    - `data/model`: data classes serializzabili
    - `data/remote`: servizi API Retrofit
    - `data/repository`: repository pattern per astrazione dati

- **Presentation Layer**: UI e logica di presentazione
    - `presentation/search`: schermata ricerca repository
    - `presentation/watchers`: lista osservatori
    - `presentation/profile`: visualizzazione avatar
    - `presentation/navigation`: gestione navigazione

## Tecnologie Utilizzate

- **Kotlin**
- **Jetpack Compose**: UI dichiarativa quidno non ho usato XML nonostante di compose l'ho usato poco
- **Material 3**: design system Google per non riutilizzare il vecchio material design
- **Navigation Compose**: navigazione tra schermate
- **Retrofit**: chiamate API REST classico cleint che viene usato che ormai è stato superato da ktor
- **Kotlinx Serialization**: parsing JSON per non usare moshi
- **Coil**: caricamento immagini libreria nativa di compose , non usare glide o picasso che sono
  vecchie
- **OkHttp**: client HTTP con logging interceptor
- **Coroutines**: gestione asincrona e concorrenza classio di android per non usare rxjava o
  rxkotlin o altro esempio async task che è deprecato

## Funzionalità

### 1. Ricerca Repository

- Campo di ricerca per query GitHub
- Lista risultati con nome repository e owner
- Navigazione verso lista osservatori al tap

### 2. Lista Osservatori

- Visualizzazione watchers del repository selezionato
- Avatar e username per ogni osservatore
- Navigazione verso dettaglio avatar al tap

### 3. Visualizzazione Avatar

- Display avatar full-screen dell'osservatore
- Visualizzazione username nella top bar

## Scelte di Design

### UI/UX

- **Tema scuro**: implementato schema colori consistente
    - Background primario: #111418
    - Background secondario: #283039
    - Testo primario: bianco
    - Testo secondario: #9CABBA

- **Navigazione**: back navigation implementata con icone nelle top bar
- **Loading states**: indicator centralizzato durante fetch dati
- **Error handling**: messaggi errore visualizzati all'utente

### Performance

- **Lazy loading**: utilizzo LazyColumn per liste efficienti
- **Image caching**: Coil gestisce automaticamente cache immagini
- **Timeout**: 30 secondi per connessioni API
- **Coroutines**: operazioni asincrone non bloccanti

## Assunzioni

1. **API Rate Limiting**: l'app non implementa autenticazione GitHub, quindi è soggetta ai limiti
   rate per richieste non autenticate (60 req/ora)

2. **Paginazione**: implementata paginazione base con limite 30 elementi per richiesta, senza
   infinite scroll

3. **Connettività**: l'app assume disponibilità connessione internet, mostra errori in caso di
   problemi network

4. **Avatar**: tutti gli utenti GitHub hanno un avatar, visualizzato tramite URL fornito dall'API

5. **Encoding URL**: gli URL avatar vengono encodati per gestione sicura nei navigation arguments

## Build e Installazione

### Requisiti

- Android Studio (versione recente)
- SDK Android 33+
- Gradle 8.x

### Generazione APK

```bash
./gradlew assembleRelease
```

L'APK viene generato in: `app/build/outputs/apk/release/app-release-unsigned.apk`

### Installazione

```bash
adb install app/build/outputs/apk/release/app-release-unsigned.apk
```

## API GitHub Utilizzate

- **Search Repositories**: `GET /search/repositories?q={query}`
- **Get Watchers**: `GET /repos/{owner}/{repo}/subscribers`

## Note Tecniche

- **minSdk**: 33 (Android 13)
- **targetSdk**:  36 // per fare questo progetto mi sono inspeirato ad un vecchio progretto sempre
  fatto da me in cui ho creato la stesssa applicazione ma in xml stesse api ecco i git 
- https://github.com/angiof/pokedexgit/tree/master/app/src/main/java/com/example/myapplicationrxretrofit
