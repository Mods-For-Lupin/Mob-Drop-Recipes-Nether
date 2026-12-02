package io.github.jason13official.mob_drops_recipes_nether.impl.common.registry;

import io.github.jason13official.mob_drops_recipes_nether.MobDropsRecipesNether;
import java.util.function.BiConsumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {

  public static Item NETHER_ESSENCE_COMMON;
  public static Item NETHER_ESSENCE_UNCOMMON;
  public static Item NETHER_ESSENCE_RARE;
  public static Item NETHER_ESSENCE_EPIC;

  public static void register(BiConsumer<Item, ResourceLocation> consumer) {

    NETHER_ESSENCE_COMMON = register(consumer, "nether_essence_common", 16, Rarity.COMMON);
    NETHER_ESSENCE_UNCOMMON = register(consumer, "nether_essence_uncommon", 8, Rarity.UNCOMMON);
    NETHER_ESSENCE_RARE = register(consumer, "nether_essence_rare", 4, Rarity.RARE);
    NETHER_ESSENCE_EPIC = register(consumer, "nether_essence_epic", 1, Rarity.EPIC);
  }

  private static Item register(BiConsumer<Item, ResourceLocation> consumer, String name, int stackSize, Rarity rarity) {

    Item item = new Item(new Item.Properties().stacksTo(stackSize).rarity(rarity));
    consumer.accept(item, MobDropsRecipesNether.identifier(name));
    return item;
  }
}
