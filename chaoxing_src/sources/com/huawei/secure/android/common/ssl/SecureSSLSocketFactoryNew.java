package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C27876a;
import com.huawei.secure.android.common.ssl.util.C27880e;
import com.huawei.secure.android.common.ssl.util.ContextUtil;
import java.io.IOException;
import java.io.InputStream;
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
public class SecureSSLSocketFactoryNew extends SSLSocketFactory {

    /* renamed from: i */
    private static final String f105341i = "SSLFNew";

    /* renamed from: j */
    private static volatile SecureSSLSocketFactoryNew f105342j;

    /* renamed from: a */
    protected SSLContext f105343a;

    /* renamed from: b */
    protected SSLSocket f105344b;

    /* renamed from: c */
    protected Context f105345c;

    /* renamed from: d */
    protected String[] f105346d;

    /* renamed from: e */
    protected X509TrustManager f105347e;

    /* renamed from: f */
    protected String[] f105348f;

    /* renamed from: g */
    protected String[] f105349g;

    /* renamed from: h */
    protected String[] f105350h;

    @Deprecated
    public SecureSSLSocketFactoryNew(InputStream inputStream, String str) throws NoSuchAlgorithmException, IOException, KeyManagementException, CertificateException, KeyStoreException, IllegalArgumentException {
        this.f105343a = null;
        this.f105344b = null;
        this.f105343a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f105343a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, null);
    }

    @Deprecated
    public static SecureSSLSocketFactoryNew getInstance(Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContextUtil.setContext(context);
        if (f105342j == null) {
            synchronized (SecureSSLSocketFactoryNew.class) {
                try {
                    if (f105342j == null) {
                        f105342j = new SecureSSLSocketFactoryNew(context, (SecureRandom) null);
                    }
                } finally {
                }
            }
        }
        if (f105342j.f105345c == null && context != null) {
            f105342j.setContext(context);
        }
        C27880e.m112803a(f105341i, "getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return f105342j;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        C27880e.m112806c(f105341i, "createSocket: host , port");
        Socket socketCreateSocket = this.f105343a.getSocketFactory().createSocket(str, i11);
        if (socketCreateSocket instanceof SSLSocket) {
            m112737a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105344b = sSLSocket;
            this.f105346d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    /* renamed from: a */
    private void m112737a(Socket socket) {
        boolean z11;
        boolean z12 = true;
        if (C27876a.m112774a(this.f105350h)) {
            z11 = false;
        } else {
            C27880e.m112806c(f105341i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f105350h);
            z11 = true;
        }
        if (C27876a.m112774a(this.f105349g) && C27876a.m112774a(this.f105348f)) {
            z12 = false;
        } else {
            C27880e.m112806c(f105341i, "set cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (C27876a.m112774a(this.f105349g)) {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f105348f);
            } else {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f105349g);
            }
        }
        if (!z11) {
            C27880e.m112806c(f105341i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z12) {
            return;
        }
        C27880e.m112806c(f105341i, "set default cipher");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    public String[] getBlackCiphers() {
        return this.f105348f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f105347e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f105345c;
    }

    public String[] getProtocols() {
        return this.f105350h;
    }

    public SSLContext getSslContext() {
        return this.f105343a;
    }

    public SSLSocket getSslSocket() {
        return this.f105344b;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f105346d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f105349g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f105347e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f105348f = strArr;
    }

    public void setProtocols(String[] strArr) {
        this.f105350h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f105343a = sSLContext;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f105349g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f105347e = x509TrustManager;
    }

    public void setContext(Context context) {
        this.f105345c = context.getApplicationContext();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i11);
    }

    public SecureSSLSocketFactoryNew(InputStream inputStream, String str, SecureRandom secureRandom) throws NoSuchAlgorithmException, IOException, KeyManagementException, CertificateException, KeyStoreException, IllegalArgumentException {
        this.f105343a = null;
        this.f105344b = null;
        this.f105343a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f105343a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, secureRandom);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException {
        return createSocket(str, i11);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i11);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        C27880e.m112806c(f105341i, "createSocket");
        Socket socketCreateSocket = this.f105343a.getSocketFactory().createSocket(socket, str, i11, z11);
        if (socketCreateSocket instanceof SSLSocket) {
            m112737a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105344b = sSLSocket;
            this.f105346d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public static SecureSSLSocketFactoryNew getInstance(Context context, SecureRandom secureRandom) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContextUtil.setContext(context);
        if (f105342j == null) {
            synchronized (SecureSSLSocketFactoryNew.class) {
                try {
                    if (f105342j == null) {
                        f105342j = new SecureSSLSocketFactoryNew(context, secureRandom);
                    }
                } finally {
                }
            }
        }
        if (f105342j.f105345c == null && context != null) {
            f105342j.setContext(context);
        }
        C27880e.m112803a(f105341i, "getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return f105342j;
    }

    private SecureSSLSocketFactoryNew(Context context, SecureRandom secureRandom) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        this.f105343a = null;
        this.f105344b = null;
        if (context == null) {
            C27880e.m112805b(f105341i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager secureX509SingleInstance = SecureX509SingleInstance.getInstance(context);
        this.f105347e = secureX509SingleInstance;
        this.f105343a.init(null, new X509TrustManager[]{secureX509SingleInstance}, secureRandom);
    }

    @Deprecated
    public SecureSSLSocketFactoryNew(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f105343a = null;
        this.f105344b = null;
        this.f105343a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105343a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }

    public SecureSSLSocketFactoryNew(X509TrustManager x509TrustManager, SecureRandom secureRandom) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f105343a = null;
        this.f105344b = null;
        this.f105343a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105343a.init(null, new X509TrustManager[]{x509TrustManager}, secureRandom);
    }
}
