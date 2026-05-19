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
 * InlineResponseFahrenheit
 */
@Validated
@NotUndefined
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2025-04-21T15:40:23.874668926Z[GMT]")


public class InlineResponseFahrenheit   {
  @JsonProperty("fahrenheit")

  @JsonInclude(JsonInclude.Include.NON_ABSENT)  // Exclude from JSON if absent
  @JsonSetter(nulls = Nulls.FAIL)    // FAIL setting if the value is null
  private BigDecimal fahrenheit = null;


  public InlineResponseFahrenheit fahrenheit(BigDecimal fahrenheit) { 

    this.fahrenheit = fahrenheit;
    return this;
  }

  /**
   * Get fahrenheit
   * @return fahrenheit
   **/
  
  @Schema(example = "32", description = "")
  
@Valid
  public BigDecimal getFahrenheit() {  
    return fahrenheit;
  }



  public void setFahrenheit(BigDecimal fahrenheit) { 
    this.fahrenheit = fahrenheit;
  }

  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InlineResponseFahrenheit inlineResponse200 = (InlineResponseFahrenheit) o;
    return Objects.equals(this.fahrenheit, inlineResponse200.fahrenheit);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fahrenheit);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InlineResponse200 {\n");
    
    sb.append("    fahrenheit: ").append(toIndentedString(fahrenheit)).append("\n");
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
