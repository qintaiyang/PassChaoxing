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
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SecureSSLSocketFactory extends SSLSocketFactory {

    @Deprecated
    public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new BrowserCompatHostnameVerifier();

    @Deprecated
    public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = new StrictHostnameVerifier();

    /* renamed from: i */
    private static final String f105331i = SecureSSLSocketFactory.class.getSimpleName();

    /* renamed from: j */
    private static volatile SecureSSLSocketFactory f105332j = null;

    /* renamed from: a */
    private SSLContext f105333a;

    /* renamed from: b */
    private SSLSocket f105334b;

    /* renamed from: c */
    private Context f105335c;

    /* renamed from: d */
    private String[] f105336d;

    /* renamed from: e */
    private X509TrustManager f105337e;

    /* renamed from: f */
    private String[] f105338f;

    /* renamed from: g */
    private String[] f105339g;

    /* renamed from: h */
    private String[] f105340h;

    @Deprecated
    public SecureSSLSocketFactory(InputStream inputStream, String str) throws NoSuchAlgorithmException, IOException, KeyManagementException, CertificateException, KeyStoreException, IllegalArgumentException {
        this.f105333a = null;
        this.f105334b = null;
        this.f105333a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f105333a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, null);
    }

    @Deprecated
    /* renamed from: a */
    public static void m112735a(X509TrustManager x509TrustManager) {
        C27880e.m112806c(f105331i, "ssf update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f105332j = new SecureSSLSocketFactory(x509TrustManager);
        } catch (KeyManagementException unused) {
            C27880e.m112805b(f105331i, "KeyManagementException");
        } catch (NoSuchAlgorithmException unused2) {
            C27880e.m112805b(f105331i, "NoSuchAlgorithmException");
        }
        C27880e.m112803a(f105331i, "update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    @Deprecated
    public static SecureSSLSocketFactory getInstance(Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContextUtil.setContext(context);
        if (f105332j == null) {
            synchronized (SecureSSLSocketFactory.class) {
                try {
                    if (f105332j == null) {
                        f105332j = new SecureSSLSocketFactory(context, (SecureRandom) null);
                    }
                } finally {
                }
            }
        }
        if (f105332j.f105335c == null && context != null) {
            f105332j.setContext(context);
        }
        C27880e.m112803a(f105331i, "getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return f105332j;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        C27880e.m112806c(f105331i, "createSocket: host , port");
        Socket socketCreateSocket = this.f105333a.getSocketFactory().createSocket(str, i11);
        if (socketCreateSocket instanceof SSLSocket) {
            m112734a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105334b = sSLSocket;
            this.f105336d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    public String[] getBlackCiphers() {
        return this.f105338f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f105337e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f105335c;
    }

    public String[] getProtocols() {
        return this.f105340h;
    }

    public SSLContext getSslContext() {
        return this.f105333a;
    }

    public SSLSocket getSslSocket() {
        return this.f105334b;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f105336d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f105339g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f105337e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f105338f = strArr;
    }

    public void setProtocols(String[] strArr) {
        this.f105340h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f105333a = sSLContext;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f105339g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f105337e = x509TrustManager;
    }

    public void setContext(Context context) {
        this.f105335c = context.getApplicationContext();
    }

    /* renamed from: a */
    public static void m112736a(X509TrustManager x509TrustManager, SecureRandom secureRandom) {
        C27880e.m112806c(f105331i, "ssf update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f105332j = new SecureSSLSocketFactory(x509TrustManager, secureRandom);
        } catch (KeyManagementException unused) {
            C27880e.m112805b(f105331i, "KeyManagementException");
        } catch (NoSuchAlgorithmException unused2) {
            C27880e.m112805b(f105331i, "NoSuchAlgorithmException");
        }
        C27880e.m112803a(f105331i, "update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i11);
    }

    public SecureSSLSocketFactory(InputStream inputStream, String str, SecureRandom secureRandom) throws NoSuchAlgorithmException, IOException, KeyManagementException, CertificateException, KeyStoreException, IllegalArgumentException {
        this.f105333a = null;
        this.f105334b = null;
        this.f105333a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f105333a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, secureRandom);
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
        C27880e.m112806c(f105331i, "createSocket s host port autoClose");
        Socket socketCreateSocket = this.f105333a.getSocketFactory().createSocket(socket, str, i11, z11);
        if (socketCreateSocket instanceof SSLSocket) {
            m112734a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105334b = sSLSocket;
            this.f105336d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public static SecureSSLSocketFactory getInstance(Context context, SecureRandom secureRandom) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContextUtil.setContext(context);
        if (f105332j == null) {
            synchronized (SecureSSLSocketFactory.class) {
                try {
                    if (f105332j == null) {
                        f105332j = new SecureSSLSocketFactory(context, secureRandom);
                    }
                } finally {
                }
            }
        }
        if (f105332j.f105335c == null && context != null) {
            f105332j.setContext(context);
        }
        C27880e.m112803a(f105331i, "getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return f105332j;
    }

    /* renamed from: a */
    private void m112734a(Socket socket) {
        boolean z11;
        boolean z12 = true;
        if (C27876a.m112774a(this.f105340h)) {
            z11 = false;
        } else {
            C27880e.m112806c(f105331i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f105340h);
            z11 = true;
        }
        if (C27876a.m112774a(this.f105339g) && C27876a.m112774a(this.f105338f)) {
            z12 = false;
        } else {
            C27880e.m112806c(f105331i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!C27876a.m112774a(this.f105339g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f105339g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f105338f);
            }
        }
        if (!z11) {
            C27880e.m112806c(f105331i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z12) {
            return;
        }
        C27880e.m112806c(f105331i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    private SecureSSLSocketFactory(Context context, SecureRandom secureRandom) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        this.f105333a = null;
        this.f105334b = null;
        if (context == null) {
            C27880e.m112805b(f105331i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager secureX509SingleInstance = SecureX509SingleInstance.getInstance(context);
        this.f105337e = secureX509SingleInstance;
        this.f105333a.init(null, new X509TrustManager[]{secureX509SingleInstance}, secureRandom);
    }

    @Deprecated
    public SecureSSLSocketFactory(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f105333a = null;
        this.f105334b = null;
        this.f105333a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105333a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }

    public SecureSSLSocketFactory(X509TrustManager x509TrustManager, SecureRandom secureRandom) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f105333a = null;
        this.f105334b = null;
        this.f105333a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105333a.init(null, new X509TrustManager[]{x509TrustManager}, secureRandom);
    }
}
