import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import ma.enset.weatherapp.getLocalWeatherIcon

@Composable
fun WeatherIcon(iconCode: String, modifier: Modifier = Modifier) {
    val iconRes = getLocalWeatherIcon(iconCode)
    Image(
        painter = painterResource(id = iconRes),
        contentDescription = "Weather Icon",
        modifier = modifier
    )
}