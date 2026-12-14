package re.forestier.edu.inventory;

import java.util.List;

/**
 * Defines the available level-up rewards.
 * Weights are expressed in grams and values in player money units.
 * These values are project choices and can be adjusted here.
 */
public final class ItemCatalog {

    public static final Item LOOKOUT_RING = new Item(
            "Lookout Ring",
            "Prevents surprise attacks",
            50, 30
    );

    public static final Item SCROLL_OF_STUPIDITY = new Item(
            "Scroll of Stupidity",
            "INT-2 when applied to an enemy",
            100, 20
    );

    public static final Item DRAUPNIR = new Item(
            "Draupnir",
            "Increases XP gained by 100%",
            50, 100
    );

    public static final Item MAGIC_CHARM = new Item(
            "Magic Charm",
            "Magic +10 for 5 rounds",
            100, 40
    );

    public static final Item RUNE_STAFF_OF_CURSE = new Item(
            "Rune Staff of Curse",
            "May burn your ennemies... Or yourself. Who knows?",
            2000, 80
    );

    public static final Item COMBAT_EDGE = new Item(
            "Combat Edge",
            "Well, that's an edge",
            1500, 60
    );

    public static final Item HOLY_ELIXIR = new Item(
            "Holy Elixir",
            "Recover your HP",
            250, 25
    );

    private static final List<Item> REWARDS = List.of(
            LOOKOUT_RING,
            SCROLL_OF_STUPIDITY,
            DRAUPNIR,
            MAGIC_CHARM,
            RUNE_STAFF_OF_CURSE,
            COMBAT_EDGE,
            HOLY_ELIXIR
    );

    private ItemCatalog() {
    }

    /**
     * Returns the available level-up rewards.
     *
     * @return an unmodifiable list of reward items
     */
    public static List<Item> getRewards() {
        return REWARDS;
    }
}