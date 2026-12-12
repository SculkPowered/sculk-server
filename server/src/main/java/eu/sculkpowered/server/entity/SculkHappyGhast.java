package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkHappyGhast extends AbstractAnimal implements HappyGhast {

  public SculkHappyGhast(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.HAPPY_GHAST;
  }
}
