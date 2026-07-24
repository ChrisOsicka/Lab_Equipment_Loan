package com.ejemplo.api.model;


import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;

/**
 * Usuario
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-16T15:36:29.142562200-06:00[America/Mexico_City]", comments = "Generator version: 7.5.0")
public class Usuario implements Serializable {

  private static final long serialVersionUID = 1L;

  private String name;

  private String numberControl;

  public Usuario() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Usuario(String name, String numberControl) {
    this.name = name;
    this.numberControl = numberControl;
  }

  public Usuario name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
  */
  @NotNull 
  @Schema(name = "name", example = "Juan Pérez", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Usuario numberControl(String numberControl) {
    this.numberControl = numberControl;
    return this;
  }

  /**
   * Get numberControl
   * @return numberControl
  */
  @NotNull 
  @Schema(name = "numberControl", example = "23200335", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("numberControl")
  public String getNumberControl() {
    return numberControl;
  }

  public void setNumberControl(String numberControl) {
    this.numberControl = numberControl;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Usuario usuario = (Usuario) o;
    return Objects.equals(this.name, usuario.name) &&
        Objects.equals(this.numberControl, usuario.numberControl);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, numberControl);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Usuario {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    numberControl: ").append(toIndentedString(numberControl)).append("\n");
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

