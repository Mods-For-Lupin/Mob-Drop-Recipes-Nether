package io.github.jason13official.mob_drops_recipes_nether.impl.common.registry;

import io.github.jason13official.monolib.platform.Services;
import io.github.jason13official.mob_drops_recipes_nether.Constants;
import io.github.jason13official.mob_drops_recipes_nether.MobDropsRecipesNether;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModTabs {

  public static CreativeModeTab MOB_DROPS_RECIPES_NETHER;

  public static void register(BiConsumer<CreativeModeTab, ResourceLocation> consumer) {

    MOB_DROPS_RECIPES_NETHER = Services.registry().tabBuilder()
        .icon(() -> new ItemStack(ModItems.NETHER_ESSENCE_COMMON))
        .title(Component.translatable("itemGroup.mobDropsRecipesNether"))
        .displayItems((itemDisplayParameters, output) -> {
          output.accept(ModItems.NETHER_ESSENCE_COMMON);
          output.accept(ModItems.NETHER_ESSENCE_UNCOMMON);
          output.accept(ModItems.NETHER_ESSENCE_RARE);
          output.accept(ModItems.NETHER_ESSENCE_EPIC);
        }).build();

    consumer.accept(MOB_DROPS_RECIPES_NETHER, MobDropsRecipesNether.identifier(Constants.MOD_ID));
  }
}
