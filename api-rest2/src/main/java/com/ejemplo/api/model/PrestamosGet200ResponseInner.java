package com.ejemplo.api.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.time.OffsetDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;

/**
 * PrestamosGet200ResponseInner
 */

@JsonTypeName("_prestamos_get_200_response_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-16T15:36:29.142562200-06:00[America/Mexico_City]", comments = "Generator version: 7.5.0")
public class PrestamosGet200ResponseInner implements Serializable {

  private static final long serialVersionUID = 1L;

  private String idPrestamo;

  private String numberControl;

  private String idMaterial;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime fechaPrestamo;

  private String estado;

  public PrestamosGet200ResponseInner idPrestamo(String idPrestamo) {
    this.idPrestamo = idPrestamo;
    return this;
  }

  /**
   * Get idPrestamo
   * @return idPrestamo
  */
  
  @Schema(name = "idPrestamo", example = "PREST-001", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("idPrestamo")
  public String getIdPrestamo() {
    return idPrestamo;
  }

  public void setIdPrestamo(String idPrestamo) {
    this.idPrestamo = idPrestamo;
  }

  public PrestamosGet200ResponseInner numberControl(String numberControl) {
    this.numberControl = numberControl;
    return this;
  }

  /**
   * Get numberControl
   * @return numberControl
  */
  
  @Schema(name = "numberControl", example = "23200335", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("numberControl")
  public String getNumberControl() {
    return numberControl;
  }

  public void setNumberControl(String numberControl) {
    this.numberControl = numberControl;
  }

  public PrestamosGet200ResponseInner idMaterial(String idMaterial) {
    this.idMaterial = idMaterial;
    return this;
  }

  /**
   * Get idMaterial
   * @return idMaterial
  */
  
  @Schema(name = "idMaterial", example = "MULT-01", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("idMaterial")
  public String getIdMaterial() {
    return idMaterial;
  }

  public void setIdMaterial(String idMaterial) {
    this.idMaterial = idMaterial;
  }

  public PrestamosGet200ResponseInner fechaPrestamo(OffsetDateTime fechaPrestamo) {
    this.fechaPrestamo = fechaPrestamo;
    return this;
  }

  /**
   * Get fechaPrestamo
   * @return fechaPrestamo
  */
  @Valid 
  @Schema(name = "fechaPrestamo", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("fechaPrestamo")
  public OffsetDateTime getFechaPrestamo() {
    return fechaPrestamo;
  }

  public void setFechaPrestamo(OffsetDateTime fechaPrestamo) {
    this.fechaPrestamo = fechaPrestamo;
  }

  public PrestamosGet200ResponseInner estado(String estado) {
    this.estado = estado;
    return this;
  }

  /**
   * Get estado
   * @return estado
  */
  
  @Schema(name = "estado", example = "Activo", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("estado")
  public String getEstado() {
    return estado;
  }

  public void setEstado(String estado) {
    this.estado = estado;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PrestamosGet200ResponseInner prestamosGet200ResponseInner = (PrestamosGet200ResponseInner) o;
    return Objects.equals(this.idPrestamo, prestamosGet200ResponseInner.idPrestamo) &&
        Objects.equals(this.numberControl, prestamosGet200ResponseInner.numberControl) &&
        Objects.equals(this.idMaterial, prestamosGet200ResponseInner.idMaterial) &&
        Objects.equals(this.fechaPrestamo, prestamosGet200ResponseInner.fechaPrestamo) &&
        Objects.equals(this.estado, prestamosGet200ResponseInner.estado);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idPrestamo, numberControl, idMaterial, fechaPrestamo, estado);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PrestamosGet200ResponseInner {\n");
    sb.append("    idPrestamo: ").append(toIndentedString(idPrestamo)).append("\n");
    sb.append("    numberControl: ").append(toIndentedString(numberControl)).append("\n");
    sb.append("    idMaterial: ").append(toIndentedString(idMaterial)).append("\n");
    sb.append("    fechaPrestamo: ").append(toIndentedString(fechaPrestamo)).append("\n");
    sb.append("    estado: ").append(toIndentedString(estado)).append("\n");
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

