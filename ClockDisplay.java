
/**
 * The ClockDisplay class implements a digital clock display for an
 * American-style 12 hour clock. The clock shows hours and minutes. The 
 * range of the clock is 12:00AM (midnight) - 11:59AM (one minute before noon) and 
 * 12:00PM (noon) - 11:59PM (one minute before midnight).
 * 
 * The clock display receives "ticks" (via the timeTick method) every minute
 * and reacts by incrementing the display and applying the proper meridian designation. This is done in the usual clock
 * fashion: the hour increments when the minutes roll over to zero and the meridian switches from AM to PM or vice versa when the hours roll over after 12.
 * 
 * This clock stores the hours internally from 1-12.
 * 
 * @author Michael Kölling and David J. Barnes
 * @author Christian Gorosica
 * @version 2025.09.29
 */
public class ClockDisplay
{
    private NumberDisplay hours;
    private NumberDisplay minutes;
    private String displayString;    // simulates the actual display
    private String meridian;         // Variable to hold meridian designation as "AM" or "PM"
    
    /**
     * Constructor for ClockDisplay objects. This constructor 
     * creates a new clock set at 00:00.
     */
    public ClockDisplay()
    {
        hours = new NumberDisplay(12);
        minutes = new NumberDisplay(60);
        meridian = "AM";
        updateDisplay();
    }

    /**
     * Constructor for ClockDisplay objects. This constructor
     * creates a new clock set at the time specified by the 
     * parameters.
     */
    public ClockDisplay(int hour, int minute, String meridian)
    {
        hours = new NumberDisplay(12);
        minutes = new NumberDisplay(60);
        setTime(hour, minute, meridian);
    }

    /**
     * This method should get called once every minute - it makes
     * the clock display go one minute forward. It also rolls over the hours and designates the meridian
     */
    public void timeTick()
    {
        minutes.increment();
        if(minutes.getValue() == 0) {  // it just rolled over!
            hours.increment();
            
            if (hours.getValue() == 0) {    // 0 means 12 o clock in the display
                hours.setValue(0);          // To keep internal value consistent just in case
                
                /**
                 * Conditional statement to designate the meridian
                 */
                if (meridian.equals("AM")) {
                    meridian = "PM";
                } else {
                    meridian = "AM";
                }
            }
        }
        updateDisplay();
    }

    /**
     * Set the time of the display to the specified hour, minute,
     * and meridian.
     */
    public void setTime(int hour, int minute, String meridian)
    {
        if (hour == 12) {
            hours.setValue(0); // Internally to represent 12 as 0
        } else {
            hours.setValue(hour);
        }
        minutes.setValue(minute);
        
        /**
         * Check to make sure a proper meridian designation is inserted
         */
        String meridianUpperCase = meridian.toUpperCase();
        
        if (meridianUpperCase.equals("AM") || meridianUpperCase.equals("PM")) {
            this.meridian = meridianUpperCase;
        } else {
            System.out.println("[ERROR] Designate either AM or PM for the meridian.");
        }
        updateDisplay();
    }

    /**
     * Return the current time of this display in the format HH:MM and either the meridian designation of AM or PM.
     */
    public String getTime()
    {
        return displayString;
    }
    
    /**
     * Update the internal string that represents the display.
     */
    private void updateDisplay()
    {
        int displayHour = hours.getValue();
        
        if (displayHour == 0) { // 12 hour clocks don't display 00 for the hours
            displayHour = 12;
        }
        
        displayString = displayHour + ":" + 
                        minutes.getDisplayValue() + " " +
                        meridian;
    }
}
