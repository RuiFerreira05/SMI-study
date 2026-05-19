package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import org.springframework.validation.annotation.Validated;
import org.openapitools.jackson.nullable.JsonNullable;
import io.swagger.configuration.NotUndefined;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * InlineResponseCelsius
 */
@Validated
@NotUndefined
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2025-04-21T15:40:23.874668926Z[GMT]")


public class InlineResponseCelsius   {
  @JsonProperty("celsius")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private BigDecimal celsius = null;


  public InlineResponseCelsius celsius(BigDecimal celsius) { 

    this.celsius = celsius;
    return this;
  }

  /**
   * Get celsius
   * @return celsius
   **/
  
  @Schema(example = "0", description = "")
  
@Valid
  public BigDecimal getCelsius() {  
    return celsius;
  }



  public void setCelsius(BigDecimal celsius) { 
    this.celsius = celsius;
  }

  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InlineResponseCelsius inlineResponse2001 = (InlineResponseCelsius) o;
    return Objects.equals(this.celsius, inlineResponse2001.celsius);
  }

  @Override
  public int hashCode() {
    return Objects.hash(celsius);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse2001 {\n");
    
    sb.append("    celsius: ").append(toIndentedString(celsius)).append("\n");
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
