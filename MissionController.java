import java.util.*;
import java.io.*;
public class MissionController
{
    public static void main(String[] args)
    {
        int option = -1; //initialise option
        final int arrayLength = 100; //array length of mission array
        Mission[] mission = new Mission[arrayLength]; //setting mission array size arrayLength
        int missionCount = 0; //counts number of missions
        String fileName = "data.csv"; //file name
        
        missionCount = importFile(fileName, mission, missionCount, arrayLength); //import file 
 
        do
        {
		    Scanner sc = new Scanner(System.in);
            System.out.println("\n ==============================================================================");
            System.out.println("                  Welcome to Mission Command and Control                  ");
            System.out.println(" ==============================================================================");
		    System.out.println("              Your options for this system are listed below");
		    System.out.println("\n 1) View all Missions");
		    System.out.println(" 2) View all manned missions");
		    System.out.println(" 3) View all unmanned missions");
		    System.out.println(" 4) View a mission's astronauts");
		    System.out.println(" 5) Add a new mission");
		    System.out.println(" 6) Edit an existing mission");
		    System.out.println(" 7) Summary of missions' success rates (average, highest, lowest)");
		    System.out.println(" 8) List astronauts for a given nationality");
		    System.out.println(" 0) Exit Mission Command and Control");
            
            try 
            {
                System.out.print("\n Please choose an option from above: ");
                option = sc.nextInt(); //gets user input
                if (0 < option && option > 8) //if user input is out of range
                {
                    System.out.println("\n Value is out of range. Please enter an option from valid range [0-8].");
                    
                }
                //view all missions, prints information of all missions in a convinient way
                else if (option == 1)
                {
                    viewAllMissions(mission, missionCount);
                }
                //views all manned missions
                else if (option == 2)
                { 
                    viewMannedMissions(mission, missionCount);
                }
                //view all unmanned missions 
                else if (option == 3)
                {
                    viewUnmannedMissions(mission, missionCount);
                } 
                //views a mission's astronauts
                else if (option == 4)
                {
                    if(missionCount == 0)
                    {
                        System.out.println("\n No missions have been imported.");
                    }
                    else
                    {
                        System.out.print("\n Enter mission code to view mission astronauts: ");//ask user for mission code as it is most unique
                        sc.nextLine(); //skips line and reads string even after reading the int
                        //https://stackoverflow.com/questions/26626106/why-string-inputs-after-integer-input-gets-skipped-in-java/26626294
                        String searchCode = sc.nextLine();
                        viewMissionAstronauts(mission, missionCount, searchCode);
                    }
                }
                //adds new mission
                else if (option == 5)
                {
                    if(missionCount == 0)
                    {
                        System.out.println("\n No missions have been imported.");
                    }
                    else
                    {
                        missionCount = addNewMission(fileName, sc, mission, missionCount, arrayLength);
                    } 
                }
                //edit existing missions
                else if (option == 6)
                {   
                    editMissionDetails(fileName, sc, mission, missionCount);
                }
                //provide summary of success rate (average, highest, lowest)
                else if (option == 7)
                {
                    viewMissionAverage(mission, missionCount); //shows the average of success rates
                    viewMissionRange(mission, missionCount); //shows highest and lowest, using bubble sort
                }
                //view astronauts by nationality
                else if (option == 8)
                {   
                    if(missionCount == 0)
                    {
                        System.out.println("\n No missions have been imported.");
                    }
                    else
                    {
                        System.out.print("\n Enter nationality to view astronauts: ");
                        sc.nextLine(); //reads line after int and then reads string
                        String searchNationality = sc.nextLine();
                        if(searchNationality.equals(null) || searchNationality.isEmpty() || searchNationality.equals(" "))
                        {
                            System.out.println("\n No valid input given. Quitting program.");
                        }
                        else
                        {
                            viewAstronautsByNationality(mission, missionCount, searchNationality);
                        }
                    }
                }
                //exits program
                else if (option == 0)
                {
                    System.out.println("\n         Exiting program\n");
                }
            } 
            catch (InputMismatchException e) //catches any other input that's not an integer
            {
                System.out.println("\n Incorrect datatype, please enter an option in valid range [0-9].");
            }     
        } while (option != 0);  //runs until user input = 0
    }


    public static int importFile(String pFileName, Mission[] missions, int pMissionCount, int pArrayLength)
    {
        FileInputStream fileStream = null;
        InputStreamReader rdr;
        BufferedReader bufRdr;
        int newMissionCount = pMissionCount;
        String line;
        
        try
        {      
            fileStream = new FileInputStream(pFileName); //the file is passed into a file input stream which opens the file
            rdr = new InputStreamReader(fileStream); //file is passed into an input stream reader which enables the program to read
            bufRdr = new BufferedReader(rdr); //the file is read using the buffered reader line by line
            bufRdr.readLine(); //skips first line (as it has already been read here, before "line" is assigned)
            line = bufRdr.readLine(); //each like is read
            
            while(line != null) //read until the line is not empty
            {
                if(newMissionCount < pArrayLength)
                {
                    String[] components = line.split(","); //creates string array to store elements that are split from ","
                    
                    if(components.length == 7 || components.length == 6) //checks for number elements in each array
                    {
                        try
                        {
                            //the elements are array are assigned to given variables
                            String missionName = components[0];
                            String missionCode = components[1];
                            String destinationPlanet = components[2];
                            int launchYear = Integer.parseInt(components[3]);
                            double successRate = Double.parseDouble(components[4]);
                            boolean manned = Boolean.parseBoolean(components[5]);
                            String demo; //demo is initialised because the last string doesn't exist when mission is not manned
                            Astronaut[] astronauts = new Astronaut[5]; //astronaut array initialised

                            if(!manned)
                            {
                                demo = ""; //the string is empty
                                astronauts = null; //no astroanuts
                            }
                            if(manned)
                            {
                                demo = components[6]; //string has a unique value
                                int astroCount = 0; //number of astroanuts
                                String[] astros = demo.split("\\|"); // "|" is a special thing in java split() which spilts every character
                                //https://stackoverflow.com/questions/26192481/java-string-splits-by-every-character
                                // "|" is reserved for alteration, need to skip it
                                int maxAstros = astros.length; //length of array

                                    for(int i = 0; i < maxAstros && i < astronauts.length; i++) //max astronauts for mission = 5
                                    {
                                        String[] eachAstro = astros[i].split(":"); //string array split at ":"
                                        if(eachAstro.length == 4)
                                        {
                                            //array elements assigned to variables
                                            String astroName = eachAstro[0];
                                            String astroRole = eachAstro[1];
                                            int astroAge = Integer.parseInt(eachAstro[2]);
                                            String nationality = eachAstro[3];
                                        
                                            //checks for validation of variable values
                                            if(!astroName.isEmpty() && !astroRole.isEmpty() && astroAge > 0 && !nationality.isEmpty())
                                            {
                                                //stores values in astronaut array and repeats for max 5 astronauts
                                                astronauts[astroCount] = new Astronaut(astroName, astroRole, astroAge, nationality);
                                                astroCount++;
                                            } 
                                        }
                                        else
                                        {
                                        System.out.print("Invalid astronauts" + line); //if the components are not as expected
                                        }
                                    }

                            }
                            //new array created
                            Mission mission = new Mission(missionName, missionCode, destinationPlanet, launchYear, successRate, manned, astronauts );
                            //values of mission array are validated before assigning
                            if(isValidMission(mission))
                            {
                                missions[newMissionCount] = mission;
                                newMissionCount = newMissionCount + 1;
                            } 
                            else 
                            {
                                System.out.println("Invalid mission data: " + line);
                            } 
                        } 
                        catch(NumberFormatException e) //catches wrong datatype being entered
                        {
                            System.out.println("Invalid number format in line: " + line);
                            System.out.println(e.toString());
                        }
                    } 
                    else 
                    {
                        throw new IOException("Wrong format found"); //throws an exception just in case
                        //https://stackoverflow.com/questions/1045829/how-can-i-handle-an-ioexception-which-i-know-can-never-be-thrown-in-a-safe-and
                    }   
                } 
                else 
                {
                    //number of missions exceed the array size assigned to it
                    System.out.println("Array capactity exceeded. Only 100 missions can be stored in this file."); 
                }

                line = bufRdr.readLine(); //each line is read
            }
            fileStream.close(); //file is closed
        } 
        catch(IOException errorDetails) //errors in file opening and reading are captured
        {
            if(fileStream != null) //if no file is given
            {
                try
                {
                    fileStream.close(); 
                } catch(IOException ex2)
                { }
            }
            System.out.println("Error in fileProcessing: " + errorDetails.getMessage()); //prints out what the error is
            //System.out.println(errorDetails.toString());
        }
        return newMissionCount; //returns number of missions in file
    }
    
    //checks for values of missions, if valid or not
    public static boolean isValidMission(Mission m)
    {
        boolean valid = true;
        if(m.getMissionName() == null || m.getMissionName().isEmpty())
        {
            valid = false;
        }

        if(m.getMissionCode() == null || m.getMissionCode().isEmpty())
        {
            valid = false;
        }
        
        if(m.getDestinationPlanet() == null || m.getDestinationPlanet().isEmpty())
        {
            valid = false;
        }
        
        if(m.getLaunchYear() < 1900 || m.getLaunchYear() > 2100)
        {
            valid = false;
        }
        
        if(m.getSuccessRate() < 0.0 || m.getSuccessRate() > 100.0)
        {
            valid = false;
        }
        
        return valid;
    }

    //view all missions
    public static void viewAllMissions(Mission[] pMissions, int pMissionCount)
    {
        //if no file has been imported
        if (pMissionCount == 0)
        {
            System.out.println("\n No missions have been imported.");
        }
        else
        {
            int i = 0;
            while (i < pMissionCount)
            {
                Mission m = pMissions[i]; //goes through every mission
                System.out.println(m.toString()); //prints the toString for every mission
                Astronaut[] missionAstro = m.getAstronauts(); //creates astronaut array that corresponds to mission
                
                printAstronauts(missionAstro); //calls function to print astronauts
                
                i = i + 1; //added until missionCount reached
            }
        }
    }
    //prints mission astronauts when called
    public static void printAstronauts(Astronaut[] pMissionAstro)
    {
        if(pMissionAstro != null)
        {
            for(int j = 0; j < pMissionAstro.length; j++)
            {
                if(pMissionAstro[j] != null)
                {
                    System.out.println("\n Astronaut name:" + pMissionAstro[j].getAstroName());
                    System.out.println(" Role:" + pMissionAstro[j].getAstroRole());
                    System.out.print(" Age:" + pMissionAstro[j].getAstroAge());
                    System.out.println("\n Nationality:" + pMissionAstro[j].getNationality());
                }
            }
        }  
    }
    //views manned missions
    public static void viewMannedMissions(Mission[] pMissions, int pMissionCount)
    {
        if (pMissionCount == 0)
        {
            System.out.println("\n No missions have been imported.");
        }
        else 
        {
            int i = 0;
            while (i < pMissionCount)
            {
                Mission m = pMissions[i];
                boolean manned = m.getManned(); //assigns boolean value from mission array to manned
                if (manned) //prints manned missions only
                {
                    System.out.print(m.toString());
                    Astronaut[] missionAstro = m.getAstronauts();
                    printAstronauts(missionAstro);      
                }
                i = i + 1;
            }
        }
    }
    //prints missions that are not manned
    public static void viewUnmannedMissions(Mission[] pMissions, int pMissionCount)
    {
        if (pMissionCount == 0)
        {
            System.out.println("\n No missions have been imported.");
        }
        else 
        {
            int i = 0;
            while (i < pMissionCount)
            {
                Mission m = pMissions[i];
                boolean manned = m.getManned();
                if (!manned)
                {
                    System.out.print(m.toString());
                }
                i = i + 1;
            }
        }
    }
    //calculates the average of the success rates of the missions
    public static void viewMissionAverage(Mission[] pMissions, int pMissionCount)
    {
        if (pMissionCount == 0)
        {
            System.out.println("\n No missions have been imported.");
        }
        else
        {
            double sum = 0;
            int i = 0;
            while (i < pMissionCount)
            {
                Mission m = pMissions[i]; //accesses every element of mission array
                sum = m.getSuccessRate() + sum; //adds all the success rates
                i = i + 1;
            }
            double avg = sum / pMissionCount; //divides the sum by number of missions
            System.out.println("\n Average success rate of all missions: " + (float) avg + "%"); 
        }
        
    }
    //prints lowest and highest value in mission success rates
    public static void viewMissionRange(Mission[] pMissions, int pMissionCount)
    {
        if (pMissionCount !=0)
        {
            double[] sortArray = new double[pMissionCount]; //creates a double array, since success rates arr decimal
            int i = 0;
            while (i < pMissionCount)
            {
                Mission m = pMissions[i];
                sortArray[i] = m.getSuccessRate(); //assigns all success rates to a new array
                i = i + 1;
            }

            //using bubble sort to sort from smallest value to largest
            double temp;
            for(int pass = 0; pass <= (pMissionCount - 1) -1; pass++)
            {
                for(int j = 0; j <= (pMissionCount - 1 - pass) - 1; j++)
                {
                    if (sortArray[j] > sortArray[j + 1]) //each value is checked and iteration occurs a number of times
                    {
                        temp = sortArray[j];
                        sortArray[j] = sortArray[j + 1];
                        sortArray[j + 1] = temp;
                    }
                }
            }
            System.out.println("\n Order of success rates: ");
            for(int j = 0; j < pMissionCount; j++)
            {
                System.out.print(" " + sortArray[j]);
            }
            System.out.println("");
            System.out.println("\n Highest success rate: " + sortArray[pMissionCount - 1]); //highest value
            System.out.println("\n Lowest success rate: " + sortArray[0]); //lowest value
        }

    }
    //views specific mission's astronauts
    public static void viewMissionAstronauts(Mission[] pMissions, int pMissionCount, String pSearchCode)
    {
        boolean canView = false;   
        int i = 0;
        while(i < pMissionCount)
        {
            Mission m = pMissions[i];
            String actualMissionCode = m.getMissionCode(); 
            boolean manned = m.getManned(); 
            if(manned && pSearchCode.equals(actualMissionCode)) //string doesn't use == as line is read as "searhCode""..."
            {
                Astronaut[] missionAstro = m.getAstronauts();
                printAstronauts(missionAstro);
                canView = true;
            }
            i = i + 1;            
        }
        if(!canView)
        {
            System.out.println("\n No match found. Mission is not under the list of manned missions.");
        }
    }
    //views astronauts by nationality
    public static void viewAstronautsByNationality(Mission[] pMissions, int pMissionCount, String pSearchNationality)
    {
        boolean found = false;
        int i = 0;
        while(i < pMissionCount)
        {
            Mission m = pMissions[i];
            if(m.getAstronauts() != null)
            {
                Astronaut[] missionAstro = m.getAstronauts(); //assigns astroanuts to an array
                if(missionAstro != null) //if mission has astroanuts or not
                {
                    for(int j = 0; j < missionAstro.length; j++)
                    {   
                        //if any of the astronaut arrays of the 5 are null and their nationality
                        if(missionAstro[j] != null && missionAstro[j].getNationality() != null) //order matters, function can't check something that doesn't exist so nationality value can't be check 1ast
                        {
                            String astroForNationality = missionAstro[j].getNationality();
                            //if the exact missions fields are null and if the nationality if same or not
                            if(missionAstro[j] != null && pSearchNationality.equalsIgnoreCase(astroForNationality)) //if each astronaut is != null as there is 5 arrays and only some are filled
                            //https://stackoverflow.com/questions/31006858/i-want-the-input-to-be-not-case-sensitive
                            {
                                //prints exact astronaut with nationality and not group with mission's astronauts
                                System.out.println("\n Astronaut name:" + missionAstro[j].getAstroName());
                                System.out.println(" Role:" + missionAstro[j].getAstroRole());
                                System.out.print(" Age:" + missionAstro[j].getAstroAge());
                                System.out.println("\n Nationality: " + missionAstro[j].getNationality());
                                found = true;
                            }
                        }   
                    }
                }
            }
            i = i + 1;            
        }
        if(!found)
        {
            System.out.println("\n No astronauts are from such nationality.");
        }
    }
    //add new mission
    public static int addNewMission(String pFileName, Scanner pSc, Mission[] pMission, int pMissionCount, int pArrayLength)
    {
        FileOutputStream fStream = null;
        PrintWriter pw;
        int importedMissionCount = pMissionCount;
        try
        {
            
            //if missionCount < pArrayLength
            fStream = new FileOutputStream(pFileName, true); //https://stackoverflow.com/questions/6810754/why-is-this-data-txt-file-deleted-whenever-i-restart-the-program - to stop overwriting the file every time the program is closed.
            pw = new PrintWriter(fStream);
            //ask user input for mission
            if(importedMissionCount < pArrayLength)
            {
                pSc.nextLine();
                String importMissionName;
                String missionName = "";
                String importMissionCode;
                String missionCode = "";
                String importDestinationPlanet;
                String destinationPlanet = "";
                int importLaunchYear = 1900;
                int launchYear = 1900;
                double importSuccessRate = 1.0;
                double successRate = 99.0;
                boolean inputSelected = false;
                String importManned;
                boolean manned = false;
                int numAstros = 0;
                String importAstroName;
                String astroName = "";
                String importAstroRole;
                String astroRole = "";
                int importAstroAge = 1;
                int astroAge = 9;
                String importNationality;
                String nationality = "";
                boolean astroCorrect = true;
                Astronaut[] astronauts = new Astronaut[5];

                //get mission name
                do
                {   
                    System.out.print("\n Mission name: ");
                    importMissionName = pSc.nextLine();
                    if(importMissionName == null || importMissionName.isEmpty() || importMissionName.equals(" "))
                    {
                        System.out.println(" Invalid mission name. Please try again.");
                    }
                    else
                    {
                        missionName = importMissionName;
                        inputSelected = true;
                    }
                } while(!inputSelected); //until name is not null or empty

                //get missions code
                do
                {
                    System.out.print("\n Mission code: ");
                    importMissionCode = pSc.nextLine();
                    if(importMissionCode == null || importMissionCode.isEmpty() || importMissionCode.equals(" "))
                    {
                        System.out.println(" Invalid mission code. Please try again.");
                    }
                    else
                    {
                        missionCode = importMissionCode;
                        inputSelected = false;
                    }
                } while(inputSelected); //done until mission code not empty or null

                //get missions destination planet
                do
                {
                    System.out.print("\n Destination planet: ");
                    importDestinationPlanet = pSc.nextLine();
                    if(importDestinationPlanet == null || importDestinationPlanet.isEmpty() || importDestinationPlanet.equals(" "))
                    {
                        System.out.println(" Invalid destination planet. Please try again.");
                    }
                    else
                    {
                        destinationPlanet = importDestinationPlanet;
                        inputSelected = true;
                    }
                } while(!inputSelected); //until destination planet is not null or empty

                //get launch year
                do
                {
                    try
                    {
                        System.out.print("\n Launch year: ");
                        importLaunchYear = pSc.nextInt();
                        if(importLaunchYear >= 1900 && importLaunchYear <= 2100)
                        {
                            launchYear = importLaunchYear;
                            inputSelected = false;
                        }
                        else
                        {
                            System.out.println(" Launch year not in range. Please enter a number in range [1900-2100]");
                        }
                    } 
                    catch(InputMismatchException e) //catches other input that are not int datatype
                    {
                        System.out.println(" Invalid datatype entered. Please enter an integer in range [1900-2100]");
                        pSc.nextLine(); //read line to ignore infinite loop since the enter and empty string are being read as int
                        
                    }
                } while(inputSelected); //until launch year in range and an int

                //get success rate
                do
                {
                    try
                    {
                        System.out.print("\n Success rate: ");
                        importSuccessRate = pSc.nextDouble();
                        if(importSuccessRate >= 0.0 && importSuccessRate <= 100.0)
                        {
                            successRate = importSuccessRate;
                            inputSelected = true;
                        }
                        else
                        {
                            System.out.println(" Success rate is not in range. Please enter a number between [0-100]");
                        }
                    }
                    catch(InputMismatchException e) //catches other wrong input data types except for int    
                    {
                        System.out.println(" Invalid datatype entered. Please enter an integer in range [0-100]");
                        System.out.println(" Please enter a percentage, don't include any special characters.");
                        pSc.nextLine();
                    }
                } while(!inputSelected); //until success rate in range and a double or int that converts to double

                inputSelected = false;
                pSc.nextLine(); //skip line for reading string after int

                //gets if the mission is manned or not
                do
                {
                    System.out.print("\n Manned mission[true/false]: ");
                    importManned = pSc.nextLine();
                    if(!inputSelected && (importManned.equalsIgnoreCase("True") || importManned.equalsIgnoreCase("Yes")))
                    {
                        inputSelected = true;
                        manned = true;
                        if(manned) //mission is manned, get astronauts
                        {
                            do
                            {
                                try
                                {
                                    System.out.print("\n Enter the number of astronauts[1-5]: ");
                                    // each mission can have up to 5 astronauts
                                    numAstros = pSc.nextInt();
                                    if(numAstros >= 1 && numAstros <= 5)
                                    {
                                        astroCorrect = false;
                                        pSc.nextLine();
                                        for(int i = 0; i < numAstros; i++)
                                        {
                                            //get astronaut name
                                            do
                                            {
                                                System.out.print("\n Astronaut name: ");
                                                importAstroName = pSc.nextLine();
                                                if(importAstroName == null || importAstroName.isEmpty() || importAstroName.equals(" "))
                                                {
                                                    System.out.println(" Enter valid astronaut name. It cannot be empty.");
                                                }
                                                else
                                                {
                                                    astroName = importAstroName;
                                                    astroCorrect = true;
                                                }
                                            } while(!astroCorrect); //until string not empty or null

                                            //get astronaut role
                                            do
                                            {
                                                System.out.print("\n Role: ");
                                                importAstroRole = pSc.nextLine();
                                                if(importAstroRole == null || importAstroRole.isEmpty() || importAstroRole.equals(" "))
                                                {
                                                    System.out.println(" Enter valid astronaut role. It cannot be empty.");
                                                }
                                                else
                                                {
                                                    astroRole = importAstroRole;
                                                    astroCorrect = false;
                                                }
                                            } while(astroCorrect); //until role not empty or null

                                            //get age of astronaut
                                            do
                                            {
                                                try
                                                {    
                                                    System.out.print("\n Age: ");
                                                    importAstroAge = pSc.nextInt();
                                                    if(astroAge > 0)
                                                    {
                                                        astroAge = importAstroAge;
                                                        astroCorrect = true;
                                                    }
                                                    else
                                                    {
                                                        System.out.println(" Enter valid astronaut age, greater than 0.");
                                                    }
                                                }
                                                catch (InputMismatchException e) //catches wrong datatype, if any other than int is entered
                                                {
                                                    System.out.println(" Invalid datatype. Please enter an integer greater than 0.");
                                                    pSc.nextLine(); //to skip reading the enter and space as wrong data type
                                                }
                                            } while(!astroCorrect); //until age greater than 0 and an int

                                            pSc.nextLine();
                                            //gets nationality
                                            do
                                            {
                                                System.out.print("\n Nationality: ");
                                                importNationality = pSc.nextLine();
                                                if(importNationality == null || importNationality.isEmpty() || importNationality.equals(" "))
                                                {
                                                    System.out.println(" Enter valid astronaut nationality. It cannot be empty.");
                                                }
                                                else
                                                {
                                                    nationality = importNationality;
                                                    astroCorrect = false;
                                                }
                                            } while(astroCorrect); //until string not empty or null
                                            //values assigned to array of atronauts (multiple) for each mission
                                            astronauts[i] = new Astronaut(astroName, astroRole, astroAge, nationality);
                                        }
                                    }
                                    if(numAstros < 1)
                                    {
                                        System.out.println(" A manned mission cannot contain no astronauts.");
                                    }
                                    if(numAstros > 5)
                                    {
                                        System.out.println(" A mission can only contain up to 5 astronauts. Try again.");
                                    }
                                }
                                catch (InputMismatchException e) //catches wrong input for number of astronauts
                                {
                                    System.out.println(" Invalid datatype. Enter a valid number between [0-5].");
                                    pSc.nextLine();
                                }
                            } while(astroCorrect); //until number of astroanuts is in range 
                        }
                    }
                    //if not manned
                    else if((importManned.equalsIgnoreCase("False") || importManned.equalsIgnoreCase("No")))
                    {
                        manned = false;
                        astronauts = null; //astronauts array is null
                        inputSelected = true;
                    }
                    else
                    {
                        System.out.println(" Incorrect input. Please enter true or false.");
                    }
                } while(!inputSelected);
                
                //mission array created and assigned user values
                Mission mission = new Mission(missionName, missionCode, destinationPlanet, launchYear, successRate, manned, astronauts);
                
                //checks if mission values is equal to any other ones
                for(int i = 0; i < pMissionCount; i++)
                {
                    if(pMission[i] != null && pMission[i].equals(mission))
                    {
                        inputSelected = false;
                    }
                }
                if(!inputSelected)
                {
                    System.out.println("\n Mission already exists. Duplicate mission cannot be imported.");
                }
                else
                {
                    pMission[importedMissionCount] = mission; //if no duplicate, assigned to mission array 
                    importedMissionCount = importedMissionCount + 1;
                    
                    //information for mission is written in correct format
                    pw.print(missionName + "," + missionCode + "," + destinationPlanet + "," + launchYear + "," + successRate + "," + manned + ",");
                    //if mission is manned
                    if(manned && astronauts != null)
                    {
                        boolean firstAstro = true;
                        for(int i = 0; i < astronauts.length; i++)
                        {
                            //formatted in correct format
                            if(astronauts[i] != null)
                            {
                                if(!firstAstro)
                                {
                                    pw.print("|");
                                }
                                pw.print(astronauts[i].getAstroName() + ":" + astronauts[i].getAstroRole() + ":" + astronauts[i].getAstroAge() + ":" + astronauts[i].getNationality());
                                firstAstro = false; 
                            }
                        }
                    }
                    pw.println(); //prints all the fields of the line
                    System.out.println("\n Mission imported successfully.");
                    pw.close();
                }
            }
            else
            {
                System.out.println("\n Mission storage capacity exceeded. No more missions can be added.");
            }
        }
        catch(IOException e) //catches a file processing error. eg. if it doesn't exist
        {
            System.out.println("\n Error in writing to file: " + e.getMessage());
        }
        return importedMissionCount; //change to imported mission count
    }

    //edit mission details
    public static void editMissionDetails(String pFileName, Scanner pSc, Mission[] pMission, int pMissionCount)
    { 
        if(pMissionCount == 0)
        {
            System.out.println("\n No missions have been imported.");
        }
        else
        {
            System.out.print("\n Enter mission code of mission you could like to edit: ");
            pSc.nextLine();
            String enteredCode = pSc.nextLine();
            int foundMission = 99;
            int editMission = -1;

            //finds what index the choosen mission is in the mission array
            for(int i = 0; i < pMissionCount; i++)
            {
                if(pMission[i] != null && pMission[i].getMissionCode().equalsIgnoreCase(enteredCode))
                {
                    foundMission = i;
                }
            }
            
            //no match found for mission code, the program quits
            if(foundMission == 99)
            {
                System.out.println("\n Mission with the code is not found.");
                editMission = 0;
            }
            else
            {
                boolean inputSelected = false;
                String missionName = "";
                String missionCode = "";
                String destinationPlanet = "";
                int launchYear = 1900;
                double successRate = 79.0;
                String importManned;
                boolean manned = false;
                boolean astroCorrect = false;
                String astroName;
                String astroRole;
                int astroAge = 9;
                String nationality;
                int numAstros;
                Astronaut[] astronauts = new Astronaut[5];
                Astronaut[] newAstronauts = pMission[foundMission].getAstronauts();
                
                do
                {
                    try
                    { 
                        System.out.println(" ===============================================================");
                        System.out.println("                        Mission editing panel                    ");
                        System.out.println(" ===============================================================");
                        System.out.println(" 1) Mission name");
                        System.out.println(" 2) Mission Code");
                        System.out.println(" 3) Destination planet");
                        System.out.println(" 4) Launch year");
                        System.out.println(" 5) Success Rate");
                        System.out.println(" 6) Manned");
                        if(pMission[foundMission].getManned())
                        {
                            System.out.println(" 7) Astronauts");
                        }
                        System.out.println(" 0) Exit editing panel"); //print the update into file
                        System.out.print(" Enter the option you would like to edit: ");
                        editMission = pSc.nextInt();
                        //can edit mission name
                        if(editMission == 1)
                        {
                            pSc.nextLine();
                            //prints present mission name
                            System.out.println("\n Current Mission name: " + pMission[foundMission].getMissionName());
                            inputSelected = false;
                            do
                            {  
                                pSc.nextLine(); 
                                System.out.print("\n New Mission name: ");
                                missionName = pSc.nextLine();
                                if(missionName == null || missionName.isEmpty() || missionName.equals(" "))
                                {
                                    System.out.println(" Invalid mission name. Please try again.");
                                }
                                else
                                {
                                    //assigns the new value to mission array (object)
                                    pMission[foundMission].setMissionName(missionName);
                                    saveToFile(pFileName, pMission, pMissionCount);
                                    inputSelected = true;
                                }
                            } while(!inputSelected); //until mission name is not empty or null
                        }

                        //edits mission code
                        else if(editMission == 2)
                        {
                            pSc.nextLine();
                            System.out.println("\n Current Mission Code: " + pMission[foundMission].getMissionCode());
                            inputSelected = true;
                            do
                            {
                                System.out.print("\n New Mission code: ");
                                missionCode = pSc.nextLine();
                                if(missionCode == null || missionCode.isEmpty() || missionCode.equals(" "))
                                {
                                    System.out.println(" Invalid mission code. Please try again.");
                                }
                                else
                                {
                                    //new mission code assigned to mission object
                                    pMission[foundMission].setMissionCode(missionCode);
                                    saveToFile(pFileName, pMission, pMissionCount);
                                    inputSelected = false;
                                }
                            } while(inputSelected); //until mission code is not emtpy or null
                        }

                        //edit destination planet
                        else if(editMission == 3)
                        {
                            pSc.nextLine();
                            System.out.println("\n Current Destination Planet: " + pMission[foundMission].getDestinationPlanet());
                            inputSelected = false;
                            do
                            {
                                System.out.print("\n New Destination planet: ");
                                destinationPlanet = pSc.nextLine();
                                if(destinationPlanet == null || destinationPlanet.isEmpty() || destinationPlanet.equals(" "))
                                {
                                    System.out.println(" Invalid destination planet. Please try again.");
                                }
                                else
                                {
                                    //new destination planet assigned to field of mission array
                                    pMission[foundMission].setDestinationPlanet(destinationPlanet);
                                    saveToFile(pFileName, pMission, pMissionCount);
                                    inputSelected = true;
                                }
                            } while(!inputSelected); //until destination planet is not null or empty
                        }
                        //edit launch year
                        else if(editMission == 4)
                        {
                            System.out.println("\n Current Launch Year: " + pMission[foundMission].getLaunchYear());
                            inputSelected = true;
                            do
                            {
                                try
                                {
                                    System.out.print("\n New Launch year: ");
                                    launchYear = pSc.nextInt();
                                    if(launchYear >= 1900 && launchYear <= 2100)
                                    {
                                        pMission[foundMission].setLaunchYear(launchYear);
                                        saveToFile(pFileName, pMission, pMissionCount);
                                        inputSelected = false;
                                    }
                                    else
                                    {
                                        System.out.println(" Launch year not in range. Please enter a number in range [1900-2100]");
                                    }
                                } 
                                catch(InputMismatchException e)
                                {
                                    System.out.println(" Invalid datatype entered. Please enter an integer in range [1900-2100]");
                                    pSc.nextLine();

                                }
                            } while(inputSelected); //
                        }
                        else if(editMission == 5)
                        {
                            System.out.println("\n Current Success Rate: " + pMission[foundMission].getSuccessRate());
                            inputSelected = false;
                            do
                            {
                                try
                                {
                                    System.out.print("\n Success rate: ");
                                    successRate = pSc.nextDouble();
                                    if(successRate >= 0.0 && successRate <= 100.0)
                                    {
                                        pMission[foundMission].setSuccessRate(successRate);
                                        saveToFile(pFileName, pMission, pMissionCount);
                                        inputSelected = true;
                                    }
                                    else
                                    {
                                        System.out.println(" Success rate is not in range. Please enter a number between [0-100]");
                                    }
                                }
                                catch(InputMismatchException e)    
                                {
                                    System.out.println(" Invalid datatype entered. Please enter an integer in range [0-100]");
                                    System.out.println(" Please enter a percentage, don't include any special characters.");
                                    pSc.nextLine();
                                }
                            } while(!inputSelected);
                        }
                        else if (editMission == 6)
                        {
                            pSc.nextLine();
                            System.out.println("\n Manned: " + pMission[foundMission].getManned());
                            inputSelected = false;                            
                            do
                            {
                                System.out.print("\n Manned mission[true/false]: ");
                                importManned = pSc.nextLine();
                                if(!inputSelected && (importManned.equalsIgnoreCase("True") || importManned.equalsIgnoreCase("Yes")))
                                {
                                    inputSelected = true;
                                    manned = true;
                                    pMission[foundMission].setManned(manned);
                                    saveToFile(pFileName, pMission, pMissionCount);
                                    if(manned)
                                    {
                                        do
                                        {
                                            try
                                            {
                                                System.out.print("\n A mission that was previously not manned, is now manned.");
                                                System.out.print("\n Enter the number of astronauts[1-5]: ");
                                                numAstros = pSc.nextInt();
                                                if(numAstros >= 1 && numAstros <= 5)
                                                {
                                                    astroCorrect = false;
                                                    pSc.nextLine();
                                                    for(int j = 0; j < numAstros; j++)
                                                    {
                                                        //edits astronaut name
                                                        do
                                                        {
                                                            System.out.print("\n Astronaut name: ");
                                                            astroName = pSc.nextLine();
                                                            if(astroName == null || astroName.isEmpty() || astroName.equals(" "))
                                                            {
                                                                System.out.println(" Enter valid astronaut name. It cannot be empty.");
                                                            }
                                                            else
                                                            {
                                                                System.out.println(" Astronaut name: " + astroName);
                                                                //newAstronauts[foundMission].setAstroName(astroName);
                                                                //saveToFile(pFileName, pMission, pMissionCount); //saves to file
                                                                astroCorrect = true;
                                                            }
                                                        } while(!astroCorrect);

                                                        do
                                                        {
                                                            System.out.print("\n Role: ");
                                                            astroRole = pSc.nextLine();
                                                            if(astroRole == null || astroRole.isEmpty() || astroRole.equals(" "))
                                                            {
                                                                System.out.println(" Enter valid astronaut role. It cannot be empty.");
                                                            }
                                                            else
                                                            {
                                                                //newAstronauts[foundMission].setAstroRole(astroRole);
                                                                System.out.println(" Astronaut Role: " + astroRole);
                                                                astroCorrect = false;
                                                            }
                                                        } while(astroCorrect);

                                                        do
                                                        {
                                                            try
                                                            {    
                                                                System.out.print("\n Age: ");
                                                                astroAge = pSc.nextInt();
                                                                if(astroAge > 0)
                                                                {
                                                                    //newAstronauts[foundMission].setAstroAge(astroAge);
                                                                    System.out.println(" Astronaut age: " + astroAge);
                                                                    astroCorrect = true;
                                                                }
                                                                else
                                                                {
                                                                    System.out.println(" Enter valid astronaut age, greater than 0.");
                                                                }
                                                            }
                                                            catch (InputMismatchException e)
                                                            {
                                                                System.out.println(" Invalid datatype. Please enter an integer greater than 0.");
                                                                pSc.nextLine();
                                                            }
                                                        } while(!astroCorrect);

                                                        pSc.nextLine();
                                                        do
                                                        {
                                                            System.out.print("\n Nationality: ");
                                                            nationality = pSc.nextLine();
                                                            if(nationality == null || nationality.isEmpty() || nationality.equals(" "))
                                                            {
                                                                System.out.println(" Enter valid astronaut nationality. It cannot be empty.");
                                                            }
                                                            else
                                                            {
                                                                //newAstronauts[foundMission].setNationality(nationality);
                                                                System.out.println(" Astronaut nationality: " + nationality);
                                                                astroCorrect = false;
                                                            }
                                                        } while(astroCorrect);
                                                        System.out.println(" Apologies, the changes that have just been made are not updated to file. Feature is still in developing stage.");
                                                    }
                                                }
                                                if(numAstros < 1)
                                                {
                                                    System.out.println(" A manned mission cannot contain no astronauts.");
                                                }
                                                if(numAstros > 5)
                                                {
                                                    System.out.println(" A mission can only contain up to 5 astronauts. Try again.");
                                                }
                                            }
                                            catch (InputMismatchException e)
                                            {
                                                System.out.println(" Invalid datatype. Enter a valid number between [0-5].");
                                                pSc.nextLine();
                                            }
                                        } while(astroCorrect);
                                    }
                                }
                                else if((importManned.equalsIgnoreCase("False") || importManned.equalsIgnoreCase("No")))
                                {
                                    manned = false;
                                    pMission[foundMission].setManned(manned);
                                    astronauts[foundMission] = null;
                                    inputSelected = true;
                                }
                                else
                                {
                                    System.out.println(" Incorrect input. Please enter true or false.");
                                }
                            } while(!inputSelected);
                        }
                        else if(editMission == 7)
                        {
                            System.out.println(" Apologies, this feature is no longer operating. Feature is current in developing stage.");
                            //System.out.println("\n Current astronauts: " + newAstronauts[i].getAstroName());
                            //inputSelected = false;
                            
                        }
                        else if(editMission == 0)
                        {   
                            System.out.println("\n Mission list has successfully updated.");
                        }    
                        if (0 < editMission && editMission > 7)
                        {
                            if(editMission == 8 && pMission[foundMission].getManned())
                            {
                                System.out.println("\n Below are the Astronauts for this mission.");
                            }
                            else
                            { 
                                System.out.println("\n Value is out of range. Please enter an option from valid range [0-8].");
                            }
                        }
                    } 
                    catch (InputMismatchException e) 
                    {
                        System.out.println("\n Incorrect datatype, please enter an option in valid range [0-9].");
                    }     
                } while(editMission != 0);
            }
            
        }
    
    }

    //save the data to the file
    public static void saveToFile(String pFileName, Mission[] pMission, int pMissionCount)
    {
        FileOutputStream fStream = null;
        PrintWriter pw;
        try
        {
            int j = 0;
            fStream = new FileOutputStream(pFileName);
            pw = new PrintWriter(fStream);
            Astronaut[] astronauts = pMission[j].getAstronauts();
            for(j = 0; j < pMissionCount; j++)
            {
                pw.print(pMission[j].getMissionName() + "," + pMission[j].getMissionCode() + "," + pMission[j].getDestinationPlanet() + "," + pMission[j].getLaunchYear() + "," + pMission[j].getSuccessRate() + "," + pMission[j].getManned() + ",");
                if(pMission[j].getManned())
                {
                    boolean firstAstro = true;
                    for(int k = 0; k < astronauts.length; k++)
                    {
                        if(astronauts[k] != null)
                        {
                            if(!firstAstro)
                            {
                                pw.print("|");
                            }
                            pw.print(astronauts[k].getAstroName() + ":" + astronauts[k].getAstroRole() + ":" + astronauts[k].getAstroAge() + ":" + astronauts[k].getNationality());
                            firstAstro = false; 
                        }
                    }
                }
                pw.println(); //prints all the fields of the line*/
            }
                pw.close();  
        } 
        catch(IOException e)
        {
            System.out.println("\n Error in writing to file: " + e.getMessage());
        }
    }
}


