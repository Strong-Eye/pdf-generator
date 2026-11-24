package school.sptech.service;

import com.google.gson.Gson;
import school.sptech.model.Radar;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class RadarApiService {
  private final HttpClient httpClient;
  private final Gson gson;

  private final String API_URL = System.getenv("RADAR_API_URL");

  public RadarApiService() {
    this.httpClient = HttpClient.newHttpClient();
    this.gson = new Gson();
  }

  public Radar getLastPredict(int empresaId) throws Exception {
    String endpoint = API_URL + "/empresas" + empresaId + "/ultima-leitura";

    HttpRequest request = HttpRequest.newBuilder()
      .uri(URI.create(endpoint))
      .GET()
      .header("Accept", "application/json")
      .build();

    HttpResponse<String> response = httpClient.send(
      request,
      HttpResponse.BodyHandlers.ofString()
    );

    if(response.statusCode() != 200) {
      throw new RuntimeException(
        "Erro ao buscar radar. cod http: "
        + response.statusCode()
      );
    }

    return gson.fromJson(response.body(), Radar.class);
  }
}
