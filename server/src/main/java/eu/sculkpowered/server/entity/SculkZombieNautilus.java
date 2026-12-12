package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkZombieNautilus extends AbstractTameableAnimal implements ZombieNautilus {

  public SculkZombieNautilus(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.ZOMBIE_NAUTILUS;
  }
}
