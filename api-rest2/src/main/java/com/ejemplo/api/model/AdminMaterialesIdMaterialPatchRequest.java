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
 * AdminMaterialesIdMaterialPatchRequest
 */

@JsonTypeName("_admin_materiales__idMaterial__patch_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-16T15:36:29.142562200-06:00[America/Mexico_City]", comments = "Generator version: 7.5.0")
public class AdminMaterialesIdMaterialPatchRequest implements Serializable {

  private static final long serialVersionUID = 1L;

  /**
   * Gets or Sets estado
   */
  public enum EstadoEnum {
    DISPONIBLE("Disponible"),
    
    MANTENIMIENTO("Mantenimiento"),
    
    BAJA("Baja");

    private String value;

    EstadoEnum(String value) {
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
    public static EstadoEnum fromValue(String value) {
      for (EstadoEnum b : EstadoEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private EstadoEnum estado;

  private Integer cantidadDisponible;

  public AdminMaterialesIdMaterialPatchRequest estado(EstadoEnum estado) {
    this.estado = estado;
    return this;
  }

  /**
   * Get estado
   * @return estado
  */
  
  @Schema(name = "estado", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("estado")
  public EstadoEnum getEstado() {
    return estado;
  }

  public void setEstado(EstadoEnum estado) {
    this.estado = estado;
  }

  public AdminMaterialesIdMaterialPatchRequest cantidadDisponible(Integer cantidadDisponible) {
    this.cantidadDisponible = cantidadDisponible;
    return this;
  }

  /**
   * Get cantidadDisponible
   * @return cantidadDisponible
  */
  
  @Schema(name = "cantidadDisponible", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("cantidadDisponible")
  public Integer getCantidadDisponible() {
    return cantidadDisponible;
  }

  public void setCantidadDisponible(Integer cantidadDisponible) {
    this.cantidadDisponible = cantidadDisponible;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AdminMaterialesIdMaterialPatchRequest adminMaterialesIdMaterialPatchRequest = (AdminMaterialesIdMaterialPatchRequest) o;
    return Objects.equals(this.estado, adminMaterialesIdMaterialPatchRequest.estado) &&
        Objects.equals(this.cantidadDisponible, adminMaterialesIdMaterialPatchRequest.cantidadDisponible);
  }

  @Override
  public int hashCode() {
    return Objects.hash(estado, cantidadDisponible);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AdminMaterialesIdMaterialPatchRequest {\n");
    sb.append("    estado: ").append(toIndentedString(estado)).append("\n");
    sb.append("    cantidadDisponible: ").append(toIndentedString(cantidadDisponible)).append("\n");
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

