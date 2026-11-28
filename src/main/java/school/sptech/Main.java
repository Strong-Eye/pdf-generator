package school.sptech;

import school.sptech.util.PdfGenerator;

import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
  public static void main(String[] args) throws Exception {
    byte[] pdf = PdfGenerator.createPDF();

    Files.write(Path.of("relatorio-teste.pdf"), pdf);
  }
}