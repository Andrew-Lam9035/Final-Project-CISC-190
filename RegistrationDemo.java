import java.io.*;
/**
 * Driver to run RegistrationMethods
 *
 * @author Andrew Lam, alam001@student.sdccd.edu
 * @version v1.0
 * @since 11/29/2026
 */
public class RegistrationDemo{
    public static void main (String[] args) throws IOException { 
    int size;
    
    RegistrationMethods dmv = new RegistrationMethods();
    
    dmv.setFileNames();
    
    size = dmv.getArraySize();
    
    CarOwner[] itState = new CarOwner[size];
    
    itState = dmv.processTextToArray(itState);
    
    dmv.printArrayToFile("List of Car Owners", itState);
    
    CarOwner[] overdue = dmv.flagOverdueOwners(itState);
    
    dmv.printArrayToFile("Owners with Expired Registration", overdue);
    
    CarOwner[] almostDue = dmv.flagAlmostDueOwners(itState);
    
    dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);
    
    System.out.printf("The output file can be found at: %s", dmv.getOutputFileName());
    }
}