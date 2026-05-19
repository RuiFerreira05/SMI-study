package smi.demo.ws.starwars;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.Date;
import java.util.List;

@Path("/StarWars")
public class StarWarsService {
    
    public StarWarsService() {
        System.out.printf( "StarWarsService#ctor()\n" );
    }
    
    @GET
    @Path( "/ping/" )
    @Produces( MediaType.TEXT_PLAIN )
    public String ping() {
        System.out.printf( "StarWarsService#ping()\n" );
        
        return "Hello, World!";
    }

    @GET
    @Produces( MediaType.APPLICATION_JSON )
    public List<StarWarsCharacter> starwarsCharacterList() {
        System.out.printf( "StarWarsService#starwarsCharacterList()\n" );
        
        return List.of(
                new StarWarsCharacter(1,"Obi-One",new Date() ),
                new StarWarsCharacter(1,"Anakin",new Date() ),
                new StarWarsCharacter(1,"Padmé",new Date() ) 
            );
    }

    @GET
    @Path( "/character/{id}/{name}" )
    @Produces( MediaType.APPLICATION_JSON )
    public StarWarsCharacter getStarwarsCharacter(@PathParam( "id" ) int id, @PathParam( "name" ) String name) {
        System.out.printf( "StarWarsService#getStarwarsCharacter(%d, %s)\n", id, name );
        
        return new StarWarsCharacter( id, name, new Date() );
    }
}