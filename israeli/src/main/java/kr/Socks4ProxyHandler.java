/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest
 *  io.netty.handler.codec.socksx.v4.Socks4ClientDecoder
 *  io.netty.handler.codec.socksx.v4.Socks4ClientEncoder
 *  io.netty.handler.codec.socksx.v4.Socks4CommandResponse
 *  io.netty.handler.codec.socksx.v4.Socks4CommandStatus
 *  io.netty.handler.codec.socksx.v4.Socks4CommandType
 */
package kr;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest;
import io.netty.handler.codec.socksx.v4.Socks4ClientDecoder;
import io.netty.handler.codec.socksx.v4.Socks4ClientEncoder;
import io.netty.handler.codec.socksx.v4.Socks4CommandResponse;
import io.netty.handler.codec.socksx.v4.Socks4CommandStatus;
import io.netty.handler.codec.socksx.v4.Socks4CommandType;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import kr.ProxyConnectException;
import kr.ProxyHandler;

public final class Socks4ProxyHandler
extends ProxyHandler {
    private static final String ln = "socks4";
    private static final String oek = "username";
    private final String qdq;
    private String yd;
    private String xmh;

    public Socks4ProxyHandler(SocketAddress proxyAddress) {
        this(proxyAddress, null);
    }

    public Socks4ProxyHandler(SocketAddress proxyAddress, String username) {
        super(proxyAddress);
        if (username != null && username.isEmpty()) {
            username = null;
        }
        this.qdq = username;
    }

    @Override
    public String protocol() {
        return ln;
    }

    @Override
    public String authScheme() {
        return this.qdq != null ? oek : "none";
    }

    public String njd() {
        return this.qdq;
    }

    @Override
    protected void addCodec(ChannelHandlerContext ctx) throws Exception {
        ChannelPipeline p = ctx.pipeline();
        String name = ctx.name();
        Socks4ClientDecoder decoder = new Socks4ClientDecoder();
        p.addBefore(name, null, (ChannelHandler)decoder);
        this.yd = p.context((ChannelHandler)decoder).name();
        this.xmh = this.yd + ".encoder";
        p.addBefore(name, this.xmh, (ChannelHandler)Socks4ClientEncoder.INSTANCE);
    }

    @Override
    protected void removeEncoder(ChannelHandlerContext ctx) throws Exception {
        ChannelPipeline p = ctx.pipeline();
        p.remove(this.xmh);
    }

    @Override
    protected void removeDecoder(ChannelHandlerContext ctx) throws Exception {
        ChannelPipeline p = ctx.pipeline();
        p.remove(this.yd);
    }

    @Override
    protected Object newInitialMessage(ChannelHandlerContext ctx) throws Exception {
        InetSocketAddress raddr = (InetSocketAddress)this.destinationAddress();
        String rhost = raddr.isUnresolved() ? raddr.getHostString() : raddr.getAddress().getHostAddress();
        return new DefaultSocks4CommandRequest(Socks4CommandType.CONNECT, rhost, raddr.getPort(), this.qdq != null ? this.qdq : "");
    }

    @Override
    protected boolean handleResponse(ChannelHandlerContext ctx, Object response) throws Exception {
        Socks4CommandResponse res = (Socks4CommandResponse)response;
        Socks4CommandStatus status = res.status();
        if (status == Socks4CommandStatus.SUCCESS) {
            return true;
        }
        throw new ProxyConnectException(this.exceptionMessage("status: " + String.valueOf(status)));
    }
}

