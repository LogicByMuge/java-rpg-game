/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Character;

/**
 *
 * @author User
 */
abstract class Character {
    String name;
    int health;
    int maxHealth;
    int level;
    boolean isAlive;
    
    public Character(String name, int maxHealth, int level) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.level = level;
    }
    
    public abstract void attack(Character target);
    
    void takeDamage (int damage) {
        health -= damage;
        if (health < 0) {
            health = 0;
        }
        if (health == 0) {
            System.out.println(name + " has been defeated!");
        }
    }
    
    void heal(int amount) {
        health += amount;
        if (health > maxHealth) {
            health = maxHealth;
        }
        System.out.println(name + " healed for " + amount + " HP!");
    }
    
    boolean isAlive() {
        return health > 0;
    }
    
    void displayStats() {
        System.out.println("=== " + name + " ===");
        System.out.println("Level: " + level);
        System.out.println("Health: " + health + "/" + maxHealth);
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public int getHealth() {
        return health;
    }
    
    public int getMaxHealth() {
        return maxHealth;
    }
    
    public int getLevel() {
        return level;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    public void setHealth(int health) {
        this.health = health;
        if (this.health > maxHealth) {
            this.health = maxHealth;
        }
    }
    
    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }
    
    protected void setLevel(int level) {
        this.level = level;
    }
}
