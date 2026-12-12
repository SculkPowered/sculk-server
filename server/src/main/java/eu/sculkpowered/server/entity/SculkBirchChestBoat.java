package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkBirchChestBoat extends AbstractEntity implements BirchChestBoat {

  public SculkBirchChestBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.BIRCH_CHEST_BOAT;
  }
}
