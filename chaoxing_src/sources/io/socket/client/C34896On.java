package io.socket.client;

import io.socket.emitter.Emitter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.socket.client.On */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C34896On {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.socket.client.On$Handle */
    public interface Handle {
        void destroy();
    }

    private C34896On() {
    }

    /* renamed from: on */
    public static Handle m138811on(final Emitter emitter, final String str, final Emitter.Listener listener) {
        emitter.m138814on(str, listener);
        return new Handle() { // from class: io.socket.client.On.1
            @Override // io.socket.client.C34896On.Handle
            public void destroy() {
                emitter.off(str, listener);
            }
        };
    }
}
