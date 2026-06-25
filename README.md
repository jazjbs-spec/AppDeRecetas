<div align="center">

# 📖 APP DE RECETAS

Aplicación móvil desarrollada en **Kotlin** utilizando **Jetpack Compose**, cuyo objetivo es demostrar la implementación de **Navigation Compose**, **ViewModel** y la arquitectura básica de navegación entre pantallas mediante una lista de recetas y su detalle.

</div>

---

## 📱 DESCRIPCIÓN

La aplicación permite visualizar una lista de recetas y consultar la información detallada de cada una. Al seleccionar una receta, el usuario es dirigido a una segunda pantalla donde se muestran sus ingredientes y modo de preparación.

El proyecto fue desarrollado como evidencia de aprendizaje para la Unidad 4 de la asignatura **Programación de Dispositivos Móviles**, aplicando los conceptos de navegación y arquitectura con Jetpack Compose.

---

## ✨ FUNCIONALIDADES

* Lista de recetas.
* Pantalla de detalle de cada receta.
* Navegación entre pantallas mediante Navigation Compose.
* Paso del ID de la receta entre rutas.
* Gestión de la lógica mediante ViewModel.
* Interfaz desarrollada completamente con Jetpack Compose.
* Botón para regresar a la pantalla principal.

---

## 🛠 TECNOLOGÍAS UTILIZADAS

* Kotlin
* Android Studio
* Jetpack Compose
* Material Design 3
* Navigation Compose
* ViewModel
* Gradle Kotlin DSL
* Git
* GitHub

---

## 📂 ESTRUCTURA DEL PROYECTO

```
AppDeRecetas
│
├── app
│   ├── src
│   │   ├── main
│   │   │   ├── java
│   │   │   ├── res
│   │   │   └── AndroidManifest.xml
│   │   └── build.gradle.kts
│   │
│   └── proguard-rules.pro
│
├── gradle
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## 📸 EVIDENCIA

La aplicación cuenta con dos pantallas principales:

* Lista de Recetas.
* Detalle de la receta seleccionada.

Durante la ejecución se implementa la navegación mediante **NavHost** y **Navigation Controller**, enviando el identificador de la receta seleccionada para mostrar su información correspondiente.

---

## 🎯 OBJETIVO ACADÉMICO

Aplicar los conocimientos de:

* Arquitectura basada en ViewModel.
* Navigation Compose.
* Navegación entre pantallas.
* Paso de argumentos mediante rutas.
* Desarrollo de interfaces modernas con Jetpack Compose.

---

## 👩‍💻 DESARROLLADO POR

**Jazmin Bustillos**

Licenciatura en Ciencias de la Informática

Instituto Politécnico Nacional - UPIICSA

---

## 📄 LICENCIA

Proyecto desarrollado únicamente con fines académicos.
