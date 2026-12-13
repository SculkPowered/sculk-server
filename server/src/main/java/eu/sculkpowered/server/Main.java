package eu.sculkpowered.server;

import io.papermc.pearl.console.log4j.ConsoleShutdown;

public final class Main {

  static {
    System.setProperty("java.util.logging.manager", "org.apache.logging.log4j.jul.LogManager");

    ConsoleShutdown.disableDefaultHooks();
  }

  static void main() {
    final SculkServer server = new SculkServer();

    Runtime.getRuntime().addShutdownHook(
        new Thread(() -> server.shutdown(false), "Sculk Shutdown Thread"));
  }
}
