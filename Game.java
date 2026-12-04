import java.util.ArrayList;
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
    private ArrayList<Double> rating;
    private double stars;
    private int playtime;
    private boolean playing;
    
    public Game(String name, String description, String releaseDate, Platform platform, Genre genre, AgeRating ageRating){
        this.name = name;
        this.description = description;
        this.releaseDate = releaseDate;
        this.platform = platform;
        this. genre = genre;
        this.ageRating = ageRating;
        this.rating = new ArrayList<>();
        playing = false;
    }
        
    @Override
    public String toString(){
        return name;
    }
    
    public void printDescription(){
        System.out.println("--- " + name + " ---");
        System.out.println(description);
        System.out.println("Released in " + releaseDate);
        System.out.println("Platform: " + platform);
        System.out.println("Genre: " + genre);
        System.out.println("Age Rating: " + ageRating);
        System.out.println("Stars : " + stars + "/5");
    }
    
    public void rateGame(double stars){
        if( stars < 0 || stars > 5){
            System.out.println("invalid rating");
        } else {
            rating.add(stars);
        }
    }
    
    public double getRatingAverage(){
        if(rating.isEmpty()){
            return 0.0;
        } 
        double sum = 0.0;
        for(Double star : rating){
            sum += star;
        }
        return sum / rating.size();
    }
    
    public void startGame(){
        playing = true;
        playtime = 0;
        System.out.println(name + "is now running");
        while(playing){
            playtime++;
        }
    }
    
    public void endGame(){
        playing = false;
        printGameLog();
    }
    
    public void printGameLog(){
        System.out.println("You played" + playtime + " minutes this session");
    }
    
    public Genre getGenre()
    {
        return genre;
    }
    
    public Platform getPlatform()
    {
        return platform;
    }
    public AgeRating getAgeRating()
    {
        return ageRating;
    }
}
