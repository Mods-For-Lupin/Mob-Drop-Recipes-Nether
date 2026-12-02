package io.github.jason13official.mob_drops_recipes_nether.impl.common.registry;

import io.github.jason13official.mob_drops_recipes_nether.MobDropsRecipesNether;
import java.util.function.BiConsumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Rarity;

public class ModItems {

  public static Item NETHER_ESSENCE_COMMON;
  public static Item NETHER_ESSENCE_UNCOMMON;
  public static Item NETHER_ESSENCE_RARE;
  public static Item NETHER_ESSENCE_EPIC;

  public static void register(BiConsumer<Item, ResourceLocation> consumer) {

    NETHER_ESSENCE_COMMON = new Item(new Properties().stacksTo(16).rarity(Rarity.COMMON));
    NETHER_ESSENCE_UNCOMMON = new Item(new Properties().stacksTo(8).rarity(Rarity.UNCOMMON));
    NETHER_ESSENCE_RARE = new Item(new Properties().stacksTo(4).rarity(Rarity.RARE));
    NETHER_ESSENCE_EPIC = new Item(new Properties().stacksTo(1).rarity(Rarity.EPIC));

    consumer.accept(NETHER_ESSENCE_COMMON, MobDropsRecipesNether.identifier("nether_essence_common"));
    consumer.accept(NETHER_ESSENCE_UNCOMMON, MobDropsRecipesNether.identifier("nether_essence_uncommon"));
    consumer.accept(NETHER_ESSENCE_RARE, MobDropsRecipesNether.identifier("nether_essence_rare"));
    consumer.accept(NETHER_ESSENCE_EPIC, MobDropsRecipesNether.identifier("nether_essence_epic"));
  }
}
