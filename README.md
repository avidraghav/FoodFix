# FoodFix

An Android app that helps decide what to cook. Add your favorite meals, get random suggestions, or pick from your list.

## Features

- Add meals (e.g., Aloo Paratha, Matar Paneer)
- **Surprise Me** – get a random suggestion
- Choose from your meal list
- Persistent storage with Room database

## Tech Stack

- Kotlin, Jetpack Compose, Material3
- Room for local database
- MVVM architecture

## Requirements

- Android Studio
- minSdk 24, targetSdk 36

## Build

```bash
./gradlew assembleDebug
```

## Run

Connect a device or start an emulator, then:

```bash
./gradlew installDebug
adb shell am start -n com.raghav.foodfix/.MainActivity
```
