# HiveChatCompose
HiveChatCompose is a modern chat UI built entirely with Jetpack Compose.  
It demonstrates clean architecture, reusable UI components, dynamic themes, and flexible message layouts that can be used in any real-world messaging application.

This project is ideal for learning advanced Compose UI patterns, experimenting with multiple chat designs, or using it as a starter template for your next chat-based app.

---
## Overview
HiveChatCompose focuses on:
- Clean & modular architecture (MVVM + Compose)
- Smooth animations and transitions
- A visually appealing chat experience
- Easy-to-extend components
- Accessibility-conscious theming

It is built with readability and scalability in mind so developers can understand, modify, and extend it easily.

---
## Features
* Jetpack Compose user interface
* Three chat layouts (Classic, Compact, Beehive)
* Dynamic theme switching (Light, Dark, High-Contrast)
* Reusable message bubble components
* Clean ViewModel-driven message handling
* Lightweight, simple architecture
* Professional and easy-to-read code
---
## Tech Stack

* Kotlin  
* Jetpack Compose (Material 3)  
* MVVM Architecture  
* StateFlow / MutableStateFlow  
* Android Studio Ladybug  
* Basic WebSocket structure
---

## Project Structure

**The project is organized for clarity, scalability, and ease of development.**

        HiveChatCompose
        │ 
        ├──  app/
        ├── src/main/java/com/example/hivechatcompose
        ├── data/
        │    ├── model/             // Message data model
        │    └── messaging/         // WebSocket client and repository
        ├── ui/
        │    ├── chat/
        │    │    ├── ChatViewModel.kt
        │    │    ├── ChatScreen.kt
        │    │    ├── layouts/      // Classic, Compact, Beehive chat layouts
        │    │    └── components/   // MessageBubble, MessageInput, HexTile, etc.
        │    │
        │    ├── MainActivity.kt    // Entry point for the app
        │    └── HiveChatApp.kt     // App-level Compose Setup (MaterialTheme wrapper)
        └── theme/
             ├── AppTheme.kt
             ├── LightTheme.kt
             ├── DarkTheme.kt
             └── HighContrastTheme.kt
---
## Contributing

Contributions are always welcome!

Feel free to open:

* Issues

* Pull Requests

* Discussions

Help improve layouts, themes, or components.

## License
Copyright (c) 2025 Naga Chakali

You are free to use, modify, and distribute the code with proper attribution.