package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkSplashPotion extends AbstractEntity implements SplashPotion {

  public SculkSplashPotion(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.SPLASH_POTION;
  }
}
