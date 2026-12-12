package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkMangroveChestBoat extends AbstractEntity implements MangroveChestBoat {

  public SculkMangroveChestBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.MANGROVE_CHEST_BOAT;
  }
}
