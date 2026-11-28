  package school.sptech.model;

  import com.google.gson.annotations.SerializedName;
  import java.util.List;

  public class Component {
    private String name;

    @SerializedName("confiabilidade")
    private Double reliability;

    @SerializedName("valor_alerta")
    private Double parameter;

    @SerializedName("previsao")
    private List<Prediction> predictions;

    public String getName() {
      return name;
    }

    public void setName(String name) {
      this.name = name;
    }

    public Double getReliability() {
      return reliability;
    }

    public void setReliability(Double reliability) {
      this.reliability = reliability;
    }

    public Double getParameter() {
      return parameter;
    }

    public void setParameter(Double parameter) {
      this.parameter = parameter;
    }

    public List<Prediction> getPredictions() {
      return predictions;
    }

    public void setPredictions(List<Prediction> predictions) {
      this.predictions = predictions;
    }
  }
