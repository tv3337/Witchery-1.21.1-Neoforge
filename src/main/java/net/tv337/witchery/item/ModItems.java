package net.tv337.witchery.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tv337.witchery.Witchery;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Witchery.MOD_ID);

    //Simple Items
    public static final DeferredItem<Item> BAT_WOOL = ITEMS.registerSimpleItem("bat_wool");
    public static final DeferredItem<Item> BAT_BALL = ITEMS.registerSimpleItem("bat_ball");
    public static final DeferredItem<Item> BROOM = ITEMS.registerSimpleItem("broom");
    public static final DeferredItem<Item> MANDRAKE_ROOT = ITEMS.registerSimpleItem("mandrake_root");
    public static final DeferredItem<Item> BELLADONNA = ITEMS.registerSimpleItem("belladonna_flower");
    public static final DeferredItem<Item> DOG_TONGUE = ITEMS.registerSimpleItem("dog_tongue");
    public static final DeferredItem<Item> WET_JAR = ITEMS.registerSimpleItem("wet_jar");
    public static final DeferredItem<Item> CLAY_JAR = ITEMS.registerSimpleItem("clay_jar");
    public static final DeferredItem<Item> FOUL_FUME = ITEMS.registerSimpleItem("foul_fume");
    public static final DeferredItem<Item> DIAMOND_GAS = ITEMS.registerSimpleItem("diamond_gas");
    public static final DeferredItem<Item> SULFURIC_ACID = ITEMS.registerSimpleItem("sulfuric_acid");
    public static final DeferredItem<Item> HERNE_BREATH = ITEMS.registerSimpleItem("herne_breath");
    public static final DeferredItem<Item> GOD_BREATH = ITEMS.registerSimpleItem("god_breath");
    public static final DeferredItem<Item> LIFE_BREATH = ITEMS.registerSimpleItem("life_breath");
    public static final DeferredItem<Item> MAGIC_AIR = ITEMS.registerSimpleItem("magic_air");
    public static final DeferredItem<Item> BAD_LUCK = ITEMS.registerSimpleItem("bad_luck");
    public static final DeferredItem<Item> CLEAN_AIR = ITEMS.registerSimpleItem("clean_air");
    public static final DeferredItem<Item> GOD_TEAR = ITEMS.registerSimpleItem("god_tear");
    public static final DeferredItem<Item> EVIL_DUST = ITEMS.registerSimpleItem("evil_dust");
    public static final DeferredItem<Item> LIQUID_LUCK = ITEMS.registerSimpleItem("liquid_luck");
    public static final DeferredItem<Item> ROCK = ITEMS.registerSimpleItem("rock");
    public static final DeferredItem<Item> THICK_WEB = ITEMS.registerSimpleItem("thick_web");
    public static final DeferredItem<Item> GHOST_DUST = ITEMS.registerSimpleItem("ghost_dust");
    public static final DeferredItem<Item> WAYSTONE = ITEMS.registerSimpleItem("waystone");
    public static final DeferredItem<Item> WAYSTONE_BLOOD = ITEMS.registerSimpleItem("waystone_blood");
    public static final DeferredItem<Item> BONE_NEEDLE = ITEMS.registerSimpleItem("bone_needle");
    public static final DeferredItem<Item> ENDER_DEW = ITEMS.registerSimpleItem("ender_dew");
    public static final DeferredItem<Item> WATER_PLANT = ITEMS.registerSimpleItem("water_plant");
    public static final DeferredItem<Item> PREGNANT_LEATHER = ITEMS.registerSimpleItem("pregnant_leather");
    public static final DeferredItem<Item> FILTER = ITEMS.registerSimpleItem("filter");
    public static final DeferredItem<Item> DEMON_BLOOD = ITEMS.registerSimpleItem("demon_blood");
    public static final DeferredItem<Item> ENT_ARM = ITEMS.registerSimpleItem("ent_arm");
    public static final DeferredItem<Item> OWL_WING = ITEMS.registerSimpleItem("owl_wing");
    public static final DeferredItem<Item> FROG_TOE = ITEMS.registerSimpleItem("frog_toe");
    public static final DeferredItem<Item> QUARTZ_SPHERE = ITEMS.registerSimpleItem("quartz_sphere");
    public static final DeferredItem<Item> DREAM_STRING = ITEMS.registerSimpleItem("dream_string");
    public static final DeferredItem<Item> NIGHT_STRING = ITEMS.registerSimpleItem("night_string");
    public static final DeferredItem<Item> GOLD_STRING = ITEMS.registerSimpleItem("gold_string");
    public static final DeferredItem<Item> SWEET_HUNGER = ITEMS.registerSimpleItem("sweet_hunger");
    public static final DeferredItem<Item> PURE_MILK = ITEMS.registerSimpleItem("pure_milk");
    public static final DeferredItem<Item> WORMWOOD = ITEMS.registerSimpleItem("wormwood");
    public static final DeferredItem<Item> WILLPOWER = ITEMS.registerSimpleItem("willpower");
    public static final DeferredItem<Item> FEAR = ITEMS.registerSimpleItem("fear");
    public static final DeferredItem<Item> GRAVE_DUST = ITEMS.registerSimpleItem("grave_dust");
    public static final DeferredItem<Item> NULL_CATALYST = ITEMS.registerSimpleItem("null_catalyst");
    public static final DeferredItem<Item> NULL_LEATHER = ITEMS.registerSimpleItem("null_leather");
    public static final DeferredItem<Item> KOBOLD_DUST = ITEMS.registerSimpleItem("kobold_dust");
    public static final DeferredItem<Item> KOBOLD_NUGGET = ITEMS.registerSimpleItem("kobold_nugget");
    public static final DeferredItem<Item> KOBOLD_INGOT = ITEMS.registerSimpleItem("kobold_ingot");
    public static final DeferredItem<Item> WOLFSBANE = ITEMS.registerSimpleItem("wolfsbane");
    public static final DeferredItem<Item> SILVER_DEPOSIT = ITEMS.registerSimpleItem("silver_deposit");
    public static final DeferredItem<Item> TORN_PAGE = ITEMS.registerSimpleItem("torn_page");
    public static final DeferredItem<Item> BLOOD_CLOTH = ITEMS.registerSimpleItem("blood_cloth");
    public static final DeferredItem<Item> GOLD_HEART = ITEMS.registerSimpleItem("gold_heart");
    public static final DeferredItem<Item> POPPET = ITEMS.registerSimpleItem("poppet");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_0 = ITEMS.registerSimpleItem("circle_talisman_0");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_1 = ITEMS.registerSimpleItem("circle_talisman_1");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_2 = ITEMS.registerSimpleItem("circle_talisman_2");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_3 = ITEMS.registerSimpleItem("circle_talisman_3");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_4 = ITEMS.registerSimpleItem("circle_talisman_4");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_5 = ITEMS.registerSimpleItem("circle_talisman_5");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_6 = ITEMS.registerSimpleItem("circle_talisman_6");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_7 = ITEMS.registerSimpleItem("circle_talisman_7");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_8 = ITEMS.registerSimpleItem("circle_talisman_8");
    public static final DeferredItem<Item> CIRCLE_TALISMAN_9 = ITEMS.registerSimpleItem("circle_talisman_9");

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
