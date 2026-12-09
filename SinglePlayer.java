
/**
 * Singleplayer games that inherits game information from the Game class.
 *
 * @author Rainier Tabing, Mohammed Mehdi Faiq and Marcus-Cristian Moldovicean
 * @version 2026/12/09
 */
public class SinglePlayer extends Game
{
    // instance variables 
    private String difficulty;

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
    }
    
    /**
     * Changes the difficulty of the game.
     * 
     * @param difficulty the difficulty of the game you would like to change to
     */
    public void changeDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    
    /**
     * Prints the game's description which includes the game name, description, release date,
     * platform, genre, age rating, star rating, and game difficulty.
     */
    @Override
    public void printDescription() {
        super.printDescription();
        System.out.println("Game difficulty: " + difficulty);
    }
    
    /**
     * Returns the type of the game.
     * 
     * @return the game type as a String
     */
    @Override
    public String getGameType() {
        return "SinglePlayer";
    }
    
    /**
     * Prints the total playtime recorded during the game session in minutes.
     */
    @Override
    protected void printGameLog() {
        System.out.println("You managed to survive " + difficulty + " mode for " + getPlaytime() + " minutes this session.");
    }
}