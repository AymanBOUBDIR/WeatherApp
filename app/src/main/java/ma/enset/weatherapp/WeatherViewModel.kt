package ma.enset.weatherapp

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class WeatherViewModel : ViewModel() {

    private val _weatherList = mutableStateListOf<WeatherItem>()
    val weatherList: List<WeatherItem> = _weatherList

    fun fetchWeather(
        context: Context,
        city: String,
        onComplete: () -> Unit,
        onError: (String) -> Unit
    ) {
        val apiKey = "1a2036c5d5a97e1e55fc679758600864"
        val url = "https://api.openweathermap.org/data/2.5/forecast?q=$city&appid=$apiKey"
        val queue: RequestQueue = Volley.newRequestQueue(context)

        val request = StringRequest(
            Request.Method.GET,
            url,
            { response ->
                try {
                    _weatherList.clear()
                    val json = JSONObject(response)
                    val list = json.getJSONArray("list")

                    for (i in 0 until list.length()) {
                        val item = list.getJSONObject(i)
                        val main = item.getJSONObject("main")
                        val date = item.getString("dt_txt")
                        val tempMin = (main.getDouble("temp_min") - 273.15).toInt()
                        val tempMax = (main.getDouble("temp_max") - 273.15).toInt()
                        val pressure = main.getInt("pressure")
                        val humidity = main.getInt("humidity")
                        val weatherArray = item.getJSONArray("weather")
                        val weatherObject = weatherArray.getJSONObject(0)
                        val icon = weatherObject.getString("icon")

                        _weatherList.add(
                            WeatherItem(date, tempMin, tempMax, pressure, humidity, icon)
                        )
                    }
                    onComplete()
                } catch (e: Exception) {
                    onError("Error parsing data")
                }
            },
            {
                onError("Network error: ${it.message}")
            }
        )

        queue.add(request)
    }
}