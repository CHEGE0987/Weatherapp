package com.example.myapplication0;


import com.google.gson.annotations.SerializedName;
import java.util.List;

public class WeatherResponse {
    @SerializedName("name")
    private String city;

    @SerializedName("main")
    private Main main;

    @SerializedName("weather")
    private List<Weather> weather;

    public String getCity() { return city; }
    public Main getMain() { return main; }
    public List<Weather> getWeather() { return weather; }
}

class Main {
    @SerializedName("temp")
    private double temp;

    @SerializedName("humidity")
    private int humidity;

    public double getTemp() { return temp; }
    public int getHumidity() { return humidity; }
}

class Weather {
    @SerializedName("main")
    private String main;

    @SerializedName("description")
    private String description;

    @SerializedName("icon")
    private String icon;

    public String getMain() { return main; }
    public String getDescription() { return description; }
    public String getIcon() { return icon; }
}
