# 📱 Actividad 12 - 🔐 App de Autenticación Biométrica

## 📋 Descripción

Aplicación Android que implementa autenticación biométrica (huella digital) utilizando la API BiometricPrompt de Android. La aplicación permite a los usuarios autenticarse de forma segura usando su huella digital registrada en el dispositivo.

## 🎯 Objetivos de aprendizaje

-  🔐 Implementación de autenticación biométrica en Android
-  📱 Uso de la API BiometricPrompt y BiometricManager
-  🎨 Diseño de interfaces intuitivas para seguridad
-  🔍 Manejo de diferentes estados de autenticación
-  ⚡ Gestión de permisos y compatibilidad de dispositivos

## 🛠️ Tecnologías utilizadas

-  🤖 **Android SDK**: API 23+ (Android 6.0+)
-  ☕ **Lenguaje**: Java
-  🔐 **BiometricPrompt**: androidx.biometric:biometric:1.1.0
-  🎨 **Material Design**: Material Components
-  🏗️ **Arquitectura**: MVC con helper classes

## 📱 Funcionalidades

### Características principales:

-  ✅ **Autenticación biométrica**: Utiliza BiometricPrompt para capturar huella digital
-  🔍 **Verificación de compatibilidad**: Detecta automáticamente si el dispositivo soporta autenticación biométrica
-  💬 **Feedback visual**: Mensajes claros de éxito, error y estados de autenticación
-  🎨 **Diseño intuitivo**: Interfaz moderna con Material Design
-  🛡️ **Manejo de errores**: Gestión robusta de diferentes escenarios de error

### Estados de autenticación:

-  🟢 **Éxito**: Huella reconocida correctamente
-  🔴 **Fallo**: Huella no reconocida
-  ⚠️ **Error**: Problemas técnicos o de hardware
-  🚫 **Cancelado**: Usuario cancela el proceso

## 🏗️ Arquitectura del proyecto
```
app/
├── src/main/
│ ├── java/com/lalo/act12/
│ │ ├── MainActivity.java # Actividad principal
│ │ └── BiometricHelper.java # Clase utilitaria para biometría
│ ├── res/
│ │ ├── layout/
│ │ │ └── activity_main.xml # Layout principal
│ │ ├── values/
│ │ │ ├── colors.xml # Paleta de colores
│ │ │ ├── strings.xml # Textos de la aplicación
│ │ │ └── themes.xml # Temas y estilos
│ │ ├── drawable/
│ │ │ └── ic_fingerprint.xml # Icono de huella
│ │ └── font/ # Fuentes personalizadas
│ └── AndroidManifest.xml # Configuración y permisos
└── build.gradle # Dependencias del proyecto
```

## 🚀 Instalación y configuración

### Prerrequisitos:
- Android Studio 4.2+
- SDK de Android con API 23+
- Dispositivo físico con sensor de huella digital (para pruebas completas)

### Pasos de instalación:

1. **Clonar el repositorio**:
   ```bash
   git clone https://github.com/tu-usuario/Actividad12.git
   cd Actividad12
   ```
2. **Abrir en Android Studio**:
   - Abrir Android Studio
   - Seleccionar "Open an Existing Project"
   - Navegar hasta la carpeta del proyecto
3. **Sincronizar dependencias**:
   - Android Studio descargará automáticamente las dependencias
   - Si hay problemas, usar "File" → "Sync Project with Gradle Files"
4. **Configurar dispositivo de prueba**:
   - Conectar dispositivo físico con USB debugging habilitado
   - Asegurarse de que el dispositivo tenga al menos una huella registrada

## 🧪 Pruebas

Ejecutar la aplicación:
1. Conectar dispositivo Android con sensor de huella
2. Presionar "Run" en Android Studio
3. Tocar el botón "Autenticar con huella"
4. Seguir las instrucciones del prompt biométrico

### Casos de prueba:
- ✅ Autenticación exitosa con huella registrada
- ❌ Intento de autenticación con huella no registrada
- 🚫 Cancelación del proceso de autenticación
- ⚠️ Prueba en dispositivos sin sensor biométrico

## 📸 Capturas de pantalla

[Aquí puedes agregar capturas de pantalla de la aplicación]

## 🔧 Configuración adicional

### Permisos requeridos:
```xml
<uses-permission android:name="android.permission.USE_FINGERPRINT" />
<uses-permission android:name="android.permission.USE_BIOMETRIC" />
```

### Compatibilidad:
- **Mínimo**: Android 6.0 (API 23)
- **Objetivo**: Android 12 (API 31)
- **Sensor**: Huella digital requerido para funcionalidad completa

## 🤝 Contribución

Este proyecto fue desarrollado como parte de la Actividad 12 del curso de desarrollo Android.

- **Desarrollador principal**: [Tu nombre]
- **Revisor de código**: hasanyfa

## 📄 Licencia

Este proyecto es para fines educativos como parte del curso de desarrollo de aplicaciones móviles.

## ❓ Preguntas de reflexión técnica

🤔 Responde de manera detallada y fundamentada:

1.  **🔄 ¿Qué diferencia hay entre un sensor de movimiento basado en hardware y uno basado en software?**
    Respuesta: [COMPLETA_CON_TU_RESPUESTA]

2.  **📊 ¿Cómo se puede acceder a los datos del sensor de movimiento en una aplicación Android?**
    Respuesta: [COMPLETA_CON_TU_RESPUESTA]

3.  **📱 Menciona tres ejemplos de aplicaciones que utilizan el sensor de movimiento**
    Respuesta:

    [COMPLETA_CON_TU_RESPUESTA]

4.  **💭 Reflexión personal del tema (mínimo 50 palabras)**
    Respuesta: [COMPLETA_CON_TU_RESPUESTA]

## 📈 Próximos pasos y mejoras

Funcionalidades adicionales que se podrían implementar:
- 🔐 Autenticación con reconocimiento facial
- 💾 Almacenamiento seguro de datos después de la autenticación
- 🔄 Integración con sistemas de autenticación en la nube
- 📊 Analytics de intentos de autenticación
- 🎨 Temas oscuro/claro
- 🌐 Soporte para múltiples idiomas

### Optimizaciones técnicas:
- 🧪 Cobertura de pruebas unitarias del 100%
- 📱 Pruebas de UI automatizadas con Espresso
- 🔧 Implementación de CI/CD pipeline
- 📊 Monitoreo de performance y crashes
