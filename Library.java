import java.util.HashSet;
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
    private HashSet<Game> games;
    private Genre genre;
    
    /**
     * Constructor for objects of class Library
     */
    public Library()
    {
        this.games = new HashSet<>();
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
}