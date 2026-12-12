package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkOakChestBoat extends AbstractEntity implements OakChestBoat {

  public SculkOakChestBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.OAK_CHEST_BOAT;
  }
}
