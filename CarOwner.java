/**
 * An CarOwner object that holds the car owner's license and month and year of the license
 *
 * @author Andrew Lam, alam001@student.sdccd.edu
 * @version v1.0
 * @since 11/29/2026
 */
public class CarOwner extends Citizen
{
    private String license;
    private int month;
    private int year;

    /**
     * No arg constructor to set the car owner's license to not assigned and 
     * month and year to 0 along with initializing the inherited Citizen fields
     * 
     */
    public CarOwner()
    {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
        
    }
    
    /**
     * No arg constructor to set the car owner's license to inputted liceense and 
     * month and year to inputted month and year along with 
     * initializing the inherited Citizen fields with provided first and last name
     * 
     * @param inFirst The car owner's first name
     * @param inLast The car owner's last name
     * @param inLicense The car owner's license
     * @param inMonth The car owner's month of obtaining the license
     * @param inYear The car owner's year of obtaining the license
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
        
    }
    
    /**
     * Set the car owner's license to the inputted license
     *
     * @param inLicense The car owner's license
     */
    public void setLicense(String inLicense)
    {
        license = inLicense;
        
    }
    
    /**
     * Gives the car owner's license
     *
     * @return The car owner's license
     */
    public String getLicense()
    {
        return license;
        
    }
    
    /**
     * Set the car owner's month to inputted month
     *
     * @param inMonth The car owner's month of obtaining the license
     */
    public void setMonth(int inMonth)
    {
        month = inMonth;
        
    }
    
    /**
     * Gives the car owner's month of obtaining the license
     *
     * @return The car owner's month of obtaining the license
     */
    public int getMonth()
    {
        return month;
        
    }
    
    /**
     * Set the car owner's year to inputted year
     *
     * @param inYear The car owner's year of obtaining the license
     */
    public void setYear(int inYear)
    {
        year = inYear;
        
    }
    
    /**
     * Gives the car owner's year of obtaining the license
     *
     * @return The car owner's year of obtaining the license
     */
    public int getYear()
    {
        return year;
        
    }
    
    /**
     * Overrides the toString() method from the Citizen class
     * to return the license, month, and year nicely formatted
     * along with the string of the name
     *
     * @return String formatted with the name, license, month, and year
     */
    @Override
    public String toString()
    {
        return String.format("%s\t\t%s\t\t%d/%d", super.toString(), license, month, year);
        
    }
}