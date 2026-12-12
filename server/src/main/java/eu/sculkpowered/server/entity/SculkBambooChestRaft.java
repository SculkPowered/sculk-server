package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkBambooChestRaft extends AbstractEntity implements BambooChestRaft {

  public SculkBambooChestRaft(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.BAMBOO_CHEST_RAFT;
  }
}
