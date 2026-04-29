package com.umeng.p465ut.p466a.p468b;

import android.net.SSLCertificateSocketFactory;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.p465ut.p466a.p469c.C31510e;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31503e extends SSLSocketFactory {

    /* renamed from: b */
    private String f120933b;

    /* renamed from: a */
    private Method f120932a = null;
    private HostnameVerifier hostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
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
    public Socket createSocket(String str, int i11) throws IOException {
        return null;
    }

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f120933b) || !(obj instanceof C31503e)) {
            return false;
        }
        String str = ((C31503e) obj).f120933b;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f120933b.equals(str);
    }

    public C31503e(String str) {
        this.f120933b = str;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException {
        return null;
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
        SSLSocket sSLSocket;
        C31510e.m127268b("", "peerHost", this.f120933b, "host", str, "port", Integer.valueOf(i11), "autoClose", Boolean.valueOf(z11));
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 24) {
            sSLCertificateSocketFactory.setTrustManagers(C31504f.getTrustManagers());
        } else {
            sSLCertificateSocketFactory.setTrustManagers(C31501c.getTrustManagers());
        }
        C31510e.m127265a("", "createSocket");
        if (i12 < 23) {
            InetAddress inetAddress = socket.getInetAddress();
            if (z11) {
                socket.close();
            }
            sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket(inetAddress, i11);
        } else {
            sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket(socket, this.f120933b, i11, true);
        }
        C31510e.m127265a("", "createSocket end");
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        sSLCertificateSocketFactory.setHostname(sSLSocket, this.f120933b);
        SSLSession session = sSLSocket.getSession();
        if (this.hostnameVerifier.verify(this.f120933b, session)) {
            C31510e.m127268b("", "SSLSession PeerHost", session.getPeerHost());
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: " + this.f120933b);
    }
}
