package com.adamdrabo.coffee.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.adamdrabo.coffee.resources.Res
import com.adamdrabo.coffee.resources.bodoni_moda_bold
import com.adamdrabo.coffee.resources.bodoni_moda_semibold
import com.adamdrabo.coffee.resources.inter_medium
import com.adamdrabo.coffee.resources.inter_regular
import com.adamdrabo.coffee.resources.inter_semibold
import org.jetbrains.compose.resources.Font

@Composable
fun coffeeTypography(): Typography {
    val bodoniModa = FontFamily(
        Font(Res.font.bodoni_moda_semibold, FontWeight.SemiBold),
        Font(Res.font.bodoni_moda_bold, FontWeight.Bold)
    )
    val inter = FontFamily(
        Font(Res.font.inter_regular, FontWeight.Normal),
        Font(Res.font.inter_medium, FontWeight.Medium),
        Font(Res.font.inter_semibold, FontWeight.SemiBold)
    )

    return Typography(
        headlineMedium = TextStyle(
            fontFamily = bodoniModa,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            lineHeight = 32.sp
        ),
        titleLarge = TextStyle(
            fontFamily = bodoniModa,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            lineHeight = 28.sp
        ),
        titleMedium = TextStyle(
            fontFamily = bodoniModa,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            lineHeight = 24.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = inter,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = inter,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),
        labelLarge = TextStyle(
            fontFamily = inter,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp,
            lineHeight = 20.sp
        )
    )
}