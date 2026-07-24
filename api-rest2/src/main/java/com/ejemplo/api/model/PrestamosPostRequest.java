package com.ejemplo.api.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.Serializable;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;

/**
 * PrestamosPostRequest
 */

@JsonTypeName("_prestamos_post_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-16T15:36:29.142562200-06:00[America/Mexico_City]", comments = "Generator version: 7.5.0")
public class PrestamosPostRequest implements Serializable {

  private static final long serialVersionUID = 1L;

  private String numberControl;

  private String idMaterial;

  public PrestamosPostRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public PrestamosPostRequest(String numberControl, String idMaterial) {
    this.numberControl = numberControl;
    this.idMaterial = idMaterial;
  }

  public PrestamosPostRequest numberControl(String numberControl) {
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

  public PrestamosPostRequest idMaterial(String idMaterial) {
    this.idMaterial = idMaterial;
    return this;
  }

  /**
   * Get idMaterial
   * @return idMaterial
  */
  @NotNull 
  @Schema(name = "idMaterial", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("idMaterial")
  public String getIdMaterial() {
    return idMaterial;
  }

  public void setIdMaterial(String idMaterial) {
    this.idMaterial = idMaterial;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PrestamosPostRequest prestamosPostRequest = (PrestamosPostRequest) o;
    return Objects.equals(this.numberControl, prestamosPostRequest.numberControl) &&
        Objects.equals(this.idMaterial, prestamosPostRequest.idMaterial);
  }

  @Override
  public int hashCode() {
    return Objects.hash(numberControl, idMaterial);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PrestamosPostRequest {\n");
    sb.append("    numberControl: ").append(toIndentedString(numberControl)).append("\n");
    sb.append("    idMaterial: ").append(toIndentedString(idMaterial)).append("\n");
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

