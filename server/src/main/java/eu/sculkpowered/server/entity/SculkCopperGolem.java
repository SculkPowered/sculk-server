package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkCopperGolem extends AbstractMob implements CopperGolem {

  public SculkCopperGolem(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.COPPER_GOLEM;
  }
}
