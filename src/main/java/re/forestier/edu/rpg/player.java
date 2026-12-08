package re.forestier.edu.rpg;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * A player of the RPG, identified by a name and an avatar.
 * Holds the player's money, health points, xp, abilities and inventory.
 */
public class Player {

    public String playerName;
    public String Avatar_name;
    private final String AvatarClass;

    public Integer money;

    public int healthpoints;
    public int currenthealthpoints;
    protected int xp;

    public HashMap<String, Integer> abilities;
    public ArrayList<String> inventory;

    /**
     * Creates a player at level 1 with no xp.
     *
     * @param playerName the name of the player; can't be null or empty
     * @param avatar_name the name of the avatar; can't be null or empty
     * @param avatarClass the class of the avatar (ADVENTURER, ARCHER, DWARF)
     * @param money the amount of money the player has; must be non-negative
     * @param inventory the player's inventory; can't be null or contain duplicates
     * @throws IllegalArgumentException if a constructor argument is invalid
     */
    public Player(String playerName, String avatar_name, String avatarClass,
                  int money, ArrayList<String> inventory) {

        PlayerValidator.validate(
                money, inventory, playerName, avatar_name, avatarClass
        );

        this.playerName = playerName;
        this.Avatar_name = avatar_name;
        this.AvatarClass = avatarClass;
        this.money = money;
        this.inventory = inventory;
        this.abilities = UpdatePlayer.abilitiesPerTypeAndLevel()
                .get(AvatarClass)
                .get(1);
    }

    /** @return the class of the avatar */
    public String getAvatarClass() {
        return AvatarClass;
    }

    /**
     * Removes money from player.
     *
     * @param amount the amount of money to remove
     * @throws IllegalArgumentException if the resulting balance is negative
     */
    public void removeMoney(int amount) {
        if (money - amount < 0) {
            throw new IllegalArgumentException(
                    "Player can't have a negative money!"
            );
        }

        money -= amount;
    }

    /**
     * Adds money to player.
     *
     * @param amount the amount of money to add; must be non-negative
     * @throws IllegalArgumentException if the amount is negative
     */
    public void addMoney(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount can't be negative!");
        }

        money += amount;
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
     * Adds xp to the player. On a level-up, a random item is added
     * to the player's inventory and the abilities of the new level are applied.
     * If several levels are crossed, only the reached level's updates
     * are applied and one item is awarded.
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
        if (currenthealthpoints - amount < 0) {
            throw new IllegalArgumentException(
                    "Player can't have a negative health!"
            );
        }

        currenthealthpoints -= amount;
    }
}