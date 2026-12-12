package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkPaleOakBoat extends AbstractEntity implements PaleOakBoat {

  public SculkPaleOakBoat(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.PALE_OAK_BOAT;
  }
}
