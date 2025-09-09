/**
 * Base Player class for the Adventure Game
 * Demonstrates information hiding, encapsulation, and OOP principles
 */
public class Player {
    // Private fields demonstrating information hiding
    private String playerName;
    private int playerId;
    private int health;
    private int maxHealth;
    private int level;
    private int experience;
    private int gold;
    private String[] inventory;
    private int inventorySize;
    private boolean isAlive;
    private String currentLocation;
    
    // Default constructor
    public Player() {
        this.playerName = "Unknown";
        this.playerId = 0;
        this.health = 100;
        this.maxHealth = 100;
        this.level = 1;
        this.experience = 0;
        this.gold = 0;
        this.inventory = new String[10];
        this.inventorySize = 0;
        this.isAlive = true;
        this.currentLocation = "Starting Village";
    }
    
    // Parameterized constructor
    public Player(int playerId, String playerName, int maxHealth) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.health = maxHealth;
        this.maxHealth = maxHealth;
        this.level = 1;
        this.experience = 0;
        this.gold = 0;
        this.inventory = new String[10];
        this.inventorySize = 0;
        this.isAlive = true;
        this.currentLocation = "Starting Village";
    }
    
    // Copy constructor
    public Player(Player other) {
        this.playerId = other.playerId;
        this.playerName = other.playerName;
        this.health = other.health;
        this.maxHealth = other.maxHealth;
        this.level = other.level;
        this.experience = other.experience;
        this.gold = other.gold;
        this.inventory = new String[other.inventory.length];
        for (int i = 0; i < other.inventorySize; i++) {
            this.inventory[i] = other.inventory[i];
        }
        this.inventorySize = other.inventorySize;
        this.isAlive = other.isAlive;
        this.currentLocation = other.currentLocation;
    }
    
    // Getter methods (information hiding)
    public String getPlayerName() { return playerName; }
    public int getPlayerId() { return playerId; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getLevel() { return level; }
    public int getExperience() { return experience; }
    public int getGold() { return gold; }
    public String[] getInventory() { return inventory.clone(); }
    public int getInventorySize() { return inventorySize; }
    public boolean isAlive() { return isAlive; }
    public String getCurrentLocation() { return currentLocation; }
    
    // Setter methods with validation
    public void setPlayerName(String playerName) { 
        if (playerName != null && !playerName.trim().isEmpty()) {
            this.playerName = playerName; 
        }
    }
    
    public void setPlayerId(int playerId) { 
        if (playerId > 0) {
            this.playerId = playerId; 
        }
    }
    
    public void setHealth(int health) { 
        if (health >= 0 && health <= maxHealth) {
            this.health = health; 
        }
    }
    
    public void setMaxHealth(int maxHealth) { 
        if (maxHealth > 0) {
            this.maxHealth = maxHealth; 
        }
    }
    
    public void setLevel(int level) { 
        if (level >= 1 && level <= 100) {
            this.level = level; 
        }
    }
    
    public void setExperience(int experience) { 
        if (experience >= 0) {
            this.experience = experience; 
        }
    }
    
    public void setGold(int gold) { 
        if (gold >= 0) {
            this.gold = gold; 
        }
    }
    
    public void setCurrentLocation(String currentLocation) { 
        if (currentLocation != null && !currentLocation.trim().isEmpty()) {
            this.currentLocation = currentLocation; 
        }
    }
    
    // Game action methods
    public void takeDamage(int damage) {
        if (damage > 0) {
            health = Math.max(0, health - damage);
            if (health == 0) {
                isAlive = false;
            }
        }
    }
    
    public void heal(int healAmount) {
        if (healAmount > 0) {
            health = Math.min(maxHealth, health + healAmount);
        }
    }
    
    public void gainExperience(int exp) {
        if (exp > 0) {
            experience += exp;
            checkLevelUp();
        }
    }
    
    public void addGold(int goldAmount) {
        if (goldAmount > 0) {
            gold += goldAmount;
        }
    }
    
    public boolean spendGold(int goldAmount) {
        if (goldAmount > 0 && gold >= goldAmount) {
            gold -= goldAmount;
            return true;
        }
        return false;
    }
    
    public boolean addToInventory(String item) {
        if (item != null && !item.trim().isEmpty() && inventorySize < inventory.length) {
            inventory[inventorySize] = item;
            inventorySize++;
            return true;
        }
        return false;
    }
    
    public boolean removeFromInventory(String item) {
        for (int i = 0; i < inventorySize; i++) {
            if (inventory[i] != null && inventory[i].equals(item)) {
                // Shift items to fill gap
                for (int j = i; j < inventorySize - 1; j++) {
                    inventory[j] = inventory[j + 1];
                }
                inventory[inventorySize - 1] = null;
                inventorySize--;
                return true;
            }
        }
        return false;
    }
    
    public boolean hasItem(String item) {
        for (int i = 0; i < inventorySize; i++) {
            if (inventory[i] != null && inventory[i].equals(item)) {
                return true;
            }
        }
        return false;
    }
    
    private void checkLevelUp() {
        int requiredExp = level * 100;
        if (experience >= requiredExp) {
            level++;
            maxHealth += 20;
            health = maxHealth; // Full heal on level up
            experience -= requiredExp;
        }
    }
    
    public double getHealthPercentage() {
        return (double) health / maxHealth * 100;
    }
    
    public boolean isInventoryFull() {
        return inventorySize >= inventory.length;
    }
    
    public String getInventoryAsString() {
        if (inventorySize == 0) {
            return "Empty";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < inventorySize; i++) {
            if (inventory[i] != null) {
                sb.append(inventory[i]);
                if (i < inventorySize - 1) {
                    sb.append(", ");
                }
            }
        }
        return sb.toString();
    }
    
    // Override toString method for display
    @Override
    public String toString() {
        return String.format("ID: %d | %s | Level: %d | Health: %d/%d | Exp: %d | Gold: %d | Location: %s | Alive: %s",
                playerId, playerName, level, health, maxHealth, experience, gold, currentLocation, isAlive);
    }
    
    // Override equals method for comparison
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Player player = (Player) obj;
        return playerId == player.playerId;
    }
    
    // Override hashCode method
    @Override
    public int hashCode() {
        return Integer.hashCode(playerId);
    }
}
