import java.util.HashSet;
import java.util.ArrayList;

/**
 * Library that add and manages a collection of games.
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
        
    /**
     * Constructor for objects of class Library and initializes an empty HashSet collection
     * of Game.
     */
    public Library() {
        games = new HashSet<>();
    }

    /**
     * Adds a game to the library.
     *
     * @param  game of type game to be added to the library
     */
    public void addGame(Game game) {
        games.add(game);
    }
    
    /**
     * Prints the library details which includes the total number of games inside the library,
     * the number of games in each subclass of Game, and the number of games by
     * genre and platform of said game.
     */
    public void printLibraryDetails() {
        System.out.println("--- Game Library ---");
        System.out.println("Total Games (" + games.size() + ")");
        System.out.println("SinglePlayer: " + SinglePlayer.getCount());
        System.out.println("MultiPlayer: " + MultiPlayer.getCount());
        System.out.println("Online: " + Online.getCount());
        
        System.out.println("Game Genres:");
        for(Genre genre : Genre.values()) {
            int count = 0;
            for(Game game : games) {
                if(game.getGenre() == genre) {
                    count++;
                }
            }
            if(count > 0) {
                System.out.println("- " + genre + " (" + count + ")");
            }
        }
        
        System.out.println("Game Genres:");
        for(Platform platform : Platform.values()) {
            int count = 0;
            for(Game game : games) {
                if(game.getPlatform() == platform) {
                    count++;
                }
            }
            if(count > 0) {
                System.out.println("- " + platform + " (" + count + ")");
            }
        }
    }
    
    /**
     * Lists all games in the library in order of their average ratings, from the highest-rated
     * game to the lowest-rated game. If the library is empty, it will print a short message
     * that no games are in the library.
     */
    public void listTopRated() {
        if(games.isEmpty()) {
            System.out.println("No games are in your library...");
            return;
        }
        
        ArrayList<Game> topRated = new ArrayList<>(games);
        
        while(!topRated.isEmpty()) {
            Game highest = topRated.get(0);
            for(Game game : topRated) {
                if(game.getRatingAverage() > highest.getRatingAverage()) {
                    highest = game;
                }
            }
            System.out.println(highest);
            topRated.remove(highest);
        }
    }
    
    /**
     * Lists all games that are currently stored in the library.
     */
    public void listAllGames() {
        for(Game game : games) {
            System.out.println(game);
        }
    }
    
    /**
     * Prints all games in the library that belong to a specified genre.
     * 
     * @param genre of type Genre used to specify which games to print
     */
    public void listByGenre(Genre genre) {
        for(Game game : games) {
            if(game.getGenre() == genre) {
                System.out.println(game);
            }
        }
    }
    
    /**
     * Prints all games in the library that belong to a specified platform.
     * 
     * @param platform of type Platform used to specify which games to print
     */
    public void listByPlatform(Platform platform) {
        for(Game game : games) {
            if(game.getPlatform() == platform) {
                System.out.println(game);
            }
        }
    }
    
    /**
     * Prints all games in the library that belong to a specified ageRating.
     * 
     * @param ageRating of type AgeRating used to specify which games to print
     */
    public void listByAgeRating(AgeRating ageRating) {
        for(Game game : games) {
            if(game.getAgeRating() == ageRating) {
                System.out.println(game);
            }
        }
    }
}