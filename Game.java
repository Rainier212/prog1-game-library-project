
/**
 * Write a description of class Game here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Game
{
    // instance variables - replace the example below with your own
    private Platform platform;
    private Genre genre;
    private AgeRating ageRating;
    private String name;
    private String description;
    private String releaseDate;
    
    public Game(String name, String description, String releaseDate, Platform platform, Genre genre, AgeRating ageRating){
        this.name = name;
        this.description = description;
        this.releaseDate = releaseDate;
        this.platform = platform;
        this. genre = genre;
        this.ageRating = ageRating;
    }
}
