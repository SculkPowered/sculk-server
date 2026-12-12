package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkBambooRaft extends AbstractEntity implements BambooRaft {

  public SculkBambooRaft(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.BAMBOO_RAFT;
  }
}
