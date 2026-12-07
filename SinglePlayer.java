
/**
 * Singleplayer games that inherits game information from the Game class.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SinglePlayer extends Game
{
    // instance variables - replace the example below with your own
    private String difficulty;
    private static int count = 0;

    /**
     * Constructor for objects of class SinglePlayer.
     * Increments the total count of SinglePlayer games.
     * 
     * @param name the name of the game
     * @param description a short description of the game
     * @param releaseDate the date of relase of the game
     * @param platform the platform on which the game is played
     * @param genre the genre of the game
     * @param ageRating the age rating of the game
     * @param difficulty the difficulty of the game
     */
    public SinglePlayer(String name, String description, String releaseDate, Platform platform, Genre genre, AgeRating ageRating, String difficulty) {
        super(name, description, releaseDate, platform, genre, ageRating);
        this.difficulty = difficulty;
        count++;
    }
    
    /**
     * Gets the total number of SinglePlayer games created.
     * 
     * @return the total number of SinglePlayer games
     */
    public static int getCount() {
        return count;
    }
    
    /**
     * Prints the total playtime recorded during the game session in minutes.
     */
    @Override
    protected void printGameLog() {
        System.out.println("You managed to survive " + difficulty + " mode for " + playtime + " minutes this session.");
    }
}