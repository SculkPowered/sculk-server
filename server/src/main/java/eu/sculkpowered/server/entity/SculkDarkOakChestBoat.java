package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkDarkOakChestBoat extends AbstractEntity implements DarkOakChestBoat {

  public SculkDarkOakChestBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.DARK_OAK_CHEST_BOAT;
  }
}
