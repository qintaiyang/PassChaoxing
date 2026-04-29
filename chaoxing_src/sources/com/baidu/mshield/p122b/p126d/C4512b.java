package com.baidu.mshield.p122b.p126d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import anet.channel.request.Request;
import anet.channel.util.HttpConstant;
import com.baidu.mshield.p121ac.C4500F;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p123a.C4502a;
import com.baidu.mshield.p122b.p123a.C4505d;
import com.baidu.mshield.p122b.p123a.C4508g;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import p310p3.C6595j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mshield.b.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4512b {

    /* renamed from: a */
    public static final Map<String, SSLSocketFactory> f12549a = new HashMap();

    /* renamed from: b */
    public Context f12550b;

    /* renamed from: d */
    public HttpURLConnection f12552d;

    /* renamed from: e */
    public String f12553e;

    /* renamed from: f */
    public String f12554f;

    /* renamed from: g */
    public String f12555g;

    /* renamed from: c */
    public byte[] f12551c = new byte[1024];

    /* renamed from: h */
    public int f12556h = 120000;

    /* renamed from: i */
    public int f12557i = 120000;

    /* renamed from: j */
    public boolean f12558j = false;

    /* renamed from: k */
    public boolean f12559k = false;

    /* renamed from: l */
    public String f12560l = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.b.d.b$a */
    public class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return "mshield.baidu.com".equals(str);
        }

        public a(C4512b c4512b) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.b.d.b$b */
    public class b implements X509TrustManager {

        /* renamed from: a */
        public X509TrustManager f12561a;

        /* renamed from: b */
        public X509TrustManagerExtensions f12562b = null;

        /* renamed from: c */
        public String f12563c;

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            this.f12561a.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            C4510a.m12010b("... checkServerTrusted ...");
            try {
                if (Build.VERSION.SDK_INT < 24) {
                    this.f12561a.checkServerTrusted(x509CertificateArr, str);
                    return;
                }
                C4510a.m12010b("checkServerTrusted host=" + this.f12563c);
                if (this.f12562b == null) {
                    this.f12562b = new X509TrustManagerExtensions(this.f12561a);
                }
                this.f12562b.checkServerTrusted(x509CertificateArr, str, this.f12563c);
            } catch (Throwable th) {
                C4510a.m12010b("... checkServerTrusted .error ...");
                C4510a.m12009a(th);
                for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                    if ((cause instanceof CertificateExpiredException) || (cause instanceof CertificateNotYetValidException)) {
                        return;
                    }
                }
                if (th instanceof CertificateException) {
                    C4510a.m12010b("  throw e;");
                    throw th;
                }
                C4510a.m12010b("  throw new CertificateException();...");
                throw new CertificateException();
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f12561a.getAcceptedIssuers();
        }

        public b(C4512b c4512b, X509TrustManager x509TrustManager, String str) {
            this.f12561a = x509TrustManager;
            this.f12563c = str;
        }
    }

    /* renamed from: a */
    public final void m12020a(String str, String str2) {
        this.f12553e = str;
        this.f12554f = str2;
        try {
            this.f12560l = new URL(str2).getHost();
        } catch (MalformedURLException e10) {
            C4510a.m12009a(e10);
        }
    }

    /* renamed from: b */
    public final String m12023b() {
        try {
            Method declaredMethod = C4500F.class.getDeclaredMethod("getInstance", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = C4500F.class.getDeclaredMethod("gzd", Context.class);
            declaredMethod2.setAccessible(true);
            return (String) declaredMethod2.invoke(objInvoke, this.f12550b);
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return "";
        }
    }

    /* renamed from: c */
    public final InputStream m12026c(String str, String str2) throws Throwable {
        if (!C4505d.m11989b(this.f12550b)) {
            throw new NetworkErrorException("requestFromServerStream no network");
        }
        HttpURLConnection httpURLConnectionM12019a = m12019a((Map<String, String>) null, str2);
        this.f12552d = httpURLConnectionM12019a;
        if (httpURLConnectionM12019a == null || httpURLConnectionM12019a.getResponseCode() != 200) {
            return null;
        }
        if (str == null) {
            if (HttpConstant.GZIP.equalsIgnoreCase(this.f12552d.getContentEncoding())) {
                this.f12558j = true;
            } else {
                this.f12558j = false;
            }
            return this.f12552d.getInputStream();
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f12552d.getOutputStream());
        bufferedOutputStream.write(AbstractC4504c.m11985a(str.getBytes()));
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
        if (HttpConstant.GZIP.equalsIgnoreCase(this.f12552d.getContentEncoding())) {
            this.f12558j = true;
        } else {
            this.f12558j = false;
        }
        return this.f12552d.getInputStream();
    }

    public C4512b(Context context, Handler handler) {
        this.f12550b = context.getApplicationContext();
    }

    /* renamed from: a */
    public final void m12021a(HttpsURLConnection httpsURLConnection, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f12560l = str;
            }
            Map<String, SSLSocketFactory> map = f12549a;
            SSLSocketFactory sSLSocketFactory = map.get(this.f12560l);
            if (sSLSocketFactory != null) {
                httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                return;
            }
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length >= 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    sSLContext.init(null, new TrustManager[]{new b(this, (X509TrustManager) trustManager, this.f12560l)}, new SecureRandom());
                    SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                    if (!TextUtils.isEmpty(this.f12560l)) {
                        map.put(this.f12560l, socketFactory);
                        httpsURLConnection.setHostnameVerifier(new a(this));
                    } else {
                        httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                    }
                    httpsURLConnection.setSSLSocketFactory(socketFactory);
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Throwable th) {
            C4510a.m12009a(th);
        }
    }

    /* renamed from: b */
    public final String m12024b(InputStream inputStream) throws Throwable {
        byte[] bArrM12022a;
        if (inputStream == null || (bArrM12022a = m12022a(inputStream)) == null) {
            return null;
        }
        if (this.f12558j) {
            bArrM12022a = AbstractC4504c.m11987b(bArrM12022a);
        }
        if (bArrM12022a == null) {
            return null;
        }
        return new String(bArrM12022a);
    }

    /* renamed from: b */
    public String m12025b(String str, String str2) throws Throwable {
        InputStream inputStreamM12026c;
        C4514d.m12028b();
        try {
            try {
                try {
                    m12020a(Request.Method.GET, str);
                    inputStreamM12026c = m12026c(null, str2);
                    if (inputStreamM12026c == null) {
                        if (inputStreamM12026c != null) {
                            try {
                                inputStreamM12026c.close();
                            } catch (Throwable th) {
                                C4510a.m12009a(th);
                            }
                        }
                        HttpURLConnection httpURLConnection = this.f12552d;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                            this.f12552d = null;
                        }
                        return null;
                    }
                    try {
                        String strM12024b = m12024b(inputStreamM12026c);
                        try {
                            inputStreamM12026c.close();
                            HttpURLConnection httpURLConnection2 = this.f12552d;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                                this.f12552d = null;
                            }
                        } catch (Throwable th2) {
                            C4510a.m12009a(th2);
                        }
                        return strM12024b;
                    } catch (Throwable th3) {
                        th = th3;
                        if (inputStreamM12026c != null) {
                            try {
                                inputStreamM12026c.close();
                            } catch (Throwable th4) {
                                C4510a.m12009a(th4);
                                throw th;
                            }
                        }
                        HttpURLConnection httpURLConnection3 = this.f12552d;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                            this.f12552d = null;
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    inputStreamM12026c = null;
                }
            } catch (Throwable th6) {
                C4510a.m12009a(th6);
                C4514d.m12027a();
                return "";
            }
            C4510a.m12009a(th6);
            C4514d.m12027a();
            return "";
        } finally {
            C4514d.m12027a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.net.HttpURLConnection] */
    /* renamed from: a */
    public final HttpURLConnection m12019a(Map<String, String> map, String str) throws Throwable {
        int i9;
        HttpsURLConnection httpsURLConnection = null;
        String property = null;
        httpsURLConnection = null;
        if (this.f12559k) {
            return null;
        }
        if (!TextUtils.isEmpty(this.f12553e) && !TextUtils.isEmpty(this.f12554f)) {
            if (!this.f12553e.equals(Request.Method.POST) && !this.f12553e.equals(Request.Method.GET)) {
                this.f12553e = Request.Method.POST;
            }
            URL url = new URL(this.f12554f);
            if (C4505d.m11990c(this.f12550b)) {
                i9 = 80;
            } else {
                property = System.getProperties().getProperty("http.proxyHost");
                String property2 = System.getProperties().getProperty("http.proxyPort");
                if (TextUtils.isEmpty(property2)) {
                    i9 = -1;
                } else {
                    try {
                        i9 = Integer.parseInt(property2);
                    } catch (Throwable unused) {
                    }
                }
            }
            if (property != null && i9 > 0) {
                httpsURLConnection = (HttpURLConnection) NBSInstrumentation.openConnectionWithProxy(url.openConnection(new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(property, i9))));
            } else {
                httpsURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            }
            if ("https".equals(url.getProtocol())) {
                m12021a(httpsURLConnection, str);
            }
            httpsURLConnection.setRequestMethod(this.f12553e);
            httpsURLConnection.setDoInput(true);
            if (Request.Method.POST.equals(this.f12553e)) {
                httpsURLConnection.setDoOutput(true);
            }
            this.f12555g = C4522e.m12059a(m12023b());
            C4510a.m12008a("sdkhttputilcuid====" + this.f12555g);
            httpsURLConnection.setInstanceFollowRedirects(true);
            httpsURLConnection.setConnectTimeout(this.f12556h);
            httpsURLConnection.setReadTimeout(this.f12557i);
            httpsURLConnection.setRequestProperty("x-device-id", this.f12555g);
            String str2 = C4502a.f12541a;
            String strM11988a = C4505d.m11988a(this.f12550b);
            if (!TextUtils.isEmpty(str)) {
                httpsURLConnection.setRequestProperty(HttpConstant.HOST, str);
            }
            String str3 = "mshield/" + str2 + "/" + strM11988a + "/4.2.4";
            C4510a.m12008a("useragent==" + str3);
            httpsURLConnection.setRequestProperty(C6595j.a.f19922d, str3);
            httpsURLConnection.setRequestProperty("Pragma", "no-cache");
            httpsURLConnection.setRequestProperty("Accept", "*/*");
            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpsURLConnection.setRequestProperty(HttpConstant.ACCEPT_ENCODING, HttpConstant.GZIP);
            httpsURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().getLanguage());
            httpsURLConnection.setRequestProperty("x-sdk-ver", "mshield/4.2.4");
            httpsURLConnection.setRequestProperty("x-plu-ver", "x0/4.2.4");
            httpsURLConnection.setRequestProperty("x-app-ver", this.f12550b.getPackageName() + "/" + strM11988a);
            StringBuilder sb = new StringBuilder();
            sb.append("android/");
            sb.append(C4508g.m12000b());
            httpsURLConnection.setRequestProperty("x-sys-ver", sb.toString());
            httpsURLConnection.setRequestProperty("x-sys-dev", C4508g.m11997a(this.f12550b) + "/" + C4508g.m11996a());
            httpsURLConnection.setRequestProperty("x-api-ver", String.valueOf(Build.VERSION.SDK_INT));
            if (map != null) {
                for (String str4 : map.keySet()) {
                    httpsURLConnection.setRequestProperty(str4, map.get(str4));
                }
            }
        }
        return httpsURLConnection;
    }

    /* renamed from: a */
    public String m12016a(String str) throws Throwable {
        return m12025b(str, "");
    }

    /* renamed from: a */
    public String m12018a(String str, byte[] bArr) throws Throwable {
        return m12017a(str, "", bArr);
    }

    /* renamed from: a */
    public String m12017a(String str, String str2, byte[] bArr) throws Throwable {
        InputStream inputStreamM12014a;
        C4514d.m12028b();
        try {
            m12020a(Request.Method.POST, str);
            try {
                inputStreamM12014a = m12014a(bArr, str2);
                if (inputStreamM12014a == null) {
                    if (inputStreamM12014a != null) {
                        inputStreamM12014a.close();
                    }
                    HttpURLConnection httpURLConnection = this.f12552d;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        this.f12552d = null;
                    }
                    C4514d.m12027a();
                    return null;
                }
                try {
                    String strM12024b = m12024b(inputStreamM12014a);
                    inputStreamM12014a.close();
                    HttpURLConnection httpURLConnection2 = this.f12552d;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                        this.f12552d = null;
                    }
                    C4514d.m12027a();
                    return strM12024b;
                } catch (Throwable th) {
                    th = th;
                    if (inputStreamM12014a != null) {
                        inputStreamM12014a.close();
                    }
                    HttpURLConnection httpURLConnection3 = this.f12552d;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                        this.f12552d = null;
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamM12014a = null;
            }
        } catch (Throwable th3) {
            C4514d.m12027a();
            throw th3;
        }
    }

    /* renamed from: a */
    public final InputStream m12014a(byte[] bArr, String str) throws Throwable {
        if (C4505d.m11989b(this.f12550b)) {
            HttpURLConnection httpURLConnectionM12019a = m12019a((Map<String, String>) null, str);
            this.f12552d = httpURLConnectionM12019a;
            if (httpURLConnectionM12019a == null) {
                return null;
            }
            if (bArr == null) {
                if (HttpConstant.GZIP.equalsIgnoreCase(httpURLConnectionM12019a.getContentEncoding())) {
                    this.f12558j = true;
                } else {
                    this.f12558j = false;
                }
                return this.f12552d.getInputStream();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f12552d.getOutputStream());
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            int responseCode = this.f12552d.getResponseCode();
            try {
                C4510a.m12010b("httpcode:" + responseCode);
                C4510a.m12010b("httpcontent:" + this.f12552d.getContent());
                C4510a.m12010b("httpresponse:" + this.f12552d.getResponseMessage());
            } catch (Throwable th) {
                C4510a.m12009a(th);
            }
            if (HttpConstant.GZIP.equalsIgnoreCase(this.f12552d.getContentEncoding())) {
                this.f12558j = true;
            } else {
                this.f12558j = false;
            }
            if (responseCode == 200) {
                return this.f12552d.getInputStream();
            }
            throw new C4513c(responseCode);
        }
        throw new NetworkErrorException("requestFromServerStreamByte no network");
    }

    /* renamed from: a */
    public final byte[] m12022a(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i9 = inputStream.read(this.f12551c);
            if (i9 != -1) {
                byteArrayOutputStream.write(this.f12551c, 0, i9);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    /* renamed from: a */
    public String m12015a() {
        return this.f12555g;
    }
}
