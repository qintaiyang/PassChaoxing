package com.networkbench.agent.impl.socket;

import java.net.Socket;
import java.net.SocketImpl;
import java.net.SocketImplFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29638g implements SocketImplFactory {

    /* renamed from: a */
    private static boolean f111975a;

    /* renamed from: a */
    public static boolean m119167a() {
        boolean z11 = f111975a;
        if (z11) {
            return z11;
        }
        C29638g c29638g = new C29638g();
        try {
            c29638g.createSocketImpl();
            Socket.setSocketImplFactory(c29638g);
            f111975a = true;
            return true;
        } catch (Throwable unused) {
            return f111975a;
        }
    }

    @Override // java.net.SocketImplFactory
    public final SocketImpl createSocketImpl() {
        return new C29637f();
    }
}
