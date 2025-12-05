package io.everytech.everyshop.everydesign.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import io.everytech.everyshop.config.BrandConfig

/**
 * EveryDesign color system.
 * 
 * Generates Material 3 color schemes from brand colors.
 */

// Brand colors from config
private val BrandPrimary = BrandConfig.PRIMARY_COLOR
private val BrandSecondary = BrandConfig.SECONDARY_COLOR
private val BrandTertiary = BrandConfig.TERTIARY_COLOR

// Light theme colors
val EveryLightColorScheme = lightColorScheme(
    primary = BrandPrimary,
    onPrimary = Color.White,
    primaryContainer = BrandPrimary.copy(alpha = 0.1f),
    onPrimaryContainer = BrandPrimary,
    
    secondary = BrandSecondary,
    onSecondary = Color.White,
    secondaryContainer = BrandSecondary.copy(alpha = 0.1f),
    onSecondaryContainer = BrandSecondary,
    
    tertiary = BrandTertiary,
    onTertiary = Color.White,
    tertiaryContainer = BrandTertiary.copy(alpha = 0.1f),
    onTertiaryContainer = BrandTertiary,
    
    background = Color(0xFFFFFBFF),
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFFFFBFF),
    onSurface = Color(0xFF1C1B1F),
    surfaceVariant = Color(0xFFE7E0EC),
    onSurfaceVariant = Color(0xFF49454F),
    
    error = Color(0xFFB3261E),
    onError = Color.White,
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    
    outline = Color(0xFF79747E),
    outlineVariant = Color(0xFFCAC4D0)
)

// Dark theme colors
val EveryDarkColorScheme = darkColorScheme(
    primary = BrandPrimary.copy(alpha = 0.8f),
    onPrimary = Color(0xFF381E72),
    primaryContainer = BrandPrimary.copy(alpha = 0.2f),
    onPrimaryContainer = BrandPrimary.copy(alpha = 0.9f),
    
    secondary = BrandSecondary.copy(alpha = 0.8f),
    onSecondary = Color(0xFF332D41),
    secondaryContainer = BrandSecondary.copy(alpha = 0.2f),
    onSecondaryContainer = BrandSecondary.copy(alpha = 0.9f),
    
    tertiary = BrandTertiary.copy(alpha = 0.8f),
    onTertiary = Color(0xFF492532),
    tertiaryContainer = BrandTertiary.copy(alpha = 0.2f),
    onTertiaryContainer = BrandTertiary.copy(alpha = 0.9f),
    
    background = Color(0xFF1C1B1F),
    onBackground = Color(0xFFE6E1E5),
    surface = Color(0xFF1C1B1F),
    onSurface = Color(0xFFE6E1E5),
    surfaceVariant = Color(0xFF49454F),
    onSurfaceVariant = Color(0xFFCAC4D0),
    
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC),
    
    outline = Color(0xFF938F99),
    outlineVariant = Color(0xFF49454F)
)
