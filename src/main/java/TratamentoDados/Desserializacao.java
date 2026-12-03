package TratamentoDados;

import java.util.ArrayList;


public class Desserializacao {
    private ArrayList<Dados> results = new ArrayList<>();

    public Dados getCoordinates() {
        return results.get(0);
    }

    private RespostaForecast current;

    public RespostaForecast getTemperature(){
        return current;
    }
}
