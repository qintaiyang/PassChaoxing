package com.unicom.online.account.kernel;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.unicom.online.account.kernel.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31526ab extends SSLSocketFactory {

    /* renamed from: b */
    private static final String[] f120970b = {"TLSv1.1", "TLSv1.2"};

    /* renamed from: a */
    final SSLSocketFactory f120971a;

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i11) {
        return m127317a(this.f120971a.createSocket(str, i11));
    }

    /* renamed from: a */
    private static Socket m127317a(Socket socket) {
        if (socket instanceof SSLSocket) {
            ((SSLSocket) socket).setEnabledProtocols(f120970b);
        }
        return socket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) {
        return m127317a(this.f120971a.createSocket(str, i11, inetAddress, i12));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.f120971a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.f120971a.getSupportedCipherSuites();
    }

    public C31526ab(SSLSocketFactory sSLSocketFactory) {
        this.f120971a = sSLSocketFactory;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i11) {
        return m127317a(this.f120971a.createSocket(inetAddress, i11));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) {
        return m127317a(this.f120971a.createSocket(inetAddress, i11, inetAddress2, i12));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i11, boolean z11) {
        return m127317a(this.f120971a.createSocket(socket, str, i11, z11));
    }
}
