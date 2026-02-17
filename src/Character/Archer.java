/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Character;

/**
 *
 * @author User
 */
public class Archer extends PlayerCharacter{
        private static final int PRECISE_SHOT_COST = 15;
    
    public Archer(String name) {
        super(
            name,
            90,  // maxHealth
            50,   // maxMana
            8,   // strength
            8,    // intelligence
            6,   // defense
            12     // speed
        );
    }
    
    @Override
    public void attack(Character target) {
        int baseDamage = ((getStrength() / 5) + getSpeed()) + (getLevel() * 2);
        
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
        if (!canUseAbility(PRECISE_SHOT_COST)) {
            System.out.println(getName() + " doesn't have enough mana!");
            return;
        }
        
        useMana(PRECISE_SHOT_COST);
        
        int baseDamage = ((getStrength() + getSpeed()) * 2) + (getLevel() * 2);
        
        // Apply defense reduction if target is a PlayerCharacter
        int finalDamage = baseDamage;
        if (target instanceof PlayerCharacter) {
            PlayerCharacter playerTarget = (PlayerCharacter) target;
            finalDamage = Math.max(1, baseDamage - (playerTarget.getDefense() / 2));
    }
        System.out.println(getName() + " uses PRECISE SHOT on " + 
                         target.getName() + " for " + finalDamage + " damage!");
        target.takeDamage(finalDamage);
    }
    
    @Override
    public String getSpecialAbilityName() {
        return "Precise Shot";
    }
    
    @Override
    public int getSpecialAbilityCost() {
        return PRECISE_SHOT_COST;
    }
    
    @Override
    protected void levelUp() {
        performLevelUp(
            10,  // HP increase
            8,   // Mana increase
            2,   // Strength increase
            2,   // Intelligence increase
            1,   // Defense increase
            1    // Speed increase
        );
    }
}
