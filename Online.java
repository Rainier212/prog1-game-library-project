
/**
 * Write a description of class Online here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Online extends Game
{
    // instance variables - replace the example below with your own
    private String region;

    /**
     * Constructor for objects of class Online
     */
    public Online(String name, String description, String releaseDate, Platform platform, Genre genre, AgeRating ageRating, String region)
    {
        super(name, description, releaseDate, platform, genre, ageRating);
        this.region = region;
    }
}