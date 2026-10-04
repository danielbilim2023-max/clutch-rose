/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest
 *  io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest
 *  io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest
 *  io.netty.handler.codec.socksx.v5.Socks5AddressType
 *  io.netty.handler.codec.socksx.v5.Socks5AuthMethod
 *  io.netty.handler.codec.socksx.v5.Socks5ClientEncoder
 *  io.netty.handler.codec.socksx.v5.Socks5CommandResponse
 *  io.netty.handler.codec.socksx.v5.Socks5CommandResponseDecoder
 *  io.netty.handler.codec.socksx.v5.Socks5CommandStatus
 *  io.netty.handler.codec.socksx.v5.Socks5CommandType
 *  io.netty.handler.codec.socksx.v5.Socks5InitialRequest
 *  io.netty.handler.codec.socksx.v5.Socks5InitialResponse
 *  io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder
 *  io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse
 *  io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder
 *  io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus
 *  io.netty.util.NetUtil
 *  io.netty.util.internal.StringUtil
 */
package kr;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest;
import io.netty.handler.codec.socksx.v5.Socks5AddressType;
import io.netty.handler.codec.socksx.v5.Socks5AuthMethod;
import io.netty.handler.codec.socksx.v5.Socks5ClientEncoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponse;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandStatus;
import io.netty.handler.codec.socksx.v5.Socks5CommandType;
import io.netty.handler.codec.socksx.v5.Socks5InitialRequest;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponse;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Collections;
import kr.ProxyConnectException;
import kr.ProxyHandler;

public final class Socks5ProxyHandler
extends ProxyHandler {
    private static final String ln = "socks5";
    private static final String goj = "password";
    private static final Socks5InitialRequest zm = new DefaultSocks5InitialRequest(Collections.singletonList(Socks5AuthMethod.NO_AUTH));
    private static final Socks5InitialRequest cdt = new DefaultSocks5InitialRequest(Arrays.asList(Socks5AuthMethod.NO_AUTH, Socks5AuthMethod.PASSWORD));
    private final String qdq;
    private final String sx;
    private String yd;
    private String xmh;

    public Socks5ProxyHandler(SocketAddress proxyAddress) {
        this(proxyAddress, null, null);
    }

    public Socks5ProxyHandler(SocketAddress proxyAddress, String username, String password) {
        super(proxyAddress);
        if (username != null && username.isEmpty()) {
            username = null;
        }
        if (password != null && password.isEmpty()) {
            password = null;
        }
        this.qdq = username;
        this.sx = password;
    }

    @Override
    public String protocol() {
        return ln;
    }

    @Override
    public String authScheme() {
        return this.pxe() == Socks5AuthMethod.PASSWORD ? goj : "none";
    }

    public String wd() {
        return this.qdq;
    }

    public String cmf() {
        return this.sx;
    }

    @Override
    protected void addCodec(ChannelHandlerContext ctx) throws Exception {
        ChannelPipeline p = ctx.pipeline();
        String name = ctx.name();
        Socks5InitialResponseDecoder decoder = new Socks5InitialResponseDecoder();
        p.addBefore(name, null, (ChannelHandler)decoder);
        this.yd = p.context((ChannelHandler)decoder).name();
        this.xmh = this.yd + ".encoder";
        p.addBefore(name, this.xmh, (ChannelHandler)Socks5ClientEncoder.DEFAULT);
    }

    @Override
    protected void removeEncoder(ChannelHandlerContext ctx) throws Exception {
        ctx.pipeline().remove(this.xmh);
    }

    @Override
    protected void removeDecoder(ChannelHandlerContext ctx) throws Exception {
        ChannelPipeline p = ctx.pipeline();
        if (p.context(this.yd) != null) {
            p.remove(this.yd);
        }
    }

    @Override
    protected Object newInitialMessage(ChannelHandlerContext ctx) throws Exception {
        return this.pxe() == Socks5AuthMethod.PASSWORD ? cdt : zm;
    }

    @Override
    protected boolean handleResponse(ChannelHandlerContext ctx, Object response) throws Exception {
        if (response instanceof Socks5InitialResponse) {
            Socks5InitialResponse res = (Socks5InitialResponse)response;
            Socks5AuthMethod authMethod = this.pxe();
            Socks5AuthMethod resAuthMethod = res.authMethod();
            if (resAuthMethod != Socks5AuthMethod.NO_AUTH && resAuthMethod != authMethod) {
                throw new ProxyConnectException(this.exceptionMessage("unexpected authMethod: " + String.valueOf(res.authMethod())));
            }
            if (resAuthMethod == Socks5AuthMethod.NO_AUTH) {
                this.ju(ctx);
            } else {
                if (resAuthMethod != Socks5AuthMethod.PASSWORD) {
                    throw new Error();
                }
                ctx.pipeline().replace(this.yd, this.yd, (ChannelHandler)new Socks5PasswordAuthResponseDecoder());
                this.sendToProxyServer(new DefaultSocks5PasswordAuthRequest(this.qdq != null ? this.qdq : "", this.sx != null ? this.sx : ""));
            }
            return false;
        }
        if (response instanceof Socks5PasswordAuthResponse) {
            Socks5PasswordAuthResponse res = (Socks5PasswordAuthResponse)response;
            if (res.status() != Socks5PasswordAuthStatus.SUCCESS) {
                throw new ProxyConnectException(this.exceptionMessage("authStatus: " + String.valueOf(res.status())));
            }
            this.ju(ctx);
            return false;
        }
        Socks5CommandResponse res = (Socks5CommandResponse)response;
        if (res.status() != Socks5CommandStatus.SUCCESS) {
            throw new ProxyConnectException(this.exceptionMessage("status: " + String.valueOf(res.status())));
        }
        return true;
    }

    private Socks5AuthMethod pxe() {
        Socks5AuthMethod authMethod = this.qdq == null && this.sx == null ? Socks5AuthMethod.NO_AUTH : Socks5AuthMethod.PASSWORD;
        return authMethod;
    }

    private void ju(ChannelHandlerContext ctx) throws Exception {
        String rhost;
        Socks5AddressType addrType;
        InetSocketAddress raddr = (InetSocketAddress)this.destinationAddress();
        if (raddr.isUnresolved()) {
            addrType = Socks5AddressType.DOMAIN;
            rhost = raddr.getHostString();
        } else {
            rhost = raddr.getAddress().getHostAddress();
            if (NetUtil.isValidIpV4Address((String)rhost)) {
                addrType = Socks5AddressType.IPv4;
            } else {
                if (!NetUtil.isValidIpV6Address((String)rhost)) {
                    throw new ProxyConnectException(this.exceptionMessage("unknown address type: " + StringUtil.simpleClassName((Object)rhost)));
                }
                addrType = Socks5AddressType.IPv6;
            }
        }
        ctx.pipeline().replace(this.yd, this.yd, (ChannelHandler)new Socks5CommandResponseDecoder());
        this.sendToProxyServer(new DefaultSocks5CommandRequest(Socks5CommandType.CONNECT, addrType, rhost, raddr.getPort()));
    }
}

