import java.util.Arrays;
import java.util.Scanner;
import java.io.*;
/**
 * A RegistrationMethods object that reads a CVS file for registration
 * information of car owners and puts that information in an output text
 * file with a list of overdue and almost overdue cars
 *
 * @author Andrew Lam, alam001@student.sdccd.edu
 * @version v1.0
 * @since 11/29/2026
 */
public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;
    public final static int REG_MONTH = 4;
    public final static int REG_YEAR = 2025;

    /**
     * Gets the input and output file name from the user
     *
     */
    public void setFileNames() throws IOException
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the path to the registration.csv file (ie C:/tmp/registration.csv): ");
        inputFileName = keyboard.nextLine();
        
        File inFile = new File(inputFileName);
        
        while (!inFile.exists()){
            
            System.out.println("\nReenter the path to the registration.csv file (ie C:/tmp/registration.csv): ");
        
            inputFileName = keyboard.nextLine();
            
            inFile = new File(inputFileName);
        }
        
        
        System.out.print("Enter the path to the output.txt file (ie C:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();
    }
    
    /**
     * Finds the amount of the inputFileName's entries in the cvs file to get the
     * array size
     * 
     * @return The size of the array of registrations 
     */
    public int getArraySize() throws IOException
    {
        int count = 0;
        
        File inFile = new File(inputFileName);
        Scanner fileReader = new Scanner(inFile);
        
        fileReader.nextLine(); //Clears the first line of the file
        
        while(fileReader.hasNextLine()){
            
            count += 1;
            
            fileReader.nextLine();
        }
        
        return count;
    }
    
    /**
     * Adds new CarOwner objects created from the cvs file to the CarOwner 
     * inArray passed in
     * 
     * @param inArray The empty array of CarOwner objects to add to
     * @return inArray with all of the registration information of each car owner
     */
    public CarOwner[] processTextToArray(CarOwner[] inArray) throws IOException
    {
        String[] carOwnerInfo = new String[5];
        
        File inFile = new File(inputFileName);
        Scanner fileReader = new Scanner(inFile);
        fileReader.nextLine(); //Clears the first line of the file
        
        int arraySize = getArraySize();
        
        for(int i = 0; i < arraySize; i++) {
            
            carOwnerInfo = fileReader.nextLine().split(",");
            
            CarOwner owner = new CarOwner(carOwnerInfo[1], carOwnerInfo[0], carOwnerInfo[2], Integer.parseInt(carOwnerInfo[3]),Integer.parseInt(carOwnerInfo[4]));
            
            inArray[i] = owner;
        }
        
        fileReader.close();
        
        return inArray;
    }
    
    /**
     * Prints inMsg which is the msg on top and inArray which is an array of 
     * CarOwner objects with name, license. month, and year of the car owner's registration
     * to an output file
     * 
     * @param inMsg The message to print on top of the list
     * @param inArray The empty array of CarOwner objects to add to
     * 
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException
    {
        
        
        FileWriter arrayPrint = new FileWriter(outputFileName, true);
        
        PrintWriter outputFile = new PrintWriter(arrayPrint);
        
        outputFile.println(inMsg);
        
        for(CarOwner i : inArray) {
            
            outputFile.println(i.toString());
            
        }
        
        outputFile.println();
        
        outputFile.close();
        
    }
    
    /**
     * Finds the vehicles whose registration that are expired or over 12 months old
     * 
     * @param inArray Array of CarOwner objects with registration information
     * @return A CarOwner[] array with overdue car owners
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int count = 0;
        int registrationOverdueMonths;
        
        registrationOverdueMonths = (REG_YEAR * 12 + REG_MONTH) - 12;
        //Calculates the amount of months for the registration date and subtracts a year
        //to get the minimum amount of months to not be overdue
        
        for(CarOwner i : inArray) 
        {
            if((i.getMonth() + i.getYear() * 12) < (registrationOverdueMonths))
            {
                //True if the car owner's registration month is less than the minimum months before overdue
                count++;
            }
            
        }
        
        CarOwner[] overdueOwners = new CarOwner[count];
        
        count = 0;
        
        for(int i = 0; i < inArray.length; i++)
        {
            if ((inArray[i].getMonth() + inArray[i].getYear() * 12) < (registrationOverdueMonths))
            {
                overdueOwners[count] = inArray[i];
                count += 1;
            }
        }
        
        return overdueOwners;
        
    }
    
    /**
     * Finds the vehicles whose registration that are expiring in 
     * three months or less
     * 
     * @param inArray Array of CarOwner objects with registration information
     * @return A CarOwner[] array with almost due car owners
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) 
    {
        int count = 0;
        
        int registrationAlmostDueMonths;
        
        registrationAlmostDueMonths = (REG_YEAR * 12 + REG_MONTH) - 10;
        //Calculates the amount of months for the registration date and subtracts 10 months
        //to get the minimum amount of months to be almost due.
        
        for(CarOwner i : inArray) 
        {
            if ((i.getMonth() + i.getYear() * 12) <= (registrationAlmostDueMonths) && (i.getMonth() + i.getYear() * 12) >= (registrationAlmostDueMonths-2))
            {
                count++;
            }
        }
        
        CarOwner[] almostDueOwners = new CarOwner[count];
        
        count = 0;
        
        for(int i = 0; i < inArray.length; i++)
        {
            if ((inArray[i].getMonth() + inArray[i].getYear() * 12) <= (registrationAlmostDueMonths) && (inArray[i].getMonth() + inArray[i].getYear() * 12) >= (registrationAlmostDueMonths-2))
            {
                almostDueOwners[count] = inArray[i];
                count += 1;
            }
        }
        
        return almostDueOwners;
        
    }
    
    /**
     * Gives the path of the output file so the users know where
     * to get the output file
     * 
     * @return The string path of the output file
     */
    public String getOutputFileName()
    {
        return outputFileName;
        
    }
}