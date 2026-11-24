package school.sptech.util;

import java.io.ByteArrayOutputStream;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

public class PdfGenerator {
  public byte[] createPDF(String html) throws Exception {
    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    PdfRendererBuilder builder = new PdfRendererBuilder();

    builder.withHtmlContent(html, null);
    builder.toStream(outputStream);
    builder.run();

    return outputStream.toByteArray();
  }
}
