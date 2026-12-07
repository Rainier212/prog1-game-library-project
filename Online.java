
/**
 * Online games that inherits game information from the Game class.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Online extends Game
{
    // instance variables - replace the example below with your own
    private String region;
    private static int count = 0;

    /**
     * Constructor for objects of class Online.
     * Increments the total count of Online games.
     * 
     * @param name the name of the game
     * @param description a short description of the game
     * @param releaseDate the date of relase of the game
     * @param platform the platform on which the game is played
     * @param genre the genre of the game
     * @param ageRating the age rating of the game
     * @param region the region of the game
     */
    public Online(String name, String description, String releaseDate, Platform platform, Genre genre, AgeRating ageRating, String region) {
        super(name, description, releaseDate, platform, genre, ageRating);
        this.region = region;
        count++;
    }
    
    /**
     * Gets the total number of Online games created.
     * 
     * @return the total number of Online games
     */
    public static int getCount() {
        return count;
    }
    
    /**
     * Prints the total playtime recorded during the game session in minutes.
     */
    @Override
    protected void printGameLog() {
        System.out.println("This match was played in " + region + " servers and lasted " + playtime + " minutes.");
    }
}