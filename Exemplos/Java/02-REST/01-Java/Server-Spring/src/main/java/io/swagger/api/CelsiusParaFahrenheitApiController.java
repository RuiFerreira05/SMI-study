package io.swagger.api;

import java.math.BigDecimal;
import io.swagger.model.Erro;
import io.swagger.model.InlineResponseFahrenheit;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import javax.validation.constraints.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen", 
        date = "2025-04-21T15:40:23.874668926Z[GMT]")
@RestController
public class CelsiusParaFahrenheitApiController implements CelsiusParaFahrenheitApi {

    private static final Logger log = LoggerFactory.getLogger(CelsiusParaFahrenheitApiController.class);

    private final ObjectMapper objectMapper;

    private final HttpServletRequest request;

    @org.springframework.beans.factory.annotation.Autowired
    public CelsiusParaFahrenheitApiController(ObjectMapper objectMapper, HttpServletRequest request) {
        
        System.out.println( "CelsiusParaFahrenheitApiController#ctor(...)" );
        
        this.objectMapper = objectMapper;
        this.request = request;
    }

    public ResponseEntity<?> celsiusParaFahrenheitGet(
            @NotNull
            @Parameter(
                    in = ParameterIn.QUERY, 
                    description = "Temperatura em graus Celsius", 
                    required=true, 
                    schema=@Schema() )
            @Valid @RequestParam(
                    value = "celsius", 
                    required = true) BigDecimal celsius ) {
        
        System.out.printf( "CelsiusParaFahrenheitApiController#celsiusParaFahrenheitGet(..., %f)\n", celsius.doubleValue() );
        
        if ( celsius == null ) {
            Erro resposta = (new Erro()).codigo(400).mensagem( "Parâmetro 'celsius' é obrigatório.");
            
            return new ResponseEntity<>(resposta, HttpStatus.BAD_REQUEST );
        }
        
        String accept = request.getHeader("Accept" );
        if ( accept == null || !accept.contains("application/json" ) ) {
            Erro resposta = (new Erro()).codigo(400).mensagem( "A resposta tem de ser em JSON" );
            
            return new ResponseEntity<>(resposta, HttpStatus.BAD_REQUEST );
        }
               
        try {
            BigDecimal fahrenheit = 
                    celsius.multiply(BigDecimal.valueOf(9) )
                    .divide(BigDecimal.valueOf(5), 2, RoundingMode.HALF_UP )
                    .add(BigDecimal.valueOf(32) );
                
                InlineResponseFahrenheit resposta = new InlineResponseFahrenheit();
                resposta.setFahrenheit( fahrenheit );

                return new ResponseEntity<>(resposta, HttpStatus.OK );
        }
        catch (Exception e) {
            log.error("Couldn't serialize response for content type application/json", e);
            return new ResponseEntity<InlineResponseFahrenheit>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
