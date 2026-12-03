//JAVA 17+
//DEPS com.fasterxml.jackson.core:jackson-databind:2.18.2
//DESCRIPTION Print the current weather for a coordinate using Open-Meteo

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class weather {
    public static void main(String[] args) throws Exception {
        String latitude = args.length > 0 ? args[0] : "48.8567";
        String longitude = args.length > 1 ? args[1] : "2.3508";

        HttpRequest request = HttpRequest.newBuilder(URI.create(
                "https://api.open-meteo.com/v1/forecast?latitude=" + latitude
                        + "&longitude=" + longitude + "&current_weather=true"))
                .build();
        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            System.err.println("Request failed with HTTP " + response.statusCode());
            System.exit(1);
        }

        JsonNode current = new ObjectMapper().readTree(response.body()).path("current_weather");
        System.out.printf("Temperature at %s,%s: %s°C, wind %s km/h%n",
                latitude, longitude,
                current.path("temperature").asText(),
                current.path("windspeed").asText());
    }
}
