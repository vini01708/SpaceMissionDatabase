public class Astronaut
{
    //class fields (structure: private (datatype) (field)
    private String astroName;
    private String astroRole;
    private int astroAge;
    private String nationality;
    
    //constructor with parameters
    public Astronaut(String pAstroName, String pAstroRole, int pAstroAge, String pNationality)
    {
        this.astroName = new String(pAstroName);
        this.astroRole = new String(pAstroRole);
        this.astroAge = pAstroAge;
        this.nationality = new String(pNationality);
    }

    //copy constructor
    public Astronaut(Astronaut pAstronaut)
    {
        this.astroName = new String(pAstronaut.getAstroName());
        this.astroRole = new String(pAstronaut.getAstroRole());
        this.astroAge = pAstronaut.getAstroAge();
        this.nationality = new String(pAstronaut.getNationality());
    }

    //Default construtors
    public Astronaut()
    {
        astroName = "name";
        astroRole = "Commandor";
        astroAge = 50;
        nationality = "country";
    }

    //following are the Accessors (getters)
    public String getAstroName()
    {
        return astroName;
    }
    public String getAstroRole()
    {
        return astroRole;
    }
    public int getAstroAge()
    {
        return astroAge;
    }
    public String getNationality()
    {
        return nationality;
    }

    //following are the Mutators (setters) and validating the data
    public void setAstroName(String pAstroName)
    {
        if(!pAstroName.isEmpty())
        {
            astroName = pAstroName; //if string not empty
        }
    }
    public void setAstroRole(String pAstroRole)
    {
        if(!pAstroRole.isEmpty())
        {
            astroRole = pAstroRole; //if String not empty
        }
    }
    public void setAstroAge(int pAstroAge)
    {
        if (pAstroAge > 0) //verified longest human lifespan (could make this 100?)
        {
            astroAge = pAstroAge;
        }
    }
    public void setNationality(String pNationality)
    {
        if(!pNationality.isEmpty())
        {
            nationality = pNationality; //if string not empty
        }
    }

    public boolean equals(Object inObject)
    {
        boolean isEqual = false;
        Astronaut inAstronaut = null;
        if(inObject instanceof Astronaut)
        {
            inAstronaut = (Astronaut)inObject;
            if(astroName.equalsIgnoreCase(inAstronaut.getAstroName()))
                if(astroRole.equalsIgnoreCase(inAstronaut.getAstroRole()))
                    if(astroAge == (inAstronaut.getAstroAge()))
                        if(nationality.equalsIgnoreCase(inAstronaut.getNationality()))
                                    isEqual = true;
        }
        return isEqual;
    }

    public String toString()
    {
        String astronautString;
        astronautString = "\nAstronaut name:" + astroName + " Astronaut role:" + astroRole + " Age:" + astroAge + " Nationality:" + nationality;
        return astronautString;
    }
}
