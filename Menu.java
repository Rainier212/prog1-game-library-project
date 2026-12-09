import java.util.Scanner;

/**
 * Driver class of the Game Library application.
 *
 * @author Tabing,Rainier
 * @version 2026/12/09
 */
public class Menu
{
    private static Scanner scanner;
    /**
     * Starts the Game Library program.
     * It creates a library, fills it with sample data, shows the menu and
     * follows the user's input until the user exits (enters 0).
     */
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        
        Library lib = new Library();
        sampleData(lib);
        boolean running = true;
        
        
        while(running) {
            showMenu();
            int input;
            while(true) {
                System.out.print("Enter your input (0 to 9): ");
                input = scanner.nextInt();
                
                if(input >= 0 && input <=9) {
                    break;
                }
                System.out.println("Invalid input!");
            }
            switch(input) {
                case 1:
                    lib.printLibraryDetails();
                    break;
                case 2:
                    lib.listAllGames();
                    break;
                case 3:
                    listing(lib);
                    break;
                case 4:
                    lib.listTopRated();
                    break;
                case 5: 
                    gameDetails(lib);
                    break;
                case 6:
                    rateAGame(lib);
                    break;
                case 7:
                    playAGameSession(lib);
                    break;
                case 8:
                    endAGameSession(lib);
                    break;
                case 9:
                    addNewGame(lib);
                    break;
                case 0:
                    System.out.println("Exiting the menu!");
                    running = false;
                    break;
            }
        }
        scanner.close();
    }
    
    /**
     * Prints the menu showing the lists of menu options in the console.
     * (1 to 9) -> options.
     * The user must enter 0 to EXIT.
     */
    private static void showMenu() {
        System.out.println(" ");
        System.out.println("==== Menu Options ====");
        System.out.println("1. Print library details");
        System.out.println("2. List all games");
        System.out.println("3. List games by genre, platform, age ratings");
        System.out.println("4. List top-rated games");
        System.out.println("5. Print game details");
        System.out.println("6. Rate a game");
        System.out.println("7. Play a game session");
        System.out.println("8. End a game session");
        System.out.println("9. Add your own game");
        System.out.println("0. EXIT");
    }
    
    /**
     * Adds sample games to the library and give them ratings so that listing 
     * methods already have what to show when the program is executed.
     * 
     * @param lib the library to fill with the sample games
     */
    private static void sampleData(Library lib) {
        Game game1 = new SinglePlayer("Minecraft", "A blocky world!", "May 17, 2009", Platform.PC, Genre.ACTION, AgeRating.EVERYONE, "Hardcore");
        Game game2 = new Online("Fortnite", "A batte royale game!", "July 25, 2017", Platform.CONSOLE, Genre.RPG, AgeRating.TEEN, "NAeast");
        Game game3 = new MultiPlayer("Roblox", "This game is cool!", "September 1, 2006", Platform.MOBILE, Genre.HORROR, AgeRating.TEEN, 5);
        Game game4 = new SinglePlayer("GTA VI", "An open-world game!", "November 19, 2026", Platform.CONSOLE, Genre.STORY, AgeRating.MATURE, "Story");
        Game game5 = new SinglePlayer("Terraria", "A 2D sandbox world!", "May 16, 2011", Platform.PC, Genre.ACTION, AgeRating.EVERYONE, "Expert");
        
        lib.addGame(game1);
        lib.addGame(game2);
        lib.addGame(game3);
        lib.addGame(game4);
        lib.addGame(game5);
        
        game1.rateGame(4.1);
        game1.rateGame(5);
        game1.rateGame(2.7);
        game2.rateGame(4.2);
        game2.rateGame(3);
        game3.rateGame(1.8);
        game4.rateGame(5);
        game5.rateGame(5);
        game5.rateGame(4.4);
    }
    
    /**
     * Case 3: lists the games that match a genre, platform or age rating.
     * It will first ask which of the three options to list by, then asks for the
     * value until a valid one is entered, 
     * and finally prints the matching games.
     * 
     * @param lib the library to search
     */
    private static void listing(Library lib) {
        System.out.println("1. Genre");
        System.out.println("2. Platform");
        System.out.println("3. Age rating");
        
        int input;
        while(true) {
            System.out.print("List by: ");
            input = scanner.nextInt();
            
            if(input >= 1 && input <= 3) {
                break;
            }
            System.out.println("Please enter an available option!");
        }
        scanner.nextLine();
        if(input == 1) {
            while(true) {
                System.out.print("Enter the genre: ");
                String genreInput = scanner.nextLine().trim().toUpperCase();
                if(Genre.isValid(genreInput)) {
                    Genre genre = Genre.valueOf(genreInput);
                    lib.listByGenre(genre);
                    break;
                } else {
                    System.out.println("Invalid genre!");
                }
            }
        } else if(input == 2) {
            while(true) {
                System.out.print("Enter the platform: ");
                String platformInput = scanner.nextLine().trim().toUpperCase();
                if(Platform.isValid(platformInput)) {
                    Platform platform = Platform.valueOf(platformInput);
                    lib.listByPlatform(platform);
                    break;
                } else {
                    System.out.println("Invalid platform!");
                }
            }
        } else {
            while(true) {
                System.out.print("Enter the game's age rating: ");
                String ageInput = scanner.nextLine().trim().toUpperCase();
                if(AgeRating.isValid(ageInput)) {
                    AgeRating ageRating = AgeRating.valueOf(ageInput);
                    lib.listByAgeRating(ageRating);
                    break;
                } else {
                    System.out.println("Invalid age rating!");
                }
            }
        }
    }
    
    /**
     * Case 5: prints the full details of a game chosen by name.
     * 
     * @param lib the library that contains the games
     */
    private static void gameDetails(Library lib) {
        Game game = selectAGame(lib);
        if(game != null) {
            game.printDescription();
        }
    }
    
    /**
     * Case 6: adds a rating to a game chosen by name.
     * Keeps asking for a rating until it's valid.
     * 
     * @param lib the library that contains the games
     */
    private static void rateAGame(Library lib) {
        Game game = selectAGame(lib);
        if(game != null) {
            while(true) {
                System.out.print("Enter your rating (1 to 5): ");
                double stars = scanner.nextDouble();
                if(game.rateGame(stars) == true) {
                    System.out.println("Your rating was added!");
                    break;
                }
            }
        }
    }
    
    /**
     * Case 7: starts a game session for a game chosen by name.
     * Does nothing if the game is not found, and refuses if the game
     * is already running. Otherwise, it will ask for the start time until
     * it is valid.
     * 
     * @param lib the library that contains the games
     */
    private static void playAGameSession(Library lib) {
        Game game = selectAGame(lib);
        if(game != null) {
            if(game.isPlaying() == true) {
                System.out.println("You cannot start a game that is already running!");
                return;
            }
            while(true) {
                System.out.println();
                System.out.print("Enter your hour start time (0 to 23): ");
                int startHour = scanner.nextInt();
                System.out.print("Enter your minute start time (0 to 59): ");
                int startMinute = scanner.nextInt();
                if(game.startGame(startHour, startMinute) == true) {
                    break;
                }
            }
        }
    }
    
    /**
     * Case 8: ends the session of game chosen by name.
     * Does nothing if the game is not found, and refuses if the game is
     * not running. Otherwise, it will ask for the end time until it
     * is valid which will print the session log.
     * 
     * @param lib the library that contains the games
     */
    private static void endAGameSession(Library lib) {
        Game game = selectAGame(lib);
        if(game != null) {
            if(game.isPlaying() == false) {
                System.out.println("You cannot end a game that is not running!");
                return;
            }
            while(true) {
                System.out.println();
                System.out.print("Enter your hour end time (0 to 23): ");
                int endHour = scanner.nextInt();
                System.out.print("Enter your minute end time (0 to 59): ");
                int endMinute = scanner.nextInt();
                if(game.endGame(endHour, endMinute) == true) {
                    break;
                }
            }
        }
    }
    
    /**
     * Case 9: adds a new game that is entered by the user.
     * It will first ask for the game type (SinglePlayer, MultiPlayer, or Online), then for 
     * the common information that all games share (name, description, release date, genre,
     * platform and age rating), then for the specific information of the chosen type 
     * (difficulty, minimum players or region). 
     * The new game is then added to the library collection.
     * 
     * @param lib the library where to add the new game to
     */
    private static void addNewGame(Library lib) {
        System.out.println("1. SinglePlayer");
        System.out.println("2. MultiPlayer");
        System.out.println("3. Online");
        System.out.println(" ");
        
        int type;
        while(true) {
            System.out.print("Type of game: ");
            type = scanner.nextInt();
            
            if(type >= 1 && type <= 3) {
                break;
            }
            System.out.println("Please enter a valid number!");
        }
        
        scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Release date: ");
        String releaseDate = scanner.nextLine();
        System.out.print("Genre: ");
        Genre genre = Genre.valueOf(scanner.nextLine().trim().toUpperCase());
        System.out.print("Platform: ");
        Platform platform = Platform.valueOf(scanner.nextLine().trim().toUpperCase());
        System.out.print("Age rating: ");
        AgeRating ageRating = AgeRating.valueOf(scanner.nextLine().trim().toUpperCase());
        
        Game game;
        if(type == 1) {
            System.out.print("Difficulty: ");
            String difficulty = scanner.nextLine();
            game = new SinglePlayer(name, description, releaseDate, platform, genre, ageRating, difficulty);
        } else if( type == 2) {
            int minimumPlayers;
            while(true) {
                System.out.print("Minimum players: ");
                minimumPlayers = scanner.nextInt();
                
                if(minimumPlayers >= 2) {
                    break;
                }
                System.out.println("Please enter a valid number (min 2)!");
            }
            game = new MultiPlayer(name, description, releaseDate, platform, genre, ageRating, minimumPlayers);
        } else {
            System.out.print("Region: ");
            String region = scanner.nextLine();
            game = new Online(name, description, releaseDate, platform, genre, ageRating, region);
        }
        lib.addGame(game);
        System.out.print("Your game (" + name + ") was added");
    }
    
    /**
     * Method used by cases that work on a single game (5,6,7 and 8).
     * Prints all games in the library, then asks the user to type a name, and finds it 
     * in the library. If the entered game is not found, a not found printline will be
     * outputed.
     * 
     * @param lib the library to search 
     * @return the game with the entered name
     */
    private static Game selectAGame(Library lib) {
        System.out.println("--- Your library games ---");
        lib.listAllGames();
        System.out.print("Enter the name of the game: ");
        scanner.nextLine();
        String name = scanner.nextLine();
        Game game = lib.findGame(name);
        if(game == null) {
            System.out.println("Game not found.");
        }
        return game;
    }
}
