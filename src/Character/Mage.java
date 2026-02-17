/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Character;

/**
 *
 * @author User
 */
public class Mage extends PlayerCharacter{
    private static final int FIRE_BALL_COST = 25;
    
    public Mage(String name) {
        super(
            name,
            70,  // maxHealth
            100,   // maxMana
            3,   // strength
            15,    // intelligence
            4,   // defense
            8     // speed
        );
    }
    
    @Override
    public void attack(Character target) {
        int baseDamage = getIntelligence() + (getLevel() * 3);
        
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
        if (!canUseAbility(FIRE_BALL_COST)) {
            System.out.println(getName() + " doesn't have enough mana!");
            return;
        }
        
        useMana(FIRE_BALL_COST);
        
        int baseDamage = (getIntelligence() * 2) + (getLevel() * 3);
        
        // Apply defense reduction if target is a PlayerCharacter
        int finalDamage = baseDamage;
        if (target instanceof PlayerCharacter) {
            PlayerCharacter playerTarget = (PlayerCharacter) target;
            finalDamage = Math.max(1, baseDamage - (playerTarget.getDefense() / 2));
    }
        System.out.println(getName() + " uses FIRE BALL on " + 
                         target.getName() + " for " + finalDamage + " damage!");
        target.takeDamage(finalDamage);
    }
    
    @Override
    public String getSpecialAbilityName() {
        return "Fire Ball";
    }
    
    @Override
    public int getSpecialAbilityCost() {
        return FIRE_BALL_COST;
    }
    
    @Override
    protected void levelUp() {
        performLevelUp(
            8,  // HP increase
            15,   // Mana increase
            1,   // Strength increase
            4,   // Intelligence increase
            1,   // Defense increase
            0    // Speed increase
        );
    }
}
