package com.ejemplo.api.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;

/**
 * Material
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-04-16T15:36:29.142562200-06:00[America/Mexico_City]", comments = "Generator version: 7.5.0")
public class Material implements Serializable {

  private static final long serialVersionUID = 1L;

  private String idMaterial;

  private String nombre;

  private String estado;

  private Integer cantidadDisponible;

  public Material() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Material(String idMaterial, String nombre, Integer cantidadDisponible) {
    this.idMaterial = idMaterial;
    this.nombre = nombre;
    this.cantidadDisponible = cantidadDisponible;
  }

  public Material idMaterial(String idMaterial) {
    this.idMaterial = idMaterial;
    return this;
  }

  /**
   * Get idMaterial
   * @return idMaterial
  */
  @NotNull 
  @Schema(name = "idMaterial", example = "MULT-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("idMaterial")
  public String getIdMaterial() {
    return idMaterial;
  }

  public void setIdMaterial(String idMaterial) {
    this.idMaterial = idMaterial;
  }

  public Material nombre(String nombre) {
    this.nombre = nombre;
    return this;
  }

  /**
   * Get nombre
   * @return nombre
  */
  @NotNull 
  @Schema(name = "nombre", example = "Multímetro", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("nombre")
  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public Material estado(String estado) {
    this.estado = estado;
    return this;
  }

  /**
   * Get estado
   * @return estado
  */
  
  @Schema(name = "estado", example = "Disponible", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("estado")
  public String getEstado() {
    return estado;
  }

  public void setEstado(String estado) {
    this.estado = estado;
  }

  public Material cantidadDisponible(Integer cantidadDisponible) {
    this.cantidadDisponible = cantidadDisponible;
    return this;
  }

  /**
   * Get cantidadDisponible
   * @return cantidadDisponible
  */
  @NotNull 
  @Schema(name = "cantidadDisponible", example = "5", requiredMode = Schema.RequiredMode.REQUIRED)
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
    Material material = (Material) o;
    return Objects.equals(this.idMaterial, material.idMaterial) &&
        Objects.equals(this.nombre, material.nombre) &&
        Objects.equals(this.estado, material.estado) &&
        Objects.equals(this.cantidadDisponible, material.cantidadDisponible);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idMaterial, nombre, estado, cantidadDisponible);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Material {\n");
    sb.append("    idMaterial: ").append(toIndentedString(idMaterial)).append("\n");
    sb.append("    nombre: ").append(toIndentedString(nombre)).append("\n");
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

