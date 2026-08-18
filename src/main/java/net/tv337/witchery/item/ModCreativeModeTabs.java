package net.tv337.witchery.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tv337.witchery.Witchery;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Witchery.MOD_ID);


    public static final Supplier<CreativeModeTab> WITCHERY_CREATIVE_TAB = CREATIVE_MODE_TABS.register("witchery_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemgroup.witchery_extended.witchery_tab"))
            .icon(() -> new ItemStack(ModItems.BROOM.get()))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModItems.BROOM);
                output.accept(ModItems.BAD_LUCK);
                output.accept(ModItems.BAT_BALL);
                output.accept(ModItems.BAT_WOOL);
                output.accept(ModItems.MANDRAKE_ROOT);
                output.accept(ModItems.BELLADONNA);
                output.accept(ModItems.DOG_TONGUE);
                output.accept(ModItems.WET_JAR);
                output.accept(ModItems.CLAY_JAR);
                output.accept(ModItems.FOUL_FUME);
                output.accept(ModItems.DIAMOND_GAS);
                output.accept(ModItems.SULFURIC_ACID);
                output.accept(ModItems.HERNE_BREATH);
                output.accept(ModItems.GOD_BREATH);
                output.accept(ModItems.GOD_TEAR);
                output.accept(ModItems.LIFE_BREATH);
                output.accept(ModItems.MAGIC_AIR);
                output.accept(ModItems.CLEAN_AIR);
                output.accept(ModItems.EVIL_DUST);
                output.accept(ModItems.LIQUID_LUCK);
                output.accept(ModItems.ROCK);
                output.accept(ModItems.THICK_WEB);
                output.accept(ModItems.GHOST_DUST);
                output.accept(ModItems.WAYSTONE);
                output.accept(ModItems.WAYSTONE_BLOOD);
                output.accept(ModItems.BONE_NEEDLE);
                output.accept(ModItems.ENDER_DEW);
                output.accept(ModItems.WATER_PLANT);
                output.accept(ModItems.PREGNANT_LEATHER);
                output.accept(ModItems.FILTER);
                output.accept(ModItems.DEMON_BLOOD);
                output.accept(ModItems.ENT_ARM);
                output.accept(ModItems.OWL_WING);
                output.accept(ModItems.FROG_TOE);
                output.accept(ModItems.QUARTZ_SPHERE);
                output.accept(ModItems.DREAM_STRING);
                output.accept(ModItems.NIGHT_STRING);
                output.accept(ModItems.GOLD_STRING);
                output.accept(ModItems.SWEET_HUNGER);
                output.accept(ModItems.PURE_MILK);
                output.accept(ModItems.WORMWOOD);
                output.accept(ModItems.WILLPOWER);
                output.accept(ModItems.FEAR);
                output.accept(ModItems.GRAVE_DUST);
                output.accept(ModItems.NULL_CATALYST);
                output.accept(ModItems.NULL_LEATHER);
                output.accept(ModItems.KOBOLD_DUST);
                output.accept(ModItems.KOBOLD_NUGGET);
                output.accept(ModItems.KOBOLD_INGOT);
                output.accept(ModItems.WOLFSBANE);
                output.accept(ModItems.SILVER_DEPOSIT);
                output.accept(ModItems.TORN_PAGE);
                output.accept(ModItems.BLOOD_CLOTH);
                output.accept(ModItems.GOLD_HEART);
                output.accept(ModItems.POPPET);
                output.accept(ModItems.CIRCLE_TALISMAN_0);
                output.accept(ModItems.CIRCLE_TALISMAN_1);
                output.accept(ModItems.CIRCLE_TALISMAN_2);
                output.accept(ModItems.CIRCLE_TALISMAN_3);
                output.accept(ModItems.CIRCLE_TALISMAN_4);
                output.accept(ModItems.CIRCLE_TALISMAN_5);
                output.accept(ModItems.CIRCLE_TALISMAN_6);
                output.accept(ModItems.CIRCLE_TALISMAN_7);
                output.accept(ModItems.CIRCLE_TALISMAN_8);
                output.accept(ModItems.CIRCLE_TALISMAN_9);
            }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
