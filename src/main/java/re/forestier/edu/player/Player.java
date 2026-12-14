package re.forestier.edu.player;

import java.util.HashMap;
import java.util.Locale;

import re.forestier.edu.inventory.Inventory;
import re.forestier.edu.inventory.Item;
import re.forestier.edu.rpgclasses.Adventurer;
import re.forestier.edu.rpgclasses.Archer;
import re.forestier.edu.rpgclasses.Dwarf;
import re.forestier.edu.rpgclasses.RPGClass;

/**
 * A player of the RPG, identified by a name and an avatar.
 * Holds the player's money, health points, xp, abilities and inventory.
 */
public class Player {

    public String playerName;
    public String Avatar_name;
    private final RPGClass AvatarClass;

    public Wallet wallet;

    public Health healthpoints;

    public HashMap<String, Integer> abilities;
    public final Inventory inventory;

    /**
     * Creates a player at level 1 with no xp.
     *
     * @param playerName  the name of the player; can't be null or empty
     * @param avatar_name the name of the avatar; can't be null or empty
     * @param avatarClass the avatar's RPG class, initially at level 1
     * @param money       the amount of money the player has; must be non-negative
     * @param inventory   the player's inventory; can't be null or contain
     *                    duplicates
     * @throws IllegalArgumentException if a constructor argument is invalid
     */
    public Player(String playerName, String avatar_name, RPGClass avatarClass,
            int money, Inventory inventory) throws IllegalArgumentException {

  

        this.healthpoints = new Health(100);
        this.playerName = playerName;
        this.Avatar_name = avatar_name;
        this.AvatarClass = avatarClass;
        this.wallet = new Wallet(money);
        this.inventory = inventory;
        if(!this.validate()){
            throw new IllegalArgumentException("Player validation failed!");
        }
        this.abilities = this.AvatarClass.abilitiesPerTypeAndLevel().get(this.AvatarClass.getLevel());
    }

    /** @return the avatar class name in the legacy uppercase format */
    public String getAvatarClass() {
        return AvatarClass.getClassName().toUpperCase(Locale.ROOT);
    }

    /** @return the avatar's RPG class */
    RPGClass getRPGClass() {
        return AvatarClass;
    }

    /**
     * Removes money from player.
     *
     * @param amount the amount of money to remove
     * @throws IllegalArgumentException if the resulting balance is negative
     */
    public void removeMoney(int amount) {
        wallet.removeMoney( amount);
    }

    /**
     * Adds money to player.
     *
     * @param amount the amount of money to add; must be non-negative
     * @throws IllegalArgumentException if the amount is negative
     */
    public void addMoney(int amount) {
        wallet.addMoney(amount);
    }

    /**
     * Computes the level from the current xp
     * (level 1 at 0 xp, level 2 at 10 xp, level 3 at 27 xp,
     * level 4 at 57 xp, level 5 at 111 xp).
     *
     * @return the level of the player, between 1 and 5
     */
    public int retrieveLevel() {
        return this.AvatarClass.getXPLevel();
    }

    /** @return the current xp of the player */
    public int getXp() {
        return this.AvatarClass.getXPValue();
    }

    /**
     * Adds xp to the player. On a level-up, a random reward is added
     * if the inventory has enough remaining capacity.
     * If several levels are crossed, only the reached level's ability
     * updates are applied and one reward is attempted.
     *
     * @param xp the gained xp to add; must be non-negative
     * @return true if the player leveled-up, false otherwise
     * @throws IllegalArgumentException if the xp is negative
     */
    public boolean addXp(int xp) {
        boolean levelUp = this.AvatarClass.addXP(xp);
        if(!levelUp) {
            return false;
        }
        updateAbilities();
        addItem(this.AvatarClass.getRandomReward());
        return true;
    }

    /**
     * Removes health points from player.
     *
     * @param amount the number of health points to remove
     * @throws IllegalArgumentException if the resulting health is negative
     */
    public void removeHealth(int amount) {
        this.healthpoints.removeHealth(amount);
    }

    /**
     * Adds an item if the inventory's maximum weight is not exceeded.
     *
     * @param item the item to add; must not be null
     * @return true if added, false if the item is too heavy
     * @throws IllegalArgumentException if item is null
     */
    public boolean addItem(Item item) {
        return inventory.addItem(item);
    }

    /**
     * Sells one occurrence of an item owned by the player.
     * The item is removed and its value is added to the player's money.
     *
     * @param item the item instance to sell; must not be null
     * @return true if sold, false if the item is absent
     * @throws IllegalArgumentException if item is null
     * @throws ArithmeticException      if the resulting balance exceeds
     *                                  Integer.MAX_VALUE
     */
    public boolean sell(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item can't be null!");
        }

        if (!inventory.getItems().contains(item)) {
            return false;
        }

        int newBalance = Math.addExact(wallet.getAmount(), item.getValue());
        inventory.removeItem(item);
        wallet = new Wallet(newBalance);

        return true;
    }

        /**
     * Advances the player's RPG class and refreshes its current abilities.
     * The player must be at the required level to advance.
     */
    private void updateAbilities() {
        this.abilities = this.AvatarClass.getStats();   
        this.abilities.values().removeIf(value -> value == 0);
    }
    /**
     * Checks if the player is knocked out (health points are 0).
     * @return true if the player is knocked out, false otherwise
     * @throws IllegalArgumentException if the player is null
     */
    boolean isKO()throws IllegalArgumentException {
        return this.healthpoints.isKO();
    }

    /**
     * Heals the player to full health.
     */
    public void heal() {
        this.healthpoints.heal();
    }
    public int getHealthPoints() {
        return this.healthpoints.getHP();
    }
    public int getMaxHealthPoints() {
        return this.healthpoints.getMaxHP();
    }

    public void heal(int amount) {
        this.healthpoints.heal(amount);
    }

    public int getAmount() {
        return this.wallet.getAmount();
    }

    

    private boolean validate() {

        if (this.getAmount() < 0) {
            throw new IllegalArgumentException("Money can't be negative!");
        }

        if (this.inventory == null) {
            throw new IllegalArgumentException("Inventory can't be null!");
        }

        noDuplicateItemsInInventory(this.inventory);

        if (this.playerName == null || this.playerName.isEmpty()) {
            throw new IllegalArgumentException(
                    "Player name can't be null or empty!");
        }

        if (this.Avatar_name == null || this.Avatar_name.isEmpty()) {
            throw new IllegalArgumentException(
                    "Avatar name can't be null or empty!");
        }

        if (this.AvatarClass == null) {
            throw new IllegalArgumentException(
                    "Avatar class can't be null or empty!");
        }

        if (!(this.AvatarClass instanceof Archer)
                && !(this.AvatarClass instanceof Adventurer)
                && !(this.AvatarClass instanceof Dwarf)) {
            throw new IllegalArgumentException(
                    "Avatar class must be one of the following: "
                            + "ARCHER, ADVENTURER, DWARF");
        }

        if (this.AvatarClass.getLevel() != 1) {
            throw new IllegalArgumentException(
                    "Avatar class must be at level 1 when creating a player!");
        }

        return true;
    }

    /**
     * Checks that the initial inventory contains no duplicate items.
     *
     * @param inventory the inventory to check; must not be null
     * @throws IllegalArgumentException if two items have identical properties
     */
    private void noDuplicateItemsInInventory(Inventory inventory) {
        var items = inventory.getItems();

        for (int i = 0; i < items.size(); i++) {
            for (int j = i + 1; j < items.size(); j++) {
                Item first = items.get(i);
                Item second = items.get(j);

                if (first.getName().equals(second.getName())
                        && first.getDescription().equals(second.getDescription())
                        && first.getWeight() == second.getWeight()
                        && first.getValue() == second.getValue()) {
                    throw new IllegalArgumentException(
                            "Inventory can't have duplicate items!");
                }
            }
        }
    }
}