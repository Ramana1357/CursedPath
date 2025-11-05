package scenes;

import entities.*;
import game.Game;
import game.GameState;
import java.util.Scanner;

public class BattleScene {
    private Game game;
    private Scanner scanner;
    private Player player;
    private Enemy currentEnemy;
    private boolean inBattle;
    
    public BattleScene(Game game, Scanner scanner) {
        this.game = game;
        this.scanner = scanner;
        this.inBattle = false;
    }
    
    public void startBattle(Player player, Enemy enemy) {
        this.player = player;
        this.currentEnemy = enemy;
        this.inBattle = true;
        System.out.println("\n=== BATTLE STARTED ===");
        System.out.println("You encountered Enemy #" + enemy.getId() + "!");
    }
    
    public void display() {
        if (!inBattle) return;
        
        System.out.println("\n=== BATTLE ===");
        System.out.println("Player HP: " + player.getHealth() + "/" + player.getMaxHealth());
        System.out.println("Enemy #" + currentEnemy.getId() + " HP: " + currentEnemy.getHealth() + "/" + currentEnemy.getMaxHealth());
        System.out.println("Arrows: " + player.getArrows() + "/" + player.getMaxArrows());
        System.out.println("\n1. Attack");
        System.out.println("2. Throw Arrow");
        System.out.println("3. Flee");
        System.out.print("Choose action: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1":
                playerAttack();
                break;
            case "2":
                playerArrowAttack();
                break;
            case "3":
                flee();
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
        
        if (inBattle && currentEnemy.isAlive()) {
            enemyAttack();
        }
        
        checkBattleEnd();
    }
    
    private void playerAttack() {
        int damage = player.attack();
        currentEnemy.takeDamage(damage);
        System.out.println("You dealt " + damage + " damage to the enemy!");
    }
    
    private void playerArrowAttack() {
        if (player.getArrows() > 0) {
            int damage = player.throwArrow();
            currentEnemy.takeDamage(damage);
            System.out.println("You dealt " + damage + " damage with your arrow!");
        } else {
            System.out.println("No arrows left!");
        }
    }
    
    private void enemyAttack() {
        int damage = currentEnemy.attack();
        player.takeDamage(damage);
        System.out.println("Enemy dealt " + damage + " damage to you!");
    }
    
    private void flee() {
        System.out.println("You fled from battle!");
        endBattle();
        game.changeState(GameState.PLAYING);
    }
    
    private void checkBattleEnd() {
        if (!inBattle) {
            return;
        }
        
        if (!player.isAlive()) {
            System.out.println("You have been defeated!");
            endBattle();
            game.changeState(GameState.GAME_OVER);
        } else if (!currentEnemy.isAlive()) {
            System.out.println("Enemy defeated!");
            game.getExplorationScene().enemyDefeated(currentEnemy);
            endBattle();
            game.changeState(GameState.PLAYING);
        }
    }
    
    private void endBattle() {
        this.inBattle = false;
        this.player = null;
        this.currentEnemy = null;
    }
    
    public boolean isInBattle() {
        return inBattle;
    }
}