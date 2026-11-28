package school.sptech.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class Radar {
  @SerializedName("id_radar")
  private Integer idRadar;

  @SerializedName("modelo")
  private String model;

  @SerializedName("uuid")
  private String uuid;

  private Component cpu;
  private Component ram;
  private Component disco;

  public Integer getIdRadar() {
    return idRadar;
  }

  public String getModel() {
    return model;
  }

  public String getUuid() {
    return uuid;
  }

  public List<Component> getComponents() {
    List<Component> lista = new ArrayList<>();
    if (cpu != null)   { cpu.setName("CPU");     lista.add(cpu); }
    if (ram != null)   { ram.setName("RAM");     lista.add(ram); }
    if (disco != null) { disco.setName("DISCO"); lista.add(disco); }
    return lista;
  }
}
