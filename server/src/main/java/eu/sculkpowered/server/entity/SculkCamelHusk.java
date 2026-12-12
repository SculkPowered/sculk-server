package eu.sculkpowered.server.entity;

import eu.sculkpowered.server.SculkServer;
import org.jetbrains.annotations.NotNull;

public final class SculkCamelHusk extends AbstractAnimal implements CamelHusk {

  public SculkCamelHusk(final SculkServer server) {
    super(server);
  }

  @Override
  public @NotNull EntityType type() {
    return EntityType.CAMEL_HUSK;
  }
}
