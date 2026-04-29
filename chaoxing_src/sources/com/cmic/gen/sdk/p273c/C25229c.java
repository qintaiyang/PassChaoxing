package com.cmic.gen.sdk.p273c;

import com.cmic.gen.sdk.C25198a;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25229c extends AbstractC25214a {

    /* renamed from: a */
    private static final String[] f95855a = {"TLSv1.2"};

    /* renamed from: b */
    private final C25198a f95856b;

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        return m103105a(this.delegate.createSocket());
    }

    /* renamed from: a */
    private Socket m103105a(Socket socket) {
        this.f95856b.m102900a("socketip", socket.getLocalAddress().getHostAddress());
        return socket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        return m103105a(this.delegate.createSocket(socket, str, i11, z11));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.delegate.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.delegate.getSupportedCipherSuites();
    }

    public String toString() {
        return "Tls12SocketFactory";
    }

    public C25229c(SSLSocketFactory sSLSocketFactory, C25198a c25198a) {
        this.delegate = sSLSocketFactory;
        this.f95856b = c25198a;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        return m103105a(this.delegate.createSocket(str, i11));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException {
        return m103105a(this.delegate.createSocket(str, i11, inetAddress, i12));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) throws IOException {
        return m103105a(this.delegate.createSocket(inetAddress, i11));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) throws IOException {
        return m103105a(this.delegate.createSocket(inetAddress, i11, inetAddress2, i12));
    }
}
