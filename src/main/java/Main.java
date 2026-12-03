import ConsultasAPI.Forecast;
import ConsultasAPI.FormatQuery;
import ConsultasAPI.OpenMeteoGeo;
import TratamentoDados.Dados;
import TratamentoDados.Desserializacao;
import com.google.gson.Gson;


import java.io.IOException;
import java.net.http.HttpClient;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newBuilder()
                .build();

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome da cidade: ");
        String cidade = sc.nextLine();

        FormatQuery f = new FormatQuery();
        String formatedResponse = f.format(cidade);

        OpenMeteoGeo omg = new OpenMeteoGeo();
        String busca = omg.busca(formatedResponse, client);
//        System.out.println(busca);

        //Gson
        Gson gson = new Gson();
        Desserializacao json = gson.fromJson(busca, Desserializacao.class);
//        System.out.println(json.getCoordinates());


        //Mostrar clima
        Forecast forecast = new Forecast();
        String clima = forecast.mostrarClima(json.getCoordinates().getLatitude(), json.getCoordinates().getLongitude(), client);
        json = gson.fromJson(clima, Desserializacao.class);
        System.out.println("Temperatura em "+cidade+": " + json.getTemperature().getTemperature2m()+"ªC");


    }
}
