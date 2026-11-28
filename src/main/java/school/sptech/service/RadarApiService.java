package school.sptech.service;

import com.google.gson.*;
import school.sptech.model.Radar;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class RadarApiService {
  private final HttpClient httpClient;
  private final Gson gson;

  private final String API_URL = System.getenv("RADAR_API_URL");

  public RadarApiService() {
    this.httpClient = HttpClient.newHttpClient();
    this.gson = new Gson();
  }

  public Radar getRadarsFromEnterprise(Integer empresaId, Integer radarId) throws Exception {
    String endpoint =  "https://hinb3hr6sb.execute-api.us-east-1.amazonaws.com" + "/empresas/" + empresaId + "/previsao";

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

    JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
    JsonArray data = json.getAsJsonArray("dados");

    Radar[] radars = gson.fromJson(data, Radar[].class);

    for(Radar radar : radars) {
      if(radar.getIdRadar().equals(radarId)) {
        return radar;
      }
    }
    return null;
  }
}
