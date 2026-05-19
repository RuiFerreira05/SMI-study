package smi.demo.ws.starwars;

import org.glassfish.jersey.jsonb.JsonBindingFeature;
import org.glassfish.jersey.server.ResourceConfig;

/**
 *
 * @author cgonc
 */
public class StartWarsConfig extends ResourceConfig {
    
    public StartWarsConfig() {
        packages( "smi.demo.ws.starwars" );
        
        register(JsonBindingFeature.class); // Registrar o JsonBindingFeature para suporte a JSON-B
    }
    
}
