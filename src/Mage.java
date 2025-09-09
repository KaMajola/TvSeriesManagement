/**
 * Mage class demonstrating advanced inheritance from Player
 * Shows specialized magic-based gameplay mechanics
 */
public class Mage extends Player {
    // Additional fields specific to mages
    private int mana;
    private int maxMana;
    private int intelligence;
    private String spellBook;
    private boolean hasStaff;
    private int spellPower;
    
    // Default constructor calling parent constructor
    public Mage() {
        super();
        this.mana = 100;
        this.maxMana = 100;
        this.intelligence = 20;
        this.spellBook = "Basic Spells";
        this.hasStaff = false;
        this.spellPower = 15;
    }
    
    // Parameterized constructor
    public Mage(int playerId, String playerName, int maxHealth, int intelligence, int maxMana, String spellBook) {
        super(playerId, playerName, maxHealth);
        this.mana = maxMana;
        this.maxMana = maxMana;
        this.intelligence = intelligence;
        this.spellBook = spellBook;
        this.hasStaff = false;
        this.spellPower = intelligence / 2;
    }
    
    // Copy constructor
    public Mage(Mage other) {
        super(other);
        this.mana = other.mana;
        this.maxMana = other.maxMana;
        this.intelligence = other.intelligence;
        this.spellBook = other.spellBook;
        this.hasStaff = other.hasStaff;
        this.spellPower = other.spellPower;
    }
    
    // Getter methods
    public int getMana() { return mana; }
    public int getMaxMana() { return maxMana; }
    public int getIntelligence() { return intelligence; }
    public String getSpellBook() { return spellBook; }
    public boolean hasStaff() { return hasStaff; }
    public int getSpellPower() { return spellPower; }
    
    // Setter methods with validation
    public void setMana(int mana) { 
        if (mana >= 0 && mana <= maxMana) {
            this.mana = mana; 
        }
    }
    
    public void setMaxMana(int maxMana) { 
        if (maxMana > 0) {
            this.maxMana = maxMana; 
        }
    }
    
    public void setIntelligence(int intelligence) { 
        if (intelligence >= 0) {
            this.intelligence = intelligence; 
            this.spellPower = intelligence / 2; // Update spell power
        }
    }
    
    public void setSpellBook(String spellBook) { 
        if (spellBook != null && !spellBook.trim().isEmpty()) {
            this.spellBook = spellBook; 
        }
    }
    
    public void setHasStaff(boolean hasStaff) { 
        this.hasStaff = hasStaff; 
    }
    
    // Mage-specific methods
    public int castSpell() {
        if (mana >= 20) {
            int spellDamage = spellPower + (int)(Math.random() * 15);
            if (hasStaff) {
                spellDamage += 10; // Staff bonus
            }
            mana -= 20;
            return spellDamage;
        }
        return 0; // No mana to cast
    }
    
    public void meditate() {
        if (mana < maxMana) {
            int manaRestored = Math.min(30, maxMana - mana);
            mana += manaRestored;
            System.out.println("Meditation restored " + manaRestored + " mana.");
        }
    }
    
    public void enchantWeapon() {
        if (mana >= 15 && hasItem("Magic Crystal")) {
            mana -= 15;
            removeFromInventory("Magic Crystal");
            addToInventory("Enchanted Weapon");
            System.out.println("Weapon enchanted with magic!");
        }
    }
    
    public boolean equipStaff() {
        if (hasItem("Magic Staff")) {
            hasStaff = true;
            removeFromInventory("Magic Staff");
            return true;
        }
        return false;
    }
    
    public void learnNewSpell(String spellName) {
        if (mana >= 10) {
            mana -= 10;
            addToInventory(spellName);
            System.out.println("Learned new spell: " + spellName);
        }
    }
    
    public int getTotalSpellPower() {
        return spellPower + (hasStaff ? 10 : 0) + (intelligence / 4);
    }
    
    public double getManaPercentage() {
        return (double) mana / maxMana * 100;
    }
    
    // Override takeDamage to include magic resistance
    @Override
    public void takeDamage(int damage) {
        if (damage > 0) {
            // Mages have magic resistance based on intelligence
            int magicResistance = intelligence / 5;
            int actualDamage = Math.max(1, damage - magicResistance);
            super.takeDamage(actualDamage);
            
            // Gain mana when taking damage (magic feedback)
            mana = Math.min(maxMana, mana + 5);
        }
    }
    
    // Override toString to include mage information
    @Override
    public String toString() {
        return super.toString() + String.format(" | Class: Mage | Mana: %d/%d | Int: %d | SpellBook: %s | Staff: %s | SpellPower: %d",
                mana, maxMana, intelligence, spellBook, hasStaff, spellPower);
    }
}
