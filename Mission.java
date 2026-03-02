public class Mission
{
    //class fields (structure: private (datatype) (field))
    private String missionName;
    private String missionCode;
    private String destinationPlanet;
    private int launchYear;
    private double successRate;
    private boolean manned;
    private Astronaut[] astronauts; //object array as inheritance cannot be exceuted as multiple astronauts for each mission
    
    //constructor with parameters
    public Mission(String pMissionName, String pMissionCode, String pDestinationPlanet, int pLaunchYear, double pSuccessRate, boolean pManned, Astronaut[] pAstronauts)// String pAstroName, String pAstroRole, int pAstroAge, String pNationality)
    {
        this.missionName = new String(pMissionName);
        this.missionCode = new String(pMissionCode);
        this.destinationPlanet = new String(pDestinationPlanet);
        this.launchYear = pLaunchYear;
        this.successRate = pSuccessRate;
        this.manned = pManned;
        this.astronauts = pAstronauts;
    }

    //copy constructor
    public Mission(Mission pMission)
    {
        this.missionName = new String(pMission.getMissionName());
        this.missionCode = new String(pMission.getMissionCode());
        this.destinationPlanet = new String(pMission.getDestinationPlanet());
        this.launchYear = pMission.getLaunchYear();
        this.successRate = pMission.getSuccessRate();
        this.manned = pMission.getManned();
        this.astronauts = pMission.getAstronauts();
    }

    //Default construtors
    //Don't get executed unless called in main
    public Mission()
    {
        missionName = "name";
        missionCode = "14dd";
        destinationPlanet = "Mars";
        launchYear = 1948;
        successRate = 78.4;
        manned = true;
        astronauts = new Astronaut[5];
    }

    //following are the Accessors (getters)
    public String getMissionName()
    {
        return missionName;
    }
    public String getMissionCode()
    {
        return missionCode;
    }
    public String getDestinationPlanet()
    {
        return destinationPlanet;
    }
    public int getLaunchYear()
    {
        return launchYear;
    }
    public double getSuccessRate()
    {
        return successRate;
    }
    public boolean getManned()
    {
        return manned;
    }
    public Astronaut[] getAstronauts()
    {
        return astronauts;
    }

    //following are the Mutators (setters)
    public void setMissionName(String pMissionName)
    {
        if(!pMissionName.isEmpty())
        {
            missionName = pMissionName; //if string not empty
        }
    }
    public void setMissionCode(String pMissionCode)
    {
        if(!pMissionCode.isEmpty())
        {
            missionCode = pMissionCode; //if string not empty
        }
    }
    public void setDestinationPlanet(String pDestinationPlanet)
    {
        if(!pDestinationPlanet.isEmpty())
        {
            destinationPlanet = pDestinationPlanet; //if string not empty
        }  
    }
    public void setLaunchYear(int pLaunchYear)
    {
        if(pLaunchYear >= 1900 && pLaunchYear <= 2100)
        {
            launchYear = pLaunchYear; //if the time frame of 1900 and 2100 is met
        }
    }
    public void setSuccessRate(double pSuccessRate)
    {
        if(pSuccessRate >= 0.0 && pSuccessRate <= 100.0)
        {
            successRate = pSuccessRate; //if percent between 0 and 100
        }
    }
    public void setManned(boolean pManned)
    {
        manned = pManned; //if string not empty (because true or false is given)
    }
    public void setAstronauts(Astronaut[] pAstronauts)
    {
        astronauts = pAstronauts; //have to be set as null when manned = false, so executed in main
    }

    //equals operator to check for identical missions
    public boolean equals(Object inObject)
    {
        boolean isEqual = false;
        Mission inMission = null;
        if(inObject instanceof Mission)
        {
            inMission = (Mission)inObject;
            if(missionName.equalsIgnoreCase(inMission.getMissionName()))
                if(missionCode.equalsIgnoreCase(inMission.getMissionCode()))
                    if(destinationPlanet.equalsIgnoreCase(inMission.getDestinationPlanet()))
                        if(launchYear == (inMission.getLaunchYear()))
                            if(successRate == (inMission.getSuccessRate()))
                                if(manned == (inMission.getManned()))
                                    if(astronauts == (inMission.getAstronauts()))
                                    //if(super.equals(inMission))
                                    //if(demo.equals(inMission.getDemo()))
                                        isEqual = true;
        }
        return isEqual;
    }

    //toString to print all missions in a given format
    public String toString()
    {
        String missionString;
        missionString = "\n Mission name:" + missionName + ", Mission Code:" + missionCode + ", Destination Planet:" + destinationPlanet + 
                        ", Launch Year:" + launchYear + ", Success Rate:" + successRate + ", Manned:" + manned;
        return missionString;
    }
}
