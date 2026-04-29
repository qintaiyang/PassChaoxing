package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C27876a;
import com.huawei.secure.android.common.ssl.util.C27880e;
import com.huawei.secure.android.common.ssl.util.ContextUtil;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SSFCompatiableSystemCA extends SSLSocketFactory {

    /* renamed from: i */
    private static final String f105301i = "SSFCompatiableSystemCA";

    /* renamed from: j */
    private static volatile SSFCompatiableSystemCA f105302j;

    /* renamed from: a */
    private SSLContext f105303a;

    /* renamed from: b */
    private SSLSocket f105304b;

    /* renamed from: c */
    private Context f105305c;

    /* renamed from: d */
    private String[] f105306d;

    /* renamed from: e */
    private X509TrustManager f105307e;

    /* renamed from: f */
    private String[] f105308f;

    /* renamed from: g */
    private String[] f105309g;

    /* renamed from: h */
    private String[] f105310h;

    private SSFCompatiableSystemCA(Context context, SecureRandom secureRandom) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        this.f105303a = null;
        this.f105304b = null;
        if (context == null) {
            C27880e.m112805b(f105301i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager sSFSecureX509SingleInstance = SSFSecureX509SingleInstance.getInstance(context);
        this.f105307e = sSFSecureX509SingleInstance;
        this.f105303a.init(null, new X509TrustManager[]{sSFSecureX509SingleInstance}, secureRandom);
    }

    @Deprecated
    /* renamed from: a */
    public static void m112729a(X509TrustManager x509TrustManager) {
        C27880e.m112806c(f105301i, "ssfc update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f105302j = new SSFCompatiableSystemCA(x509TrustManager);
        } catch (KeyManagementException unused) {
            C27880e.m112805b(f105301i, "KeyManagementException");
        } catch (NoSuchAlgorithmException unused2) {
            C27880e.m112805b(f105301i, "NoSuchAlgorithmException");
        }
        C27880e.m112803a(f105301i, "SSF system ca update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    @Deprecated
    public static SSFCompatiableSystemCA getInstance(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        ContextUtil.setContext(context);
        if (f105302j == null) {
            synchronized (SSFCompatiableSystemCA.class) {
                try {
                    if (f105302j == null) {
                        f105302j = new SSFCompatiableSystemCA(context, (SecureRandom) null);
                    }
                } finally {
                }
            }
        }
        if (f105302j.f105305c == null && context != null) {
            f105302j.setContext(context);
        }
        return f105302j;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        C27880e.m112806c(f105301i, "createSocket: host , port");
        Socket socketCreateSocket = this.f105303a.getSocketFactory().createSocket(str, i11);
        if (socketCreateSocket instanceof SSLSocket) {
            m112728a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105304b = sSLSocket;
            this.f105306d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    public String[] getBlackCiphers() {
        return this.f105308f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f105307e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f105305c;
    }

    public String[] getProtocols() {
        return this.f105310h;
    }

    public SSLContext getSslContext() {
        return this.f105303a;
    }

    public SSLSocket getSslSocket() {
        return this.f105304b;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f105306d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f105309g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f105307e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f105308f = strArr;
    }

    public void setProtocols(String[] strArr) {
        this.f105310h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f105303a = sSLContext;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f105309g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f105307e = x509TrustManager;
    }

    public void setContext(Context context) {
        this.f105305c = context.getApplicationContext();
    }

    /* renamed from: a */
    public static void m112730a(X509TrustManager x509TrustManager, SecureRandom secureRandom) {
        C27880e.m112806c(f105301i, "ssfc update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f105302j = new SSFCompatiableSystemCA(x509TrustManager, secureRandom);
        } catch (KeyManagementException unused) {
            C27880e.m112805b(f105301i, "KeyManagementException");
        } catch (NoSuchAlgorithmException unused2) {
            C27880e.m112805b(f105301i, "NoSuchAlgorithmException");
        }
        C27880e.m112803a(f105301i, "SSF system ca update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i11);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException {
        return createSocket(str, i11);
    }

    @Deprecated
    public SSFCompatiableSystemCA(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f105303a = null;
        this.f105304b = null;
        this.f105303a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105303a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i11);
    }

    public static SSFCompatiableSystemCA getInstance(Context context, SecureRandom secureRandom) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        ContextUtil.setContext(context);
        if (f105302j == null) {
            synchronized (SSFCompatiableSystemCA.class) {
                try {
                    if (f105302j == null) {
                        f105302j = new SSFCompatiableSystemCA(context, secureRandom);
                    }
                } finally {
                }
            }
        }
        if (f105302j.f105305c == null && context != null) {
            f105302j.setContext(context);
        }
        return f105302j;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        C27880e.m112806c(f105301i, "createSocket: s , host , port , autoClose");
        Socket socketCreateSocket = this.f105303a.getSocketFactory().createSocket(socket, str, i11, z11);
        if (socketCreateSocket instanceof SSLSocket) {
            m112728a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105304b = sSLSocket;
            this.f105306d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    /* renamed from: a */
    private void m112728a(Socket socket) {
        boolean z11;
        boolean z12 = true;
        if (C27876a.m112774a(this.f105310h)) {
            z11 = false;
        } else {
            C27880e.m112806c(f105301i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f105310h);
            z11 = true;
        }
        if (C27876a.m112774a(this.f105309g) && C27876a.m112774a(this.f105308f)) {
            z12 = false;
        } else {
            C27880e.m112806c(f105301i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!C27876a.m112774a(this.f105309g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f105309g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f105308f);
            }
        }
        if (!z11) {
            C27880e.m112806c(f105301i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z12) {
            return;
        }
        C27880e.m112806c(f105301i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    public SSFCompatiableSystemCA(X509TrustManager x509TrustManager, SecureRandom secureRandom) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f105303a = null;
        this.f105304b = null;
        this.f105303a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105303a.init(null, new X509TrustManager[]{x509TrustManager}, secureRandom);
    }
}
