package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.validation.annotation.Validated;
import org.openapitools.jackson.nullable.JsonNullable;
import io.swagger.configuration.NotUndefined;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * Erro
 */
@Validated
@NotUndefined
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2025-04-21T15:40:23.874668926Z[GMT]")


public class Erro   {
  @JsonProperty("codigo")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private Integer codigo = null;

  @JsonProperty("mensagem")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private String mensagem = null;


  public Erro codigo(Integer codigo) { 

    this.codigo = codigo;
    return this;
  }

  /**
   * Get codigo
   * @return codigo
   **/
  
  @Schema(example = "400", description = "")
  
  public Integer getCodigo() {  
    return codigo;
  }



  public void setCodigo(Integer codigo) { 
    this.codigo = codigo;
  }

  public Erro mensagem(String mensagem) { 

    this.mensagem = mensagem;
    return this;
  }

  /**
   * Get mensagem
   * @return mensagem
   **/
  
  @Schema(example = "Parâmetro inválido: 'celsius' deve ser um número", description = "")
  
  public String getMensagem() {  
    return mensagem;
  }



  public void setMensagem(String mensagem) { 
    this.mensagem = mensagem;
  }

  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Erro erro = (Erro) o;
    return Objects.equals(this.codigo, erro.codigo) &&
        Objects.equals(this.mensagem, erro.mensagem);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codigo, mensagem);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Erro {\n");
    
    sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
    sb.append("    mensagem: ").append(toIndentedString(mensagem)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
