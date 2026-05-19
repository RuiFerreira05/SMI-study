package ws.soap.extra.starwars.servidor;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;

//POJO
@WebService(serviceName = "StarwarsWS")
public class StarwarsService {
    
    public StarwarsService() {
        System.out.println( "StarwarsService#ctor()" );
    }
    
    @WebMethod(operationName = "StarwarsCharacter")
    public StarwarsCharacter getStarwarsCharacter(@WebParam int id, @WebParam String name) {
        System.out.printf( "StarwarsService#getStarwarsCharacter(%d, %s)\n", id, name );
        
        return new StarwarsCharacter( id, name, new Date() );
    }

    @WebMethod(operationName = "StarwarsCharacterList")
    public List<StarwarsCharacter> starwarsCharacterList() {
        System.out.println( "StarwarsService#starwarsCharacterList()" );
        
        return List.of(new StarwarsCharacter(1,"Obi-One",new Date()),
                new StarwarsCharacter(1,"Anakin",new Date()),
                new StarwarsCharacter(1,"Padmé",new Date()));
    }
}