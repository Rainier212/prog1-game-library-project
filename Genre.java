
/**
 * Enumeration class Genre - Different genres available for games.
 *
 * @author Rainier Tabing, Mohammed Mehdi Faiq and Marcus-Cristian Moldovicean
 * @version 2026/12/09
 */
public enum Genre
{
        RPG, 
    HORROR, 
    STORY, 
    ACTION;
    
    /**
     * Checks whether a text matches the name of one of the genres.
     * Used in Menu's listing() method.
     * 
     * @param input the text typed by the user
     * @return true if the the text is the name of a genre, otherwise false
     */
    public static boolean isValid(String input) {
        for(Genre genre : Genre.values()) {
            if(genre.name().equals(input.trim().toUpperCase())) {
                return true;
            }
        }
        return false;
    }
}
