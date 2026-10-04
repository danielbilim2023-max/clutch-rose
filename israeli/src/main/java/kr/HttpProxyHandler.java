/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  io.netty.handler.codec.base64.Base64
 *  io.netty.handler.codec.http.DefaultFullHttpRequest
 *  io.netty.handler.codec.http.HttpHeaderNames
 *  io.netty.handler.codec.http.HttpHeaders
 *  io.netty.handler.codec.http.HttpMethod
 *  io.netty.handler.codec.http.HttpResponse
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.netty.handler.codec.http.HttpUtil
 *  io.netty.handler.codec.http.HttpVersion
 *  io.netty.handler.codec.http.LastHttpContent
 *  io.netty.util.AsciiString
 *  io.netty.util.CharsetUtil
 *  io.netty.util.internal.ObjectUtil
 */
package kr;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.base64.Base64;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import kr.HttpCodecBridge;
import kr.HttpProxyConnectException;
import kr.ProxyHandler;

public final class HttpProxyHandler
extends ProxyHandler {
    private static final String ln = "http";
    private static final String sy = "basic";
    private final HttpCodecBridge lg = new HttpCodecBridge();
    private final String qdq;
    private final String sx;
    private final CharSequence kc;
    private final HttpHeaders we;
    private final boolean kzm;
    private HttpResponseStatus dj;
    private HttpHeaders xe;

    public HttpProxyHandler(SocketAddress proxyAddress) {
        this(proxyAddress, null);
    }

    public HttpProxyHandler(SocketAddress proxyAddress, HttpHeaders headers) {
        this(proxyAddress, headers, false);
    }

    public HttpProxyHandler(SocketAddress proxyAddress, HttpHeaders headers, boolean ignoreDefaultPortsInConnectHostHeader) {
        super(proxyAddress);
        this.qdq = null;
        this.sx = null;
        this.kc = null;
        this.we = headers;
        this.kzm = ignoreDefaultPortsInConnectHostHeader;
    }

    public HttpProxyHandler(SocketAddress proxyAddress, String username, String password) {
        this(proxyAddress, username, password, null);
    }

    public HttpProxyHandler(SocketAddress proxyAddress, String username, String password, HttpHeaders headers) {
        this(proxyAddress, username, password, headers, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public HttpProxyHandler(SocketAddress proxyAddress, String username, String password, HttpHeaders headers, boolean ignoreDefaultPortsInConnectHostHeader) {
        super(proxyAddress);
        ByteBuf authzBase64;
        this.qdq = (String)ObjectUtil.checkNotNull((Object)username, (String)"username");
        this.sx = (String)ObjectUtil.checkNotNull((Object)password, (String)"password");
        ByteBuf authz = Unpooled.copiedBuffer((CharSequence)(username + ":" + password), (Charset)CharsetUtil.UTF_8);
        try {
            authzBase64 = Base64.encode((ByteBuf)authz, (boolean)false);
        }
        finally {
            authz.release();
        }
        try {
            this.kc = new AsciiString((CharSequence)("Basic " + authzBase64.toString(CharsetUtil.US_ASCII)));
        }
        finally {
            authzBase64.release();
        }
        this.we = headers;
        this.kzm = ignoreDefaultPortsInConnectHostHeader;
    }

    @Override
    public String protocol() {
        return ln;
    }

    @Override
    public String authScheme() {
        return this.kc != null ? sy : "none";
    }

    public String mx() {
        return this.qdq;
    }

    public String ek() {
        return this.sx;
    }

    @Override
    protected void addCodec(ChannelHandlerContext ctx) throws Exception {
        ChannelPipeline p = ctx.pipeline();
        String name = ctx.name();
        p.addBefore(name, null, (ChannelHandler)this.lg);
    }

    @Override
    protected void removeEncoder(ChannelHandlerContext ctx) throws Exception {
        this.lg.wu.removeOutboundHandler();
    }

    @Override
    protected void removeDecoder(ChannelHandlerContext ctx) throws Exception {
        this.lg.wu.removeInboundHandler();
    }

    @Override
    protected Object newInitialMessage(ChannelHandlerContext ctx) throws Exception {
        InetSocketAddress raddr = (InetSocketAddress)this.destinationAddress();
        String hostString = HttpUtil.formatHostnameForHttp((InetSocketAddress)raddr);
        int port = raddr.getPort();
        String url = hostString + ":" + port;
        String hostHeader = !this.kzm || port != 80 && port != 443 ? url : hostString;
        DefaultFullHttpRequest req = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.CONNECT, url, Unpooled.EMPTY_BUFFER, false);
        req.headers().set((CharSequence)HttpHeaderNames.HOST, (Object)hostHeader);
        if (this.kc != null) {
            req.headers().set((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION, (Object)this.kc);
        }
        if (this.we != null) {
            req.headers().add(this.we);
        }
        return req;
    }

    @Override
    protected boolean handleResponse(ChannelHandlerContext ctx, Object response) throws Exception {
        boolean finished;
        if (response instanceof HttpResponse) {
            if (this.dj != null) {
                throw new HttpProxyConnectException(this.exceptionMessage("too many responses"), null);
            }
            HttpResponse res = (HttpResponse)response;
            this.dj = res.status();
            this.xe = res.headers();
        }
        if (finished = response instanceof LastHttpContent) {
            if (this.dj == null) {
                throw new HttpProxyConnectException(this.exceptionMessage("missing response"), this.xe);
            }
            if (this.dj.code() != 200) {
                throw new HttpProxyConnectException(this.exceptionMessage("status: " + String.valueOf(this.dj)), this.xe);
            }
        }
        return finished;
    }
}

