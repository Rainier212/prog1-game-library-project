
/**
 * Enumeration class AgeRating - Different age rating categories for games.
 *
 * @author (your name here)
 * @version (version number or date here)
 */
public enum AgeRating
{
    EVERYONE, 
    TEEN, 
    MATURE;
    
    public static boolean isValid(String input) {
        for(AgeRating ageRating : AgeRating.values()) {
            if(ageRating.name().equals(input.trim().toUpperCase())) {
                return true;
            }
        }
        return false;
    }
}