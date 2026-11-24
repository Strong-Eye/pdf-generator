package school.sptech;

import school.sptech.util.PdfGenerator;

import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
  public static void main(String[] args) {
    String html = """
              <html>
                <head>
                  <style>
                    body {
                      font-family: sans-serif;
                    }
  
                    h1 {
                      color: #3B6FF5;
                    }
                  </style>
                </head>
                <body>
                  <h1>Strong-Eye</h1>
                  <p>Meu primeiro relatório PDF!</p>
                </body>
              </html>
            """;

    PdfGenerator pdfGenerator = new PdfGenerator();
    try {
      byte[] pdf = pdfGenerator.createPDF(html);
      Path path = Path.of("relatorio.pdf");
      Files.write(path, pdf);
    } catch(Exception e) {
      throw new RuntimeException(e);
    }
  }
}
