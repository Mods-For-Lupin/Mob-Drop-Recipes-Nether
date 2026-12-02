package io.github.jason13official.mob_drops_recipes_nether;

import java.util.function.Consumer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

public class MobDropsRecipesNetherClientNeoForge {

  public MobDropsRecipesNetherClientNeoForge(final IEventBus modEventBus) {

    modEventBus.addListener((Consumer<FMLClientSetupEvent>) event -> MobDropsRecipesNetherClient.init());
  }
}
