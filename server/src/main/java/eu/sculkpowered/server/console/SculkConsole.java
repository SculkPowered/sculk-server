package eu.sculkpowered.server.console;

import eu.sculkpowered.server.SculkServer;
import eu.sculkpowered.server.command.CommandSource;
import io.papermc.pearl.console.ConsoleKeys;
import io.papermc.pearl.console.PearlConsole;
import io.papermc.pearl.console.log4j.PearlConsoleAppender;
import net.kyori.adventure.chat.ChatType;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.permission.PermissionChecker;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.util.TriState;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.io.IoBuilder;
import org.jetbrains.annotations.NotNull;
import org.jline.reader.Candidate;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;

public final class SculkConsole implements CommandSource {

  private static final Logger LOGGER = LogManager.getLogger(SculkConsole.class);
  private static final ComponentLogger COMPONENT_LOGGER = ComponentLogger.logger(
      SculkConsole.class);

  private final SculkServer server;
  private final Pointers pointers = Pointers.builder()
      .withStatic(Identity.NAME, "CONSOLE")
      .withStatic(PermissionChecker.POINTER, PermissionChecker.always(TriState.TRUE))
      .build();
  private PearlConsole console;

  public SculkConsole(final SculkServer server) {
    this.server = server;
  }

  public void setupStreams() {
    System.setOut(IoBuilder.forLogger(LOGGER).setLevel(Level.INFO).buildPrintStream());
    System.setErr(IoBuilder.forLogger(LOGGER).setLevel(Level.ERROR).buildPrintStream());
  }

  public void start() {
    this.console = PearlConsole.builder()
        .logger(COMPONENT_LOGGER)
        .commands(line -> {
          final String command = line.trim();
          if (!command.isEmpty()) {
            this.server.commandHandler().execute(this.server.consoleCommandSource(), command);
          }
        })
        .terminal(terminal-> terminal
            .reader(this::buildReader)
            .onInterrupt(line -> {
              if (line.isEmpty()) {
                this.server.shutdown(true);
              }
            })
            .onEndOfFile(() -> this.server.shutdown(true)))
        .build();
    PearlConsoleAppender.attach(this.console);
    this.console.run();
  }

  private LineReader buildReader(final LineReaderBuilder builder) {
    final LineReader lineReader = builder
        .appName("Sculk-Server")
        .completer((_, line, candidates) -> {
          try {
            final var suggestions = this.server.commandHandler()
                .suggestions(this, line.line()).join();
            for (final var suggestion : suggestions.getList()) {
              candidates.add(new Candidate(suggestion.getText()));
            }
          } catch (Exception e) {
            LOGGER.error("Exception during terminal completion", e);
          }
        })
        .build();
    ConsoleKeys.bindKeypad(lineReader);
    return lineReader;
  }

  public void stopping() {
    if (this.console != null) {
      this.console.stopping();
    }
  }

  @Override
  public boolean hasPermission(@NotNull String permission) {
    return true;
  }

  @Override
  public void sendMessage(@NotNull Component message) {
    COMPONENT_LOGGER.info(message);
  }

  @Override
  public void sendMessage(@NotNull Component message, ChatType.@NotNull Bound boundChatType) {
    COMPONENT_LOGGER.info(message);
  }

  @Override
  public @NotNull Pointers pointers() {
    return this.pointers;
  }
}
