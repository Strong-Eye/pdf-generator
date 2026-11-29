package school.sptech.service;

import school.sptech.util.PdfGenerator;

public class ReportService {
  public byte[] generateReport(Integer enterpriseId, Integer radarId) throws Exception {
    return PdfGenerator.createPDF(enterpriseId, radarId);
  }
}
