package smi.demo.java.clients.countries;

public class Country {
    private int id;
    
    private String countryName;
    
    private int population;

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        //System.out.printf( "Country#setId(%d)\n", id );

        this.id = id;
    }

    /**
     * @return the countryName
     */
    public String getCountryName() {
        return countryName;
    }

    /**
     * @param countryName the countryName to set
     */
    public void setCountryName(String countryName) {
        //System.out.printf( "Country#setCountryName(%s)\n", countryName );
        
        this.countryName = countryName;
    }

    /**
     * @return the population
     */
    public int getPopulation() {
        return population;
    }

    /**
     * @param population the population to set
     */
    public void setPopulation(int population) {
        //System.out.printf( "Country#setPopulation(%d)\n", population );
        
        this.population = population;
    }
    
    public Country() {
        this( -1, "N.A.", -1);
    }
    
    public Country(String countryName, int population) {
        this( -1, countryName, population);
    }
    
    public Country(int id, String countryName, int population) {
        //System.out.printf( "Country(%d, %s, %d)\n", id, countryName, population );
        
        this.id = id;
        this.countryName = countryName;
        this.population = population;
    }
    
    @Override
    public String toString() {
        return String.format( 
                "{County ID=%d, County Name=%s, Country Population=%d}", 
                this.getId(), 
                this.getCountryName(), 
                this.getPopulation() );
    }
}
