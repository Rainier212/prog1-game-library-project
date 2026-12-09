
/**
 * Enumeration class Genre - Different genres available for games.
 *
 * @author (your name here)
 * @version (version number or date here)
 */
public enum Genre
{
    RPG, 
    HORROR, 
    STORY, 
    ACTION;
    
    public static boolean isValid(String input) {
        for(Genre genre : Genre.values()) {
            if(genre.name().equals(input.trim().toUpperCase())) {
                return true;
            }
        }
        return false;
    }
}
