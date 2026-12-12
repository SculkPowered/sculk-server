package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkCherryChestBoat extends AbstractEntity implements CherryChestBoat {

  public SculkCherryChestBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.CHERRY_CHEST_BOAT;
  }
}
