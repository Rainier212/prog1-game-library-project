import java.util.Scanner;

/**
 * Write a description of class Menu here.
 *
 * @author (your name)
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
                case 4:
                    lib.listTopRated();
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
        System.out.println("7. Start a game session");
        System.out.println("8. Print game session log");
        System.out.println("9. Add your own game");
        System.out.println("0. EXIT");
    }
    
    
}
