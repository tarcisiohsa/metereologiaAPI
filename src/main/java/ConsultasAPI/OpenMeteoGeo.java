package ConsultasAPI;

import com.sun.tools.javac.Main;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class OpenMeteoGeo{
    public String busca (String cidade, HttpClient client) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create ("https://geocoding-api.open-meteo.com/v1/search?name="+cidade+"&count=10&language=pt-br&format=json"))
                .build();
        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();

    }
}
