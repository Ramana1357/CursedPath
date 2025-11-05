package scenes;

import entities.*;
import game.Game;
import game.GameState;
import java.util.*;
import java.io.*;

public class ExplorationScene {
    private Game game;
    private Scanner scanner;
    private Player player;
    private List<Enemy> enemies;
    private char[][] map;
    private int mapWidth = 15;
    private int mapHeight = 10;
    private int enemiesDefeated;
    private Random random;
    
    public ExplorationScene(Game game, Scanner scanner) {
        this.game = game;
        this.scanner = scanner;
        this.random = new Random();
        this.enemies = new ArrayList<>();
        this.enemiesDefeated = 0;
        initializeGame();
    }
    
    private void initializeGame() {
        generateMap();
        placePlayer();
        placeEnemies();
        placeSpecialTiles();
    }
    
    private void generateMap() {
        map = new char[mapHeight][mapWidth];
        
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                if (x == 0 || x == mapWidth - 1 || y == 0 || y == mapHeight - 1) {
                    map[y][x] = 'C'; // Collision walls
                } else {
                    map[y][x] = '_'; // Walkable tiles
                }
            }
        }
    }
    
    private void placePlayer() {
        int playerX = 1;
        int playerY = 1;
        player = new Player(playerX, playerY);
        map[playerY][playerX] = 'P';
    }
    
    private void placeEnemies() {
        Enemy.resetEnemyCounter();
        enemies.clear();
        
        for (int i = 0; i < 7; i++) {
            int x, y;
            do {
                x = random.nextInt(mapWidth - 2) + 1;
                y = random.nextInt(mapHeight - 2) + 1;
            } while (map[y][x] != '_');
            
            Enemy enemy = new Enemy(x, y);
            enemies.add(enemy);
            map[y][x] = 'E';
        }
    }
    
    private void placeSpecialTiles() {
        // Place healing tiles
        for (int i = 0; i < 3; i++) {
            int x, y;
            do {
                x = random.nextInt(mapWidth - 2) + 1;
                y = random.nextInt(mapHeight - 2) + 1;
            } while (map[y][x] != '_');
            
            map[y][x] = 'H';
        }
        
        // Place exit door (appears after all enemies are defeated)
        updateExitDoor();
    }
    
    private void updateExitDoor() {
        // Remove old exit if exists
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                if (map[y][x] == 'X') {
                    map[y][x] = '_';
                }
            }
        }
        
        // Place exit if all enemies defeated
        if (enemiesDefeated >= 7) {
            int x, y;
            do {
                x = random.nextInt(mapWidth - 2) + 1;
                y = random.nextInt(mapHeight - 2) + 1;
            } while (map[y][x] != '_');
            
            map[y][x] = 'X';
        }
    }
    
    public void display() {
        updateMap();
        printMap();
        handleInput();
        
        // Check for victory condition
        if (enemiesDefeated >= 7 && player.getX() == getExitX() && player.getY() == getExitY()) {
            game.changeState(GameState.VICTORY);
        }
    }
    
    private void updateMap() {
        // First, reset the map to base state (preserve walls, healing tiles, exit door)
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                if (map[y][x] == 'P' || map[y][x] == 'E') {
                    // Only clear player/enemy positions, preserve everything else
                    map[y][x] = '_';
                }
                // Keep walls, healing tiles, and exit door as they are
            }
        }
        
        // Place player
        map[player.getY()][player.getX()] = 'P';
        
        // Place alive enemies
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                map[enemy.getY()][enemy.getX()] = 'E';
            }
        }
    }
    
    private void printMap() {
        System.out.println("\n=== CURSED PATH ===");
        System.out.println("Enemies defeated: " + enemiesDefeated + "/7");
        System.out.println("Player HP: " + player.getHealth() + "/" + player.getMaxHealth());
        System.out.println("Arrows: " + player.getArrows() + "/" + player.getMaxArrows());
        System.out.println();
        
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                System.out.print(map[y][x] + " ");
            }
            System.out.println();
        }
        
        System.out.println("\nLegend: P=Player, E=Enemy, C=Wall, H=Heal, X=Exit, _=Path");
        System.out.println("Controls: W=Up, S=Down, A=Left, D=Right, Q=Shoot Arrow, I=Inventory, V=Save Game");
    }
    
    private void handleInput() {
        System.out.print("Move: ");
        String input = scanner.nextLine().toLowerCase();
        
        int newX = player.getX();
        int newY = player.getY();
        
        switch (input) {
            case "w":
                newY--;
                break;
            case "s":
                newY++;
                break;
            case "a":
                newX--;
                break;
            case "d":
                newX++;
                break;
            case "q":
                shootArrow();
                return;
            case "i":
                showInventory();
                return;
            case "v":
                saveGameState();
                return;
            default:
                System.out.println("Invalid input!");
                return;
        }
        
        if (isValidMove(newX, newY)) {
            player.setPosition(newX, newY);
            handleTileEffect(newX, newY);
            
            // Check for collision after player moves
            if (!checkEnemyCollision()) {
                // If no battle was triggered, move enemies and check again
                moveEnemies();
                checkEnemyCollision();
            }
        } else {
            System.out.println("Cannot move there!");
        }
    }
    
    private boolean isValidMove(int x, int y) {
        if (x < 0 || x >= mapWidth || y < 0 || y >= mapHeight) {
            return false;
        }
        return map[y][x] != 'C';
    }
    
    private void handleTileEffect(int x, int y) {
        if (map[y][x] == 'H') {
            player.healFromTile();
            System.out.println("You stepped on a healing tile! +20 HP");
        } else if (map[y][x] == 'X') {
            if (enemiesDefeated >= 7) {
                game.changeState(GameState.VICTORY);
            } else {
                System.out.println("Defeat all enemies first!");
            }
        }
    }
    
    private boolean checkEnemyCollision() {
        for (Enemy enemy : enemies) {
            if (enemy.isAlive() && enemy.getX() == player.getX() && enemy.getY() == player.getY()) {
                game.getBattleScene().startBattle(player, enemy);
                game.changeState(GameState.BATTLE);
                return true; // Battle triggered
            }
        }
        return false; // No battle
    }
    
    private void moveEnemies() {
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                int[] dx = {-1, 0, 1, 0};
                int[] dy = {0, 1, 0, -1};
                
                List<Integer> validDirections = new ArrayList<>();
                
                // Check all four directions for valid moves
                for (int i = 0; i < 4; i++) {
                    int newX = enemy.getX() + dx[i];
                    int newY = enemy.getY() + dy[i];
                    
                    if (isValidEnemyMove(newX, newY)) {
                        validDirections.add(i);
                    }
                }
                
                // If there are valid moves, pick one randomly
                if (!validDirections.isEmpty()) {
                    int direction = validDirections.get(random.nextInt(validDirections.size()));
                    int newX = enemy.getX() + dx[direction];
                    int newY = enemy.getY() + dy[direction];
                    enemy.setPosition(newX, newY);
                }
            }
        }
    }
    
    private boolean isValidEnemyMove(int x, int y) {
        // Check boundaries
        if (x < 0 || x >= mapWidth || y < 0 || y >= mapHeight) {
            return false;
        }
        
        // Check walls
        if (map[y][x] == 'C') {
            return false;
        }
        
        // Check healing tiles (enemies can't move onto them)
        if (map[y][x] == 'H') {
            return false;
        }
        
        // Check other enemies
        for (Enemy otherEnemy : enemies) {
            if (otherEnemy.isAlive() && otherEnemy.getX() == x && otherEnemy.getY() == y) {
                return false;
            }
        }
        
        return true;
    }
    
    private void shootArrow() {
        if (player.getArrows() > 0) {
            System.out.println("Arrow shot! (No enemies hit)");
            player.throwArrow(); // Consume arrow even if no hit
        } else {
            System.out.println("No arrows left!");
        }
    }
    
    private void showInventory() {
        System.out.println("\n=== INVENTORY ===");
        System.out.println("Health: " + player.getHealth() + "/" + player.getMaxHealth());
        System.out.println("Arrows: " + player.getArrows() + "/" + player.getMaxArrows());
        System.out.println("Enemies defeated: " + enemiesDefeated + "/7");
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    }
    
    public void enemyDefeated(Enemy enemy) {
        enemiesDefeated++;
        enemies.remove(enemy);
        updateExitDoor(); // This will place the exit door if all enemies are defeated
        System.out.println("Enemy defeated! " + (7 - enemiesDefeated) + " enemies remaining.");
        
        // Check if exit door was placed
        if (enemiesDefeated >= 7) {
            int exitX = getExitX();
            int exitY = getExitY();
            if (exitX != -1 && exitY != -1) {
                System.out.println("Exit door has appeared at position (" + exitX + ", " + exitY + ")!");
            }
        }
    }
    
    private int getExitX() {
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                if (map[y][x] == 'X') {
                    return x;
                }
            }
        }
        return -1;
    }
    
    private int getExitY() {
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                if (map[y][x] == 'X') {
                    return y;
                }
            }
        }
        return -1;
    }
    
    public void resetGame() {
        enemiesDefeated = 0;
        initializeGame();
    }
    
    public void saveGameState() {
        try {
            FileWriter writer = new FileWriter("game_save.txt");
            writer.write("Player:" + player.getX() + "," + player.getY() + "," + player.getHealth() + "\n");
            writer.write("EnemiesDefeated:" + enemiesDefeated + "\n");
            writer.close();
            player.savePlayerData();
        } catch (IOException e) {
            System.err.println("Error saving game: " + e.getMessage());
        }
    }
    
    public void loadGameState() {
        try {
            File file = new File("game_save.txt");
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("Player:")) {
                        String[] parts = line.substring(7).split(",");
                        player.setPosition(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
                        player.setHealth(Integer.parseInt(parts[2]));
                    } else if (line.startsWith("EnemiesDefeated:")) {
                        enemiesDefeated = Integer.parseInt(line.substring(16));
                    }
                }
                reader.close();
                player.loadPlayerData();
                updateExitDoor();
            }
        } catch (IOException e) {
            System.err.println("Error loading game: " + e.getMessage());
        }
    }
    
    public Player getPlayer() { return player; }
    public List<Enemy> getEnemies() { return enemies; }
}