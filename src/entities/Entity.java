package entities;

public abstract class Entity {
    protected int x;
    protected int y;
    protected int health;
    protected int maxHealth;
    protected boolean isAlive;
    
    public Entity(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
        this.maxHealth = health;
        this.isAlive = true;
    }
    
    public abstract void takeDamage(int damage);
    public abstract int attack();
    
    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
    
    public boolean isAlive() {
        return isAlive;
    }
    
    public void heal(int amount) {
        this.health = Math.min(health + amount, maxHealth);
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void setHealth(int health) {
        this.health = health;
        if (this.health <= 0) {
            this.health = 0;
            this.isAlive = false;
        }
    }
}