package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkSulfurCube extends AbstractMob implements SulfurCube {

  public SculkSulfurCube(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.SULFUR_CUBE;
  }
}
