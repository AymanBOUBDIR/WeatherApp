package ma.enset.weatherapp

import androidx.annotation.DrawableRes

@DrawableRes
fun getLocalWeatherIcon(iconCode: String): Int {
    return when {
        iconCode.startsWith("01") -> R.drawable.ic_sunny
        iconCode.startsWith("02") -> R.drawable.ic_cloudy
        iconCode.startsWith("03") -> R.drawable.ic_cloudy
        iconCode.startsWith("04") -> R.drawable.ic_cloudy
        iconCode.startsWith("09") -> R.drawable.ic_rainy
        iconCode.startsWith("10") -> R.drawable.ic_rainy
        iconCode.startsWith("11") -> R.drawable.ic_rainy
        iconCode.startsWith("13") -> R.drawable.ic_snowy
        iconCode.startsWith("50") -> R.drawable.ic_cloudy
        else -> R.drawable.ic_sunny
    }
}