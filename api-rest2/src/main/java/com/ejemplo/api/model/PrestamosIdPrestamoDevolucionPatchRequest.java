package com.ejemplo.api.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonValue;
import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;

/**
 * PrestamosIdPrestamoDevolucionPatchRequest
 */

@JsonTypeName("_prestamos__idPrestamo__devolucion_patch_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-16T15:36:29.142562200-06:00[America/Mexico_City]", comments = "Generator version: 7.5.0")
public class PrestamosIdPrestamoDevolucionPatchRequest implements Serializable {

  private static final long serialVersionUID = 1L;

  /**
   * Gets or Sets estadoMaterial
   */
  public enum EstadoMaterialEnum {
    DISPONIBLE("Disponible"),
    
    DA_ADO("Dañado"),
    
    EXTRAVIADO("Extraviado");

    private String value;

    EstadoMaterialEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static EstadoMaterialEnum fromValue(String value) {
      for (EstadoMaterialEnum b : EstadoMaterialEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private EstadoMaterialEnum estadoMaterial;

  public PrestamosIdPrestamoDevolucionPatchRequest estadoMaterial(EstadoMaterialEnum estadoMaterial) {
    this.estadoMaterial = estadoMaterial;
    return this;
  }

  /**
   * Get estadoMaterial
   * @return estadoMaterial
  */
  
  @Schema(name = "estadoMaterial", example = "Disponible", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("estadoMaterial")
  public EstadoMaterialEnum getEstadoMaterial() {
    return estadoMaterial;
  }

  public void setEstadoMaterial(EstadoMaterialEnum estadoMaterial) {
    this.estadoMaterial = estadoMaterial;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PrestamosIdPrestamoDevolucionPatchRequest prestamosIdPrestamoDevolucionPatchRequest = (PrestamosIdPrestamoDevolucionPatchRequest) o;
    return Objects.equals(this.estadoMaterial, prestamosIdPrestamoDevolucionPatchRequest.estadoMaterial);
  }

  @Override
  public int hashCode() {
    return Objects.hash(estadoMaterial);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PrestamosIdPrestamoDevolucionPatchRequest {\n");
    sb.append("    estadoMaterial: ").append(toIndentedString(estadoMaterial)).append("\n");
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

