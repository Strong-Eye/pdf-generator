package school.sptech.util;

import school.sptech.model.Radar;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class ReportHTMLGenerator {
  public String gerarHtml(Radar radar) throws Exception {
    InputStream inputStream = getClass().getClassLoader().getResourceAsStream("templates/relatorio.html");

    String html;

    try(inputStream) {
      html = new String(
        inputStream.readAllBytes(),
        StandardCharsets.UTF_8
      );
    }
  }
}
