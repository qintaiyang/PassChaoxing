package com.cmic.gen.sdk.p273c;

import android.net.Network;
import android.net.SSLCertificateSocketFactory;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p279e.C25244c;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25234d extends AbstractC25214a {

    /* renamed from: b */
    private static final String[] f95875b = {"TLSv1.2"};

    /* renamed from: d */
    private final HttpsURLConnection f95878d;

    /* renamed from: e */
    private final Network f95879e;

    /* renamed from: f */
    private final C25198a f95880f;

    /* renamed from: c */
    private final String f95877c = C25234d.class.getSimpleName();

    /* renamed from: a */
    HostnameVerifier f95876a = HttpsURLConnection.getDefaultHostnameVerifier();

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException {
        return null;
    }

    public C25234d(HttpsURLConnection httpsURLConnection, Network network, C25198a c25198a) {
        this.f95878d = httpsURLConnection;
        this.f95879e = network;
        this.f95880f = c25198a;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) throws IOException {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) throws IOException {
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        String requestProperty = this.f95878d.getRequestProperty("Host");
        if (requestProperty != null) {
            str = requestProperty;
        }
        C25244c.m103188b(this.f95877c, "customized createSocket. host: " + str);
        C25244c.m103188b(this.f95877c, "plainSocket localAddress: " + socket.getLocalAddress().getHostAddress());
        if (z11) {
            C25244c.m103188b(this.f95877c, "plainSocket close");
            socket.close();
        }
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        SSLSocket sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket();
        Network network = this.f95879e;
        if (network != null) {
            network.bindSocket(sSLSocket);
        }
        sSLSocket.connect(socket.getRemoteSocketAddress());
        this.f95880f.m102900a("socketip", sSLSocket.getLocalAddress().getHostAddress());
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        C25244c.m103188b(this.f95877c, "Setting SNI hostname");
        sSLCertificateSocketFactory.setHostname(sSLSocket, str);
        SSLSession session = sSLSocket.getSession();
        if (this.f95876a.verify(str, session)) {
            C25244c.m103188b(this.f95877c, "Established " + session.getProtocol() + " connection with " + session.getPeerHost() + " using " + session.getCipherSuite());
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: " + str);
    }
}
