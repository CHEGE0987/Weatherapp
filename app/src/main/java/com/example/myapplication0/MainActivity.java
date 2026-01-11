package com.example.myapplication0;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText etCity;
    Button btnWeather;
    TextView tvResult;

    String API_KEY = "145926438c812fad99a066133d2839a2";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCity = findViewById(R.id.etCity);
        btnWeather = findViewById(R.id.btnWeather);
        tvResult = findViewById(R.id.tvResult);

        btnWeather.setOnClickListener(v -> {
            String city = etCity.getText().toString();
            String url = "https://api.openweathermap.org/data/2.5/weather?q="
                    + city + "&appid=" + API_KEY + "&units=metric";

            JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                    response -> {
                        try {
                            String name = response.getString("name");
                            double temp = response.getJSONObject("main").getDouble("temp");
                            String condition = response.getJSONArray("weather")
                                    .getJSONObject(0).getString("description");

                            tvResult.setText(
                                    "City: " + name +
                                            "\nTemperature: " + temp + "°C" +
                                            "\nCondition: " + condition
                            );
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    },
                    error -> tvResult.setText("Error fetching weather")
            );

            Volley.newRequestQueue(this).add(request);
        });
    }
}