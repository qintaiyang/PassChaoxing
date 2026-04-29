package com.networkbench.agent.impl.socket.p426b;

import com.networkbench.agent.impl.util.C29685b;
import com.networkbench.agent.impl.util.C29694e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29715z;
import java.lang.reflect.Constructor;
import java.net.Socket;
import java.net.SocketImpl;
import java.net.SocketImplFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29633b implements SocketImplFactory {

    /* renamed from: a */
    private Class<? extends SocketImpl> f111960a;

    /* renamed from: b */
    private SocketImplFactory f111961b;

    public C29633b(Class<? extends SocketImpl> cls) {
        this.f111960a = cls;
    }

    /* renamed from: a */
    private static boolean m119164a() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (stackTraceElement != null && stackTraceElement.toString().contains("java.net.ServerSocket")) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception unused) {
            C29694e.m119772d("isServerSocket error", new Object[0]);
            return false;
        }
    }

    /* renamed from: c */
    private static SocketImpl m119166c() {
        try {
            Constructor<?> declaredConstructor = Class.forName("java.net.SocksSocketImpl").getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return (SocketImpl) declaredConstructor.newInstance(null);
        } catch (Throwable th2) {
            C29705p.f112214B.mo117461e("createSocksSocketImpl e" + th2);
            return null;
        }
    }

    /* renamed from: b */
    private static Socket m119165b() {
        try {
            Constructor declaredConstructor = Socket.class.getDeclaredConstructor(SocketImpl.class);
            declaredConstructor.setAccessible(true);
            return (Socket) declaredConstructor.newInstance(m119166c());
        } catch (Throwable th2) {
            C29705p.f112214B.mo117461e("createAvalidSocket error:" + th2.getMessage());
            return null;
        }
    }

    @Override // java.net.SocketImplFactory
    public SocketImpl createSocketImpl() {
        SocketImplFactory socketImplFactory = this.f111961b;
        SocketImpl socketImplCreateSocketImpl = socketImplFactory != null ? socketImplFactory.createSocketImpl() : null;
        if (socketImplCreateSocketImpl == null) {
            try {
                socketImplCreateSocketImpl = (SocketImpl) C29715z.m120091a(C29715z.m120093a((Class<?>) Socket.class, (Class<?>) SocketImpl.class), m119165b());
            } catch (Throwable unused) {
            }
        }
        C29685b.m119721a(socketImplCreateSocketImpl);
        return (socketImplCreateSocketImpl == null || m119164a()) ? socketImplCreateSocketImpl : new C29632a(socketImplCreateSocketImpl);
    }

    public C29633b(SocketImplFactory socketImplFactory) {
        this.f111961b = socketImplFactory;
    }
}
