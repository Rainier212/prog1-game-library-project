
/**
 * Online games that inherits game information from the Game class.
 *
 * @author Rainier Tabing, Mohammed Mehdi Faiq and Marcus-Cristian Moldovicean
 * @version 2026/12/09
 */
public class Online extends Game
{
    // instance variables 
    private String region;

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
    }
    
    /**
     * Changes the region of the game.
     * 
     * @param region the region of the game you would like to change to
     */
    public void changeDifficulty(String region) {
        this.region = region;
    }
    
    /**
     * Prints the game's description which includes the game name, description, release date,
     * platform, genre, age rating, star rating, and game region.
     */
    @Override
    public void printDescription() {
        super.printDescription();
        System.out.println("Game region: " + region);
    }
    
    /**
     * Returns the type of the game.
     * 
     * @return the game type as a String
     */
    @Override
    public String getGameType() {
        return "Online";
    }
    
    /**
     * Prints the total playtime recorded during the game session in minutes.
     */
    @Override
    protected void printGameLog() {
        System.out.println("This match was played in " + region + " servers and lasted " + getPlaytime() + " minutes.");
    }
}