/**
 * A basic Citizen with only a first and last name
 * 
 * @author Mason Heuberger, mheuberger@student.sdccd.edu
 * @version 1.0
 * @since 2026-12-12
 */
public class Citizen {
    private String firstName, lastName;

    /**
     * Generates a default Citizen with name fields
     * set to "No Name" by default
     */
    public Citizen() {
        firstName = lastName = "No Name";
    }

    /**
     * Generates a Citizen with custom name fields
     * 
     * @param inFirst first name
     * @param inLast last name
     */
    public Citizen(String inFirst, String inLast) {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the Citizen's first name
     * 
     * @param inFirst new first name
     */
    public void setFirstName(String inFirst) {
        firstName = inFirst;
    }

    /**
     * Gets the Citizen's first name
     * 
     * @return the Citizen's first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the Citizen's last name
     * 
     * @param inLast new last name
     */
    public void setLastName(String inLast) {
        lastName = inLast;
    }

    /**
     * Gets the Citizen's last name
     * 
     * @return the Citizen's last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Formats the Citizen's name in "FIRST LAST" order
     * 
     * @return formatted String
     */
    @Override
    public String toString() {
        return firstName+" "+lastName;
    }
}