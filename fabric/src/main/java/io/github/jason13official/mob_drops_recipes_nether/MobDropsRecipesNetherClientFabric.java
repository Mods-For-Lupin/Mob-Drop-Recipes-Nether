package io.github.jason13official.mob_drops_recipes_nether;

import net.fabricmc.api.ClientModInitializer;

public class MobDropsRecipesNetherClientFabric implements ClientModInitializer {

  @Override
  public void onInitializeClient() {

    MobDropsRecipesNetherClient.init();
  }
}
