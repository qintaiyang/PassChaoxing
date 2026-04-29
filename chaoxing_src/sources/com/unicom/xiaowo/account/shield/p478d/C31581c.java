package com.unicom.xiaowo.account.shield.p478d;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31581c extends SSLSocketFactory {

    /* renamed from: b */
    private static final String[] f121170b = {"TLSv1.1", "TLSv1.2"};

    /* renamed from: a */
    final SSLSocketFactory f121171a;

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) {
        return m127541a(this.f121171a.createSocket(socket, str, i11, z11));
    }

    /* renamed from: a */
    private Socket m127541a(Socket socket) {
        if (socket instanceof SSLSocket) {
            ((SSLSocket) socket).setEnabledProtocols(f121170b);
        }
        return socket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) {
        return m127541a(this.f121171a.createSocket(str, i11));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.f121171a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.f121171a.getSupportedCipherSuites();
    }

    public C31581c(SSLSocketFactory sSLSocketFactory) {
        this.f121171a = sSLSocketFactory;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) {
        return m127541a(this.f121171a.createSocket(str, i11, inetAddress, i12));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) {
        return m127541a(this.f121171a.createSocket(inetAddress, i11));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) {
        return m127541a(this.f121171a.createSocket(inetAddress, i11, inetAddress2, i12));
    }
}
