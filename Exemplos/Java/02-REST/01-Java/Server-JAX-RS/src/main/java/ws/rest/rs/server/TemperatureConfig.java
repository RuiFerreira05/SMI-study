package ws.rest.rs.server;

import org.glassfish.jersey.jsonb.JsonBindingFeature;
import org.glassfish.jersey.server.ResourceConfig;

/**
 *
 * @author cgonc
 */
public class TemperatureConfig extends ResourceConfig {
    
    public TemperatureConfig() {
        packages( "ws.rest.rs.server" );
        
        // Registar o JsonBindingFeature para suporte a JSON-B
        register( JsonBindingFeature.class );
        
        // Registar o filtro CORS
        register( CorsFilter.class );
    }
    
}
