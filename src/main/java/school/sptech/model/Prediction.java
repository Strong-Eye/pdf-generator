package school.sptech.model;

import com.google.gson.annotations.SerializedName;

public class Prediction {
  @SerializedName("data")
  private String date;

  @SerializedName("previsao")
  private Double predictedValue;

  @SerializedName("estourou_alerta")
  private Boolean isExceeded;

  public String getDate() { return date; }
  public Double getPredictedValue() { return predictedValue; }
  public Boolean getIsExceeded() { return isExceeded; }
}
