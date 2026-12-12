package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkAcaciaBoat extends AbstractEntity implements AcaciaBoat {

  public SculkAcaciaBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.ACACIA_BOAT;
  }
}
