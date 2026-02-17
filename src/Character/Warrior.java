/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Character;

/**
 *
 * @author User
 */
 public class Warrior extends PlayerCharacter{
    private static final int POWER_STRIKE_COST = 20;
    
    public Warrior(String name) {
        super(
            name,
            120,  // maxHealth - highest
            30,   // maxMana - lowest
            12,   // strength
            4,    // intelligence
            10,   // defense - highest
            6     // speed
        );
    }
    
    @Override
    public void attack(Character target) {
        int baseDamage = getStrength() + (getLevel() * 2);
        
        // Apply defense reduction if target is a PlayerCharacter
        int finalDamage = baseDamage;
        if (target instanceof PlayerCharacter) {
            PlayerCharacter playerTarget = (PlayerCharacter) target;
            finalDamage = Math.max(1, baseDamage - (playerTarget.getDefense() / 2));
        }
        
        System.out.println(getName() + " attacks " + target.getName() + 
                         " with their weapon for " + finalDamage + " damage!");
        target.takeDamage(finalDamage);
    }
    
    @Override
    public void useSpecialAbility(Character target) {
        if (!canUseAbility(POWER_STRIKE_COST)) {
            System.out.println(getName() + " doesn't have enough mana!");
            return;
        }
        
        useMana(POWER_STRIKE_COST);
        
        int baseDamage = (getStrength() * 2) + (getLevel() * 3);
        
        // Apply defense reduction if target is a PlayerCharacter
        int finalDamage = baseDamage;
        if (target instanceof PlayerCharacter) {
            PlayerCharacter playerTarget = (PlayerCharacter) target;
            finalDamage = Math.max(1, baseDamage - (playerTarget.getDefense() / 2));
        }
        
        System.out.println(getName() + " uses POWER STRIKE on " + 
                         target.getName() + " for " + finalDamage + " damage!");
        target.takeDamage(finalDamage);
    }
    
    @Override
    public String getSpecialAbilityName() {
        return "Power Strike";
    }
    
    @Override
    public int getSpecialAbilityCost() {
        return POWER_STRIKE_COST;
    }
    
    @Override
    protected void levelUp() {
        performLevelUp(
            15,  // HP increase
            5,   // Mana increase
            3,   // Strength increase
            1,   // Intelligence increase
            2,   // Defense increase
            0    // Speed increase
        );
    }
}
