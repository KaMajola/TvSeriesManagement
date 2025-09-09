/**
 * Warrior class demonstrating inheritance from Player
 * Shows advanced OOP concepts and extends base functionality
 */
public class Warrior extends Player {
    // Additional fields specific to warriors
    private int strength;
    private int defense;
    private String weapon;
    private boolean hasShield;
    private int ragePoints;
    
    // Default constructor calling parent constructor
    public Warrior() {
        super();
        this.strength = 15;
        this.defense = 10;
        this.weapon = "Sword";
        this.hasShield = false;
        this.ragePoints = 0;
    }
    
    // Parameterized constructor
    public Warrior(int playerId, String playerName, int maxHealth, int strength, int defense, String weapon) {
        super(playerId, playerName, maxHealth);
        this.strength = strength;
        this.defense = defense;
        this.weapon = weapon;
        this.hasShield = false;
        this.ragePoints = 0;
    }
    
    // Copy constructor
    public Warrior(Warrior other) {
        super(other);
        this.strength = other.strength;
        this.defense = other.defense;
        this.weapon = other.weapon;
        this.hasShield = other.hasShield;
        this.ragePoints = other.ragePoints;
    }
    
    // Getter methods
    public int getStrength() { return strength; }
    public int getDefense() { return defense; }
    public String getWeapon() { return weapon; }
    public boolean hasShield() { return hasShield; }
    public int getRagePoints() { return ragePoints; }
    
    // Setter methods with validation
    public void setStrength(int strength) { 
        if (strength >= 0) {
            this.strength = strength; 
        }
    }
    
    public void setDefense(int defense) { 
        if (defense >= 0) {
            this.defense = defense; 
        }
    }
    
    public void setWeapon(String weapon) { 
        if (weapon != null && !weapon.trim().isEmpty()) {
            this.weapon = weapon; 
        }
    }
    
    public void setHasShield(boolean hasShield) { 
        this.hasShield = hasShield; 
    }
    
    public void setRagePoints(int ragePoints) { 
        if (ragePoints >= 0 && ragePoints <= 100) {
            this.ragePoints = ragePoints; 
        }
    }
    
    // Override takeDamage to include defense
    @Override
    public void takeDamage(int damage) {
        if (damage > 0) {
            int actualDamage = Math.max(1, damage - defense);
            if (hasShield) {
                actualDamage = Math.max(1, actualDamage / 2);
            }
            super.takeDamage(actualDamage);
            
            // Gain rage points when taking damage
            ragePoints = Math.min(100, ragePoints + 5);
        }
    }
    
    // Warrior-specific methods
    public int attack() {
        int baseDamage = strength + (int)(Math.random() * 10);
        int rageBonus = ragePoints / 10;
        int totalDamage = baseDamage + rageBonus;
        
        // Consume some rage points
        ragePoints = Math.max(0, ragePoints - 10);
        
        return totalDamage;
    }
    
    public void berserkerRage() {
        if (ragePoints >= 50) {
            strength += 10;
            defense -= 5;
            ragePoints -= 50;
        }
    }
    
    public void shieldBlock() {
        if (hasShield) {
            defense += 5;
            ragePoints += 15;
        }
    }
    
    public boolean equipShield() {
        if (hasItem("Shield")) {
            hasShield = true;
            removeFromInventory("Shield");
            return true;
        }
        return false;
    }
    
    public boolean equipWeapon(String newWeapon) {
        if (hasItem(newWeapon)) {
            addToInventory(weapon); // Put old weapon back in inventory
            weapon = newWeapon;
            removeFromInventory(newWeapon);
            return true;
        }
        return false;
    }
    
    public int getTotalAttackPower() {
        return strength + (weapon.equals("Sword") ? 5 : weapon.equals("Axe") ? 8 : weapon.equals("Mace") ? 6 : 0);
    }
    
    public int getTotalDefense() {
        return defense + (hasShield ? 5 : 0);
    }
    
    // Override toString to include warrior information
    @Override
    public String toString() {
        return super.toString() + String.format(" | Class: Warrior | Str: %d | Def: %d | Weapon: %s | Shield: %s | Rage: %d",
                strength, defense, weapon, hasShield, ragePoints);
    }
}
