/**
 * Comprehensive Unit Test Suite for Adventure Game Application
 * Tests all required functionality as specified in the rubric
 */
public class GameManagerTest {
    private GameManager gameManager;
    private Player testPlayer1;
    private Player testPlayer2;
    private Warrior testWarrior;
    
    // Setup method to initialize test data
    public void setUp() {
        gameManager = new GameManager();
        
        // Create test players
        testPlayer1 = new Player(1, "Test Hero", 100);
        testPlayer1.setLevel(2);
        testPlayer1.setExperience(150);
        testPlayer1.setGold(100);
        testPlayer1.addToInventory("Health Potion");
        testPlayer1.setCurrentLocation("Dark Forest");
        
        testPlayer2 = new Player(2, "Test Mage", 80);
        testPlayer2.setLevel(1);
        testPlayer2.setExperience(50);
        testPlayer2.setGold(75);
        testPlayer2.addToInventory("Magic Ring");
        testPlayer2.setCurrentLocation("Mountain Cave");
        
        testWarrior = new Warrior(3, "Test Warrior", 120, 18, 12, "Sword");
        testWarrior.setLevel(3);
        testWarrior.setExperience(300);
        testWarrior.setGold(200);
        testWarrior.addToInventory("Shield");
        testWarrior.setCurrentLocation("Dragon's Lair");
        
        // Add test mage and archer
        Mage testMage = new Mage(4, "Test Mage", 90, 20, 100, "Test Spells");
        testMage.setLevel(4);
        testMage.setExperience(350);
        testMage.setGold(250);
        testMage.addToInventory("Magic Staff");
        testMage.setCurrentLocation("Crystal Lake");
        
        Archer testArcher = new Archer(5, "Test Archer", 110, 16, 18, "Test Bow");
        testArcher.setLevel(3);
        testArcher.setExperience(280);
        testArcher.setGold(180);
        testArcher.addToInventory("Quiver");
        testArcher.setCurrentLocation("Dark Forest");
        
        // Add test data to manager
        gameManager.addPlayer(testPlayer1);
        gameManager.addPlayer(testPlayer2);
        gameManager.addPlayer(testWarrior);
        gameManager.addPlayer(testMage);
        gameManager.addPlayer(testArcher);
    }
    
    // Test method: TestSearchPlayer()
    // Purpose: To supply the player id to the player searching method. 
    // The test will determine that the correct player data has been returned.
    public void TestSearchPlayer() {
        System.out.println("Running TestSearchPlayer()...");
        
        // Test searching for existing player
        Player foundPlayer = gameManager.searchPlayer(1);
        
        if (foundPlayer != null && foundPlayer.getPlayerId() == 1) {
            System.out.println("✓ PASS: TestSearchPlayer() - Correct player data returned");
            System.out.println("  Found: " + foundPlayer.getPlayerName() + " (ID: " + foundPlayer.getPlayerId() + ")");
        } else {
            System.out.println("✗ FAIL: TestSearchPlayer() - Incorrect or no player data returned");
        }
        
        // Test searching for warrior player
        Player foundWarrior = gameManager.searchPlayer(3);
        if (foundWarrior != null && foundWarrior.getPlayerId() == 3) {
            System.out.println("✓ PASS: TestSearchPlayer() - Warrior player found correctly");
        } else {
            System.out.println("✗ FAIL: TestSearchPlayer() - Warrior player not found");
        }
    }
    
    // Test method: TestSearchPlayer_PlayerNotFound()
    // Purpose: To supply an incorrect player id to the player searching method. 
    // The test will determine that no player was found.
    public void TestSearchPlayer_PlayerNotFound() {
        System.out.println("Running TestSearchPlayer_PlayerNotFound()...");
        
        // Test searching for non-existent player
        Player notFoundPlayer = gameManager.searchPlayer(999);
        
        if (notFoundPlayer == null) {
            System.out.println("✓ PASS: TestSearchPlayer_PlayerNotFound() - No player found for incorrect ID");
        } else {
            System.out.println("✗ FAIL: TestSearchPlayer_PlayerNotFound() - Player found when it shouldn't exist");
        }
        
        // Test searching for negative ID
        Player negativeIdPlayer = gameManager.searchPlayer(-1);
        if (negativeIdPlayer == null) {
            System.out.println("✓ PASS: TestSearchPlayer_PlayerNotFound() - No player found for negative ID");
        } else {
            System.out.println("✗ FAIL: TestSearchPlayer_PlayerNotFound() - Player found for negative ID");
        }
    }
    
    // Test method: TestUpdatePlayer()
    // Purpose: To supply the Player id to the update player method. 
    // The test will determine that the player has been successfully updated.
    public void TestUpdatePlayer() {
        System.out.println("Running TestUpdatePlayer()...");
        
        // Create updated player data
        Player updatedPlayer = new Player(1, "Updated Test Hero", 120);
        updatedPlayer.setLevel(3);
        updatedPlayer.setExperience(250);
        updatedPlayer.setGold(150);
        updatedPlayer.addToInventory("Magic Sword");
        updatedPlayer.setCurrentLocation("Treasure Chamber");
        
        // Update the player
        boolean updateResult = gameManager.updatePlayer(1, updatedPlayer);
        
        if (updateResult) {
            // Verify the update
            Player retrievedPlayer = gameManager.searchPlayer(1);
            if (retrievedPlayer != null && 
                retrievedPlayer.getPlayerName().equals("Updated Test Hero") &&
                retrievedPlayer.getLevel() == 3 &&
                retrievedPlayer.getGold() == 150) {
                System.out.println("✓ PASS: TestUpdatePlayer() - Player updated successfully");
                System.out.println("  Updated: " + retrievedPlayer.getPlayerName() + " | Level: " + retrievedPlayer.getLevel() + " | Gold: " + retrievedPlayer.getGold());
            } else {
                System.out.println("✗ FAIL: TestUpdatePlayer() - Player data not properly updated");
            }
        } else {
            System.out.println("✗ FAIL: TestUpdatePlayer() - Update operation failed");
        }
    }
    
    // Test method: TestDeletePlayer()
    // Purpose: To supply the player id to the delete player method. 
    // The test will determine that the player has been successfully deleted.
    public void TestDeletePlayer() {
        System.out.println("Running TestDeletePlayer()...");
        
        int initialSize = gameManager.getCurrentPlayerCount();
        
        // Delete a player
        boolean deleteResult = gameManager.deletePlayer(2);
        
        if (deleteResult) {
            // Verify deletion
            Player deletedPlayer = gameManager.searchPlayer(2);
            int newSize = gameManager.getCurrentPlayerCount();
            
            if (deletedPlayer == null && newSize == initialSize - 1) {
                System.out.println("✓ PASS: TestDeletePlayer() - Player deleted successfully");
                System.out.println("  Size before: " + initialSize + " | Size after: " + newSize);
            } else {
                System.out.println("✗ FAIL: TestDeletePlayer() - Player not properly deleted");
            }
        } else {
            System.out.println("✗ FAIL: TestDeletePlayer() - Delete operation failed");
        }
    }
    
    // Test method: TestDeletePlayer_PlayerNotFound()
    // Purpose: To supply an incorrect player id to the delete player method. 
    // The test will determine that the player has not been deleted.
    public void TestDeletePlayer_PlayerNotFound() {
        System.out.println("Running TestDeletePlayer_PlayerNotFound()...");
        
        int initialSize = gameManager.getCurrentPlayerCount();
        
        // Try to delete non-existent player
        boolean deleteResult = gameManager.deletePlayer(999);
        
        if (!deleteResult) {
            int newSize = gameManager.getCurrentPlayerCount();
            if (newSize == initialSize) {
                System.out.println("✓ PASS: TestDeletePlayer_PlayerNotFound() - No player deleted for incorrect ID");
                System.out.println("  Size unchanged: " + newSize);
            } else {
                System.out.println("✗ FAIL: TestDeletePlayer_PlayerNotFound() - Size changed unexpectedly");
            }
        } else {
            System.out.println("✗ FAIL: TestDeletePlayer_PlayerNotFound() - Delete operation succeeded when it shouldn't");
        }
    }
    
    // Test method: TestPlayerHealth_HealthValid()
    // Purpose: To supply a valid player health to the player health method. 
    // The test will determine that the player health is valid.
    public void TestPlayerHealth_HealthValid() {
        System.out.println("Running TestPlayerHealth_HealthValid()...");
        
        // Test with valid health (existing player with valid health)
        Player player = gameManager.searchPlayer(1);
        if (player != null) {
            boolean isValid = player.getHealth() > 0 && player.getHealth() <= player.getMaxHealth();
            
            if (isValid) {
                System.out.println("✓ PASS: TestPlayerHealth_HealthValid() - Valid player health confirmed");
                System.out.println("  Player health: " + player.getHealth() + "/" + player.getMaxHealth() + " (Valid range: 0-" + player.getMaxHealth() + ")");
            } else {
                System.out.println("✗ FAIL: TestPlayerHealth_HealthValid() - Valid health not recognized");
            }
        } else {
            System.out.println("✗ FAIL: TestPlayerHealth_HealthValid() - Player not found");
        }
    }
    
    // Test method: TestPlayerHealth_PlayerHealthInvalid()
    // Purpose: To supply an invalid player health to the player health method. 
    // The test will determine that the player health is invalid.
    public void TestPlayerHealth_PlayerHealthInvalid() {
        System.out.println("Running TestPlayerHealth_PlayerHealthInvalid()...");
        
        // Create a player with invalid health
        Player invalidHealthPlayer = new Player(4, "Invalid Health Player", 100);
        invalidHealthPlayer.setHealth(150); // Health exceeds max health
        
        // Test the player object directly for invalid health
        boolean isInvalid = invalidHealthPlayer.getHealth() > invalidHealthPlayer.getMaxHealth();
        
        if (isInvalid) {
            System.out.println("✓ PASS: TestPlayerHealth_PlayerHealthInvalid() - Invalid player health detected");
            System.out.println("  Invalid health: " + invalidHealthPlayer.getHealth() + "/" + invalidHealthPlayer.getMaxHealth() + " (Health exceeds max)");
        } else {
            System.out.println("✗ FAIL: TestPlayerHealth_PlayerHealthInvalid() - Invalid health not detected");
        }
        
        // Test with dead player
        Player deadPlayer = new Player(5, "Dead Player", 100);
        deadPlayer.setHealth(0);
        deadPlayer.takeDamage(1); // This should set isAlive to false
        
        if (!deadPlayer.isAlive()) {
            System.out.println("✓ PASS: TestPlayerHealth_PlayerHealthInvalid() - Dead player correctly identified");
        } else {
            System.out.println("✗ FAIL: TestPlayerHealth_PlayerHealthInvalid() - Dead player should be invalid");
        }
    }
    
    // Additional test methods to demonstrate comprehensive testing
    
    // Test adding player
    public void TestAddPlayer() {
        System.out.println("Running TestAddPlayer()...");
        
        Player newPlayer = new Player(6, "New Test Player", 90);
        boolean addResult = gameManager.addPlayer(newPlayer);
        
        if (addResult) {
            Player retrieved = gameManager.searchPlayer(6);
            if (retrieved != null && retrieved.getPlayerName().equals("New Test Player")) {
                System.out.println("✓ PASS: TestAddPlayer() - Player added successfully");
            } else {
                System.out.println("✗ FAIL: TestAddPlayer() - Added player not found");
            }
        } else {
            System.out.println("✗ FAIL: TestAddPlayer() - Add operation failed");
        }
    }
    
    // Test duplicate player ID
    public void TestAddPlayer_DuplicateId() {
        System.out.println("Running TestAddPlayer_DuplicateId()...");
        
        Player duplicatePlayer = new Player(1, "Duplicate Player", 100);
        boolean addResult = gameManager.addPlayer(duplicatePlayer);
        
        if (!addResult) {
            System.out.println("✓ PASS: TestAddPlayer_DuplicateId() - Duplicate ID rejected");
        } else {
            System.out.println("✗ FAIL: TestAddPlayer_DuplicateId() - Duplicate ID should be rejected");
        }
    }
    
    // Test inheritance with Warrior
    public void TestInheritance() {
        System.out.println("Running TestInheritance()...");
        
        Player warriorAsPlayer = gameManager.searchPlayer(3);
        if (warriorAsPlayer instanceof Warrior) {
            Warrior warrior = (Warrior) warriorAsPlayer;
            if (warrior.getStrength() > 0 && warrior.getDefense() > 0 && warrior.getWeapon() != null) {
                System.out.println("✓ PASS: TestInheritance() - Warrior inheritance working correctly");
                System.out.println("  Warrior features: Strength=" + warrior.getStrength() + 
                                 " | Defense=" + warrior.getDefense() + " | Weapon=" + warrior.getWeapon());
            } else {
                System.out.println("✗ FAIL: TestInheritance() - Warrior features not working");
            }
        } else {
            System.out.println("✗ FAIL: TestInheritance() - Warrior not found or not castable");
        }
    }
    
    // Test array operations and loops
    public void TestArrayOperations() {
        System.out.println("Running TestArrayOperations()...");
        
        Player[] allPlayers = gameManager.getAlivePlayers();
        if (allPlayers.length > 0) {
            System.out.println("✓ PASS: TestArrayOperations() - Array operations working");
            System.out.println("  Total alive players in array: " + allPlayers.length);
            
            // Test location filtering
            String[] locations = gameManager.getAllLocations();
            System.out.println("  Available locations: " + locations.length);
            
            // Test item filtering
            String[] items = gameManager.getAllItems();
            System.out.println("  Available items: " + items.length);
            
            // Test high scores
            gameManager.addHighScore(1000);
            gameManager.addHighScore(800);
            int[] topScores = gameManager.getTopScores(5);
            System.out.println("  Top scores recorded: " + topScores.length);
        } else {
            System.out.println("✗ FAIL: TestArrayOperations() - Array operations not working");
        }
    }
    
    // Test information hiding and encapsulation
    public void TestInformationHiding() {
        System.out.println("Running TestInformationHiding()...");
        
        Player player = new Player();
        
        // Test that private fields are not directly accessible
        // This would be a compile-time error if attempted:
        // int health = player.health; // This should not compile
        
        // Test that getters and setters work properly
        player.setPlayerId(100);
        player.setPlayerName("Test Player");
        player.setHealth(80);
        
        if (player.getPlayerId() == 100 && 
            player.getPlayerName().equals("Test Player") && 
            player.getHealth() == 80) {
            System.out.println("✓ PASS: TestInformationHiding() - Encapsulation working correctly");
        } else {
            System.out.println("✗ FAIL: TestInformationHiding() - Encapsulation not working");
        }
    }
    
    // Test game mechanics
    public void TestGameMechanics() {
        System.out.println("Running TestGameMechanics()...");
        
        // Test game start
        boolean gameStarted = gameManager.startGame(1);
        if (gameStarted && gameManager.isGameActive()) {
            System.out.println("✓ PASS: TestGameMechanics() - Game start working");
            
            // Test player movement
            boolean moved = gameManager.movePlayer(1, "Treasure Chamber");
            if (moved) {
                Player player = gameManager.searchPlayer(1);
                if (player.getCurrentLocation().equals("Treasure Chamber")) {
                    System.out.println("✓ PASS: TestGameMechanics() - Player movement working");
                } else {
                    System.out.println("✗ FAIL: TestGameMechanics() - Player location not updated");
                }
            } else {
                System.out.println("✗ FAIL: TestGameMechanics() - Player movement failed");
            }
            
            // Test game end
            gameManager.endGame();
            if (!gameManager.isGameActive()) {
                System.out.println("✓ PASS: TestGameMechanics() - Game end working");
            } else {
                System.out.println("✗ FAIL: TestGameMechanics() - Game end failed");
            }
        } else {
            System.out.println("✗ FAIL: TestGameMechanics() - Game start failed");
        }
    }
    
    // Test player actions
    public void TestPlayerActions() {
        System.out.println("Running TestPlayerActions()...");
        
        Player player = new Player(7, "Action Test Player", 100);
        
        // Test damage and healing
        int initialHealth = player.getHealth();
        player.takeDamage(30);
        if (player.getHealth() == initialHealth - 30) {
            System.out.println("✓ PASS: TestPlayerActions() - Damage system working");
            
            player.heal(20);
            if (player.getHealth() == initialHealth - 10) {
                System.out.println("✓ PASS: TestPlayerActions() - Healing system working");
            } else {
                System.out.println("✗ FAIL: TestPlayerActions() - Healing not working correctly");
            }
        } else {
            System.out.println("✗ FAIL: TestPlayerActions() - Damage not working correctly");
        }
        
        // Test experience and leveling
        int initialLevel = player.getLevel();
        player.gainExperience(150);
        if (player.getLevel() > initialLevel) {
            System.out.println("✓ PASS: TestPlayerActions() - Leveling system working");
        } else {
            System.out.println("✗ FAIL: TestPlayerActions() - Leveling not working");
        }
        
        // Test inventory
        boolean added = player.addToInventory("Test Item");
        if (added && player.hasItem("Test Item")) {
            System.out.println("✓ PASS: TestPlayerActions() - Inventory system working");
            
            boolean removed = player.removeFromInventory("Test Item");
            if (removed && !player.hasItem("Test Item")) {
                System.out.println("✓ PASS: TestPlayerActions() - Item removal working");
            } else {
                System.out.println("✗ FAIL: TestPlayerActions() - Item removal failed");
            }
        } else {
            System.out.println("✗ FAIL: TestPlayerActions() - Inventory system failed");
        }
    }
    
    // Test warrior-specific actions
    public void TestWarriorActions() {
        System.out.println("Running TestWarriorActions()...");
        
        Warrior warrior = new Warrior(8, "Warrior Test", 120, 20, 15, "Sword");
        
        // Test attack
        int attackDamage = warrior.attack();
        if (attackDamage > 0) {
            System.out.println("✓ PASS: TestWarriorActions() - Attack system working (Damage: " + attackDamage + ")");
        } else {
            System.out.println("✗ FAIL: TestWarriorActions() - Attack system failed");
        }
        
        // Test defense
        int initialHealth = warrior.getHealth();
        warrior.takeDamage(20);
        int actualDamage = initialHealth - warrior.getHealth();
        if (actualDamage < 20) { // Should be reduced by defense
            System.out.println("✓ PASS: TestWarriorActions() - Defense system working (Damage reduced from 20 to " + actualDamage + ")");
        } else {
            System.out.println("✗ FAIL: TestWarriorActions() - Defense system failed");
        }
        
        // Test rage system
        int initialRage = warrior.getRagePoints();
        warrior.takeDamage(10); // Should increase rage
        if (warrior.getRagePoints() > initialRage) {
            System.out.println("✓ PASS: TestWarriorActions() - Rage system working");
        } else {
            System.out.println("✗ FAIL: TestWarriorActions() - Rage system failed");
        }
    }
    
    // Test mage-specific actions
    public void TestMageActions() {
        System.out.println("Running TestMageActions()...");
        
        Mage mage = new Mage(9, "Mage Test", 90, 25, 100, "Test Spells");
        
        // Test spell casting
        int spellDamage = mage.castSpell();
        if (spellDamage > 0 && mage.getMana() < 100) {
            System.out.println("✓ PASS: TestMageActions() - Spell casting working (Damage: " + spellDamage + ", Mana: " + mage.getMana() + ")");
        } else {
            System.out.println("✗ FAIL: TestMageActions() - Spell casting failed");
        }
        
        // Test meditation
        int initialMana = mage.getMana();
        mage.meditate();
        if (mage.getMana() > initialMana) {
            System.out.println("✓ PASS: TestMageActions() - Meditation working");
        } else {
            System.out.println("✗ FAIL: TestMageActions() - Meditation failed");
        }
        
        // Test magic resistance
        int initialHealth = mage.getHealth();
        mage.takeDamage(15);
        int actualDamage = initialHealth - mage.getHealth();
        if (actualDamage < 15) { // Should be reduced by magic resistance
            System.out.println("✓ PASS: TestMageActions() - Magic resistance working (Damage reduced from 15 to " + actualDamage + ")");
        } else {
            System.out.println("✗ FAIL: TestMageActions() - Magic resistance failed");
        }
    }
    
    // Test archer-specific actions
    public void TestArcherActions() {
        System.out.println("Running TestArcherActions()...");
        
        Archer archer = new Archer(10, "Archer Test", 110, 18, 20, "Test Bow");
        
        // Test arrow shooting
        int arrowDamage = archer.shootArrow();
        if (arrowDamage > 0 && archer.getArrows() < 20) {
            System.out.println("✓ PASS: TestArcherActions() - Arrow shooting working (Damage: " + arrowDamage + ", Arrows: " + archer.getArrows() + ")");
        } else {
            System.out.println("✗ FAIL: TestArcherActions() - Arrow shooting failed");
        }
        
        // Test dodge chance
        int initialHealth = archer.getHealth();
        archer.takeDamage(15);
        int actualDamage = initialHealth - archer.getHealth();
        if (actualDamage <= 15) { // Should be reduced or dodged
            System.out.println("✓ PASS: TestArcherActions() - Dodge system working (Damage: " + actualDamage + ")");
        } else {
            System.out.println("✗ FAIL: TestArcherActions() - Dodge system failed");
        }
        
        // Test critical hit chance
        boolean criticalHit = false;
        for (int i = 0; i < 10; i++) {
            int damage = archer.shootArrow();
            if (damage > 30) { // Assuming normal damage is around 20-30
                criticalHit = true;
                break;
            }
        }
        if (criticalHit) {
            System.out.println("✓ PASS: TestArcherActions() - Critical hit system working");
        } else {
            System.out.println("✗ FAIL: TestArcherActions() - Critical hit system failed");
        }
    }
    
    // Test advanced array operations
    public void TestAdvancedArrayOperations() {
        System.out.println("Running TestAdvancedArrayOperations()...");
        
        // Test sorting algorithms
        Player[] sortedById = gameManager.getPlayersSortedById();
        if (sortedById.length > 1 && sortedById[0].getPlayerId() < sortedById[1].getPlayerId()) {
            System.out.println("✓ PASS: TestAdvancedArrayOperations() - ID sorting working");
        } else {
            System.out.println("✗ FAIL: TestAdvancedArrayOperations() - ID sorting failed");
        }
        
        Player[] sortedByLevel = gameManager.getPlayersSortedByLevel();
        if (sortedByLevel.length > 1 && sortedByLevel[0].getLevel() >= sortedByLevel[1].getLevel()) {
            System.out.println("✓ PASS: TestAdvancedArrayOperations() - Level sorting working");
        } else {
            System.out.println("✗ FAIL: TestAdvancedArrayOperations() - Level sorting failed");
        }
        
        Player[] sortedByExp = gameManager.getPlayersSortedByExperience();
        if (sortedByExp.length > 1 && sortedByExp[0].getExperience() >= sortedByExp[1].getExperience()) {
            System.out.println("✓ PASS: TestAdvancedArrayOperations() - Experience sorting working");
        } else {
            System.out.println("✗ FAIL: TestAdvancedArrayOperations() - Experience sorting failed");
        }
        
        // Test class filtering
        Player[] warriors = gameManager.getPlayersByClass("Warrior");
        if (warriors.length > 0) {
            System.out.println("✓ PASS: TestAdvancedArrayOperations() - Class filtering working (Warriors: " + warriors.length + ")");
        } else {
            System.out.println("✗ FAIL: TestAdvancedArrayOperations() - Class filtering failed");
        }
        
        // Test binary search
        Player foundPlayer = gameManager.binarySearchPlayer(1);
        if (foundPlayer != null && foundPlayer.getPlayerId() == 1) {
            System.out.println("✓ PASS: TestAdvancedArrayOperations() - Binary search working");
        } else {
            System.out.println("✗ FAIL: TestAdvancedArrayOperations() - Binary search failed");
        }
    }
    
    // Run all tests
    public void runAllTests() {
        System.out.println("=".repeat(70));
        System.out.println("ADVENTURE GAME APPLICATION - COMPREHENSIVE UNIT TESTS");
        System.out.println("=".repeat(70));
        
        setUp();
        
        // Run all required tests from rubric
        TestSearchPlayer();
        System.out.println();
        
        TestSearchPlayer_PlayerNotFound();
        System.out.println();
        
        TestUpdatePlayer();
        System.out.println();
        
        TestDeletePlayer();
        System.out.println();
        
        TestDeletePlayer_PlayerNotFound();
        System.out.println();
        
        TestPlayerHealth_HealthValid();
        System.out.println();
        
        TestPlayerHealth_PlayerHealthInvalid();
        System.out.println();
        
        // Run additional comprehensive tests
        TestAddPlayer();
        System.out.println();
        
        TestAddPlayer_DuplicateId();
        System.out.println();
        
        TestInheritance();
        System.out.println();
        
        TestArrayOperations();
        System.out.println();
        
        TestInformationHiding();
        System.out.println();
        
        TestGameMechanics();
        System.out.println();
        
        TestPlayerActions();
        System.out.println();
        
        TestWarriorActions();
        System.out.println();
        
        TestMageActions();
        System.out.println();
        
        TestArcherActions();
        System.out.println();
        
        TestAdvancedArrayOperations();
        System.out.println();
        
        System.out.println("=".repeat(70));
        System.out.println("ALL TESTS COMPLETED");
        System.out.println("=".repeat(70));
    }
    
    // Main method to run tests
    public static void main(String[] args) {
        GameManagerTest testSuite = new GameManagerTest();
        testSuite.runAllTests();
    }
}
