package TratamentoDados;

import com.google.gson.annotations.SerializedName;

public class RespostaForecast {
    private String time;
    private int interval;
    @SerializedName("temperature_2m")
    private double temperature2m;

    public String getTime(){
        return this.time;
    }

    public double getTemperature2m(){
        return this.temperature2m;
    }
}


