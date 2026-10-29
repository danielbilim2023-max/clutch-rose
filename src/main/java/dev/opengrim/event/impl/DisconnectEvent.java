package dev.opengrim.event.impl;

/**
 * Port of the original's bare {@code sixtwo.gM} event (a {@code sixtwo.hH}
 * subclass with no payload).
 *
 * <p>Fired from {@code ClientWorld#disconnect(Text)} HEAD by
 * {@code ClientWorldMixin} — the same injection point as the original shell's
 * {@code ClientWorldEventBridgeMixin.offline$disconnect}
 * (analysis/decompiled/bootstrap/mixin/accessors/ClientWorldEventBridgeMixin.java:53-64,
 * targeting {@code ClientWorld.method_8525}).
 *
 * <p>Consumers: {@code sixtwo.aep(gM)} (Ambience clears its gradient stash and
 * particle list) and {@code sixtwo.aIj(gM)} (Fake Lag drops its held packets and
 * disables itself).
 */
public class DisconnectEvent {
}
