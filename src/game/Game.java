package game;

import java.util.Scanner;
import scenes.*;
import entities.Player;
import java.io.*;

public class Game {
    private GameState currentState;
    private MenuScene menuScene;
    private ExplorationScene explorationScene;
    private BattleScene battleScene;
    private Scanner scanner;
    private boolean running;
    
    public Game() {
        this.scanner = new Scanner(System.in);
        this.running = true;
        this.currentState = GameState.MENU;
        
        initializeScenes();
        initializeFileSystem();
    }
    
    private void initializeScenes() {
        this.menuScene = new MenuScene(this);
        this.explorationScene = new ExplorationScene(this, scanner);
        this.battleScene = new BattleScene(this, scanner);
    }
    
    private void initializeFileSystem() {
        try {
            File playerFile = new File("player.txt");
            File enemyFile = new File("enemy.txt");
            
            if (!playerFile.exists()) {
                playerFile.createNewFile();
            }
            if (!enemyFile.exists()) {
                enemyFile.createNewFile();
            }
        } catch (IOException e) {
            System.err.println("Error creating game files: " + e.getMessage());
        }
    }
    
    public void start() {
        System.out.println("Welcome to Cursed Path!");
        
        while (running) {
            switch (currentState) {
                case MENU:
                    menuScene.display();
                    break;
                case PLAYING:
                    explorationScene.display();
                    break;
                case BATTLE:
                    battleScene.display();
                    break;
                case GAME_OVER:
                    handleGameOver();
                    break;
                case VICTORY:
                    handleVictory();
                    break;
            }
        }
        
        scanner.close();
    }
    
    public void changeState(GameState newState) {
        this.currentState = newState;
    }
    
    public void stop() {
        this.running = false;
    }
    
    private void handleGameOver() {
        System.out.println("\n=== GAME OVER ===");
        System.out.println("The hero has fallen...");
        System.out.println("Press any key to return to menu...");
        scanner.nextLine();
        changeState(GameState.MENU);
        explorationScene.resetGame();
    }
    
    private void handleVictory() {
        System.out.println("\n=== VICTORY! ===");
        System.out.println("You have defeated all monsters and found the exit!");
        System.out.println("Congratulations, brave hero!");
        
        try {
            FileWriter writer = new FileWriter("player.txt");
            writer.write("Player Won");
            writer.close();
        } catch (IOException e) {
            System.err.println("Error writing victory status: " + e.getMessage());
        }
        
        System.out.println("Press any key to return to menu...");
        scanner.nextLine();
        changeState(GameState.MENU);
        explorationScene.resetGame();
    }
    
    public ExplorationScene getExplorationScene() {
        return explorationScene;
    }
    
    public BattleScene getBattleScene() {
        return battleScene;
    }
}