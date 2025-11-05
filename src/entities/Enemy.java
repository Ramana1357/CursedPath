package entities;

import java.io.*;
import java.util.*;

public class Enemy extends Entity {
    private int id;
    private static int enemyCounter = 1;
    private Random random;
    
    public Enemy(int x, int y) {
        super(x, y, 50);
        this.id = enemyCounter++;
        this.random = new Random();
        saveEnemyData();
    }
    
    @Override
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health <= 0) {
            this.health = 0;
            this.isAlive = false;
        }
        saveEnemyData();
    }
    
    @Override
    public int attack() {
        return random.nextInt(10) + 5; // 5-14 damage
    }
    
    public void moveRandomly(int mapWidth, int mapHeight) {
        if (!isAlive) return;
        
        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, 1, 0, -1};
        
        int direction = random.nextInt(4);
        int newX = x + dx[direction];
        int newY = y + dy[direction];
        
        if (newX >= 0 && newX < mapWidth && newY >= 0 && newY < mapHeight) {
            this.x = newX;
            this.y = newY;
        }
    }
    
    public void saveEnemyData() {
        try {
            File file = new File("enemy.txt");
            Map<Integer, String> enemyData = new HashMap<>();
            
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("#")) {
                        String[] parts = line.split(" ");
                        int enemyId = Integer.parseInt(parts[0].substring(1));
                        enemyData.put(enemyId, line);
                    }
                }
                reader.close();
            }
            
            enemyData.put(id, "#" + id + " HP:" + health + "/" + maxHealth + " Position:(" + x + "," + y + ")");
            
            FileWriter writer = new FileWriter(file);
            for (String data : enemyData.values()) {
                writer.write(data + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.err.println("Error saving enemy data: " + e.getMessage());
        }
    }
    
    public static void resetEnemyCounter() {
        enemyCounter = 1;
    }
    
    public int getId() { return id; }
    
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
        saveEnemyData();
    }
    
    @Override
    public String toString() {
        return "E";
    }
}