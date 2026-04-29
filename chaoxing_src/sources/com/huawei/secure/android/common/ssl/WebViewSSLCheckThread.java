package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import com.huawei.secure.android.common.ssl.util.AbstractC27879d;
import com.huawei.secure.android.common.ssl.util.C27880e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.io.IOException;
import java.io.Reader;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.X509HostnameVerifier;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WebViewSSLCheckThread extends Thread {

    /* renamed from: i */
    private static final String f105362i = "WebViewSSLCheckThread";

    /* renamed from: a */
    private SSLSocketFactory f105363a;

    /* renamed from: b */
    private HostnameVerifier f105364b;

    /* renamed from: c */
    private org.apache.http.conn.ssl.SSLSocketFactory f105365c;

    /* renamed from: d */
    private X509HostnameVerifier f105366d;

    /* renamed from: e */
    private SslErrorHandler f105367e;

    /* renamed from: f */
    private String f105368f;

    /* renamed from: g */
    private Callback f105369g;

    /* renamed from: h */
    private Context f105370h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Callback {
        void onCancel(Context context, String str);

        void onProceed(Context context, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.secure.android.common.ssl.WebViewSSLCheckThread$a */
    public static class C27870a implements okhttp3.Callback {

        /* renamed from: a */
        final /* synthetic */ Callback f105371a;

        /* renamed from: b */
        final /* synthetic */ Context f105372b;

        /* renamed from: c */
        final /* synthetic */ String f105373c;

        /* renamed from: d */
        final /* synthetic */ SslErrorHandler f105374d;

        public C27870a(Callback callback, Context context, String str, SslErrorHandler sslErrorHandler) {
            this.f105371a = callback;
            this.f105372b = context;
            this.f105373c = str;
            this.f105374d = sslErrorHandler;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            C27880e.m112805b(WebViewSSLCheckThread.f105362i, "onFailure , IO Exception : " + iOException.getMessage());
            Callback callback = this.f105371a;
            if (callback != null) {
                callback.onCancel(this.f105372b, this.f105373c);
            } else {
                this.f105374d.cancel();
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            C27880e.m112805b(WebViewSSLCheckThread.f105362i, "onResponse . proceed");
            Callback callback = this.f105371a;
            if (callback != null) {
                callback.onProceed(this.f105372b, this.f105373c);
            } else {
                this.f105374d.proceed();
            }
        }
    }

    public WebViewSSLCheckThread() {
    }

    public static void checkServerCertificateWithOK(SslErrorHandler sslErrorHandler, String str, Context context) {
        checkServerCertificateWithOK(sslErrorHandler, str, context, null);
    }

    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyManagementException, KeyStoreException {
        setSslErrorHandler(sslErrorHandler);
        setUrl(str);
        setContext(context);
        setSslSocketFactory(new SecureSSLSocketFactoryNew(new C27873c(context)));
        setHostnameVerifier(new StrictHostnameVerifier());
        try {
            setApacheSSLSocketFactory(new SecureApacheSSLSocketFactory(null, new C27873c(context)));
        } catch (UnrecoverableKeyException e11) {
            C27880e.m112805b(f105362i, "WebViewSSLCheckThread: UnrecoverableKeyException : " + e11.getMessage());
        }
        setApacheHostnameVerifier(SecureApacheSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
    }

    /* renamed from: b */
    private void m112743b() {
        String str = f105362i;
        C27880e.m112806c(str, "callbackCancel: ");
        Callback callback = this.f105369g;
        if (callback != null) {
            callback.onCancel(this.f105370h, this.f105368f);
        } else if (this.f105367e != null) {
            C27880e.m112806c(str, "callbackCancel 2: ");
            this.f105367e.cancel();
        }
    }

    /* renamed from: c */
    private void m112744c() {
        C27880e.m112806c(f105362i, "callbackProceed: ");
        Callback callback = this.f105369g;
        if (callback != null) {
            callback.onProceed(this.f105370h, this.f105368f);
            return;
        }
        SslErrorHandler sslErrorHandler = this.f105367e;
        if (sslErrorHandler != null) {
            sslErrorHandler.proceed();
        }
    }

    public static void checkServerCertificateWithOK(SslErrorHandler sslErrorHandler, String str, Context context, Callback callback) {
        if (sslErrorHandler == null || TextUtils.isEmpty(str) || context == null) {
            C27880e.m112805b(f105362i, "checkServerCertificateWithOK: handler or url or context is null");
            return;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        try {
            SecureSSLSocketFactoryNew secureSSLSocketFactoryNew = new SecureSSLSocketFactoryNew(new C27873c(context));
            secureSSLSocketFactoryNew.setContext(context);
            builder.sslSocketFactory(secureSSLSocketFactoryNew, new C27873c(context));
            builder.hostnameVerifier(new StrictHostnameVerifier());
            NBSOkHttp3Instrumentation.builderInit(builder).newCall(new Request.Builder().url(str).build()).enqueue(new C27870a(callback, context, str, sslErrorHandler));
        } catch (Exception e11) {
            C27880e.m112805b(f105362i, "checkServerCertificateWithOK: exception : " + e11.getMessage());
            sslErrorHandler.cancel();
        }
    }

    public X509HostnameVerifier getApacheHostnameVerifier() {
        return this.f105366d;
    }

    public org.apache.http.conn.ssl.SSLSocketFactory getApacheSSLSocketFactory() {
        return this.f105365c;
    }

    public Callback getCallback() {
        return this.f105369g;
    }

    public Context getContext() {
        return this.f105370h;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.f105364b;
    }

    public SslErrorHandler getSslErrorHandler() {
        return this.f105367e;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.f105363a;
    }

    public String getUrl() {
        return this.f105368f;
    }

    public void setApacheHostnameVerifier(X509HostnameVerifier x509HostnameVerifier) {
        this.f105366d = x509HostnameVerifier;
    }

    public void setApacheSSLSocketFactory(org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory) {
        this.f105365c = sSLSocketFactory;
    }

    public void setCallback(Callback callback) {
        this.f105369g = callback;
    }

    public void setContext(Context context) {
        this.f105370h = context;
    }

    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f105364b = hostnameVerifier;
    }

    public void setSslErrorHandler(SslErrorHandler sslErrorHandler) {
        this.f105367e = sslErrorHandler;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f105363a = sSLSocketFactory;
    }

    public void setUrl(String str) {
        this.f105368f = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0154  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        Throwable th2;
        HttpsURLConnection httpsURLConnection;
        Exception e11;
        super.run();
        HttpsURLConnection httpsURLConnection2 = null;
        if (this.f105365c != null && this.f105366d != null) {
            if (this.f105367e != null && !TextUtils.isEmpty(this.f105368f)) {
                try {
                    try {
                        this.f105365c.setHostnameVerifier(this.f105366d);
                        org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory = this.f105365c;
                        if (sSLSocketFactory instanceof SecureApacheSSLSocketFactory) {
                            ((SecureApacheSSLSocketFactory) sSLSocketFactory).setContext(this.f105370h);
                        }
                        BasicHttpParams basicHttpParams = new BasicHttpParams();
                        HttpConnectionParams.setConnectionTimeout(basicHttpParams, 30000);
                        HttpConnectionParams.setSoTimeout(basicHttpParams, 30000);
                        SchemeRegistry schemeRegistry = new SchemeRegistry();
                        schemeRegistry.register(new Scheme("https", this.f105365c, 443));
                        schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
                        DefaultHttpClient defaultHttpClient = new DefaultHttpClient(new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry), basicHttpParams);
                        HttpGet httpGet = new HttpGet();
                        httpGet.setURI(new URI(this.f105368f));
                        HttpResponse httpResponseExecute = NBSInstrumentationHttpClient.execute(defaultHttpClient, httpGet);
                        C27880e.m112806c(f105362i, "status code is : " + httpResponseExecute.getStatusLine().getStatusCode());
                        AbstractC27879d.m112798a((Reader) null);
                        m112744c();
                        return;
                    } catch (Exception e12) {
                        C27880e.m112805b(f105362i, "run: exception : " + e12.getMessage());
                        m112743b();
                        AbstractC27879d.m112798a((Reader) null);
                        return;
                    }
                } catch (Throwable th3) {
                    AbstractC27879d.m112798a((Reader) null);
                    throw th3;
                }
            }
            C27880e.m112805b(f105362i, "sslErrorHandler or url is null");
            m112743b();
            return;
        }
        if (this.f105363a != null && this.f105364b != null) {
            try {
                URLConnection uRLConnectionOpenConnection = NBSInstrumentation.openConnection(new URL(this.f105368f).openConnection());
                if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
                    httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                    try {
                        try {
                            httpsURLConnection.setSSLSocketFactory(this.f105363a);
                            httpsURLConnection.setHostnameVerifier(this.f105364b);
                            httpsURLConnection.setRequestMethod("GET");
                            httpsURLConnection.setConnectTimeout(10000);
                            httpsURLConnection.setReadTimeout(20000);
                            httpsURLConnection.connect();
                            httpsURLConnection2 = httpsURLConnection;
                        } catch (Exception e13) {
                            e11 = e13;
                            C27880e.m112805b(f105362i, "exception : " + e11.getMessage());
                            m112743b();
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th2;
                    }
                }
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                m112744c();
            } catch (Exception e14) {
                e11 = e14;
                httpsURLConnection = null;
            } catch (Throwable th5) {
                th2 = th5;
                httpsURLConnection = null;
                if (httpsURLConnection != null) {
                }
                throw th2;
            }
        } else {
            m112743b();
        }
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier) {
        setSslErrorHandler(sslErrorHandler);
        setUrl(str);
        setSslSocketFactory(sSLSocketFactory);
        setHostnameVerifier(hostnameVerifier);
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory, X509HostnameVerifier x509HostnameVerifier) {
        setSslErrorHandler(sslErrorHandler);
        setUrl(str);
        setApacheSSLSocketFactory(sSLSocketFactory);
        setApacheHostnameVerifier(x509HostnameVerifier);
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory, X509HostnameVerifier x509HostnameVerifier, Callback callback, Context context) {
        this.f105367e = sslErrorHandler;
        this.f105368f = str;
        this.f105365c = sSLSocketFactory;
        this.f105366d = x509HostnameVerifier;
        this.f105369g = callback;
        this.f105370h = context;
    }
}
