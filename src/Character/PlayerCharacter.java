/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Character;

/**
 *
 * @author User
 */
public abstract class PlayerCharacter extends Character {
    int mana;
    int maxMana;
    int experience;
    int strength;
    int intelligence;
    int defense;
    int speed;
    
    public PlayerCharacter(String name, int maxHealth, int maxMana, int strength, int intelligence, int defense, int speed) {
        super(name, maxHealth, 1);
        this.maxMana = maxMana;
        this.mana = maxMana;
        this.experience = 0;
        this.strength = strength;
        this.intelligence = intelligence;
        this.defense = defense;
        this.speed = speed;
    }
    
    public abstract void useSpecialAbility(Character target);
    
    public abstract String getSpecialAbilityName();
    
    public abstract int getSpecialAbilityCost();
    
    public void gainExperience(int exp) {
        experience += exp;
        System.out.println(getName() + " gained " + exp + " experience!");
        while (checkLevelUp()) {
            levelUp();
        }
    }
    
    boolean checkLevelUp() {
        int expNeeded = 100 * getLevel();
        return experience >= expNeeded;
        
    }
    
    protected abstract void levelUp();
    
    protected void performLevelUp(int hpIncrease, int manaIncrease, int strIncrease, int intIncrease,int defIncrease, int speedIncrease) {
        int expNeeded = 100 * getLevel();
        experience -= expNeeded;
        setLevel(getLevel() + 1);
        
        setMaxHealth(getMaxHealth() + hpIncrease);
        maxMana += manaIncrease;
        strength += strIncrease;
        intelligence += intIncrease;
        defense += defIncrease;
        speed += speedIncrease;
        
        setHealth(getMaxHealth());
        mana = maxMana;
        
        System.out.println("\n*** LEVEL UP! ***");
        System.out.println(getName() + " reached level " + getLevel() + "!");
        System.out.println("Stats increased!");
    }
    
    public boolean canUseAbility(int manaCost) {
        return mana >= manaCost;
    }
    
    public void useMana(int amount) {
        mana -= amount;
        if (mana < 0) {
            mana = 0;
        }
    }
    
    public void restoreMana(int amount) {
        mana += amount;
        if (mana > maxMana) {
            mana = maxMana;
        }
    }
    
    @Override
    public void displayStats() {
        super.displayStats();
        System.out.println("Mana: " + mana + "/" + maxMana);
        System.out.println("Experience: " + experience + "/" + (100 * getLevel()));
        System.out.println("Strength: " + strength);
        System.out.println("Intelligence: " + intelligence);
        System.out.println("Defense: " + defense);
        System.out.println("Speed: " + speed);
    }
    
    // Getters
        public int getMana() {
        return mana;
    }
    
    public int getMaxMana() {
        return maxMana;
    }
    
    public int getExperience() {
        return experience;
    }
    
    public int getStrength() {
        return strength;
    }
    
    public int getIntelligence() {
        return intelligence;
    }
    
    public int getDefense() {
        return defense;
    }
    
    public int getSpeed() {
        return speed;
    }
    
    // Setters
    public void setMana(int mana) {
        this.mana = mana;
        if (this.mana > maxMana) {
            this.mana = maxMana;
        }
    }
    
    public void setMaxMana(int maxMana) {
        this.maxMana = maxMana;
    }
    
    public void setExperience(int experience) {
        this.experience = experience;
    }
    
    protected void setStrength(int strength) {
        this.strength = strength;
    }
    
    protected void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }
    
    protected void setDefense(int defense) {
        this.defense = defense;
    }
    
    protected void setSpeed(int speed) {
        this.speed = speed;
    }
}
