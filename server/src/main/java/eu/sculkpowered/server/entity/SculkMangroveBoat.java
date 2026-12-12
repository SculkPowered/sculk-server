package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkMangroveBoat extends AbstractEntity implements MangroveBoat {

  public SculkMangroveBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.MANGROVE_BOAT;
  }
}
