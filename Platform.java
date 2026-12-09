
/**
 * Enumeration class Platform - Different platforms on which games can be played.
 *
 * @author (your name here)
 * @version (version number or date here)
 */
public enum Platform
{
    CONSOLE, 
    PC, 
    MOBILE;
    
    public static boolean isValid(String input) {
        for(Platform platform : Platform.values()) {
            if(platform.name().equals(input.trim().toUpperCase())) {
                return true;
            }
        }
        return false;
    }
}