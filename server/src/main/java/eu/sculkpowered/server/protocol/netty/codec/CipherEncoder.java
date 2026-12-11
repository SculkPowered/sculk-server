package eu.sculkpowered.server.protocol.netty.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.papermc.crumple.CrumpleBuffers;
import io.papermc.crumple.encryption.CrumpleCipher;
import java.util.List;

public final class CipherEncoder extends MessageToMessageEncoder<ByteBuf> {

  private final CrumpleCipher cipher;

  public CipherEncoder(final CrumpleCipher cipher) {
    this.cipher = cipher;
  }

  @Override
  protected void encode(ChannelHandlerContext ctx, ByteBuf msg, List<Object> out) {
    final var compatible = CrumpleBuffers.ensureCompatible(ctx.alloc(), this.cipher, msg);
    try {
      this.cipher.process(compatible);
      out.add(compatible);
    } catch (Exception e) {
      compatible.release();
      throw e;
    }
  }

  @Override
  public void handlerRemoved(ChannelHandlerContext ctx) {
    this.cipher.close();
  }
}
