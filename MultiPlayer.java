
/**
 * Write a description of class MultiPlayer here.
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
     * Constructor for objects of class MultiPlayer
     */
    public MultiPlayer(String name, String description, String releaseDate, Platform platform, Genre genre, AgeRating ageRating, int minimumPlayers)
    {
        super(name, description, releaseDate, platform, genre, ageRating);
        this.minimumPlayers = minimumPlayers;
        count++;
    }
    
    public static int getCount(){
        return count;
    }
}