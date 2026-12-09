import java.util.Scanner;

/**
 * Write a description of class Menu here.
 *
 * @author Tabing,Rainier
 * @version (a version number or a date)
 */
public class Menu
{
    private static Scanner scanner;
    
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        
        Library lib = new Library();
        sampleData(lib);
        boolean running = true;
        
        
        while(running) {
            showMenu();
            System.out.print("Enter your input: ");
            int input = scanner.nextInt();
            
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
    
    private static void sampleData(Library lib) {
        Game game1 = new SinglePlayer("Minecraft", "A blocky world!", "May 17, 2009", Platform.PC, Genre.ACTION, AgeRating.EVERYONE, "Hardcore");
        Game game2 = new Online("Fortnite", "A batte royale game!", "placeholder", Platform.CONSOLE, Genre.RPG, AgeRating.TEEN, "NAeast");
        Game game3 = new MultiPlayer("Roblox", "placeholder", "placeholder", Platform.MOBILE, Genre.HORROR, AgeRating.TEEN, 5);
        Game game4 = new SinglePlayer("GTA VI", "A blocky world!", "May 17, 2009", Platform.CONSOLE, Genre.STORY, AgeRating.MATURE, "Story");
        Game game5 = new SinglePlayer("Minecraft", "A blocky world!", "May 17, 2009", Platform.PC, Genre.ACTION, AgeRating.EVERYONE, "Hardcore");
        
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
    
    private static void gameDetails(Library lib) {
        Game game = selectAGame(lib);
        if(game != null) {
            game.printDescription();
        }
    }
    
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
            game = new SinglePlayer(name, description, releaseDate, platform, genre, ageRating, region);
        }
        lib.addGame(game);
        System.out.print("Your game (" + name + ") was added");
    }
}
