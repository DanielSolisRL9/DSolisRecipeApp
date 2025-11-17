package com.pjasoft.recipeapp.ui

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import recipeapp512.composeapp.generated.resources.Res
import recipeapp512.composeapp.generated.resources.poppins_black
import recipeapp512.composeapp.generated.resources.poppins_bold
import recipeapp512.composeapp.generated.resources.poppins_light
import recipeapp512.composeapp.generated.resources.poppins_regular

@Composable
fun poppinsFontFamily() = FontFamily(
    Font(Res.font.poppins_regular, weight = FontWeight.Normal),
    Font(Res.font.poppins_light, weight = FontWeight.Light),
    Font(Res.font.poppins_bold, weight = FontWeight.Bold),
    Font(Res.font.poppins_black, weight = FontWeight.Black)
)

@Composable
fun poppinsTypography() = Typography(
    bodyLarge = Typography().bodyLarge.copy(fontFamily = poppinsFontFamily()),
    bodyMedium = Typography().bodyMedium.copy(fontFamily = poppinsFontFamily()),
    bodySmall = Typography().bodySmall.copy(fontFamily = poppinsFontFamily()),
    titleLarge = Typography().titleLarge.copy(fontFamily = poppinsFontFamily()),
    titleMedium = Typography().titleMedium.copy(fontFamily = poppinsFontFamily()),
    titleSmall = Typography().titleSmall.copy(fontFamily = poppinsFontFamily()),
    labelLarge = Typography().labelLarge.copy(fontFamily = poppinsFontFamily()),
    labelMedium = Typography().labelMedium.copy(fontFamily = poppinsFontFamily()),
    labelSmall = Typography().labelSmall.copy(fontFamily = poppinsFontFamily()),
)
