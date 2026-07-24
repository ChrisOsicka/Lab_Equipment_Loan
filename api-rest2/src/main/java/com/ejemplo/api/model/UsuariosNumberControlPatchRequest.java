package com.ejemplo.api.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.Serializable;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;

/**
 * UsuariosNumberControlPatchRequest
 */

@JsonTypeName("_usuarios__numberControl__patch_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-16T15:36:29.142562200-06:00[America/Mexico_City]", comments = "Generator version: 7.5.0")
public class UsuariosNumberControlPatchRequest implements Serializable {

  private static final long serialVersionUID = 1L;

  private String password;

  public UsuariosNumberControlPatchRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public UsuariosNumberControlPatchRequest(String password) {
    this.password = password;
  }

  public UsuariosNumberControlPatchRequest password(String password) {
    this.password = password;
    return this;
  }

  /**
   * Nueva contraseña del usuario
   * @return password
  */
  @NotNull 
  @Schema(name = "password", description = "Nueva contraseña del usuario", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("password")
  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UsuariosNumberControlPatchRequest usuariosNumberControlPatchRequest = (UsuariosNumberControlPatchRequest) o;
    return Objects.equals(this.password, usuariosNumberControlPatchRequest.password);
  }

  @Override
  public int hashCode() {
    return Objects.hash(password);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UsuariosNumberControlPatchRequest {\n");
    sb.append("    password: ").append("*").append("\n");
    sb.append("}");
    return sb.toString();
  }

}

