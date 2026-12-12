package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkDarkOakBoat extends AbstractEntity implements DarkOakBoat {

  public SculkDarkOakBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.DARK_OAK_BOAT;
  }
}
