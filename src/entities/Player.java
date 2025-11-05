package entities;

import java.io.*;

public class Player extends Entity {
    private int arrows;
    private static final int MAX_ARROWS = 10;
    
    public Player(int x, int y) {
        super(x, y, 100);
        this.arrows = MAX_ARROWS;
    }
    
    @Override
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health <= 0) {
            this.health = 0;
            this.isAlive = false;
        }
        savePlayerData();
    }
    
    @Override
    public int attack() {
        return (int)(Math.random() * 15) + 10; // 10-25 damage
    }
    
    public int throwArrow() {
        if (arrows > 0) {
            arrows--;
            return (int)(Math.random() * 20) + 15; // 15-35 damage
        }
        return 0;
    }
    
    public void healFromTile() {
        this.heal(20);
        savePlayerData();
    }
    
    public void savePlayerData() {
        try {
            FileWriter writer = new FileWriter("player.txt");
            writer.write("Health: " + health + "/" + maxHealth + "\n");
            writer.write("Arrows: " + arrows + "/" + MAX_ARROWS + "\n");
            writer.close();
        } catch (IOException e) {
            System.err.println("Error saving player data: " + e.getMessage());
        }
    }
    
    public void loadPlayerData() {
        try {
            File file = new File("player.txt");
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("Health:")) {
                        String[] parts = line.split(" ");
                        String[] hpParts = parts[1].split("/");
                        this.health = Integer.parseInt(hpParts[0]);
                        this.maxHealth = Integer.parseInt(hpParts[1]);
                    } else if (line.startsWith("Arrows:")) {
                        String[] parts = line.split(" ");
                        String[] arrowParts = parts[1].split("/");
                        this.arrows = Integer.parseInt(arrowParts[0]);
                    }
                }
                reader.close();
            }
        } catch (IOException e) {
            System.err.println("Error loading player data: " + e.getMessage());
        }
    }
    
    public int getArrows() { return arrows; }
    public int getMaxArrows() { return MAX_ARROWS; }
    
    public void addArrows(int amount) {
        this.arrows = Math.min(arrows + amount, MAX_ARROWS);
    }
}