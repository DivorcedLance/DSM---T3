# 30 Días de Programación - App Android

Una aplicación Android desarrollada con Jetpack Compose que ofrece consejos diarios para mejorar como programador durante 30 días.

## 📱 Características

- **Lista interactiva de 30 días**: Cada día incluye un consejo único para programadores
- **Tarjetas expandibles**: Toca para ver detalles completos de cada sugerencia
- **Scroll automático**: Se posiciona automáticamente en el día actual del mes
- **Material Design 3**: Diseño moderno siguiendo las mejores prácticas de Google
- **Tema minimalista**: Esquema de colores blanco y negro elegante
- **Modo oscuro**: Soporte completo para tema claro y oscuro
- **Animaciones suaves**: Transiciones elegantes y animaciones de contenido
- **Completamente en español**: Interfaz y contenido en español

## 🎨 Diseño

### Paleta de Colores
- **Primario**: Negro (#000000) - Profesional y elegante
- **Secundario**: Blanco (#FFFFFF) - Limpio y minimalista  
- **Acentos**: Grises (#212121, #424242, #616161) - Sutiles y sofisticados

### Tipografía
- Fuente clara y legible con diferentes pesos para jerarquía visual
- Espaciado optimizado para fácil lectura
- Tamaños apropiados para diferentes elementos de UI

## 🏗️ Arquitectura

### Estructura del Proyecto
```
app/
├── src/main/java/com/example/a30days/
│   ├── data/
│   │   └── DaysRepository.kt          # Datos de los 30 días
│   ├── model/
│   │   └── Day.kt                     # Modelo de datos
│   ├── ui/
│   │   ├── components/
│   │   │   ├── DayCard.kt            # Tarjeta individual de día
│   │   │   └── WellnessStatsCard.kt  # Componente de estadísticas
│   │   ├── screens/
│   │   │   └── WellnessScreen.kt     # Pantalla principal
│   │   └── theme/
│   │       ├── Color.kt              # Colores del tema
│   │       ├── Theme.kt              # Configuración del tema
│   │       └── Type.kt               # Tipografía
│   └── MainActivity.kt               # Actividad principal
└── src/main/res/
    ├── drawable/                     # Imágenes e iconos
    ├── values/
    │   └── strings.xml               # Textos de la aplicación
    └── ...
```

### Componentes Principales

1. **DayCard**: Tarjeta individual que muestra:
   - Número del día
   - Título de la actividad
   - Imagen representativa
   - Descripción expandible con animación

2. **WellnessStatsCard**: Componente de progreso que incluye:
   - Círculo de progreso visual
   - Estadísticas de días completados/restantes
   - Estado motivacional dinámico

3. **WellnessScreen**: Pantalla principal con:
   - Lista scrollable de todos los días
   - Tarjeta de estadísticas en la parte superior
   - Navigation bar con branding

## 🔧 Tecnologías Utilizadas

- **Kotlin**: Lenguaje de programación principal
- **Jetpack Compose**: Framework de UI moderno y declarativo
- **Material Design 3**: Sistema de diseño de Google
- **Android Architecture Components**: Componentes de arquitectura recomendados
- **Gradle**: Sistema de construcción

## 📚 Contenido del Programa

El programa incluye 30 actividades cuidadosamente seleccionadas:

1. **Configura tu Entorno** - Optimiza tu IDE y herramientas de desarrollo
2. **Aprende un Atajo Nuevo** - Mejora tu velocidad con atajos de teclado
3. **Refactoriza Código Legacy** - Aplica principios SOLID y clean code
4. **Escribe Tests Unitarios** - Implementa testing para prevenir bugs
5. **Documenta tu Código** - Escribe documentación clara y útil
... y 25 consejos más para ser un mejor programador

## 🚀 Cómo Ejecutar

1. Clona el repositorio
2. Abre el proyecto en Android Studio
3. Sincroniza las dependencias de Gradle
4. Ejecuta la aplicación en un dispositivo o emulador

## 📋 Requisitos

- Android Studio Arctic Fox o superior
- Android SDK 24 o superior
- Kotlin 1.9 o superior

## 🎯 Características Implementadas según los Lineamientos

✅ **Tema elegido**: "30 Días de Programación" - Consejos para mejorar como programador  
✅ **30 sugerencias únicas**: Cada día tiene un consejo específico para desarrolladores  
✅ **Texto e imágenes**: Cada sugerencia incluye título, descripción e imagen  
✅ **Lista scrolleable**: Implementada con LazyColumn de Compose  
✅ **Material Design**: Colores, tipografía y formas siguiendo las guías  
✅ **Animaciones**: Tarjetas expandibles con animaciones suaves  
✅ **Recursos organizados**: Strings externalizados y drawables organizados  
✅ **Imports correctos**: Todos los imports están organizados y son necesarios  

## 🎨 Personalización

La app está diseñada para ser fácilmente personalizable:

- **Colores**: Modifica `Color.kt` para cambiar la paleta
- **Contenido**: Actualiza `strings.xml` y `DaysRepository.kt` para nuevo contenido
- **Imágenes**: Reemplaza los drawables en la carpeta `res/drawable/`
- **Animaciones**: Ajusta las duraciones y efectos en los componentes

## 📱 Capturas de Pantalla

La aplicación presenta un diseño limpio y moderno con:
- Interfaz intuitiva y fácil de navegar
- Colores relajantes inspirados en el bienestar
- Animaciones suaves que mejoran la experiencia del usuario
- Soporte completo para modo oscuro

## 🤝 Contribuciones

Este proyecto fue desarrollado como parte del curso de Android con Jetpack Compose, siguiendo las mejores prácticas de desarrollo móvil y diseño de Material Design.

---

Desarrollado con ❤️ usando Jetpack Compose