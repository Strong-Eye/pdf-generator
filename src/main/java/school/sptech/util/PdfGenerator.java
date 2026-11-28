package school.sptech.util;

import java.io.ByteArrayOutputStream;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

public class PdfGenerator {
  public static byte[] createPDF() throws Exception {
    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    PdfRendererBuilder builder = new PdfRendererBuilder();

    builder.withHtmlContent(ReportHTMLGenerator.gerarHtml(1), null);
    builder.toStream(outputStream);
    builder.run();

    return outputStream.toByteArray();
  }
}
