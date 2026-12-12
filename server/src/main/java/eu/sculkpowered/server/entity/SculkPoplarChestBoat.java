package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkPoplarChestBoat extends AbstractEntity implements PoplarChestBoat {

  public SculkPoplarChestBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.POPLAR_CHEST_BOAT;
  }
}
