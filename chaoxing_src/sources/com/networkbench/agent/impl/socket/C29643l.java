package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.socket.p425a.C29629a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.KeyManagementException;
import java.security.SecureRandom;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContextSpi;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29643l extends SSLContextSpi {

    /* renamed from: a */
    private static Method[] f111992a = null;

    /* renamed from: b */
    private static boolean f111993b = false;

    /* renamed from: d */
    private static final int f111994d = 0;

    /* renamed from: e */
    private static final int f111995e = 1;

    /* renamed from: f */
    private static final int f111996f = 2;

    /* renamed from: g */
    private static final int f111997g = 3;

    /* renamed from: h */
    private static final int f111998h = 4;

    /* renamed from: i */
    private static final int f111999i = 5;

    /* renamed from: j */
    private static final int f112000j = 6;

    /* renamed from: k */
    private static final int f112001k = 7;

    /* renamed from: c */
    private SSLContextSpi f112002c;

    private C29643l(SSLContextSpi sSLContextSpi) {
        this.f112002c = sSLContextSpi;
    }

    /* renamed from: a */
    public static C29643l m119187a(SSLContextSpi sSLContextSpi) {
        if (f111993b) {
            return new C29643l(sSLContextSpi);
        }
        return null;
    }

    @Override // javax.net.ssl.SSLContextSpi
    public final SSLEngine engineCreateSSLEngine() {
        return (SSLEngine) m119191b(0, new Object[0]);
    }

    @Override // javax.net.ssl.SSLContextSpi
    public final SSLSessionContext engineGetClientSessionContext() {
        return (SSLSessionContext) m119191b(2, new Object[0]);
    }

    @Override // javax.net.ssl.SSLContextSpi
    public final SSLSessionContext engineGetServerSessionContext() {
        return (SSLSessionContext) m119191b(3, new Object[0]);
    }

    @Override // javax.net.ssl.SSLContextSpi
    public final SSLServerSocketFactory engineGetServerSocketFactory() {
        return (SSLServerSocketFactory) m119191b(4, new Object[0]);
    }

    @Override // javax.net.ssl.SSLContextSpi
    public final SSLSocketFactory engineGetSocketFactory() {
        SSLSocketFactory sSLSocketFactory = (SSLSocketFactory) m119191b(5, new Object[0]);
        if (sSLSocketFactory == null) {
            return sSLSocketFactory;
        }
        try {
            return new CustomSSLSocketFactory(sSLSocketFactory);
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable unused) {
            return sSLSocketFactory;
        }
    }

    @Override // javax.net.ssl.SSLContextSpi
    public final void engineInit(KeyManager[] keyManagerArr, TrustManager[] trustManagerArr, SecureRandom secureRandom) throws KeyManagementException {
        m119189a(keyManagerArr, trustManagerArr, secureRandom);
    }

    static {
        Method[] methodArr = new Method[7];
        f111992a = methodArr;
        try {
            methodArr[0] = SSLContextSpi.class.getDeclaredMethod("engineCreateSSLEngine", null);
            f111992a[1] = SSLContextSpi.class.getDeclaredMethod("engineCreateSSLEngine", String.class, Integer.TYPE);
            f111992a[2] = SSLContextSpi.class.getDeclaredMethod("engineGetClientSessionContext", null);
            f111992a[3] = SSLContextSpi.class.getDeclaredMethod("engineGetServerSessionContext", null);
            f111992a[4] = SSLContextSpi.class.getDeclaredMethod("engineGetServerSocketFactory", null);
            f111992a[5] = SSLContextSpi.class.getDeclaredMethod("engineGetSocketFactory", null);
            f111992a[6] = SSLContextSpi.class.getDeclaredMethod("engineInit", KeyManager[].class, TrustManager[].class, SecureRandom.class);
            for (Method method : f111992a) {
                if (method != null) {
                    method.setAccessible(true);
                }
            }
            C29643l c29643l = new C29643l();
            c29643l.engineCreateSSLEngine();
            c29643l.engineCreateSSLEngine(null, 0);
            c29643l.engineGetClientSessionContext();
            c29643l.engineGetServerSessionContext();
            c29643l.engineGetServerSocketFactory();
            c29643l.engineGetSocketFactory();
            c29643l.engineInit(null, null, null);
            f111993b = true;
        } catch (Throwable unused) {
            f111993b = false;
        }
    }

    @Override // javax.net.ssl.SSLContextSpi
    public final SSLEngine engineCreateSSLEngine(String str, int i11) {
        return (SSLEngine) m119191b(1, str, Integer.valueOf(i11));
    }

    public final boolean equals(Object obj) {
        return this.f112002c.equals(obj);
    }

    public final int hashCode() {
        return this.f112002c.hashCode();
    }

    public final String toString() {
        return this.f112002c.toString();
    }

    private C29643l() {
    }

    /* renamed from: a */
    public static boolean m119190a() {
        return f111993b;
    }

    /* renamed from: b */
    private Object m119191b(int i11, Object... objArr) {
        try {
            return m119188a(i11, objArr);
        } catch (RuntimeException e11) {
            throw e11;
        } catch (Throwable th2) {
            throw new C29629a(th2);
        }
    }

    /* renamed from: a */
    private Object m119188a(int i11, Object... objArr) throws Exception {
        SSLContextSpi sSLContextSpi = this.f112002c;
        if (sSLContextSpi == null) {
            return null;
        }
        try {
            return f111992a[i11].invoke(sSLContextSpi, objArr);
        } catch (ClassCastException e11) {
            throw new C29629a(e11);
        } catch (IllegalAccessException e12) {
            throw new C29629a(e12);
        } catch (IllegalArgumentException e13) {
            throw new C29629a(e13);
        } catch (InvocationTargetException e14) {
            Throwable targetException = e14.getTargetException();
            if (targetException != null) {
                if (!(targetException instanceof Exception)) {
                    if (targetException instanceof Error) {
                        throw ((Error) targetException);
                    }
                    throw new C29629a(e14);
                }
                throw ((Exception) targetException);
            }
            throw new C29629a(e14);
        }
    }

    /* renamed from: a */
    private Object m119189a(Object... objArr) throws KeyManagementException {
        try {
            return m119188a(6, objArr);
        } catch (RuntimeException e11) {
            throw e11;
        } catch (KeyManagementException e12) {
            throw e12;
        } catch (Throwable th2) {
            throw new C29629a(th2);
        }
    }
}
