package com.ejemplo.api.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;

/**
 * Sancion
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-16T15:36:29.142562200-06:00[America/Mexico_City]", comments = "Generator version: 7.5.0")
public class Sancion implements Serializable {

  private static final long serialVersionUID = 1L;

  private Integer idSancion;

  private String numberControl;

  private String motivo;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate fechaInicio;

  private Double montoMulta;

  public Sancion() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Sancion(String numberControl, String motivo, LocalDate fechaInicio) {
    this.numberControl = numberControl;
    this.motivo = motivo;
    this.fechaInicio = fechaInicio;
  }

  public Sancion idSancion(Integer idSancion) {
    this.idSancion = idSancion;
    return this;
  }

  /**
   * Get idSancion
   * @return idSancion
  */
  
  @Schema(name = "idSancion", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("idSancion")
  public Integer getIdSancion() {
    return idSancion;
  }

  public void setIdSancion(Integer idSancion) {
    this.idSancion = idSancion;
  }

  public Sancion numberControl(String numberControl) {
    this.numberControl = numberControl;
    return this;
  }

  /**
   * Get numberControl
   * @return numberControl
  */
  @NotNull 
  @Schema(name = "numberControl", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("numberControl")
  public String getNumberControl() {
    return numberControl;
  }

  public void setNumberControl(String numberControl) {
    this.numberControl = numberControl;
  }

  public Sancion motivo(String motivo) {
    this.motivo = motivo;
    return this;
  }

  /**
   * Get motivo
   * @return motivo
  */
  @NotNull 
  @Schema(name = "motivo", example = "No entregó a tiempo", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("motivo")
  public String getMotivo() {
    return motivo;
  }

  public void setMotivo(String motivo) {
    this.motivo = motivo;
  }

  public Sancion fechaInicio(LocalDate fechaInicio) {
    this.fechaInicio = fechaInicio;
    return this;
  }

  /**
   * Get fechaInicio
   * @return fechaInicio
  */
  @NotNull @Valid 
  @Schema(name = "fechaInicio", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("fechaInicio")
  public LocalDate getFechaInicio() {
    return fechaInicio;
  }

  public void setFechaInicio(LocalDate fechaInicio) {
    this.fechaInicio = fechaInicio;
  }

  public Sancion montoMulta(Double montoMulta) {
    this.montoMulta = montoMulta;
    return this;
  }

  /**
   * Get montoMulta
   * @return montoMulta
  */
  
  @Schema(name = "montoMulta", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("montoMulta")
  public Double getMontoMulta() {
    return montoMulta;
  }

  public void setMontoMulta(Double montoMulta) {
    this.montoMulta = montoMulta;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Sancion sancion = (Sancion) o;
    return Objects.equals(this.idSancion, sancion.idSancion) &&
        Objects.equals(this.numberControl, sancion.numberControl) &&
        Objects.equals(this.motivo, sancion.motivo) &&
        Objects.equals(this.fechaInicio, sancion.fechaInicio) &&
        Objects.equals(this.montoMulta, sancion.montoMulta);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idSancion, numberControl, motivo, fechaInicio, montoMulta);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Sancion {\n");
    sb.append("    idSancion: ").append(toIndentedString(idSancion)).append("\n");
    sb.append("    numberControl: ").append(toIndentedString(numberControl)).append("\n");
    sb.append("    motivo: ").append(toIndentedString(motivo)).append("\n");
    sb.append("    fechaInicio: ").append(toIndentedString(fechaInicio)).append("\n");
    sb.append("    montoMulta: ").append(toIndentedString(montoMulta)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

