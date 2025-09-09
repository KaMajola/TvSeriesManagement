/**
 * Archer class demonstrating advanced inheritance from Player
 * Shows specialized ranged combat and precision mechanics
 */
public class Archer extends Player {
    // Additional fields specific to archers
    private int accuracy;
    private int dexterity;
    private String bow;
    private int arrows;
    private int maxArrows;
    private boolean hasQuiver;
    private int criticalChance;
    
    // Default constructor calling parent constructor
    public Archer() {
        super();
        this.accuracy = 15;
        this.dexterity = 18;
        this.bow = "Basic Bow";
        this.arrows = 20;
        this.maxArrows = 20;
        this.hasQuiver = false;
        this.criticalChance = 10;
    }
    
    // Parameterized constructor
    public Archer(int playerId, String playerName, int maxHealth, int accuracy, int dexterity, String bow) {
        super(playerId, playerName, maxHealth);
        this.accuracy = accuracy;
        this.dexterity = dexterity;
        this.bow = bow;
        this.arrows = 20;
        this.maxArrows = 20;
        this.hasQuiver = false;
        this.criticalChance = dexterity / 2;
    }
    
    // Copy constructor
    public Archer(Archer other) {
        super(other);
        this.accuracy = other.accuracy;
        this.dexterity = other.dexterity;
        this.bow = other.bow;
        this.arrows = other.arrows;
        this.maxArrows = other.maxArrows;
        this.hasQuiver = other.hasQuiver;
        this.criticalChance = other.criticalChance;
    }
    
    // Getter methods
    public int getAccuracy() { return accuracy; }
    public int getDexterity() { return dexterity; }
    public String getBow() { return bow; }
    public int getArrows() { return arrows; }
    public int getMaxArrows() { return maxArrows; }
    public boolean hasQuiver() { return hasQuiver; }
    public int getCriticalChance() { return criticalChance; }
    
    // Setter methods with validation
    public void setAccuracy(int accuracy) { 
        if (accuracy >= 0) {
            this.accuracy = accuracy; 
        }
    }
    
    public void setDexterity(int dexterity) { 
        if (dexterity >= 0) {
            this.dexterity = dexterity; 
            this.criticalChance = dexterity / 2; // Update critical chance
        }
    }
    
    public void setBow(String bow) { 
        if (bow != null && !bow.trim().isEmpty()) {
            this.bow = bow; 
        }
    }
    
    public void setArrows(int arrows) { 
        if (arrows >= 0 && arrows <= maxArrows) {
            this.arrows = arrows; 
        }
    }
    
    public void setMaxArrows(int maxArrows) { 
        if (maxArrows > 0) {
            this.maxArrows = maxArrows; 
        }
    }
    
    public void setHasQuiver(boolean hasQuiver) { 
        this.hasQuiver = hasQuiver; 
    }
    
    // Archer-specific methods
    public int shootArrow() {
        if (arrows > 0) {
            arrows--;
            int baseDamage = accuracy + (int)(Math.random() * 12);
            
            // Check for critical hit
            if ((int)(Math.random() * 100) < criticalChance) {
                baseDamage *= 2;
                System.out.println("Critical hit!");
            }
            
            return baseDamage;
        }
        return 0; // No arrows
    }
    
    public void craftArrows() {
        if (hasItem("Wood") && hasItem("Feather")) {
            removeFromInventory("Wood");
            removeFromInventory("Feather");
            int craftedArrows = Math.min(10, maxArrows - arrows);
            arrows += craftedArrows;
            System.out.println("Crafted " + craftedArrows + " arrows!");
        }
    }
    
    public void aimShot() {
        if (arrows > 0) {
            accuracy += 5; // Temporary accuracy boost
            System.out.println("Aiming for precision shot...");
        }
    }
    
    public boolean equipQuiver() {
        if (hasItem("Quiver")) {
            hasQuiver = true;
            maxArrows += 10; // Quiver increases arrow capacity
            removeFromInventory("Quiver");
            return true;
        }
        return false;
    }
    
    public boolean equipBow(String newBow) {
        if (hasItem(newBow)) {
            addToInventory(bow); // Put old bow back in inventory
            bow = newBow;
            removeFromInventory(newBow);
            return true;
        }
        return false;
    }
    
    public void multiShot() {
        if (arrows >= 3) {
            arrows -= 3;
            System.out.println("Multi-shot fired! 3 arrows used.");
        }
    }
    
    public int getTotalAccuracy() {
        return accuracy + (hasQuiver ? 5 : 0) + (dexterity / 3);
    }
    
    public double getArrowPercentage() {
        return (double) arrows / maxArrows * 100;
    }
    
    // Override takeDamage to include dodge chance
    @Override
    public void takeDamage(int damage) {
        if (damage > 0) {
            // Archers have dodge chance based on dexterity
            int dodgeChance = dexterity / 4;
            if ((int)(Math.random() * 100) < dodgeChance) {
                System.out.println("Dodged the attack!");
                return; // No damage taken
            }
            super.takeDamage(damage);
        }
    }
    
    // Override toString to include archer information
    @Override
    public String toString() {
        return super.toString() + String.format(" | Class: Archer | Accuracy: %d | Dex: %d | Bow: %s | Arrows: %d/%d | Quiver: %s | Crit: %d%%",
                accuracy, dexterity, bow, arrows, maxArrows, hasQuiver, criticalChance);
    }
}
