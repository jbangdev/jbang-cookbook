//JAVA 25+
//DEPS com.fasterxml.jackson.core:jackson-databind:2.18.2
//DESCRIPTION Print the current weather for a coordinate using Open-Meteo

import module java.net.http;
import com.fasterxml.jackson.databind.ObjectMapper;

import static java.lang.IO.println;
import static java.lang.System.err;

void main(String[] args) throws Exception {
    var latitude = args.length > 0 ? args[0] : "48.8567";
    var longitude = args.length > 1 ? args[1] : "2.3508";

    var url = "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s&current_weather=true"
            .formatted(latitude, longitude);
    var request = HttpRequest.newBuilder(URI.create(url)).build();
    var response = HttpClient.newHttpClient()
            .send(request, HttpResponse.BodyHandlers.ofString());
    if (response.statusCode() != 200) {
        err.println("Request failed with HTTP %d".formatted(response.statusCode()));
        System.exit(1);
    }

    var current = new ObjectMapper().readTree(response.body()).path("current_weather");
    println("Temperature at %s,%s: %s°C, wind %s km/h".formatted(
            latitude, longitude,
            current.path("temperature").asText(),
            current.path("windspeed").asText()));
}
