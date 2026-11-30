/**
 * A Citizen object that holds the first and last name of the citizen
 *
 * @author Andrew Lam, alam001@student.sdccd.edu
 * @version v1.0
 * @since 11/29/2026
 * 
 */
public class Citizen
{
    private String firstName;
    private String lastName;

    /**
     * No arg constructor to set the citizen's first and last name to No Name
     * 
     */
    public Citizen()
    {
        
        firstName = "No Name";
        lastName = "No Name";
        
    }
    
    /**
     * A constructor to set the citizen's first and last name to the inputted 
     * first and last name
     * 
     * @param inFirst The citizen's first name
     * @param inLast The citizen's last name
     */
    public Citizen(String inFirst, String inLast)
    {
        
        firstName = inFirst;
        lastName = inLast;
        
    }

    /**
     * Set the citizen's first name to the inputted first name
     *
     * @param inFirst The citizen's first name
     */
    public void setFirstName(String inFirst)
    {
        firstName = inFirst;
        
    }
    
    /**
     * Gives the citizen's first name
     *
     * @return The citizen's first name
     */
    public String getFirstName()
    {
        return firstName;
        
    }
    
    /**
     * Set the citizen's last name to the inputted last name
     *
     * @param inLast The citizen's last name
     */
    public void setLastName(String inLast)
    {
        lastName = inLast;
        
    }
    
    /**
     * Gives the citizen's last name
     *
     * @return The citizen's last name
     */
    public String getLastName()
    {
        return lastName;
        
    }
    
    /**
     * Creates a string with the citizen's first and last name
     *
     * @return A string with the citizen's first and last name
     */
    public String toString()
    {
        return String.format("%s %s", firstName, lastName);
        
    }
}