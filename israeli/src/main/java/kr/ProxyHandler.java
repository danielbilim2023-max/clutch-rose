/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelDuplexHandler
 *  io.netty.channel.ChannelFuture
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPromise
 *  io.netty.channel.PendingWriteQueue
 *  io.netty.util.ReferenceCountUtil
 *  io.netty.util.concurrent.Future
 *  io.netty.util.concurrent.GenericFutureListener
 *  io.netty.util.internal.ObjectUtil
 *  io.netty.util.internal.logging.InternalLogger
 *  io.netty.util.internal.logging.InternalLoggerFactory
 */
package kr;

import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.PendingWriteQueue;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.nio.channels.ConnectionPendingException;
import java.util.concurrent.TimeUnit;
import kr.ProxyConnectException;
import kr.ProxyConnectPromise;
import kr.ProxyConnectionEvent;

public abstract class ProxyHandler
extends ChannelDuplexHandler {
    private static final InternalLogger vxr = InternalLoggerFactory.getInstance(ProxyHandler.class);
    private static final long ayc = 10000L;
    static final String AUTH_NONE = "none";
    private final SocketAddress aqs;
    private volatile SocketAddress rkl;
    private volatile long gv = 10000L;
    private volatile ChannelHandlerContext mmc;
    private PendingWriteQueue cq;
    private boolean ycx;
    private boolean ao;
    private boolean khi;
    private final ProxyConnectPromise hsw = new ProxyConnectPromise(this);
    private Future<?> fqfx;
    private final ChannelFutureListener zxa = new ChannelFutureListener(){

        public void pr(ChannelFuture future) throws Exception {
            if (!future.isSuccess()) {
                ProxyHandler.this.ywo(future.cause());
            }
        }

        public void operationComplete(ChannelFuture future) throws Exception {
            this.pr(future);
        }
    };

    protected ProxyHandler(SocketAddress proxyAddress) {
        this.aqs = (SocketAddress)ObjectUtil.checkNotNull((Object)proxyAddress, (String)"proxyAddress");
    }

    static ChannelHandlerContext vyi(ProxyHandler var0) {
        return var0.mmc;
    }

    public abstract String protocol();

    public abstract String authScheme();

    public final <T extends SocketAddress> T proxyAddress() {
        return (T)this.aqs;
    }

    public final <T extends SocketAddress> T destinationAddress() {
        return (T)this.rkl;
    }

    public final boolean isConnected() {
        return this.hsw.isSuccess();
    }

    public final Future<Channel> connectFuture() {
        return this.hsw;
    }

    public final long connectTimeoutMillis() {
        return this.gv;
    }

    public final void setConnectTimeoutMillis(long connectTimeoutMillis) {
        if (connectTimeoutMillis <= 0L) {
            connectTimeoutMillis = 0L;
        }
        this.gv = connectTimeoutMillis;
    }

    public final void handlerAdded(ChannelHandlerContext ctx) throws Exception {
        this.mmc = ctx;
        this.addCodec(ctx);
        if (ctx.channel().isActive()) {
            this.iiu(ctx);
        }
    }

    protected abstract void addCodec(ChannelHandlerContext var1) throws Exception;

    protected abstract void removeEncoder(ChannelHandlerContext var1) throws Exception;

    protected abstract void removeDecoder(ChannelHandlerContext var1) throws Exception;

    public final void connect(ChannelHandlerContext ctx, SocketAddress remoteAddress, SocketAddress localAddress, ChannelPromise promise) throws Exception {
        if (this.rkl != null) {
            promise.setFailure((Throwable)new ConnectionPendingException());
        } else {
            this.rkl = remoteAddress;
            ctx.connect(this.aqs, localAddress, promise);
        }
    }

    public final void channelActive(ChannelHandlerContext ctx) throws Exception {
        this.iiu(ctx);
        ctx.fireChannelActive();
    }

    private void iiu(ChannelHandlerContext ctx) throws Exception {
        Object initialMessage;
        long connectTimeoutMillis = this.gv;
        if (connectTimeoutMillis > 0L) {
            this.fqfx = ctx.executor().schedule(new Runnable(){

                @Override
                public void run() {
                    if (!ProxyHandler.this.hsw.isDone()) {
                        ProxyHandler.this.ywo(new ProxyConnectException(ProxyHandler.this.exceptionMessage("timeout")));
                    }
                }
            }, connectTimeoutMillis, TimeUnit.MILLISECONDS);
        }
        if ((initialMessage = this.newInitialMessage(ctx)) != null) {
            this.sendToProxyServer(initialMessage);
        }
        ProxyHandler.vum(ctx);
    }

    protected abstract Object newInitialMessage(ChannelHandlerContext var1) throws Exception;

    protected final void sendToProxyServer(Object msg) {
        this.mmc.writeAndFlush(msg).addListener((GenericFutureListener)this.zxa);
    }

    public final void channelInactive(ChannelHandlerContext ctx) throws Exception {
        if (this.ycx) {
            ctx.fireChannelInactive();
        } else {
            this.ywo(new ProxyConnectException(this.exceptionMessage("disconnected")));
        }
    }

    public final void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        if (this.ycx) {
            ctx.fireExceptionCaught(cause);
        } else {
            this.ywo(cause);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        if (this.ycx) {
            this.ao = false;
            ctx.fireChannelRead(msg);
        } else {
            this.ao = true;
            Throwable cause = null;
            try {
                boolean done = this.handleResponse(ctx, msg);
                if (done) {
                    this.zg();
                }
            }
            catch (Throwable t2) {
                cause = t2;
            }
            finally {
                ReferenceCountUtil.release((Object)msg);
                if (cause != null) {
                    this.ywo(cause);
                }
            }
        }
    }

    protected abstract boolean handleResponse(ChannelHandlerContext var1, Object var2) throws Exception;

    private void zg() {
        this.ycx = true;
        this.lue();
        if (!this.hsw.isDone()) {
            boolean removedCodec = true;
            removedCodec &= this.ceq();
            this.mmc.fireUserEventTriggered((Object)new ProxyConnectionEvent(this.protocol(), this.authScheme(), this.aqs, this.rkl));
            if (removedCodec &= this.qjz()) {
                this.mqj();
                if (this.khi) {
                    this.mmc.flush();
                }
                this.hsw.trySuccess(this.mmc.channel());
            } else {
                ProxyConnectException cause = new ProxyConnectException("failed to remove all codec handlers added by the proxy handler; bug?");
                this.whm(cause);
            }
        }
    }

    private boolean qjz() {
        try {
            this.removeDecoder(this.mmc);
            return true;
        }
        catch (Exception e) {
            vxr.warn("Failed to remove proxy decoders:", (Throwable)e);
            return false;
        }
    }

    private boolean ceq() {
        try {
            this.removeEncoder(this.mmc);
            return true;
        }
        catch (Exception e) {
            vxr.warn("Failed to remove proxy encoders:", (Throwable)e);
            return false;
        }
    }

    private void ywo(Throwable cause) {
        this.ycx = true;
        this.lue();
        if (!this.hsw.isDone()) {
            if (!(cause instanceof ProxyConnectException)) {
                cause = new ProxyConnectException(this.exceptionMessage(cause.toString()), cause);
            }
            this.qjz();
            this.ceq();
            this.whm(cause);
        }
    }

    private void whm(Throwable cause) {
        this.ivd(cause);
        this.hsw.tryFailure(cause);
        this.mmc.fireExceptionCaught(cause);
        this.mmc.close();
    }

    private void lue() {
        if (this.fqfx != null) {
            this.fqfx.cancel(false);
            this.fqfx = null;
        }
    }

    protected final String exceptionMessage(String msg) {
        if (msg == null) {
            msg = "";
        }
        StringBuilder buf = new StringBuilder(128 + msg.length()).append(this.protocol()).append(", ").append(this.authScheme()).append(", ").append(this.aqs).append(" => ").append(this.rkl);
        if (!msg.isEmpty()) {
            buf.append(", ").append(msg);
        }
        return buf.toString();
    }

    public final void channelReadComplete(ChannelHandlerContext ctx) throws Exception {
        if (this.ao) {
            this.ao = false;
            ProxyHandler.vum(ctx);
        } else {
            ctx.fireChannelReadComplete();
        }
    }

    public final void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        if (this.ycx) {
            this.mqj();
            ctx.write(msg, promise);
        } else {
            this.wsgw(ctx, msg, promise);
        }
    }

    public final void flush(ChannelHandlerContext ctx) throws Exception {
        if (this.ycx) {
            this.mqj();
            ctx.flush();
        } else {
            this.khi = true;
        }
    }

    private static void vum(ChannelHandlerContext ctx) {
        if (!ctx.channel().config().isAutoRead()) {
            ctx.read();
        }
    }

    private void mqj() {
        if (this.cq != null) {
            this.cq.removeAndWriteAll();
            this.cq = null;
        }
    }

    private void ivd(Throwable cause) {
        if (this.cq != null) {
            this.cq.removeAndFailAll(cause);
            this.cq = null;
        }
    }

    private void wsgw(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) {
        PendingWriteQueue pendingWrites = this.cq;
        if (pendingWrites == null) {
            this.cq = pendingWrites = new PendingWriteQueue(ctx);
        }
        pendingWrites.add(msg, promise);
    }
}

