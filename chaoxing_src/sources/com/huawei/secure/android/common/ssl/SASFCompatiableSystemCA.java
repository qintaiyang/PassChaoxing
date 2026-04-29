package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C27876a;
import com.huawei.secure.android.common.ssl.util.C27880e;
import com.huawei.secure.android.common.ssl.util.ContextUtil;
import java.io.IOException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SASFCompatiableSystemCA extends SSLSocketFactory {

    /* renamed from: i */
    private static final String f105291i = "SASFCompatiableSystemCA";

    /* renamed from: j */
    private static volatile SASFCompatiableSystemCA f105292j;

    /* renamed from: a */
    private SSLContext f105293a;

    /* renamed from: b */
    private SSLSocket f105294b;

    /* renamed from: c */
    private Context f105295c;

    /* renamed from: d */
    private String[] f105296d;

    /* renamed from: e */
    private X509TrustManager f105297e;

    /* renamed from: f */
    private String[] f105298f;

    /* renamed from: g */
    private String[] f105299g;

    /* renamed from: h */
    private String[] f105300h;

    private SASFCompatiableSystemCA(KeyStore keyStore) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException {
        super(keyStore);
        this.f105294b = null;
    }

    @Deprecated
    /* renamed from: a */
    public static void m112726a(X509TrustManager x509TrustManager) {
        C27880e.m112806c(f105291i, "sasfc update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f105292j = new SASFCompatiableSystemCA(null, x509TrustManager);
        } catch (KeyManagementException unused) {
            C27880e.m112805b(f105291i, "KeyManagementException");
        } catch (KeyStoreException unused2) {
            C27880e.m112805b(f105291i, "KeyStoreException");
        } catch (NoSuchAlgorithmException unused3) {
            C27880e.m112805b(f105291i, "NoSuchAlgorithmException");
        } catch (UnrecoverableKeyException unused4) {
            C27880e.m112805b(f105291i, "UnrecoverableKeyException");
        }
        C27880e.m112803a(f105291i, "sasf system ca update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    @Deprecated
    public static SASFCompatiableSystemCA getInstance(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        ContextUtil.setContext(context);
        if (f105292j == null) {
            synchronized (SecureApacheSSLSocketFactory.class) {
                try {
                    if (f105292j == null) {
                        f105292j = new SASFCompatiableSystemCA(keyStore, context, (SecureRandom) null);
                    }
                } finally {
                }
            }
        }
        return f105292j;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        C27880e.m112806c(f105291i, "createSocket: socket host port autoClose");
        Socket socketCreateSocket = this.f105293a.getSocketFactory().createSocket(socket, str, i11, z11);
        if (socketCreateSocket instanceof SSLSocket) {
            m112725a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105294b = sSLSocket;
            this.f105296d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f105298f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f105297e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f105295c;
    }

    public String[] getProtocols() {
        return this.f105300h;
    }

    public SSLContext getSslContext() {
        return this.f105293a;
    }

    public SSLSocket getSslSocket() {
        return this.f105294b;
    }

    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f105296d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f105299g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f105297e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f105298f = strArr;
    }

    public void setProtocols(String[] strArr) {
        this.f105300h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f105293a = sSLContext;
    }

    public void setSslSocket(SSLSocket sSLSocket) {
        this.f105294b = sSLSocket;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f105299g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f105297e = x509TrustManager;
    }

    private SASFCompatiableSystemCA(KeyStore keyStore, Context context, SecureRandom secureRandom) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        super(keyStore);
        this.f105294b = null;
        if (context == null) {
            C27880e.m112805b(f105291i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager sSFSecureX509SingleInstance = SSFSecureX509SingleInstance.getInstance(context);
        this.f105297e = sSFSecureX509SingleInstance;
        this.f105293a.init(null, new X509TrustManager[]{sSFSecureX509SingleInstance}, secureRandom);
    }

    public void setContext(Context context) {
        this.f105295c = context.getApplicationContext();
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        C27880e.m112806c(f105291i, "createSocket: ");
        Socket socketCreateSocket = this.f105293a.getSocketFactory().createSocket();
        if (socketCreateSocket instanceof SSLSocket) {
            m112725a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105294b = sSLSocket;
            this.f105296d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public static SASFCompatiableSystemCA getInstance(KeyStore keyStore, Context context, SecureRandom secureRandom) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        ContextUtil.setContext(context);
        if (f105292j == null) {
            synchronized (SecureApacheSSLSocketFactory.class) {
                try {
                    if (f105292j == null) {
                        f105292j = new SASFCompatiableSystemCA(keyStore, context, secureRandom);
                    }
                } finally {
                }
            }
        }
        return f105292j;
    }

    /* renamed from: a */
    public static void m112727a(X509TrustManager x509TrustManager, SecureRandom secureRandom) {
        C27880e.m112806c(f105291i, "sasfc update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f105292j = new SASFCompatiableSystemCA((KeyStore) null, x509TrustManager, secureRandom);
        } catch (KeyManagementException unused) {
            C27880e.m112805b(f105291i, "KeyManagementException");
        } catch (KeyStoreException unused2) {
            C27880e.m112805b(f105291i, "KeyStoreException");
        } catch (NoSuchAlgorithmException unused3) {
            C27880e.m112805b(f105291i, "NoSuchAlgorithmException");
        } catch (UnrecoverableKeyException unused4) {
            C27880e.m112805b(f105291i, "UnrecoverableKeyException");
        }
        C27880e.m112803a(f105291i, "sasf system ca update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    @Deprecated
    public SASFCompatiableSystemCA(KeyStore keyStore, X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException, IllegalArgumentException {
        super(keyStore);
        this.f105294b = null;
        this.f105293a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105293a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }

    public SASFCompatiableSystemCA(KeyStore keyStore, X509TrustManager x509TrustManager, SecureRandom secureRandom) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException, IllegalArgumentException {
        super(keyStore);
        this.f105294b = null;
        this.f105293a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105293a.init(null, new X509TrustManager[]{x509TrustManager}, secureRandom);
    }

    /* renamed from: a */
    private void m112725a(Socket socket) {
        boolean z11;
        boolean z12 = true;
        if (C27876a.m112774a(this.f105300h)) {
            z11 = false;
        } else {
            C27880e.m112806c(f105291i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f105300h);
            z11 = true;
        }
        if (C27876a.m112774a(this.f105299g) && C27876a.m112774a(this.f105298f)) {
            z12 = false;
        } else {
            C27880e.m112806c(f105291i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!C27876a.m112774a(this.f105299g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f105299g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f105298f);
            }
        }
        if (!z11) {
            C27880e.m112806c(f105291i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z12) {
            return;
        }
        C27880e.m112806c(f105291i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }
}
