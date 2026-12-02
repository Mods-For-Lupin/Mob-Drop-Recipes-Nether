package io.github.jason13official.mob_drops_recipes_nether.impl.common.registry;

import io.github.jason13official.mob_drops_recipes_nether.Constants;
import io.github.jason13official.mob_drops_recipes_nether.MobDropsRecipesNether;
import io.github.jason13official.mob_drops_recipes_nether.platform.Services;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModTabs {

  public static CreativeModeTab NETHER;

  public static void register(BiConsumer<CreativeModeTab, Identifier> consumer) {

    NETHER = Services.PLATFORM.tabBuilder()
        .icon(() -> new ItemStack(ModItems.NETHER_ESSENCE_COMMON))
        .title(Component.translatable("itemGroup.mobDropsRecipesNether"))
        .displayItems((itemDisplayParameters, output) -> {
          output.accept(ModItems.NETHER_ESSENCE_COMMON);
          output.accept(ModItems.NETHER_ESSENCE_UNCOMMON);
          output.accept(ModItems.NETHER_ESSENCE_RARE);
          output.accept(ModItems.NETHER_ESSENCE_EPIC);
        }).build();

    consumer.accept(NETHER, MobDropsRecipesNether.identifier(Constants.MOD_ID));
  }
}
