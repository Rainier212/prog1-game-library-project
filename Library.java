import java.util.HashSet;
import java.util.ArrayList;

/**
 * Write a description of class Library here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Library
{
    // instance variables - replace the example below with your own
    private Game game;
    private Genre genre;
    private HashSet<Game> games;
    private int numberOfGenres;
    private int numberOfPlatforms;
        
    /**
     * Constructor for objects of class Library
     */
    public Library()
    {
        this.games = new HashSet<>();
        numberOfGenres = 0;
        numberOfPlatforms = 0;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public void addGame(Game game)
    {
        // put your code here
        games.add(game);
    }
    
    public void printLibraryDetails(){
        System.out.println("--- Game Library ---");
        System.out.println("Total Games (" + games.size() + ")");
        System.out.println("SinglePlayer: " + SinglePlayer.getCount());
        System.out.println("MultiPlayer: " + MultiPlayer.getCount());
        System.out.println("Online: " + Online.getCount());
        
        System.out.println("Game Genres:");
        for(Genre genre : Genre.values()){
            int count = 0;
            for(Game game : games){
                if(game.getGenre() == genre){
                    count++;
                }
            }
            if(count > 0){
                System.out.println("- " + genre + " (" + count + ")");
            }
        }
        
        System.out.println("Game Genres:");
        for(Platform platform : Platform.values()){
            int count = 0;
            for(Game game : games){
                if(game.getPlatform() == platform){
                    count++;
                }
            }
            if(count > 0){
                System.out.println("- " + platform + " (" + count + ")");
            }
        }
    }
    
    public void listTopRated()
    {
        if(games.isEmpty()){
            System.out.println("No games are in your library...");
            return;
        }
        
        ArrayList<Game> topRated = new ArrayList<>(games);
        
        while(!topRated.isEmpty()){
            Game highest = topRated.get(0);
            for(Game game : topRated){
                if(game.getRatingAverage() > highest.getRatingAverage()){
                    highest = game;
                }
            }
            System.out.println(highest);
            topRated.remove(highest);
        }
    }
    
    public void listAllGames(){
        for(Game game : games){
            System.out.println(game);
        }
    }
    
    public void listByGenre(Genre genre)
    {
        for(Game game : games){
            if(game.getGenre() == genre){
                System.out.println(game);
            }
        }
    }
    
    public void listByPlatform(Platform platform)
    {
        for(Game game : games){
            if(game.getPlatform() == platform){
                System.out.println(game);
            }
        }
    }
    
    public void listByAgeRating(AgeRating ageRating)
    {
        for(Game game : games){
            if(game.getAgeRating() == ageRating){
                System.out.println(game);
            }
        }
    }
}