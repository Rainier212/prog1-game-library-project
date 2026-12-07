
/**
 * Write a description of class SinglePlayer here.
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
     * Constructor for objects of class SinglePlayer
     */
    public SinglePlayer(String name, String description, String releaseDate, Platform platform, Genre genre, AgeRating ageRating, String difficulty)
    {
        super(name, description, releaseDate, platform, genre, ageRating);
        this.difficulty = difficulty;
        count++;
    }
    
    public static int getCount(){
        return count;
    }
}