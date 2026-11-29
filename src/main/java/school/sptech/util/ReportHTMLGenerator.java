package school.sptech.util;

import school.sptech.model.Component;
import school.sptech.model.Prediction;
import school.sptech.model.Radar;
import school.sptech.service.RadarApiService;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class ReportHTMLGenerator {
  public static String gerarHtml(Integer idEmpresa, Integer idRadar) throws Exception {
    InputStream inputStream = ReportHTMLGenerator.class.getClassLoader().getResourceAsStream("templates/relatorio.html");

    String html;

    try(inputStream) {
      html = new String(
        inputStream.readAllBytes(),
        StandardCharsets.UTF_8
      );
    }
    RadarApiService radarApiService = new RadarApiService();

    Radar radar = radarApiService.getRadarsFromEnterprise(idEmpresa, idRadar);

    html = html.replace("{{MODELO}}", radar.getModel());
    html = html.replace("{{UUID}}", radar.getUuid());

    StringBuilder previsoesHtml = new StringBuilder();

    for(Component component : radar.getComponents()) {
      for (Prediction previsao : component.getPredictions()) {

        String status = previsao.getIsExceeded() ? "SIM" : "NÃO";

        String classeStatus = previsao.getIsExceeded()
                ? "status-alert"
                : "status-ok";

        previsoesHtml.append("""
                <tr>
                  <td>%s</td>
                  <td>%s</td>
                  <td>%s</td>
                  <td>%s%%</td>
                  <td class="status %s">%s</td>
                </tr>
                """.formatted(
                component.getName(),
                component.getParameter(),
                previsao.getDate(),
                previsao.getPredictedValue(),
                classeStatus,
                status
        ));
      }
    }

    html = html.replace(
      "{{PREVISOES}}",
      previsoesHtml.toString()
    );

    Date today = new Date();
    SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
    formatter.setTimeZone(TimeZone.getTimeZone("America/Sao_Paulo"));

    String todayDate = formatter.format(today);

    html = html.replace(
            "{{DATA_GERACAO}}",
            todayDate
    );

    return html;
  }
}
