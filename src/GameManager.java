/**
 * GameManager class demonstrating advanced array operations and loops
 * Manages game state, players, and game mechanics
 */
public class GameManager {
    // Arrays to store game data
    private Player[] players;
    private String[] locations;
    private String[] items;
    private int[] highScores;
    private int currentPlayerCount;
    private int currentLocationCount;
    private int currentItemCount;
    private int currentScoreCount;
    
    // Game state variables
    private boolean gameActive;
    private int currentPlayerId;
    private int gameLevel;
    private int totalGoldEarned;
    private int totalMonstersDefeated;
    
    // Constants
    private static final int DEFAULT_CAPACITY = 20;
    private static final int GROWTH_FACTOR = 2;
    
    // Constructor
    public GameManager() {
        this.players = new Player[DEFAULT_CAPACITY];
        this.locations = new String[DEFAULT_CAPACITY];
        this.items = new String[DEFAULT_CAPACITY];
        this.highScores = new int[DEFAULT_CAPACITY];
        this.currentPlayerCount = 0;
        this.currentLocationCount = 0;
        this.currentItemCount = 0;
        this.currentScoreCount = 0;
        this.gameActive = false;
        this.currentPlayerId = 0;
        this.gameLevel = 1;
        this.totalGoldEarned = 0;
        this.totalMonstersDefeated = 0;
        
        initializeGameData();
    }
    
    // Initialize game data
    private void initializeGameData() {
        // Initialize locations
        addLocation("Starting Village");
        addLocation("Dark Forest");
        addLocation("Mountain Cave");
        addLocation("Dragon's Lair");
        addLocation("Treasure Chamber");
        addLocation("Ancient Ruins");
        addLocation("Crystal Lake");
        addLocation("Shadow Realm");
        
        // Initialize items
        addItem("Health Potion");
        addItem("Magic Sword");
        addItem("Shield");
        addItem("Gold Coin");
        addItem("Magic Ring");
        addItem("Healing Herb");
        addItem("Dragon Scale");
        addItem("Crystal Gem");
        addItem("Magic Staff");
        addItem("Magic Crystal");
        addItem("Enchanted Weapon");
        addItem("Fireball Spell");
        addItem("Ice Bolt Spell");
        addItem("Lightning Spell");
        addItem("Longbow");
        addItem("Crossbow");
        addItem("Quiver");
        addItem("Wood");
        addItem("Feather");
        addItem("Elven Arrows");
        addItem("Dragon Slayer Sword");
        addItem("Battle Axe");
        addItem("Mace");
    }
    
    // Player management methods
    public boolean addPlayer(Player player) {
        if (player == null) {
            return false;
        }
        
        // Check if player ID already exists
        if (searchPlayer(player.getPlayerId()) != null) {
            return false;
        }
        
        // Expand array if necessary
        if (currentPlayerCount >= players.length) {
            expandPlayerArray();
        }
        
        players[currentPlayerCount] = player;
        currentPlayerCount++;
        return true;
    }
    
    public Player searchPlayer(int playerId) {
        // Loop through array to find player
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null && players[i].getPlayerId() == playerId) {
                return players[i];
            }
        }
        return null; // Player not found
    }
    
    public boolean updatePlayer(int playerId, Player updatedPlayer) {
        if (updatedPlayer == null) {
            return false;
        }
        
        // Find the player to update
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null && players[i].getPlayerId() == playerId) {
                players[i] = updatedPlayer;
                return true;
            }
        }
        return false; // Player not found
    }
    
    public boolean deletePlayer(int playerId) {
        // Find the player to delete
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null && players[i].getPlayerId() == playerId) {
                // Shift elements to fill the gap
                for (int j = i; j < currentPlayerCount - 1; j++) {
                    players[j] = players[j + 1];
                }
                players[currentPlayerCount - 1] = null;
                currentPlayerCount--;
                return true;
            }
        }
        return false; // Player not found
    }
    
    // Location management
    public boolean addLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            return false;
        }
        
        // Check if location already exists
        for (int i = 0; i < currentLocationCount; i++) {
            if (locations[i] != null && locations[i].equals(location)) {
                return false;
            }
        }
        
        // Expand array if necessary
        if (currentLocationCount >= locations.length) {
            expandLocationArray();
        }
        
        locations[currentLocationCount] = location;
        currentLocationCount++;
        return true;
    }
    
    public String[] getAllLocations() {
        String[] result = new String[currentLocationCount];
        System.arraycopy(locations, 0, result, 0, currentLocationCount);
        return result;
    }
    
    public boolean isValidLocation(String location) {
        for (int i = 0; i < currentLocationCount; i++) {
            if (locations[i] != null && locations[i].equals(location)) {
                return true;
            }
        }
        return false;
    }
    
    // Item management
    public boolean addItem(String item) {
        if (item == null || item.trim().isEmpty()) {
            return false;
        }
        
        // Check if item already exists
        for (int i = 0; i < currentItemCount; i++) {
            if (items[i] != null && items[i].equals(item)) {
                return false;
            }
        }
        
        // Expand array if necessary
        if (currentItemCount >= items.length) {
            expandItemArray();
        }
        
        items[currentItemCount] = item;
        currentItemCount++;
        return true;
    }
    
    public String[] getAllItems() {
        String[] result = new String[currentItemCount];
        System.arraycopy(items, 0, result, 0, currentItemCount);
        return result;
    }
    
    public String[] getRandomItems(int count) {
        if (count <= 0 || count > currentItemCount) {
            return new String[0];
        }
        
        String[] result = new String[count];
        boolean[] used = new boolean[currentItemCount];
        
        for (int i = 0; i < count; i++) {
            int randomIndex;
            do {
                randomIndex = (int)(Math.random() * currentItemCount);
            } while (used[randomIndex]);
            
            used[randomIndex] = true;
            result[i] = items[randomIndex];
        }
        
        return result;
    }
    
    // High score management
    public void addHighScore(int score) {
        // Expand array if necessary
        if (currentScoreCount >= highScores.length) {
            expandScoreArray();
        }
        
        highScores[currentScoreCount] = score;
        currentScoreCount++;
        
        // Sort scores in descending order (bubble sort)
        for (int i = 0; i < currentScoreCount - 1; i++) {
            for (int j = 0; j < currentScoreCount - i - 1; j++) {
                if (highScores[j] < highScores[j + 1]) {
                    // Swap elements
                    int temp = highScores[j];
                    highScores[j] = highScores[j + 1];
                    highScores[j + 1] = temp;
                }
            }
        }
    }
    
    public int[] getTopScores(int count) {
        int resultCount = Math.min(count, currentScoreCount);
        int[] result = new int[resultCount];
        
        System.arraycopy(highScores, 0, result, 0, resultCount);
        
        return result;
    }
    
    // Game mechanics
    public boolean startGame(int playerId) {
        Player player = searchPlayer(playerId);
        if (player != null && player.isAlive()) {
            currentPlayerId = playerId;
            gameActive = true;
            gameLevel = 1;
            return true;
        }
        return false;
    }
    
    public void endGame() {
        gameActive = false;
        currentPlayerId = 0;
    }
    
    public boolean movePlayer(int playerId, String newLocation) {
        Player player = searchPlayer(playerId);
        if (player != null && isValidLocation(newLocation)) {
            player.setCurrentLocation(newLocation);
            return true;
        }
        return false;
    }
    
    public String[] getPlayersByLocation(String location) {
        String[] tempArray = new String[currentPlayerCount];
        int count = 0;
        
        // Loop through array to find players in location
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null && players[i].getCurrentLocation().equals(location)) {
                tempArray[count] = players[i].getPlayerName();
                count++;
            }
        }
        
        // Create result array with exact size
        String[] result = new String[count];
        System.arraycopy(tempArray, 0, result, 0, count);
        return result;
    }
    
    public Player[] getAlivePlayers() {
        Player[] tempArray = new Player[currentPlayerCount];
        int count = 0;
        
        // Loop through array to find alive players
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null && players[i].isAlive()) {
                tempArray[count] = players[i];
                count++;
            }
        }
        
        // Create result array with exact size
        Player[] result = new Player[count];
        System.arraycopy(tempArray, 0, result, 0, count);
        return result;
    }
    
    public Player[] getPlayersByLevel(int minLevel) {
        Player[] tempArray = new Player[currentPlayerCount];
        int count = 0;
        
        // Loop through array to find players by level
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null && players[i].getLevel() >= minLevel) {
                tempArray[count] = players[i];
                count++;
            }
        }
        
        // Create result array with exact size
        Player[] result = new Player[count];
        System.arraycopy(tempArray, 0, result, 0, count);
        return result;
    }
    
    // Game statistics
    public String getGameStatistics() {
        if (currentPlayerCount == 0) {
            return "No players in the game.";
        }
        
        int totalHealth = 0;
        int totalLevel = 0;
        int totalGold = 0;
        int alivePlayers = 0;
        int totalExperience = 0;
        
        // Loop through array to calculate statistics
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null) {
                totalHealth += players[i].getHealth();
                totalLevel += players[i].getLevel();
                totalGold += players[i].getGold();
                totalExperience += players[i].getExperience();
                if (players[i].isAlive()) {
                    alivePlayers++;
                }
            }
        }
        
        double averageHealth = (double) totalHealth / currentPlayerCount;
        double averageLevel = (double) totalLevel / currentPlayerCount;
        double averageGold = (double) totalGold / currentPlayerCount;
        
        return String.format("""
                             Total Players: %d
                             Alive Players: %d
                             Average Health: %.1f
                             Average Level: %.1f
                             Total Gold: %d
                             Average Gold: %.1f
                             Total Experience: %d
                             Game Level: %d
                             Total Gold Earned: %d
                             Monsters Defeated: %d""",
            currentPlayerCount, alivePlayers, averageHealth, averageLevel, 
            totalGold, averageGold, totalExperience, gameLevel, totalGoldEarned, totalMonstersDefeated
        );
    }
    
    // Array expansion methods
    private void expandPlayerArray() {
        int newCapacity = players.length * GROWTH_FACTOR;
        Player[] newArray = new Player[newCapacity];
        
        System.arraycopy(players, 0, newArray, 0, currentPlayerCount);
        
        players = newArray;
    }
    
    private void expandLocationArray() {
        int newCapacity = locations.length * GROWTH_FACTOR;
        String[] newArray = new String[newCapacity];
        
        System.arraycopy(locations, 0, newArray, 0, currentLocationCount);
        
        locations = newArray;
    }
    
    private void expandItemArray() {
        int newCapacity = items.length * GROWTH_FACTOR;
        String[] newArray = new String[newCapacity];
        
        System.arraycopy(items, 0, newArray, 0, currentItemCount);
        
        items = newArray;
    }
    
    private void expandScoreArray() {
        int newCapacity = highScores.length * GROWTH_FACTOR;
        int[] newArray = new int[newCapacity];
        
        System.arraycopy(highScores, 0, newArray, 0, currentScoreCount);
        
        highScores = newArray;
    }
    
    // Getter methods
    public int getCurrentPlayerCount() { return currentPlayerCount; }
    public int getCurrentLocationCount() { return currentLocationCount; }
    public int getCurrentItemCount() { return currentItemCount; }
    public boolean isGameActive() { return gameActive; }
    public int getCurrentPlayerId() { return currentPlayerId; }
    public int getGameLevel() { return gameLevel; }
    public int getTotalGoldEarned() { return totalGoldEarned; }
    public int getTotalMonstersDefeated() { return totalMonstersDefeated; }
    
    // Setter methods
    public void setGameLevel(int gameLevel) { 
        if (gameLevel >= 1) {
            this.gameLevel = gameLevel; 
        }
    }
    
    public void addTotalGoldEarned(int gold) { 
        if (gold > 0) {
            this.totalGoldEarned += gold; 
        }
    }
    
    public void addMonsterDefeated() { 
        this.totalMonstersDefeated++; 
    }
    
    // Advanced array operations and algorithms
    
    // Quick sort implementation for high scores
    public void quickSortScores(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSortScores(arr, low, pivotIndex - 1);
            quickSortScores(arr, pivotIndex + 1, high);
        }
    }
    
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] >= pivot) { // Descending order for high scores
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }
    
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    // Binary search for finding players by ID (efficient search)
    public Player binarySearchPlayer(int playerId) {
        // First, we need to sort players by ID for binary search
        Player[] sortedPlayers = getPlayersSortedById();
        int left = 0;
        int right = sortedPlayers.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (sortedPlayers[mid].getPlayerId() == playerId) {
                return sortedPlayers[mid];
            }
            
            if (sortedPlayers[mid].getPlayerId() < playerId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }
    
    // Get players sorted by ID using insertion sort
    public Player[] getPlayersSortedById() {
        Player[] sortedPlayers = new Player[currentPlayerCount];
        System.arraycopy(players, 0, sortedPlayers, 0, currentPlayerCount);
        
        // Insertion sort
        for (int i = 1; i < sortedPlayers.length; i++) {
            Player key = sortedPlayers[i];
            int j = i - 1;
            
            while (j >= 0 && sortedPlayers[j].getPlayerId() > key.getPlayerId()) {
                sortedPlayers[j + 1] = sortedPlayers[j];
                j = j - 1;
            }
            sortedPlayers[j + 1] = key;
        }
        
        return sortedPlayers;
    }
    
    // Get players sorted by level using selection sort
    public Player[] getPlayersSortedByLevel() {
        Player[] sortedPlayers = new Player[currentPlayerCount];
        System.arraycopy(players, 0, sortedPlayers, 0, currentPlayerCount);
        
        // Selection sort
        for (int i = 0; i < sortedPlayers.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < sortedPlayers.length; j++) {
                if (sortedPlayers[j].getLevel() > sortedPlayers[maxIndex].getLevel()) {
                    maxIndex = j;
                }
            }
            Player temp = sortedPlayers[maxIndex];
            sortedPlayers[maxIndex] = sortedPlayers[i];
            sortedPlayers[i] = temp;
        }
        
        return sortedPlayers;
    }
    
    // Get players sorted by experience using merge sort
    public Player[] getPlayersSortedByExperience() {
        Player[] sortedPlayers = new Player[currentPlayerCount];
        System.arraycopy(players, 0, sortedPlayers, 0, currentPlayerCount);
        
        mergeSortByExperience(sortedPlayers, 0, sortedPlayers.length - 1);
        return sortedPlayers;
    }
    
    private void mergeSortByExperience(Player[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortByExperience(arr, left, mid);
            mergeSortByExperience(arr, mid + 1, right);
            mergeByExperience(arr, left, mid, right);
        }
    }
    
    private void mergeByExperience(Player[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        Player[] leftArr = new Player[n1];
        Player[] rightArr = new Player[n2];
        
        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }
        
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            if (leftArr[i].getExperience() >= rightArr[j].getExperience()) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }
        
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }
        
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }
    
    // Advanced filtering methods
    public Player[] getPlayersByClass(String className) {
        Player[] tempArray = new Player[currentPlayerCount];
        int count = 0;
        
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null) {
                String playerClass = getPlayerClassName(players[i]);
                if (playerClass.equals(className)) {
                    tempArray[count] = players[i];
                    count++;
                }
            }
        }
        
        Player[] result = new Player[count];
        System.arraycopy(tempArray, 0, result, 0, count);
        return result;
    }
    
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
    
    // Get players with high stats (above average)
    public Player[] getHighStatPlayers() {
        Player[] tempArray = new Player[currentPlayerCount];
        int count = 0;
        
        // Calculate averages
        int totalLevel = 0;
        int totalExperience = 0;
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null) {
                totalLevel += players[i].getLevel();
                totalExperience += players[i].getExperience();
            }
        }
        
        double avgLevel = (double) totalLevel / currentPlayerCount;
        double avgExperience = (double) totalExperience / currentPlayerCount;
        
        for (int i = 0; i < currentPlayerCount; i++) {
            if (players[i] != null && 
                players[i].getLevel() > avgLevel && 
                players[i].getExperience() > avgExperience) {
                tempArray[count] = players[i];
                count++;
            }
        }
        
        Player[] result = new Player[count];
        System.arraycopy(tempArray, 0, result, 0, count);
        return result;
    }
    
    // Enhanced statistics with class breakdown
    public String getDetailedGameStatistics() {
        if (currentPlayerCount == 0) {
            return "No players in the game.";
        }
        
        // Basic statistics
        String basicStats = getGameStatistics();
        
        // Class breakdown
        int warriorCount = getPlayersByClass("Warrior").length;
        int mageCount = getPlayersByClass("Mage").length;
        int archerCount = getPlayersByClass("Archer").length;
        int regularCount = getPlayersByClass("Regular").length;
        
        // High stat players
        Player[] highStatPlayers = getHighStatPlayers();
        
        return basicStats + "\n" +
               "Class Breakdown:\n" +
               "  Warriors: " + warriorCount + "\n" +
               "  Mages: " + mageCount + "\n" +
               "  Archers: " + archerCount + "\n" +
               "  Regular: " + regularCount + "\n" +
               "High Stat Players: " + highStatPlayers.length;
    }
    
    // Get top performers by different criteria
    public Player[] getTopPerformers(int count) {
        Player[] sortedByExp = getPlayersSortedByExperience();
        int resultCount = Math.min(count, sortedByExp.length);
        Player[] result = new Player[resultCount];
        
        System.arraycopy(sortedByExp, 0, result, 0, resultCount);
        
        return result;
    }

}
