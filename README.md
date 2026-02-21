# Kotlin Desktop Lesson 12: Animations & Animated Dashboard

Animated dashboard built with Kotlin Compose Desktop featuring spring physics, crossfade transitions, and infinite animations.

## Features
- animateIntAsState, animateFloatAsState, animateDpAsState for reactive value animations
- animateColorAsState for smooth color transitions
- spring() physics with dampingRatio and stiffness for bouncy animations
- AnimatedVisibility with fadeIn + slideInVertically enter transitions
- Crossfade for smooth content switching between tabs
- updateTransition for coordinating arrow rotation and visibility
- rememberInfiniteTransition for shimmer effects and pulsing indicators
- Canvas drawArc for animated progress ring indicators
- Staggered card entrance with LaunchedEffect and delay

## Tech Stack
- Kotlin 2.1.0
- Compose Multiplatform 1.7.3
- Material3
- Animation API, Canvas API, Spring Physics
- Gradle 8.10

## Run
```bash
gradle wrapper --gradle-version 8.10
./gradlew run
```

## Tutorial
Watch the full tutorial: [Kotlin Desktop #12 - Animations & Animated Dashboard](https://youtube.com/...)

Taught by CelesteAI
