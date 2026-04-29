package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29715z;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import org.apache.harmony.xnet.provider.jsse.SSLParametersImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class CustomSSLSocketFactoryOld extends AbstractC29628a {
    private static SSLSocketFactory context;
    private static boolean installed;
    private static SSLParametersImpl parameters;
    private SSLSocketFactory delegate;
    private SSLParametersImpl sslParameters;

    /* renamed from: a */
    private static SSLParametersImpl m119145a(SSLSocketFactory sSLSocketFactory) throws NoSuchMethodException, SecurityException {
        SSLParametersImpl sSLParametersImplM119148c;
        try {
            sSLParametersImplM119148c = (SSLParametersImpl) C29715z.m120100b(C29715z.m120094a((Class) sSLSocketFactory.getClass(), SSLParametersImpl.class, false), sSLSocketFactory);
        } catch (Throwable unused) {
            sSLParametersImplM119148c = null;
        }
        if (sSLParametersImplM119148c == null) {
            C29705p.f112214B.mo117454a("sSLParametersImpl == null");
            sSLParametersImplM119148c = m119148c();
        }
        parameters = sSLParametersImplM119148c;
        return sSLParametersImplM119148c;
    }

    /* renamed from: c */
    private static SSLParametersImpl m119148c() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = SSLParametersImpl.class.getDeclaredMethod("getDefault", null);
            declaredMethod.setAccessible(true);
            return (SSLParametersImpl) declaredMethod.invoke(null, null);
        } catch (Exception e11) {
            C29705p.f112214B.mo117455a("createAvalidSSLParameters is error:", e11);
            return null;
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        return new C29635d(socket, str, i11, z11, m119146a(this.sslParameters));
    }

    /* renamed from: b */
    public static boolean m119147b() {
        boolean z11 = installed;
        if (z11) {
            return z11;
        }
        SSLSocketFactory defaultSSLSocketFactory = HttpsURLConnection.getDefaultSSLSocketFactory();
        try {
            CustomSSLSocketFactoryOld customSSLSocketFactoryOld = new CustomSSLSocketFactoryOld(defaultSSLSocketFactory);
            try {
                customSSLSocketFactoryOld.createSocket(customSSLSocketFactoryOld.createSocket(), "localhost", 6895, true);
            } catch (SocketException unused) {
            }
            HttpsURLConnection.setDefaultSSLSocketFactory(customSSLSocketFactoryOld);
            context = defaultSSLSocketFactory;
            installed = true;
            return true;
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable unused2) {
            return false;
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.delegate.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.delegate.getSupportedCipherSuites();
    }

    public CustomSSLSocketFactoryOld(SSLSocketFactory sSLSocketFactory) {
        this.delegate = sSLSocketFactory;
        this.sslParameters = m119145a(sSLSocketFactory);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i11) throws IOException {
        return new C29634c(str, i11, m119146a(this.sslParameters));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) {
        return new C29634c(str, i11, inetAddress, i12, m119146a(this.sslParameters));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i11) {
        return new C29634c(inetAddress, i11, m119146a(this.sslParameters));
    }

    /* renamed from: a */
    private static SSLParametersImpl m119146a(SSLParametersImpl sSLParametersImpl) {
        try {
            Method declaredMethod = SSLParametersImpl.class.getDeclaredMethod("clone", null);
            declaredMethod.setAccessible(true);
            return (SSLParametersImpl) declaredMethod.invoke(sSLParametersImpl, null);
        } catch (Throwable unused) {
            return parameters;
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) {
        return new C29634c(inetAddress, i11, inetAddress2, i12, m119146a(this.sslParameters));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() {
        return new C29634c(m119146a(this.sslParameters));
    }

    @Override // com.networkbench.agent.impl.socket.AbstractC29628a
    /* renamed from: a */
    public final SSLSocketFactory mo119144a() {
        return this.delegate;
    }
}
