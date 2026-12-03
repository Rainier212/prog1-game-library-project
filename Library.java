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
    private int x;
    private Game game;
    private HashSet<Game> games;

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
}