package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C27876a;
import com.huawei.secure.android.common.ssl.util.C27880e;
import com.huawei.secure.android.common.ssl.util.ContextUtil;
import java.io.IOException;
import java.io.InputStream;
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
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SecureApacheSSLSocketFactory extends SSLSocketFactory {
    public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new BrowserCompatHostnameVerifier();
    public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = new StrictHostnameVerifier();

    /* renamed from: i */
    private static final String f105321i = SecureApacheSSLSocketFactory.class.getSimpleName();

    /* renamed from: j */
    private static volatile SecureApacheSSLSocketFactory f105322j = null;

    /* renamed from: a */
    private SSLContext f105323a;

    /* renamed from: b */
    private SSLSocket f105324b;

    /* renamed from: c */
    private Context f105325c;

    /* renamed from: d */
    private String[] f105326d;

    /* renamed from: e */
    private X509TrustManager f105327e;

    /* renamed from: f */
    private String[] f105328f;

    /* renamed from: g */
    private String[] f105329g;

    /* renamed from: h */
    private String[] f105330h;

    private SecureApacheSSLSocketFactory(KeyStore keyStore) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException {
        super(keyStore);
        this.f105324b = null;
    }

    @Deprecated
    /* renamed from: a */
    public static void m112732a(X509TrustManager x509TrustManager) {
        C27880e.m112806c(f105321i, "sasf update socket factory trust manager");
        try {
            f105322j = new SecureApacheSSLSocketFactory(null, x509TrustManager);
        } catch (IOException unused) {
            C27880e.m112805b(f105321i, "IOException");
        } catch (KeyManagementException unused2) {
            C27880e.m112805b(f105321i, "KeyManagementException");
        } catch (KeyStoreException unused3) {
            C27880e.m112805b(f105321i, "KeyStoreException");
        } catch (NoSuchAlgorithmException unused4) {
            C27880e.m112805b(f105321i, "NoSuchAlgorithmException");
        } catch (UnrecoverableKeyException unused5) {
            C27880e.m112805b(f105321i, "UnrecoverableKeyException");
        } catch (CertificateException unused6) {
            C27880e.m112805b(f105321i, "CertificateException");
        }
    }

    @Deprecated
    public static SecureApacheSSLSocketFactory getInstance(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        ContextUtil.setContext(context);
        if (f105322j == null) {
            synchronized (SecureApacheSSLSocketFactory.class) {
                try {
                    if (f105322j == null) {
                        f105322j = new SecureApacheSSLSocketFactory(keyStore, context, (SecureRandom) null);
                    }
                } finally {
                }
            }
        }
        return f105322j;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        C27880e.m112806c(f105321i, "createSocket: socket host port autoClose");
        Socket socketCreateSocket = this.f105323a.getSocketFactory().createSocket(socket, str, i11, z11);
        if (socketCreateSocket instanceof SSLSocket) {
            m112731a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105324b = sSLSocket;
            this.f105326d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f105328f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f105327e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f105325c;
    }

    public String[] getProtocols() {
        return this.f105330h;
    }

    public SSLContext getSslContext() {
        return this.f105323a;
    }

    public SSLSocket getSslSocket() {
        return this.f105324b;
    }

    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f105326d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f105329g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f105327e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f105328f = strArr;
    }

    public void setProtocols(String[] strArr) {
        this.f105330h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f105323a = sSLContext;
    }

    public void setSslSocket(SSLSocket sSLSocket) {
        this.f105324b = sSLSocket;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f105329g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f105327e = x509TrustManager;
    }

    private SecureApacheSSLSocketFactory(KeyStore keyStore, Context context, SecureRandom secureRandom) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        super(keyStore);
        this.f105324b = null;
        if (context == null) {
            C27880e.m112805b(f105321i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager secureX509SingleInstance = SecureX509SingleInstance.getInstance(context);
        this.f105327e = secureX509SingleInstance;
        this.f105323a.init(null, new X509TrustManager[]{secureX509SingleInstance}, secureRandom);
    }

    public void setContext(Context context) {
        this.f105325c = context.getApplicationContext();
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        C27880e.m112806c(f105321i, "createSocket: ");
        Socket socketCreateSocket = this.f105323a.getSocketFactory().createSocket();
        if (socketCreateSocket instanceof SSLSocket) {
            m112731a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f105324b = sSLSocket;
            this.f105326d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public static SecureApacheSSLSocketFactory getInstance(KeyStore keyStore, Context context, SecureRandom secureRandom) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        ContextUtil.setContext(context);
        if (f105322j == null) {
            synchronized (SecureApacheSSLSocketFactory.class) {
                try {
                    if (f105322j == null) {
                        f105322j = new SecureApacheSSLSocketFactory(keyStore, context, secureRandom);
                    }
                } finally {
                }
            }
        }
        return f105322j;
    }

    /* renamed from: a */
    public static void m112733a(X509TrustManager x509TrustManager, SecureRandom secureRandom) {
        C27880e.m112806c(f105321i, "sasf update socket factory trust manager");
        try {
            f105322j = new SecureApacheSSLSocketFactory((KeyStore) null, x509TrustManager, secureRandom);
        } catch (IOException unused) {
            C27880e.m112805b(f105321i, "IOException");
        } catch (KeyManagementException unused2) {
            C27880e.m112805b(f105321i, "KeyManagementException");
        } catch (KeyStoreException unused3) {
            C27880e.m112805b(f105321i, "KeyStoreException");
        } catch (NoSuchAlgorithmException unused4) {
            C27880e.m112805b(f105321i, "NoSuchAlgorithmException");
        } catch (UnrecoverableKeyException unused5) {
            C27880e.m112805b(f105321i, "UnrecoverableKeyException");
        } catch (CertificateException unused6) {
            C27880e.m112805b(f105321i, "CertificateException");
        }
    }

    @Deprecated
    public SecureApacheSSLSocketFactory(KeyStore keyStore, InputStream inputStream, String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        super(keyStore);
        this.f105324b = null;
        this.f105323a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f105323a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, null);
    }

    public SecureApacheSSLSocketFactory(KeyStore keyStore, InputStream inputStream, String str, SecureRandom secureRandom) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        super(keyStore);
        this.f105324b = null;
        this.f105323a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f105323a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, secureRandom);
    }

    /* renamed from: a */
    private void m112731a(Socket socket) {
        boolean z11;
        boolean z12 = true;
        if (C27876a.m112774a(this.f105330h)) {
            z11 = false;
        } else {
            C27880e.m112806c(f105321i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f105330h);
            z11 = true;
        }
        if (C27876a.m112774a(this.f105329g) && C27876a.m112774a(this.f105328f)) {
            z12 = false;
        } else {
            C27880e.m112806c(f105321i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!C27876a.m112774a(this.f105329g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f105329g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f105328f);
            }
        }
        if (!z11) {
            C27880e.m112806c(f105321i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z12) {
            return;
        }
        C27880e.m112806c(f105321i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    @Deprecated
    public SecureApacheSSLSocketFactory(KeyStore keyStore, X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        super(keyStore);
        this.f105324b = null;
        this.f105323a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105323a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }

    public SecureApacheSSLSocketFactory(KeyStore keyStore, X509TrustManager x509TrustManager, SecureRandom secureRandom) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        super(keyStore);
        this.f105324b = null;
        this.f105323a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f105323a.init(null, new X509TrustManager[]{x509TrustManager}, secureRandom);
    }
}
