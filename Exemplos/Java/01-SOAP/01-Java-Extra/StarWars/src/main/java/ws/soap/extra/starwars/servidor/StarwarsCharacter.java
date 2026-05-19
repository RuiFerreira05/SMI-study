package ws.soap.extra.starwars.servidor;

import java.util.Date;

public class StarwarsCharacter {
    private int id;
    private String name;
    private Date joinDate;

    /**
     * @return the Id
     */
    public int getID() {
        return id;
    }

    /**
     * @param id the Id to set
     */
    public void setID(int id) {
        this.id = id;
    }

    /**
     * @return the Name
     */
    public String getName() {
        return name;
    }

    /**
     * @param Name the Name to set
     */
    public void setName(String Name) {
        this.name = Name;
    }

    /**
     * @return the joinDate
     */
    public Date getJoinDate() {
        return joinDate;
    }

    /**
     * @param joinDate the joinDate to set
     */
    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }
    
    public StarwarsCharacter() {
        this( -1, "N.A.", null );
    }
    
    StarwarsCharacter(int id, String name, Date joinDate) {
        this.id = id;
        
        this.name = name;
        
        this.joinDate = joinDate;
    }
}