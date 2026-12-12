package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkSpruceBoat extends AbstractEntity implements SpruceBoat {

  public SculkSpruceBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.SPRUCE_BOAT;
  }
}
