package re.forestier.edu.rpg;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;

public class player {
    public String playerName;
    public String Avatar_name;
    private String AvatarClass;

    public Integer money;
    private Float __real_money__;


    public int level;
    public int healthpoints;
    public int currenthealthpoints;
    protected int xp;


    public HashMap<String, Integer> abilities;
    public ArrayList<String> inventory;
    public player(String playerName, String avatar_name, String avatarClass, int money, ArrayList<String> inventory) {
        if (!avatarClass.equals("ARCHER") && !avatarClass.equals("ADVENTURER") && !avatarClass.equals("DWARF") ) {
            return;
        }


        verifyForAvailableConstruction(money, inventory, playerName, avatar_name, avatarClass);

        this.playerName = playerName;
        Avatar_name = avatar_name;
        AvatarClass = avatarClass;
        this.money = Integer.valueOf(money);
        this.inventory = inventory;
        this.abilities = UpdatePlayer.abilitiesPerTypeAndLevel().get(AvatarClass).get(1);
    }

    public String getAvatarClass () {
        return AvatarClass;
    }

    public void removeMoney(int amount) throws IllegalArgumentException {
        if (money - amount < 0) {
            throw new IllegalArgumentException("Player can't have a negative money!");
        }

        money = Integer.parseInt(money.toString()) - amount;
    }
    public void addMoney(int amount) throws IllegalArgumentException {
        var value = Integer.valueOf(amount);
        if(value == null) {
            throw new IllegalArgumentException("Amount can't be null!");
        }
        if(value < 0) {
            throw new IllegalArgumentException("Amount can't be negative!");
        }
        money = money + (value != null ? value : 0);
    }
    public int retrieveLevel() {
        // (lvl-1) * 10 + round((lvl * xplvl-1)/4)
        HashMap<Integer, Integer> levels = new HashMap<>();
        levels.put(2,10); // 1*10 + ((2*0)/4)
        levels.put(3,27); // 2*10 + ((3*10)/4)
        levels.put(4,57); // 3*10 + ((4*27)/4)
        levels.put(5,111); // 4*10 + ((5*57)/4)
        //TODO : ajouter les prochains niveaux

        if (xp < levels.get(2)) {
            return 1;
        }
        else if (xp < levels.get(3)) {return 2;
        }
        if (xp < levels.get(4)) {
            return 3;
        }
        if (xp < levels.get(5)) return 4;
        return 5;
    }

    public int getXp() {
        return this.xp;
    }


    public boolean addXp( int xp) {
        int currentLevel = retrieveLevel();
        this.xp += xp;
        int newLevel = retrieveLevel();
        UpdatePlayer updatePlayer = new UpdatePlayer();
        
        if(xp < 0) {
            throw new IllegalArgumentException("XP can't be negative!");
        }

        if (newLevel != currentLevel) {
            // Player leveled-up!
            // Give a random object
            ;
            Random random = new Random();
            inventory.add(updatePlayer.objectList[random.nextInt(updatePlayer.objectList.length - 0) + 0]);

            // Add/upgrade abilities to player
            HashMap<String, Integer> abilities = updatePlayer.abilitiesPerTypeAndLevel().get(this.getAvatarClass()).get(newLevel);
            abilities.forEach((ability, level) -> {
                abilities.put(ability, abilities.get(ability));
            });
            return true;
        }
        return false;
    }

    private void verifyForAvailableConstruction ( int money, ArrayList<String> inventory, String playerName, String avatar_name, String avatarClass) throws IllegalArgumentException {
                if (money < 0) {
            throw new IllegalArgumentException("Money can't be negative!");
        }
        if (inventory == null) {
            throw new IllegalArgumentException("Inventory can't be null!");
        }

        noDuplicateItemsInInventory(inventory);
        
    
        if (playerName == null || playerName.isEmpty()) {
            throw new IllegalArgumentException("Player name can't be null or empty!");
        }
        if (avatar_name == null || avatar_name.isEmpty()) {
            throw new IllegalArgumentException("Avatar name can't be null or empty!");
        }
        if (avatarClass == null || avatarClass.isEmpty()) {
            throw new IllegalArgumentException("Avatar class can't be null or empty!");
        }
        if(!avatarClass.equals("ARCHER") && !avatarClass.equals("ADVENTURER") && !avatarClass.equals("DWARF")) {
            throw new IllegalArgumentException("Avatar class must be one of the following: ARCHER, ADVENTURER, DWARF");
        }
    }

    private void noDuplicateItemsInInventory(ArrayList<String> inventory) throws IllegalArgumentException {
        if (inventory.size() != new ArrayList<>(new HashSet<>(inventory)).size()) {
            throw new IllegalArgumentException("Inventory can't have duplicate items!");
        }
    }

    public void removeHealth(int amount) throws IllegalArgumentException {
        if (currenthealthpoints - amount < 0) {
            throw new IllegalArgumentException("Player can't have a negative health!");
        }
        currenthealthpoints -= amount;
    }
    /*
    Ингредиенты:
        Для теста:

            250 г муки
            125 г сливочного масла (холодное)
            70 г сахара
            1 яйцо
            1 щепотка соли
     */

}