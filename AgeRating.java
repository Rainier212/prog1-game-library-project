
/**
 * Enumeration class AgeRating - Different age rating categories for games.
 *
 * @author Rainier Tabing, Mohammed Mehdi Faiq and Marcus-Cristian Moldovicean
 * @version 2026/12/09
 */
public enum AgeRating
{
    EVERYONE, 
    TEEN, 
    MATURE;
    
    /**
     * Checks whether a text matches the name of one of the age ratings.
     * Used in Menu's listing() method.
     * 
     * @param input the text typed by the user
     * @return true if the the text is the name of a age ratin, otherwise false
     */
    public static boolean isValid(String input) {
        for(AgeRating ageRating : AgeRating.values()) {
            if(ageRating.name().equals(input.trim().toUpperCase())) {
                return true;
            }
        }
        return false;
    }
}