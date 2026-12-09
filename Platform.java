
/**
 * Enumeration class Platform - Different platforms on which games can be played.
 *
 * @author Rainier Tabing, Mohammed Mehdi Faiq and Marcus-Cristian Moldovicean
 * @version 2026/12/09
 */
public enum Platform
{
    CONSOLE, 
    PC, 
    MOBILE;
    
    /**
     * Checks whether a text matches the name of one of the platforms.
     * Used in Menu's listing() method.
     * 
     * @param input the text typed by the user
     * @return true if the the text is the name of a platform, otherwise false
     */
    public static boolean isValid(String input) {
        for(Platform platform : Platform.values()) {
            if(platform.name().equals(input.trim().toUpperCase())) {
                return true;
            }
        }
        return false;
    }
}