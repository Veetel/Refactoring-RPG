package re.forestier.edu.rpg;

import java.util.HashMap;
import java.util.Locale;

/**
 * A player of the RPG, identified by a name and an avatar.
 * Holds the player's money, health points, xp, abilities and inventory.
 */
public class Player {

    public String playerName;
    public String Avatar_name;
    private final RPGClass AvatarClass;

    public Integer money;

    public int healthpoints;
    public int currenthealthpoints;
    protected int xp;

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
            int money, Inventory inventory) {

        PlayerValidator.validate(
                money, inventory, playerName, avatar_name, avatarClass);

        this.playerName = playerName;
        this.Avatar_name = avatar_name;
        this.AvatarClass = avatarClass;
        this.money = money;
        this.inventory = inventory;
        this.abilities = UpdatePlayer.abilitiesPerTypeAndLevel()
                .get(getAvatarClass())
                .get(1);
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
        PlayerMoney.removeMoney(this, amount);
    }

    /**
     * Adds money to player.
     *
     * @param amount the amount of money to add; must be non-negative
     * @throws IllegalArgumentException if the amount is negative
     */
    public void addMoney(int amount) {
        PlayerMoney.addMoney(this, amount);
    }

    /**
     * Computes the level from the current xp
     * (level 1 at 0 xp, level 2 at 10 xp, level 3 at 27 xp,
     * level 4 at 57 xp, level 5 at 111 xp).
     *
     * @return the level of the player, between 1 and 5
     */
    public int retrieveLevel() {
        return PlayerProgression.retrieveLevel(this.xp);
    }

    /** @return the current xp of the player */
    public int getXp() {
        return this.xp;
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
        return PlayerProgression.addXp(this, xp);
    }

    /**
     * Removes health points from player.
     *
     * @param amount the number of health points to remove
     * @throws IllegalArgumentException if the resulting health is negative
     */
    public void removeHealth(int amount) {
        PlayerHealth.removeHealth(this, amount);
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

        int newBalance = Math.addExact(money, item.getValue());
        inventory.removeItem(item);
        money = newBalance;

        return true;
    }
}