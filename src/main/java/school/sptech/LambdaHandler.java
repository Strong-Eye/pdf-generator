package school.sptech;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.google.gson.Gson;
import school.sptech.service.ReportService;

import java.util.Base64;
import java.util.Map;

public class LambdaHandler implements RequestHandler<
        APIGatewayProxyRequestEvent,
        APIGatewayProxyResponseEvent> {

  private final ReportService reportService = new ReportService();
  private final Gson gson = new Gson();

  @Override
  public APIGatewayProxyResponseEvent handleRequest(
          APIGatewayProxyRequestEvent event,
          Context context
  ) {

    try {
      Map<String, String> params = event.getPathParameters();

      int empresaId = Integer.parseInt(params.get("empresaId"));
      int radarId = Integer.parseInt(params.get("radarId"));

      byte[] pdf = reportService.generateReport(empresaId, radarId);

      return new APIGatewayProxyResponseEvent()
              .withStatusCode(200)
              .withHeaders(Map.of(
                      "Content-Type", "application/pdf",
                      "Content-Disposition", "attachment; filename=relatorio.pdf"
              ))
              .withIsBase64Encoded(true)
              .withBody(Base64.getEncoder().encodeToString(pdf));

    } catch (Exception e) {

      context.getLogger().log("Erro: " + e.getMessage());

      return new APIGatewayProxyResponseEvent()
              .withStatusCode(500)
              .withBody(gson.toJson(Map.of(
                      "erro", "Erro ao gerar relatório."
              )));
    }
  }
}
