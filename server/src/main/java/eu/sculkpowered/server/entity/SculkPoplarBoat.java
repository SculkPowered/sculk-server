package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkPoplarBoat extends AbstractEntity implements PoplarBoat {

  public SculkPoplarBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.POPLAR_BOAT;
  }
}
