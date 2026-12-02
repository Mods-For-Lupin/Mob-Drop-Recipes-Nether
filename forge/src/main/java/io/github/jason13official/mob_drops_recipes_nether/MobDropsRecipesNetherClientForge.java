package io.github.jason13official.mob_drops_recipes_nether;

import java.util.function.Consumer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class MobDropsRecipesNetherClientForge {

  public MobDropsRecipesNetherClientForge(final IEventBus modEventBus) {

    modEventBus.addListener((Consumer<FMLClientSetupEvent>) event -> MobDropsRecipesNetherClient.init());
  }
}
