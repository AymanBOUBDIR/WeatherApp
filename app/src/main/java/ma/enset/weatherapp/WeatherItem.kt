package ma.enset.weatherapp

data class WeatherItem(
    val date: String,
    val tempMin: Int,
    val tempMax: Int,
    val pressure: Int,
    val humidity: Int,
    val icon: String
)