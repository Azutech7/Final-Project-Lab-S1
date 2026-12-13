/**
 * A Citizen that owns a car and therefore has
 * registration info and a license identifier
 * 
 * @author Mason Heuberger, mheuberger@student.sdccd.edu
 * @version 1.0
 * @since 2026-12-12
 */
public class CarOwner extends Citizen {
    private String license;
    private int month, year;

    /**
     * A default CarOwner with not license assigned
     * and an invalid registration date
     */
    public CarOwner() {
        super();

        license = "Not Assigned";
        month = year = 0;
    }

    /**
     * A CarOwner with all custom values
     * 
     * @param inFirst first name
     * @param inLast last name
     * @param inLicense unique license identifier
     * @param inMonth registration month
     * @param inYear registration year
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear) {
        super(inFirst, inLast);

        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the license identifier
     * 
     * @param inLicense new license identifier
     */
    public void setLicense(String inLicense) {
        license = inLicense;
    }

    /**
     * Gets the license identifier
     * 
     * @return license identifier
     */
    public String getLicense() {
        return license;
    }

    /**
     * Sets the registration month
     * 
     * @param inMonth new registration month
     */
    public void setMonth(int inMonth) {
        month = inMonth;
    }
    
    /**
     * Gets the registration month
     * 
     * @return registration month
     */
    public int getMonth() {
        return month;
    }

    /**
     * Sets the registration year
     * 
     * @param inYear new registration year
     */
    public void setYear(int inYear) {
        year = inYear;
    }

    /**
     * Gets the registration year
     * 
     * @return registration year
     */
    public int getYear() {
        return year;
    }

    /**
     * Formats the CarOwner's name, license identifier, and registration info
     * 
     * @return formatted String
     */
    @Override
    public String toString() {
        return super.toString()+" \t\t"+license+" \t\t"+month+"/"+year; // Space before \t is to guarantee a gap
    }
}