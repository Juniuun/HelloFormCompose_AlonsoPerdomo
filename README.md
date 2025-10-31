# 📱 HelloFormCompose  

**Autor/a:** Sara Alonso Perdomo  
**Fecha:** 31/10/2025  
**Versión de Android:** API 24 (Nougat – Android 7.0)  
**Versión del proyecto:** 1.0  

---

## 🧩 Descripción del proyecto  
**HelloFormCompose** es una aplicación sencilla desarrollada en **Kotlin** utilizando **Jetpack Compose** como herramienta principal para el diseño de la interfaz de usuario.  
La app permite al usuario escribir su nombre en un campo de texto y recibir un saludo personalizado al pulsar un botón. Además, incluye una pequeña interacción adicional que muestra una imagen especial si el nombre introducido es **"leon"** (sin importar mayúsculas o minúsculas).  

---

## ⚙️ Tecnología elegida y justificación  
- **Lenguaje:** Kotlin — lenguaje moderno, seguro y recomendado oficialmente para el desarrollo Android.  
- **Diseño de interfaz:** Jetpack Compose — framework declarativo que reemplaza al diseño con XML, permitiendo crear interfaces reactivas y más limpias en menos líneas de código.  
- **Entorno de desarrollo:** Android Studio — herramienta oficial de Google que ofrece integración total con Compose, vista previa dinámica y soporte de temas Material 3.  

---

## 💻 Configuración del entorno y ejecución  
1. Instalar **Android Studio** (versión Dolphin o superior).  
2. Crear un nuevo proyecto con plantilla **Empty Compose Activity** y nombre **HelloFormCompose**.  
3. Seleccionar el lenguaje **Kotlin** y establecer **API 24 (Android 7.0)** como mínimo SDK.  
4. Reemplazar el contenido de `MainActivity.kt` por el código del proyecto.  
5. Añadir en `res/drawable` la imagen `leon_image.png` que se mostrará al saludar a “leon”.  
6. Ejecutar el proyecto en:  
   - Un **emulador Android** (Pixel 4 o superior, Android 7.0+).  
   - O un **dispositivo físico** con la depuración USB habilitada.  

---

## 🗂️ Estructura del proyecto  
```bash
HelloFormXML/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/helloformxml/
│   │   │   │   └── MainActivity.kt        # Lógica y diseño de interfaz
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │       └── leon_image.jpg  # Imagen
│   │   │   │   
│   │   │   │               
│   │   └── AndroidManifest.xml            
├── build.gradle                           
└── README.md                              

```
---

## 📱 Perfil de despliegue

- **Versión SDK mínima:** 24 (Android 7.0 Nougat)  
- **Versión SDK objetivo:** 34 (Android 14)  
- **Dispositivo de prueba:** Emulador Pixel 4  
- **Resolución:** 1080 × 2340 px  
- **Densidad:** 440 dpi  

---

## 🚀 Funcionamiento de la app

1. El usuario introduce su nombre en el campo de texto.  
2. El campo tiene un **límite de 20 caracteres**.  
3. Si se alcanza el límite, el borde del campo **cambia a color de error**.  
4. Al pulsar el botón **“Saludar”**:
   - Si el campo está vacío → se muestra el mensaje **“Introduce tu nombre”**.  
   - Si el nombre es **“lLeon”** (sin importar mayúsculas) → se muestra un mensaje **“especial”** junto con una imagen.  
   - En cualquier otro caso → se muestra **“Hola, <nombre>”**.  
5. El teclado se **cierra automáticamente** al presionar el botón.  
6. El botón se **desactiva si el campo de texto está vacío**.

<img src="demostracion.gif" alt="Demostración" width="700">

---

## 🌟 Funcionalidades implementadas y detalles extra

- Uso de **rememberSaveable** para conservar el estado de los campos al rotar la pantalla.  
- Cierre del teclado con **LocalSoftwareKeyboardController**.  
- Campo con **validación dinámica** (máximo de 20 caracteres + borde de error).  
- Interacción visual con **imagen condicional** (`mostrarImagen`).  
- Estilo **Material 3** con colores adaptados al tema del sistema.  

---

## 🧠 Conclusión y aprendizajes

### Aprendizajes principales

- Construcción de **interfaces reactivas** con Jetpack Compose.  
- Uso de **remember** y **mutableStateOf** para manejar estados.  
- Manejo del **teclado virtual** en Compose.  
- Uso de **temas personalizados** mediante MaterialTheme.  
- Integración de **imágenes** como recursos visuales en Compose.  

### Limitaciones y retos

- El campo de texto no muestra un **contador visual** (solo limitación lógica).  
- El teclado puede **variar su comportamiento** según el dispositivo.  
- No se han implementado **animaciones** de entrada/salida de imagen.  
- El manejo de **cambios de orientación** no está totalmente optimizado.  
