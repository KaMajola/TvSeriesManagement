import java.util.Scanner;

/**
 * Main Adventure Game Application
 * Demonstrates console application with report generation
 * Uses arrays, loops, inheritance, constructors, and information hiding
 */
public class AdventureGame {
    private final GameManager gameManager;
    private final Scanner scanner;
    
    // Constructor
    public AdventureGame() {
        this.gameManager = new GameManager();
        this.scanner = new Scanner(System.in);
    }
    
    // Main method
    public static void main(String[] args) {
        AdventureGame game = new AdventureGame();
        game.run();
    }
    
    // Main game loop
    public void run() {
        try (scanner) {
            System.out.println("=".repeat(60));
            System.out.println("    WELCOME TO THE EPIC ADVENTURE GAME!");
            System.out.println("=".repeat(60));
            System.out.println("Embark on an exciting journey through mystical lands!");
            System.out.println("Battle monsters, collect treasures, and become a legend!");
            
            // Initialize with sample players
            initializeSamplePlayers();
            
            boolean running = true;
            while (running) {
                displayMainMenu();
                int choice = getMenuChoice();
                
                switch (choice) {
                    case 1 -> createNewPlayer();
                    case 2 -> selectPlayer();
                    case 3 -> displayAllPlayers();
                    case 4 -> displayPlayerDetails();
                    case 5 -> playGame();
                    case 6 -> displayGameStatistics();
                    case 7 -> displayHighScores();
                    case 8 -> displayLocations();
                    case 9 -> displayItems();
                    case 10 -> managePlayer();
                    case 11 -> displayAdvancedStatistics();
                    case 12 -> displayTopPerformers();
                    case 13 -> displayPlayersByClass();
                    case 14 -> displaySortedPlayers();
                    case 0 -> {
                        running = false;
                        System.out.println("Thank you for playing Adventure Game!");
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }

                if (running) {
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                }
            }
        }
    }
    
    // Display main menu
    private void displayMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           ADVENTURE GAME MENU");
        System.out.println("=".repeat(50));
        System.out.println("1. Create New Player");
        System.out.println("2. Select Player");
        System.out.println("3. Display All Players");
        System.out.println("4. Display Player Details");
        System.out.println("5. Play Game");
        System.out.println("6. Game Statistics");
        System.out.println("7. High Scores");
        System.out.println("8. Available Locations");
        System.out.println("9. Available Items");
        System.out.println("10. Manage Player");
        System.out.println("11. Advanced Statistics");
        System.out.println("12. Top Performers");
        System.out.println("13. Players by Class");
        System.out.println("14. Sort Players");
        System.out.println("0. Exit Game");
        System.out.println("=".repeat(50));
        System.out.print("Enter your choice: ");
    }
    
    // Get menu choice from user
    private int getMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    // Initialize with sample players
    private void initializeSamplePlayers() {
        System.out.println("Initializing game with sample players...");
        
        // Create regular players
        Player player1 = new Player(1, "Hero", 120);
        player1.setLevel(3);
        player1.setExperience(250);
        player1.setGold(150);
        player1.addToInventory("Health Potion");
        player1.addToInventory("Magic Ring");
        player1.setCurrentLocation("Dark Forest");
        gameManager.addPlayer(player1);
        
        Player player2 = new Player(2, "Mage", 100);
        player2.setLevel(2);
        player2.setExperience(180);
        player2.setGold(200);
        player2.addToInventory("Magic Sword");
        player2.addToInventory("Healing Herb");
        player2.setCurrentLocation("Mountain Cave");
        gameManager.addPlayer(player2);
        
        // Create warrior players
        Warrior warrior1 = new Warrior(3, "Dragon Slayer", 150, 20, 15, "Dragon Slayer Sword");
        warrior1.setLevel(5);
        warrior1.setExperience(500);
        warrior1.setGold(300);
        warrior1.addToInventory("Shield");
        warrior1.addToInventory("Dragon Scale");
        warrior1.equipShield();
        warrior1.setCurrentLocation("Dragon's Lair");
        gameManager.addPlayer(warrior1);
        
        Warrior warrior2 = new Warrior(4, "Berserker", 130, 25, 8, "Battle Axe");
        warrior2.setLevel(4);
        warrior2.setExperience(400);
        warrior2.setGold(250);
        warrior2.addToInventory("Health Potion");
        warrior2.addToInventory("Crystal Gem");
        warrior2.setCurrentLocation("Ancient Ruins");
        gameManager.addPlayer(warrior2);
        
        // Create mage players
        Mage mage1 = new Mage(5, "Archmage", 90, 25, 120, "Advanced Spells");
        mage1.setLevel(6);
        mage1.setExperience(600);
        mage1.setGold(400);
        mage1.addToInventory("Magic Staff");
        mage1.addToInventory("Magic Crystal");
        mage1.addToInventory("Fireball Spell");
        mage1.equipStaff();
        mage1.setCurrentLocation("Crystal Lake");
        gameManager.addPlayer(mage1);
        
        Mage mage2 = new Mage(6, "Elementalist", 85, 22, 100, "Elemental Magic");
        mage2.setLevel(4);
        mage2.setExperience(350);
        mage2.setGold(200);
        mage2.addToInventory("Ice Bolt Spell");
        mage2.addToInventory("Lightning Spell");
        mage2.setCurrentLocation("Shadow Realm");
        gameManager.addPlayer(mage2);
        
        // Create archer players
        Archer archer1 = new Archer(7, "Elven Ranger", 110, 18, 20, "Elven Longbow");
        archer1.setLevel(5);
        archer1.setExperience(450);
        archer1.setGold(300);
        archer1.addToInventory("Quiver");
        archer1.addToInventory("Elven Arrows");
        archer1.addToInventory("Wood");
        archer1.equipQuiver();
        archer1.setCurrentLocation("Dark Forest");
        gameManager.addPlayer(archer1);
        
        Archer archer2 = new Archer(8, "Crossbow Master", 100, 16, 18, "Heavy Crossbow");
        archer2.setLevel(3);
        archer2.setExperience(280);
        archer2.setGold(180);
        archer2.addToInventory("Feather");
        archer2.addToInventory("Health Potion");
        archer2.setCurrentLocation("Mountain Cave");
        gameManager.addPlayer(archer2);
        
        // Add some high scores
        gameManager.addHighScore(1500);
        gameManager.addHighScore(1200);
        gameManager.addHighScore(980);
        gameManager.addHighScore(750);
        gameManager.addHighScore(600);
        
        System.out.println("Sample players loaded successfully!");
    }
    
    // Create new player
    private void createNewPlayer() {
        System.out.println("\n--- CREATE NEW PLAYER ---");
        
        try {
            System.out.print("Enter Player ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter Player Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter Starting Health: ");
            int health = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Choose Player Class (1=Regular, 2=Warrior, 3=Mage, 4=Archer): ");
            int classChoice = Integer.parseInt(scanner.nextLine());
            
            Player newPlayer;
            switch (classChoice) {
                case 2 -> {
                    System.out.print("Enter Strength: ");
                    int strength = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Defense: ");
                    int defense = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Starting Weapon: ");
                    String weapon = scanner.nextLine();
                    newPlayer = new Warrior(id, name, health, strength, defense, weapon);
                }
                case 3 -> {
                    System.out.print("Enter Intelligence: ");
                    int intelligence = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Max Mana: ");
                    int maxMana = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Spell Book: ");
                    String spellBook = scanner.nextLine();
                    newPlayer = new Mage(id, name, health, intelligence, maxMana, spellBook);
                }
                case 4 -> {
                    System.out.print("Enter Accuracy: ");
                    int accuracy = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Dexterity: ");
                    int dexterity = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Starting Bow: ");
                    String bow = scanner.nextLine();
                    newPlayer = new Archer(id, name, health, accuracy, dexterity, bow);
                }
                default -> newPlayer = new Player(id, name, health);
            }
            
            if (gameManager.addPlayer(newPlayer)) {
                System.out.println("Player created successfully!");
                System.out.println(newPlayer.toString());
            } else {
                System.out.println("Failed to create player. Player ID might already exist.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter valid numbers.");
        }
    }
    
    // Select player for game
    private void selectPlayer() {
        System.out.println("\n--- SELECT PLAYER ---");
        System.out.print("Enter Player ID: ");
        
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Player player = gameManager.searchPlayer(id);
            
            if (player != null) {
                System.out.println("Player selected:");
                System.out.println(player.toString());
                
                if (gameManager.startGame(id)) {
                    System.out.println("Game started for player: " + player.getPlayerName());
                } else {
                    System.out.println("Failed to start game. Player might be dead.");
                }
            } else {
                System.out.println("Player not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
    
    // Display all players
    private void displayAllPlayers() {
        System.out.println("\n--- ALL PLAYERS REPORT ---");
        Player[] allPlayers = gameManager.getAlivePlayers();
        
        if (allPlayers.length == 0) {
            System.out.println("No alive players found.");
            return;
        }
        
        System.out.println("Total Alive Players: " + allPlayers.length);
        System.out.println("-".repeat(120));
        System.out.printf("%-5s %-15s %-8s %-8s %-8s %-8s %-8s %-20s %-8s%n", 
                         "ID", "Name", "Level", "Health", "Max HP", "Exp", "Gold", "Location", "Class");
        System.out.println("-".repeat(120));
        
        for (Player player : allPlayers) {
            String className = (player instanceof Warrior) ? "Warrior" : "Regular";
            System.out.printf("%-5d %-15s %-8d %-8d %-8d %-8d %-8d %-20s %-8s%n",
                             player.getPlayerId(), 
                             player.getPlayerName(),
                             player.getLevel(),
                             player.getHealth(),
                             player.getMaxHealth(),
                             player.getExperience(),
                             player.getGold(),
                             player.getCurrentLocation(),
                             className);
        }
        System.out.println("-".repeat(120));
    }
    
    // Display player details
    private void displayPlayerDetails() {
        System.out.println("\n--- PLAYER DETAILS ---");
        System.out.print("Enter Player ID: ");
        
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Player player = gameManager.searchPlayer(id);
            
            if (player != null) {
                System.out.println("\n" + "=".repeat(60));
                System.out.println("PLAYER DETAILS");
                System.out.println("=".repeat(60));
                System.out.println(player.toString());
                
                if (player instanceof Warrior) {
                    Warrior warrior = (Warrior) player;
                    System.out.println("Warrior Stats:");
                    System.out.println("  Strength: " + warrior.getStrength());
                    System.out.println("  Defense: " + warrior.getDefense());
                    System.out.println("  Weapon: " + warrior.getWeapon());
                    System.out.println("  Has Shield: " + warrior.hasShield());
                    System.out.println("  Rage Points: " + warrior.getRagePoints());
                    System.out.println("  Total Attack Power: " + warrior.getTotalAttackPower());
                    System.out.println("  Total Defense: " + warrior.getTotalDefense());
                } else if (player instanceof Mage) {
                    Mage mage = (Mage) player;
                    System.out.println("Mage Stats:");
                    System.out.println("  Mana: " + mage.getMana() + "/" + mage.getMaxMana());
                    System.out.println("  Intelligence: " + mage.getIntelligence());
                    System.out.println("  Spell Book: " + mage.getSpellBook());
                    System.out.println("  Has Staff: " + mage.hasStaff());
                    System.out.println("  Spell Power: " + mage.getSpellPower());
                    System.out.println("  Total Spell Power: " + mage.getTotalSpellPower());
                    System.out.println("  Mana Percentage: " + String.format("%.1f%%", mage.getManaPercentage()));
                } else if (player instanceof Archer) {
                    Archer archer = (Archer) player;
                    System.out.println("Archer Stats:");
                    System.out.println("  Accuracy: " + archer.getAccuracy());
                    System.out.println("  Dexterity: " + archer.getDexterity());
                    System.out.println("  Bow: " + archer.getBow());
                    System.out.println("  Arrows: " + archer.getArrows() + "/" + archer.getMaxArrows());
                    System.out.println("  Has Quiver: " + archer.hasQuiver());
                    System.out.println("  Critical Chance: " + archer.getCriticalChance() + "%");
                    System.out.println("  Total Accuracy: " + archer.getTotalAccuracy());
                    System.out.println("  Arrow Percentage: " + String.format("%.1f%%", archer.getArrowPercentage()));
                }
                
                System.out.println("Inventory: " + player.getInventoryAsString());
                System.out.println("Health Percentage: " + String.format("%.1f%%", player.getHealthPercentage()));
                System.out.println("=".repeat(60));
            } else {
                System.out.println("Player not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
    
    // Play game
    private void playGame() {
        if (!gameManager.isGameActive()) {
            System.out.println("No active game. Please select a player first.");
            return;
        }
        
        Player currentPlayer = gameManager.searchPlayer(gameManager.getCurrentPlayerId());
        if (currentPlayer == null) {
            System.out.println("Current player not found.");
            return;
        }
        
        System.out.println("\n--- PLAYING GAME ---");
        System.out.println("Current Player: " + currentPlayer.getPlayerName());
        System.out.println("Location: " + currentPlayer.getCurrentLocation());
        
        boolean playing = true;
        while (playing && currentPlayer.isAlive()) {
            displayGameMenu();
            int choice = getMenuChoice();
            
            switch (choice) {
                case 1:
                    exploreLocation(currentPlayer);
                    break;
                case 2:
                    battleMonster(currentPlayer);
                    break;
                case 3:
                    useItem(currentPlayer);
                    break;
                case 4:
                    moveToLocation(currentPlayer);
                    break;
                case 5:
                    rest(currentPlayer);
                    break;
                case 6:
                    if (currentPlayer instanceof Warrior) {
                        warriorActions((Warrior) currentPlayer);
                    } else if (currentPlayer instanceof Mage) {
                        mageActions((Mage) currentPlayer);
                    } else if (currentPlayer instanceof Archer) {
                        archerActions((Archer) currentPlayer);
                    } else {
                        System.out.println("Class-specific actions only available for specialized classes.");
                    }
                    break;
                case 0:
                    playing = false;
                    gameManager.endGame();
                    System.out.println("Game ended.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            if (playing && currentPlayer.isAlive()) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        if (!currentPlayer.isAlive()) {
            System.out.println("Game Over! " + currentPlayer.getPlayerName() + " has died!");
            gameManager.endGame();
        }
    }
    
    // Display game menu
    private void displayGameMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("GAME ACTIONS");
        System.out.println("-".repeat(40));
        System.out.println("1. Explore Location");
        System.out.println("2. Battle Monster");
        System.out.println("3. Use Item");
        System.out.println("4. Move to Location");
        System.out.println("5. Rest");
        System.out.println("6. Class Actions (Class-specific)");
        System.out.println("0. End Game");
        System.out.println("-".repeat(40));
        System.out.print("Enter your choice: ");
    }
    
    // Explore location
    private void exploreLocation(Player player) {
        System.out.println("\n--- EXPLORING " + player.getCurrentLocation().toUpperCase() + " ---");
        
        // Random chance to find items or gold
        int random = (int)(Math.random() * 100);
        
        if (random < 30) {
            // Found gold
            int goldFound = (int)(Math.random() * 50) + 10;
            player.addGold(goldFound);
            gameManager.addTotalGoldEarned(goldFound);
            System.out.println("You found " + goldFound + " gold coins!");
        } else if (random < 60) {
            // Found item
            String[] randomItems = gameManager.getRandomItems(1);
            if (randomItems.length > 0 && !player.isInventoryFull()) {
                player.addToInventory(randomItems[0]);
                System.out.println("You found a " + randomItems[0] + "!");
            } else {
                System.out.println("You found nothing of interest.");
            }
        } else {
            System.out.println("You explored the area but found nothing.");
        }
        
        // Gain experience
        int expGained = (int)(Math.random() * 20) + 5;
        player.gainExperience(expGained);
        System.out.println("You gained " + expGained + " experience points!");
    }
    
    // Battle monster
    private void battleMonster(Player player) {
        System.out.println("\n--- BATTLE ENCOUNTER ---");
        
        int monsterHealth = (int)(Math.random() * 50) + 20;
        int monsterAttack = (int)(Math.random() * 15) + 5;
        
        System.out.println("A wild monster appears! Health: " + monsterHealth + ", Attack: " + monsterAttack);
        
        while (monsterHealth > 0 && player.isAlive()) {
            System.out.println("\nYour turn:");
            System.out.println("1. Attack");
            System.out.println("2. Defend");
            System.out.print("Choose action: ");
            
            int action = getMenuChoice();
            
            if (action == 1) {
                int damage;
                if (player instanceof Warrior) {
                    damage = ((Warrior) player).attack();
                } else if (player instanceof Mage) {
                    damage = ((Mage) player).castSpell();
                } else if (player instanceof Archer) {
                    damage = ((Archer) player).shootArrow();
                } else {
                    damage = (int)(Math.random() * 20) + 5;
                }
                
                monsterHealth -= damage;
                System.out.println("You dealt " + damage + " damage to the monster!");
                
                if (monsterHealth <= 0) {
                    System.out.println("Monster defeated!");
                    int expGained = (int)(Math.random() * 30) + 20;
                    int goldGained = (int)(Math.random() * 25) + 10;
                    player.gainExperience(expGained);
                    player.addGold(goldGained);
                    gameManager.addTotalGoldEarned(goldGained);
                    gameManager.addMonsterDefeated();
                    System.out.println("You gained " + expGained + " experience and " + goldGained + " gold!");
                    break;
                }
            } else if (action == 2) {
                System.out.println("You defend, reducing incoming damage!");
                monsterAttack = Math.max(1, monsterAttack / 2);
            }
            
            // Monster's turn
            if (monsterHealth > 0) {
                System.out.println("\nMonster's turn:");
                player.takeDamage(monsterAttack);
                System.out.println("Monster attacks for " + monsterAttack + " damage!");
                System.out.println("Your health: " + player.getHealth() + "/" + player.getMaxHealth());
            }
        }
    }
    
    // Use item
    private void useItem(Player player) {
        System.out.println("\n--- USE ITEM ---");
        System.out.println("Your inventory: " + player.getInventoryAsString());
        
        if (player.getInventorySize() == 0) {
            System.out.println("Your inventory is empty!");
            return;
        }
        
        System.out.print("Enter item name to use: ");
        String itemName = scanner.nextLine();
        
        if (player.hasItem(itemName)) {
            if (itemName.equals("Health Potion")) {
                player.heal(50);
                player.removeFromInventory(itemName);
                System.out.println("Used Health Potion! Healed 50 HP.");
            } else if (itemName.equals("Healing Herb")) {
                player.heal(30);
                player.removeFromInventory(itemName);
                System.out.println("Used Healing Herb! Healed 30 HP.");
            } else {
                System.out.println("You can't use this item right now.");
            }
        } else {
            System.out.println("You don't have this item.");
        }
    }
    
    // Move to location
    private void moveToLocation(Player player) {
        System.out.println("\n--- MOVE TO LOCATION ---");
        String[] locations = gameManager.getAllLocations();
        
        System.out.println("Available locations:");
        for (int i = 0; i < locations.length; i++) {
            System.out.println((i + 1) + ". " + locations[i]);
        }
        
        System.out.print("Enter location number: ");
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice >= 1 && choice <= locations.length) {
                String newLocation = locations[choice - 1];
                if (gameManager.movePlayer(player.getPlayerId(), newLocation)) {
                    System.out.println("Moved to " + newLocation + "!");
                } else {
                    System.out.println("Failed to move to location.");
                }
            } else {
                System.out.println("Invalid location choice.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
    
    // Rest
    private void rest(Player player) {
        System.out.println("\n--- RESTING ---");
        player.heal(25);
        System.out.println("You rest and recover 25 HP. Current health: " + player.getHealth() + "/" + player.getMaxHealth());
    }
    
    // Warrior actions
    private void warriorActions(Warrior warrior) {
        System.out.println("\n--- WARRIOR ACTIONS ---");
        System.out.println("1. Berserker Rage");
        System.out.println("2. Shield Block");
        System.out.println("3. Equip Shield");
        System.out.println("4. Equip Weapon");
        System.out.print("Choose action: ");
        
        int choice = getMenuChoice();
        
        switch (choice) {
            case 1:
                warrior.berserkerRage();
                System.out.println("Berserker Rage activated! Strength increased, defense decreased.");
                break;
            case 2:
                warrior.shieldBlock();
                System.out.println("Shield Block used! Defense increased, rage points gained.");
                break;
            case 3:
                if (warrior.equipShield()) {
                    System.out.println("Shield equipped!");
                } else {
                    System.out.println("You don't have a shield in your inventory.");
                }
                break;
            case 4:
                System.out.print("Enter weapon name: ");
                String weapon = scanner.nextLine();
                if (warrior.equipWeapon(weapon)) {
                    System.out.println("Weapon equipped: " + weapon);
                } else {
                    System.out.println("You don't have this weapon in your inventory.");
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    // Mage actions
    private void mageActions(Mage mage) {
        System.out.println("\n--- MAGE ACTIONS ---");
        System.out.println("1. Cast Spell");
        System.out.println("2. Meditate");
        System.out.println("3. Enchant Weapon");
        System.out.println("4. Equip Staff");
        System.out.println("5. Learn New Spell");
        System.out.print("Choose action: ");
        
        int choice = getMenuChoice();
        
        switch (choice) {
            case 1:
                int spellDamage = mage.castSpell();
                if (spellDamage > 0) {
                    System.out.println("Spell cast! Damage: " + spellDamage + " | Mana: " + mage.getMana() + "/" + mage.getMaxMana());
                } else {
                    System.out.println("Not enough mana to cast spell!");
                }
                break;
            case 2:
                mage.meditate();
                break;
            case 3:
                mage.enchantWeapon();
                break;
            case 4:
                if (mage.equipStaff()) {
                    System.out.println("Staff equipped!");
                } else {
                    System.out.println("You don't have a staff in your inventory.");
                }
                break;
            case 5:
                System.out.print("Enter spell name: ");
                String spellName = scanner.nextLine();
                mage.learnNewSpell(spellName);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    // Archer actions
    private void archerActions(Archer archer) {
        System.out.println("\n--- ARCHER ACTIONS ---");
        System.out.println("1. Shoot Arrow");
        System.out.println("2. Craft Arrows");
        System.out.println("3. Aim Shot");
        System.out.println("4. Equip Quiver");
        System.out.println("5. Equip Bow");
        System.out.println("6. Multi-Shot");
        System.out.print("Choose action: ");
        
        int choice = getMenuChoice();
        
        switch (choice) {
            case 1:
                int arrowDamage = archer.shootArrow();
                if (arrowDamage > 0) {
                    System.out.println("Arrow shot! Damage: " + arrowDamage + " | Arrows: " + archer.getArrows() + "/" + archer.getMaxArrows());
                } else {
                    System.out.println("No arrows left!");
                }
                break;
            case 2:
                archer.craftArrows();
                break;
            case 3:
                archer.aimShot();
                break;
            case 4:
                if (archer.equipQuiver()) {
                    System.out.println("Quiver equipped! Arrow capacity increased.");
                } else {
                    System.out.println("You don't have a quiver in your inventory.");
                }
                break;
            case 5:
                System.out.print("Enter bow name: ");
                String bowName = scanner.nextLine();
                if (archer.equipBow(bowName)) {
                    System.out.println("Bow equipped: " + bowName);
                } else {
                    System.out.println("You don't have this bow in your inventory.");
                }
                break;
            case 6:
                archer.multiShot();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    // Manage player
    private void managePlayer() {
        System.out.println("\n--- MANAGE PLAYER ---");
        System.out.print("Enter Player ID: ");
        
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Player player = gameManager.searchPlayer(id);
            
            if (player != null) {
                System.out.println("1. Update Player");
                System.out.println("2. Delete Player");
                System.out.print("Choose action: ");
                
                int action = getMenuChoice();
                
                if (action == 1) {
                    updatePlayer(player);
                } else if (action == 2) {
                    if (gameManager.deletePlayer(id)) {
                        System.out.println("Player deleted successfully.");
                    } else {
                        System.out.println("Failed to delete player.");
                    }
                } else {
                    System.out.println("Invalid choice.");
                }
            } else {
                System.out.println("Player not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
    
    // Update player
    private void updatePlayer(Player player) {
        System.out.println("Current player: " + player.toString());
        System.out.print("Enter new name (or press Enter to keep current): ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            player.setPlayerName(newName);
        }
        
        System.out.print("Enter new health (or press Enter to keep current): ");
        String healthInput = scanner.nextLine();
        if (!healthInput.trim().isEmpty()) {
            try {
                int newHealth = Integer.parseInt(healthInput);
                player.setHealth(newHealth);
            } catch (NumberFormatException e) {
                System.out.println("Invalid health value.");
            }
        }
        
        System.out.println("Player updated: " + player.toString());
    }
    
    // Display game statistics
    private void displayGameStatistics() {
        System.out.println("\n--- GAME STATISTICS REPORT ---");
        System.out.println("=".repeat(60));
        System.out.println(gameManager.getGameStatistics());
        System.out.println("=".repeat(60));
    }
    
    // Display high scores
    private void displayHighScores() {
        System.out.println("\n--- HIGH SCORES ---");
        int[] topScores = gameManager.getTopScores(10);
        
        if (topScores.length == 0) {
            System.out.println("No high scores recorded yet.");
            return;
        }
        
        System.out.println("Top " + topScores.length + " High Scores:");
        System.out.println("-".repeat(30));
        System.out.printf("%-5s %-10s%n", "Rank", "Score");
        System.out.println("-".repeat(30));
        
        for (int i = 0; i < topScores.length; i++) {
            System.out.printf("%-5d %-10d%n", i + 1, topScores[i]);
        }
        System.out.println("-".repeat(30));
    }
    
    // Display locations
    private void displayLocations() {
        System.out.println("\n--- AVAILABLE LOCATIONS ---");
        String[] locations = gameManager.getAllLocations();
        
        System.out.println("Total Locations: " + locations.length);
        System.out.println("-".repeat(40));
        
        for (int i = 0; i < locations.length; i++) {
            String[] playersInLocation = gameManager.getPlayersByLocation(locations[i]);
            System.out.println((i + 1) + ". " + locations[i] + " (Players: " + playersInLocation.length + ")");
        }
        System.out.println("-".repeat(40));
    }
    
    // Display items
    private void displayItems() {
        System.out.println("\n--- AVAILABLE ITEMS ---");
        String[] items = gameManager.getAllItems();
        
        System.out.println("Total Items: " + items.length);
        System.out.println("-".repeat(40));
        
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
        System.out.println("-".repeat(40));
    }
    
    // Display advanced statistics
    private void displayAdvancedStatistics() {
        System.out.println("\n--- ADVANCED GAME STATISTICS ---");
        System.out.println("=".repeat(60));
        System.out.println(gameManager.getDetailedGameStatistics());
        System.out.println("=".repeat(60));
    }
    
    // Display top performers
    private void displayTopPerformers() {
        System.out.println("\n--- TOP PERFORMERS ---");
        Player[] topPerformers = gameManager.getTopPerformers(5);
        
        if (topPerformers.length == 0) {
            System.out.println("No players found.");
            return;
        }
        
        System.out.println("Top " + topPerformers.length + " Players by Experience:");
        System.out.println("-".repeat(80));
        System.out.printf("%-5s %-15s %-8s %-8s %-8s %-15s%n", 
                         "Rank", "Name", "Level", "Exp", "Gold", "Class");
        System.out.println("-".repeat(80));
        
        for (int i = 0; i < topPerformers.length; i++) {
            String className = getPlayerClassName(topPerformers[i]);
            System.out.printf("%-5d %-15s %-8d %-8d %-8d %-15s%n",
                             i + 1, 
                             topPerformers[i].getPlayerName(),
                             topPerformers[i].getLevel(),
                             topPerformers[i].getExperience(),
                             topPerformers[i].getGold(),
                             className);
        }
        System.out.println("-".repeat(80));
    }
    
    // Display players by class
    private void displayPlayersByClass() {
        System.out.println("\n--- PLAYERS BY CLASS ---");
        
        String[] classes = {"Warrior", "Mage", "Archer", "Regular"};
        
        for (String className : classes) {
            Player[] classPlayers = gameManager.getPlayersByClass(className);
            System.out.println("\n" + className + " Class (" + classPlayers.length + " players):");
            System.out.println("-".repeat(60));
            
            if (classPlayers.length == 0) {
                System.out.println("No " + className.toLowerCase() + " players found.");
            } else {
                System.out.printf("%-5s %-15s %-8s %-8s %-8s%n", 
                                 "ID", "Name", "Level", "Health", "Location");
                System.out.println("-".repeat(60));
                
                for (Player player : classPlayers) {
                    System.out.printf("%-5d %-15s %-8d %-8d %-8s%n",
                                     player.getPlayerId(),
                                     player.getPlayerName(),
                                     player.getLevel(),
                                     player.getHealth(),
                                     player.getCurrentLocation());
                }
            }
        }
    }
    
    // Display sorted players
    private void displaySortedPlayers() {
        System.out.println("\n--- SORTED PLAYERS ---");
        System.out.println("1. Sort by ID");
        System.out.println("2. Sort by Level");
        System.out.println("3. Sort by Experience");
        System.out.print("Choose sorting method: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            Player[] sortedPlayers = null;
            String sortType = "";
            
            switch (choice) {
                case 1:
                    sortedPlayers = gameManager.getPlayersSortedById();
                    sortType = "ID";
                    break;
                case 2:
                    sortedPlayers = gameManager.getPlayersSortedByLevel();
                    sortType = "Level";
                    break;
                case 3:
                    sortedPlayers = gameManager.getPlayersSortedByExperience();
                    sortType = "Experience";
                    break;
                default:
                    System.out.println("Invalid choice.");
                    return;
            }
            
            System.out.println("\nPlayers sorted by " + sortType + ":");
            System.out.println("-".repeat(80));
            System.out.printf("%-5s %-15s %-8s %-8s %-8s %-15s%n", 
                             "ID", "Name", "Level", "Exp", "Health", "Class");
            System.out.println("-".repeat(80));
            
            for (Player player : sortedPlayers) {
                String className = getPlayerClassName(player);
                System.out.printf("%-5d %-15s %-8d %-8d %-8d %-15s%n",
                                 player.getPlayerId(),
                                 player.getPlayerName(),
                                 player.getLevel(),
                                 player.getExperience(),
                                 player.getHealth(),
                                 className);
            }
            System.out.println("-".repeat(80));
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
    
    // Helper method to get player class name
    private String getPlayerClassName(Player player) {
        if (player instanceof Warrior) {
            return "Warrior";
        } else if (player instanceof Mage) {
            return "Mage";
        } else if (player instanceof Archer) {
            return "Archer";
        } else {
            return "Regular";
        }
    }
}

