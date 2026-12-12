package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkPaleOakChestBoat extends AbstractEntity implements PaleOakChestBoat {

  public SculkPaleOakChestBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.PALE_OAK_CHEST_BOAT;
  }
}
