# Material Design 3 y Animaciones en 30Days App

## 📋 Índice
1. [Sistema de Colores Material Design 3](#sistema-de-colores-material-design-3)
2. [Sistema de Formas (Shapes)](#sistema-de-formas-shapes)
3. [Componentes Material Design 3](#componentes-material-design-3)
4. [Sistema de Animaciones](#sistema-de-animaciones)
5. [Tipografía Material Design](#tipografía-material-design)
6. [Elevaciones y Sombras](#elevaciones-y-sombras)

---

## 🎨 Sistema de Colores Material Design 3

### Archivo: `Color.kt`
Implementamos el sistema completo de tokens de color de Material Design 3:

```kotlin
// Colores Primarios
val Primary = Color(0xFF1976D2)          // Azul principal
val OnPrimary = Color(0xFFFFFFFF)        // Texto sobre primario
val PrimaryContainer = Color(0xFFE3F2FD) // Contenedor primario
val OnPrimaryContainer = Color(0xFF0D47A1) // Texto sobre contenedor primario

// Colores Secundarios
val Secondary = Color(0xFF388E3C)        // Verde secundario
val OnSecondary = Color(0xFFFFFFFF)      // Texto sobre secundario
val SecondaryContainer = Color(0xFFE8F5E8) // Contenedor secundario

// Colores Terciarios
val Tertiary = Color(0xFFFF9800)         // Naranja terciario
val OnTertiary = Color(0xFFFFFFFF)       // Texto sobre terciario
val TertiaryContainer = Color(0xFFFFF3E0) // Contenedor terciario

// Sistema de Superficies
val Surface = Color(0xFFFFFBFE)          // Superficie base
val SurfaceVariant = Color(0xFFF5F5F5)   // Variante de superficie
val OnSurface = Color(0xFF1C1B1F)        // Texto sobre superficie
val OnSurfaceVariant = Color(0xFF49454F) // Texto sobre variante de superficie

// Colores de Error
val Error = Color(0xFFD32F2F)            // Rojo de error
val OnError = Color(0xFFFFFFFF)          // Texto sobre error
val ErrorContainer = Color(0xFFFDE7E7)   // Contenedor de error
```

### Esquemas de Color para Temas Claro y Oscuro

```kotlin
// Tema Claro
private val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = OnPrimaryContainer,
    // ... más tokens
)

// Tema Oscuro
private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    // ... más tokens
)
```

---

## 🔷 Sistema de Formas (Shapes)

### Archivo: `Shape.kt`
Implementamos un sistema de 5 niveles de formas según Material Design 3:

```kotlin
val Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),   // Chips, badges pequeños
    small = RoundedCornerShape(8.dp),        // Botones, cards pequeños
    medium = RoundedCornerShape(12.dp),      // Cards medianos, dialogs
    large = RoundedCornerShape(16.dp),       // Cards grandes, sheets
    extraLarge = RoundedCornerShape(28.dp)   // FABs, componentes destacados
)

// Formas Personalizadas
object CustomShapes {
    val projectCard = RoundedCornerShape(16.dp)
    val expandedCard = RoundedCornerShape(
        topStart = 16.dp,
        topEnd = 16.dp,
        bottomStart = 24.dp,
        bottomEnd = 24.dp
    )
    val categoryBadge = RoundedCornerShape(12.dp)
    val dayIndicator = RoundedCornerShape(8.dp)
}
```

### Uso en Componentes

```kotlin
// En DayCard.kt
Card(
    shape = RoundedCornerShape(16.dp), // Forma personalizada para cards
    // ...
)

// Card del indicador de día
Card(
    shape = RoundedCornerShape(8.dp), // Forma small para indicadores
    // ...
)
```

---

## 🧩 Componentes Material Design 3

### ElevatedCard
Reemplazamos `Card` tradicional con `ElevatedCard` para mejor adherencia a MD3:

```kotlin
// En ProjectFullScreen.kt
ElevatedCard(
    modifier = modifier.fillMaxWidth(),
    shape = if (isExpanded) CustomShapes.expandedCard else CustomShapes.projectCard,
    colors = CardDefaults.elevatedCardColors(
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
    ),
    elevation = CardDefaults.elevatedCardElevation(
        defaultElevation = if (isExpanded) 8.dp else 4.dp,
        pressedElevation = if (isExpanded) 12.dp else 8.dp
    )
)
```

### LinearProgressIndicator
Indicador de progreso moderno con colores semánticos:

```kotlin
// En WellnessScreen.kt
LinearProgressIndicator(
    progress = { currentProgress },
    modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp),
    color = MaterialTheme.colorScheme.primary,
    trackColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
    strokeCap = StrokeCap.Round
)
```

### TopAppBar Mejorado
TopAppBar con contadores de día y mejor tipografía:

```kotlin
TopAppBar(
    title = {
        Column {
            Text(
                text = "30 Days Challenge",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Día $currentDay de 30",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    },
    colors = TopAppBarDefaults.topAppBarColors(
        containerColor = MaterialTheme.colorScheme.surfaceVariant
    )
)
```

---

## ⚡ Sistema de Animaciones

### Animaciones de Expansión
Implementamos animaciones suaves para la expansión de contenido:

```kotlin
// En DayCard.kt
Card(
    modifier = modifier
        .fillMaxWidth()
        .animateContentSize(
            animationSpec = tween(
                durationMillis = 300,
                easing = LinearOutSlowInEasing // Easing de Material Design
            )
        )
)
```

### Animaciones de Rotación
Rotación suave del ícono de expansión:

```kotlin
val rotationState by animateFloatAsState(
    targetValue = if (expanded) 180f else 0f,
    animationSpec = tween(
        durationMillis = 300,
        easing = LinearOutSlowInEasing
    ),
    label = "rotation"
)

Icon(
    imageVector = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
    modifier = Modifier.rotate(rotationState)
)
```

### Animaciones de Navegación
Transiciones suaves entre pantallas con Spring animations:

```kotlin
// Configuración implícita en NavHost
composable("wellnessScreen") {
    // Transiciones automáticas de Material Motion
}
```

### Especificaciones de Animación

| Tipo de Animación | Duración | Easing | Uso |
|-------------------|----------|--------|-----|
| **Content Size** | 300ms | LinearOutSlowInEasing | Expansión de cards |
| **Rotation** | 300ms | LinearOutSlowInEasing | Rotación de íconos |
| **Fade** | 250ms | FastOutSlowInEasing | Aparición de elementos |
| **Scale** | 200ms | OvershootInterpolator | Feedback táctil |

---

## 📝 Tipografía Material Design

### Escala Tipográfica
Utilizamos la escala tipográfica completa de Material Design 3:

```kotlin
// En Theme.kt (implícito con MaterialTheme)
Text(
    text = title,
    style = MaterialTheme.typography.headlineSmall,    // 24sp, títulos principales
    fontWeight = FontWeight.SemiBold
)

Text(
    text = description,
    style = MaterialTheme.typography.bodyLarge,        // 16sp, cuerpo de texto
    lineHeight = MaterialTheme.typography.bodyLarge.lineHeight
)

Text(
    text = "DÍA",
    style = MaterialTheme.typography.labelSmall,       // 12sp, etiquetas
    fontWeight = FontWeight.Medium
)

Text(
    text = day.id.toString(),
    style = MaterialTheme.typography.titleLarge,       // 22sp, títulos destacados
    fontWeight = FontWeight.Bold
)
```

### Jerarquía Tipográfica Utilizada

| Estilo | Tamaño | Uso en la App |
|--------|--------|---------------|
| **headlineSmall** | 24sp | Títulos de cards, nombres de proyectos |
| **titleLarge** | 22sp | Números de día, títulos importantes |
| **bodyLarge** | 16sp | Descripciones de proyectos |
| **bodySmall** | 14sp | Subtítulos, información secundaria |
| **labelSmall** | 12sp | Etiquetas, badges, indicadores |

---

## 🏔️ Elevaciones y Sombras

### Sistema de Elevación
Implementamos elevaciones consistentes según Material Design 3:

```kotlin
// Elevaciones Estándar
CardDefaults.cardElevation(
    defaultElevation = 2.dp     // Elevación base para cards
)

CardDefaults.elevatedCardElevation(
    defaultElevation = 4.dp,    // Elevación para ElevatedCard
    pressedElevation = 8.dp,    // Elevación al presionar
    focusedElevation = 6.dp,    // Elevación al enfocar
    hoveredElevation = 6.dp     // Elevación al hacer hover
)

// Elevaciones Dinámicas
elevation = CardDefaults.elevatedCardElevation(
    defaultElevation = if (isExpanded) 8.dp else 4.dp,
    pressedElevation = if (isExpanded) 12.dp else 8.dp
)
```

### Jerarquía de Elevación

| Componente | Elevación | Estado |
|------------|-----------|--------|
| **Surface** | 0dp | Base |
| **Card Normal** | 2dp | Contenido estándar |
| **ElevatedCard** | 4dp | Contenido destacado |
| **ElevatedCard Expandido** | 8dp | Contenido expandido |
| **ElevatedCard Pressed** | 12dp | Interacción táctil |

---

## 🎯 Mejores Prácticas Implementadas

### ✅ Colores
- **Token System**: Uso completo del sistema de tokens de MD3
- **Contraste**: Ratios de contraste accesibles (4.5:1 mínimo)
- **Consistencia**: Paleta coherente entre modo claro y oscuro
- **Semántica**: Colores con significado claro (primary, secondary, error)

### ✅ Formas
- **Jerarquía**: 5 niveles de esquinas redondeadas
- **Consistencia**: Formas coherentes por tipo de componente
- **Personalización**: Formas custom para estados especiales
- **Progresión**: Aumento lógico de radio por importancia

### ✅ Animaciones
- **Duración**: Timing apropiado (200-300ms)
- **Easing**: Curvas de Material Motion
- **Performance**: Animaciones optimizadas
- **Propósito**: Cada animación tiene función clara

### ✅ Componentes
- **Modernos**: Uso de componentes MD3 (ElevatedCard, LinearProgressIndicator)
- **Estados**: Manejo apropiado de estados interactivos
- **Accesibilidad**: ContentDescription y roles semánticos
- **Responsive**: Adaptación a diferentes tamaños de pantalla

---

## 📊 Impacto Visual

### Antes vs Después

**Antes (Diseño Básico):**
- Colores planos sin sistema
- Cards simples sin elevación
- Animaciones básicas
- Tipografía inconsistente

**Después (Material Design 3):**
- Sistema completo de tokens de color
- ElevatedCards con sombras dinámicas
- Animaciones con Material Motion
- Escala tipográfica coherente
- Formas personalizadas por contexto

---

## 🔧 Archivos Modificados

| Archivo | Propósito | Cambios MD3 |
|---------|-----------|-------------|
| **Color.kt** | Sistema de colores | Tokens completos MD3, schemes claro/oscuro |
| **Shape.kt** | Sistema de formas | 5 niveles + formas custom |
| **Theme.kt** | Configuración tema | Integración completa MD3 |
| **DayCard.kt** | Cards de día | ElevatedCard, animaciones suaves |
| **ProjectFullScreen.kt** | Pantalla de proyecto | Shapes dinámicos, elevaciones |
| **WellnessScreen.kt** | Pantalla principal | Progress indicator, TopAppBar mejorado |

---

*Este documento resume la implementación completa de Material Design 3 y el sistema de animaciones en la aplicación 30Days, siguiendo las mejores prácticas y guidelines oficiales de Google.*