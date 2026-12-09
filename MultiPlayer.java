
/**
 * Multiplayer games that inherits game information from the Game class.
 *
 * @author Rainier Tabing, Mohammed Mehdi Faiq and Marcus-Cristian Moldovicean
 * @version 2026/12/09
 */
public class MultiPlayer extends Game
{
    // instance variables 
    private int minimumPlayers;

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
    }
    
    /**
     * Prints the game's description which includes the game name, description, release date,
     * platform, genre, age rating, star rating, and minimum players.
     */
    @Override
    public void printDescription() {
        super.printDescription();
        System.out.println("Minimum players: " + minimumPlayers);
    }
    
    /**
     * Returns the type of the game.
     * 
     * @return the game type as a String
     */
    @Override
    public String getGameType() {
        return "MultiPlayer";
    }
    
    /**
     * Prints the total playtime recorded during the game session in minutes.
     */
    @Override
    protected void printGameLog() {
        System.out.println("You played with " + minimumPlayers + " other players for " + getPlaytime() + " minutes this session.");
    }
}