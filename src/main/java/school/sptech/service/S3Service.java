package school.sptech.service;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

public class S3Service {
  private final S3Client s3Client;
  private final String BUCKET = System.getenv("BUCKET_NAME");

  public S3Service() {
    this.s3Client = S3Client.builder()
      .region(Region.US_EAST_1)
      .build();
  }

  public void sendPdf(String key, byte[] pdf) {
    PutObjectRequest request = PutObjectRequest.builder()
      .bucket(BUCKET)
      .key(key)
      .contentType("application/pdf")
      .build();

    s3Client.putObject(request, RequestBody.fromBytes(pdf));
  }
}
