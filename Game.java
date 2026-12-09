import java.util.ArrayList;
/**
 * Game with specified information including its name, description, release date, platform,
 * genre, age rating, and ratings.
 *
 * @author Rainier Tabing, Mohammed Mehdi Faiq and Marcus-Cristian Moldovicean
 * @version 2026/12/09
 */
public class Game
{
    // instance variables 
    private Platform platform;
    private Genre genre;
    private AgeRating ageRating;
    private String name;
    private String description;
    private String releaseDate;
    private ArrayList<Double> rating;
    private int gameStart;
    private int playtime;
    private boolean playing;
    
    /**
     * Constructor for objects of class Game.
     * 
     * @param name the name of the game
     * @param description a short description of the game
     * @param releaseDate the date of relase of the game
     * @param platform the platform on which the game is played
     * @param genre the genre of the game
     * @param ageRating the age rating of the game
     */
    public Game(String name, String description, String releaseDate, Platform platform, Genre genre, AgeRating ageRating) {
        this.name = name;
        this.description = description;
        this.releaseDate = releaseDate;
        this.platform = platform;
        this.genre = genre;
        this.ageRating = ageRating;
        this.rating = new ArrayList<>();
        playing = false;
    }
    
    /**
     * Returns the name of the game as a string.
     * 
     * @return the name of the game
     */
    @Override
    public String toString() {
        return name;
    }
    
    /**
     * Prints the game's description which includes the game name, description, release date,
     * platform, genre, age rating, and star rating.
     */
    public void printDescription() {
        System.out.println("--- " + name + " ---");
        System.out.println(description);
        System.out.println("Released in " + releaseDate);
        System.out.println("Platform: " + platform);
        System.out.println("Genre: " + genre);
        System.out.println("Age Rating: " + ageRating);
        double stars = getRatingAverage();
        System.out.println("Stars : " + stars + "/5");
    }
    
    /**
     * Adds a rating to the game only if the inputed rating is between 1 and 5.
     * An "invalid rating" message will be printed if the rating does not respect the condition.
     * 
     * @param stars the rating given to the game
     * @return true if the rating was added, false otherwise
     */
    public boolean rateGame(double stars) {
        if( stars >= 1.0 && stars <= 5.0) {
            rating.add(stars);
            return true;
        } else {
            System.out.println("Invalid rating!");
            return false;
        }
    }
    
    /**
     * Calculates and returns the average rating of the game. 
     * If the game does not have any ratings, it will return 0.0.
     * 
     * @return the average rating of the game
     */
    public double getRatingAverage() {
        if(rating.isEmpty()) {
            return 0.0;
        } 
        double sum = 0.0;
        for(Double star : rating) {
            sum += star;
        }
        return sum / rating.size();
    }
    
    /**
     * Checks whether the time inputed is valid.
     * 
     * @param hours the hour to check (0-23)
     * @param minutes the minute to check (0-59)
     * 
     * @return true if valid, else return false
     */
    private boolean isValidTime(int hours, int minutes) {
        if(hours < 24 && hours >= 0 && minutes <= 59 && minutes >= 0) {
            return true;
        } else {
            return false;
        }
    }
    
    /**
     * Checks whether a game session is currently running.
     * 
     * @return true if the game is running, false otherwise
     */
    public boolean isPlaying() {
        return playing;
    }
    
    /**
     * Starts the game session.
     * 
     * @param hours the hour the session started (0-23)
     * @param minutes the minute the session started (0-59)
     * @return true if game was started, false otherwise
     */
    public boolean startGame(int hours, int minutes) { //24 hour clock
        if(playing) {
            System.out.println("You cannot start a game that is already running!");
            return false;
        }
        if(!isValidTime(hours, minutes)) {
            System.out.print("Inputed time is invalid. Please put a valid time!");
            return false;
        }
        
        playing = true;
        gameStart = (hours * 60) + minutes;
        playtime = 0;
        System.out.println(name + " is now running...");
        return true;
    }
    
    /**
     * Ends the game session, then prints the session log.
     * 
     * @param hours the hour the session ended (0-23)
     * @param minutes the minute the session ended (0-59)
     * @return true if the session ended, false otherwise
     */
    public boolean endGame(int hours, int minutes) { //24 hour clock
        if(!playing) {
            System.out.println("You cannot end a game that is not running!");
            return false;
        }
        if(!isValidTime(hours, minutes)) {
            System.out.print("Inputed time is invalid. Please put a valid time!");
            return false;
        }
        
        playing = false;
        int endingTime = (hours * 60) + minutes;
        playtime = endingTime - gameStart; 
        
        if(playtime < 0) { 
            playtime += (24 * 60);
        }
        printGameLog();
        return true;
    }
    
    /**
     * Prints the total playtime recorded during the game session in minutes.
     */
    protected void printGameLog() {
        System.out.println("You played " + playtime + " minutes this session");
    }
    
    /**
     * Returns the playtime of a session.
     * 
     * @return the playtime of a session
     */
    protected int getPlaytime() {
        return playtime;
    }
    
    /**
     * Changes the description of the game.
     * 
     * @param description the new description of the game
     */
    public void changeDescription(String description) {
        this.description = description;
    }
    
    /**
     * Returns the name of the game.
     * 
     * @return the game name as a String
     */
    public String getName() {
        return name;
    }
    
    /**
     * Returns the type of the game.
     * 
     * @return the game type as a String
     */
    public String getGameType() {
        return "Game";
    }
    
    /**
     * Returns the genre of the game.
     * 
     * @return the genre of the game
     */
    public Genre getGenre() {
        return genre;
    }
    
    /**
     * Returns the platform of the game.
     * 
     * @return the platform of the game
     */
    public Platform getPlatform() {
        return platform;
    }
    
    /**
     * Returns the ageRating of the game.
     * 
     * @return the ageRating of the game
     */
    public AgeRating getAgeRating() {
        return ageRating;
    }
}
