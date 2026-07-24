package com.ejemplo.api.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;

/**
 * UsuarioRegistro
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-16T15:36:29.142562200-06:00[America/Mexico_City]", comments = "Generator version: 7.5.0")
public class UsuarioRegistro implements Serializable {

  private static final long serialVersionUID = 1L;

  private String name;

  private String password;

  private String numberControl;

  public UsuarioRegistro() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public UsuarioRegistro(String name, String password, String numberControl) {
    this.name = name;
    this.password = password;
    this.numberControl = numberControl;
  }

  public UsuarioRegistro name(String name) {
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

  public UsuarioRegistro password(String password) {
    this.password = password;
    return this;
  }

  /**
   * Get password
   * @return password
  */
  @NotNull 
  @Schema(name = "password", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("password")
  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public UsuarioRegistro numberControl(String numberControl) {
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
    UsuarioRegistro usuarioRegistro = (UsuarioRegistro) o;
    return Objects.equals(this.name, usuarioRegistro.name) &&
        Objects.equals(this.password, usuarioRegistro.password) &&
        Objects.equals(this.numberControl, usuarioRegistro.numberControl);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, password, numberControl);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UsuarioRegistro {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    password: ").append("*").append("\n");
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

