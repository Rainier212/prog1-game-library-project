import java.util.HashSet;
import java.util.ArrayList;

/**
 * Library that add and manages a collection of games.
 *
 * @author Rainier Tabing, Mohammed Mehdi Faiq and Marcus-Cristian Moldovicean
 * @version 2026/12/09
 */
public class Library
{
    // instance variables 
    private HashSet<Game> games;
    private int singleCount;
    private int multiCount;
    private int onlineCount;
        
    /**
     * Constructor for objects of class Library and initializes an empty HashSet collection
     * of Game.
     */
    public Library() {
        games = new HashSet<>();
        singleCount = 0;
        multiCount = 0;
        onlineCount = 0;
    }

    /**
     * Adds a game to the library.
     *
     * @param  game of type game to be added to the library
     */
    public void addGame(Game game) {
        if(games.add(game)) { // checks whether game was added
            String gameType = game.getGameType();
            if(gameType.equals("SinglePlayer")) {
                singleCount++;
            } else if(gameType.equals("Online")) {
                onlineCount++;
            } else if(gameType.equals("MultiPlayer")) {
                multiCount++;
            }
        }
    }
    
    /**
     * Checks the Library for a game with the specified name.
     * 
     * @param name the name of the game to find
     * @return the searched game if found, else null if it does not exist
     */
    public Game findGame(String name) {
        for(Game game : games) {
            if(game.getName().equalsIgnoreCase(name)) {
                return game;
            }
        }
        return null;
    }
    
    /**
     * Prints the library details which includes the total number of games inside the library,
     * the number of games in each subclass of Game, and the number of games by
     * genre and platform of said game.
     */
    public void printLibraryDetails() {
        System.out.println("--- Game Library ---");
        System.out.println("Total Games (" + games.size() + ")");
        System.out.println("SinglePlayer: " + singleCount);
        System.out.println("MultiPlayer: " + multiCount);
        System.out.println("Online: " + onlineCount);
        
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
        
        System.out.println("Game Platforms:");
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
            System.out.println(highest + " (" + highest.getRatingAverage() + ")");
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