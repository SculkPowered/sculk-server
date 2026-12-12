package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkJungleBoat extends AbstractEntity implements JungleBoat {

  public SculkJungleBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.JUNGLE_BOAT;
  }
}
