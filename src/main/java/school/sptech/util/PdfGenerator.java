package school.sptech.util;

import java.io.ByteArrayOutputStream;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

public class PdfGenerator {
  public static byte[] createPDF(Integer idEmpresa, Integer idRadar) throws Exception {
    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    PdfRendererBuilder builder = new PdfRendererBuilder();

    builder.withHtmlContent(ReportHTMLGenerator.gerarHtml(idEmpresa, idRadar), null);
    builder.toStream(outputStream);
    builder.run();

    return outputStream.toByteArray();
  }
}
