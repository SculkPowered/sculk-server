package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkAcaciaChestBoat extends AbstractEntity implements AcaciaChestBoat {

  public SculkAcaciaChestBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.ACACIA_CHEST_BOAT;
  }
}
