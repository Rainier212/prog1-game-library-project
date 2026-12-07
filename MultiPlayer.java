
/**
 * Multiplayer games that inherits game information from the Game class.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MultiPlayer extends Game
{
    // instance variables - replace the example below with your own
    private int minimumPlayers;
    private static int count = 0;

    /**
     * Constructor for objects of class MultiPlayer.
     * Increments the total count of MultiPlayer games.
     * 
     * @param name the name of the game
     * @param description a short description of the game
     * @param releaseDate the date of relase of the game
     * @param platform the platform on which the game is played
     * @param genre the genre of the game
     * @param ageRating the age rating of the game
     * @param minimumPlayers the minimum number of players required
     */
    public MultiPlayer(String name, String description, String releaseDate, Platform platform, Genre genre, AgeRating ageRating, int minimumPlayers) {
        super(name, description, releaseDate, platform, genre, ageRating);
        this.minimumPlayers = minimumPlayers;
        count++;
    }
    
    /**
     * Gets the total number of MultiPlayer games created.
     * 
     * @return the total number of MultiPlayer games
     */
    public static int getCount() {
        return count;
    }
    
    /**
     * Prints the total playtime recorded during the game session in minutes.
     */
    @Override
    protected void printGameLog() {
        System.out.println("You played with " + minimumPlayers + " other players for " + playtime + " minutes this session.");
    }
}