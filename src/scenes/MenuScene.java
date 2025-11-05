package scenes;

import game.Game;
import game.GameState;
import java.util.Scanner;

public class MenuScene {
    private Game game;
    private Scanner scanner;
    
    public MenuScene(Game game) {
        this.game = game;
        this.scanner = new Scanner(System.in);
    }
    
    public void display() {
        System.out.println("\n=== CURSED PATH ===");
        System.out.println("1. Start Game");
        System.out.println("2. Load Game");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1":
                game.changeState(GameState.PLAYING);
                break;
            case "2":
                loadGame();
                break;
            case "3":
                System.out.println("Thanks for playing!");
                game.stop();
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
    }
    
    private void loadGame() {
        try {
            game.getExplorationScene().loadGameState();
            System.out.println("Game loaded successfully!");
            game.changeState(GameState.PLAYING);
        } catch (Exception e) {
            System.out.println("No saved game found. Starting new game...");
            game.changeState(GameState.PLAYING);
        }
    }
}