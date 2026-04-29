package com.baidu.mshield.p155b.p159d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.baidu.mshield.p154ac.C5026F;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p156a.C5028a;
import com.baidu.mshield.p155b.p156a.C5031d;
import com.baidu.mshield.p155b.p156a.C5034g;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p161f.C5048e;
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
import org.apache.http.HttpHeaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mshield.b.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5038b {

    /* renamed from: a */
    public static final Map<String, SSLSocketFactory> f14276a = new HashMap();

    /* renamed from: b */
    public Context f14277b;

    /* renamed from: d */
    public HttpURLConnection f14279d;

    /* renamed from: e */
    public String f14280e;

    /* renamed from: f */
    public String f14281f;

    /* renamed from: g */
    public String f14282g;

    /* renamed from: c */
    public byte[] f14278c = new byte[1024];

    /* renamed from: h */
    public int f14283h = 120000;

    /* renamed from: i */
    public int f14284i = 120000;

    /* renamed from: j */
    public boolean f14285j = false;

    /* renamed from: k */
    public boolean f14286k = false;

    /* renamed from: l */
    public String f14287l = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.b.d.b$a */
    public class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return "mshield.baidu.com".equals(str);
        }

        public a(C5038b c5038b) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.b.d.b$b */
    public class b implements X509TrustManager {

        /* renamed from: a */
        public X509TrustManager f14288a;

        /* renamed from: b */
        public X509TrustManagerExtensions f14289b = null;

        /* renamed from: c */
        public String f14290c;

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            this.f14288a.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            C5036a.m15291b("... checkServerTrusted ...");
            try {
                if (Build.VERSION.SDK_INT < 24) {
                    this.f14288a.checkServerTrusted(x509CertificateArr, str);
                    return;
                }
                C5036a.m15291b("checkServerTrusted host=" + this.f14290c);
                if (this.f14289b == null) {
                    this.f14289b = new X509TrustManagerExtensions(this.f14288a);
                }
                this.f14289b.checkServerTrusted(x509CertificateArr, str, this.f14290c);
            } catch (Throwable th2) {
                C5036a.m15291b("... checkServerTrusted .error ...");
                C5036a.m15290a(th2);
                for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
                    if ((cause instanceof CertificateExpiredException) || (cause instanceof CertificateNotYetValidException)) {
                        return;
                    }
                }
                if (th2 instanceof CertificateException) {
                    C5036a.m15291b("  throw e;");
                    throw th2;
                }
                C5036a.m15291b("  throw new CertificateException();...");
                throw new CertificateException();
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f14288a.getAcceptedIssuers();
        }

        public b(C5038b c5038b, X509TrustManager x509TrustManager, String str) {
            this.f14288a = x509TrustManager;
            this.f14290c = str;
        }
    }

    /* renamed from: a */
    public final void m15301a(String str, String str2) {
        this.f14280e = str;
        this.f14281f = str2;
        try {
            this.f14287l = new URL(str2).getHost();
        } catch (MalformedURLException e11) {
            C5036a.m15290a(e11);
        }
    }

    /* renamed from: b */
    public final String m15304b() {
        try {
            Method declaredMethod = C5026F.class.getDeclaredMethod("getInstance", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = C5026F.class.getDeclaredMethod("gzd", Context.class);
            declaredMethod2.setAccessible(true);
            return (String) declaredMethod2.invoke(objInvoke, this.f14277b);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return "";
        }
    }

    /* renamed from: c */
    public final InputStream m15307c(String str, String str2) throws Throwable {
        if (!C5031d.m15270b(this.f14277b)) {
            throw new NetworkErrorException("requestFromServerStream no network");
        }
        HttpURLConnection httpURLConnectionM15300a = m15300a((Map<String, String>) null, str2);
        this.f14279d = httpURLConnectionM15300a;
        if (httpURLConnectionM15300a == null || httpURLConnectionM15300a.getResponseCode() != 200) {
            return null;
        }
        if (str == null) {
            if ("gzip".equalsIgnoreCase(this.f14279d.getContentEncoding())) {
                this.f14285j = true;
            } else {
                this.f14285j = false;
            }
            return this.f14279d.getInputStream();
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f14279d.getOutputStream());
        bufferedOutputStream.write(AbstractC5030c.m15266a(str.getBytes()));
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
        if ("gzip".equalsIgnoreCase(this.f14279d.getContentEncoding())) {
            this.f14285j = true;
        } else {
            this.f14285j = false;
        }
        return this.f14279d.getInputStream();
    }

    public C5038b(Context context, Handler handler) {
        this.f14277b = context.getApplicationContext();
    }

    /* renamed from: a */
    public final void m15302a(HttpsURLConnection httpsURLConnection, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f14287l = str;
            }
            Map<String, SSLSocketFactory> map = f14276a;
            SSLSocketFactory sSLSocketFactory = map.get(this.f14287l);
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
                    sSLContext.init(null, new TrustManager[]{new b(this, (X509TrustManager) trustManager, this.f14287l)}, new SecureRandom());
                    SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                    if (!TextUtils.isEmpty(this.f14287l)) {
                        map.put(this.f14287l, socketFactory);
                        httpsURLConnection.setHostnameVerifier(new a(this));
                    } else {
                        httpsURLConnection.setHostnameVerifier(org.apache.http.conn.ssl.SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                    }
                    httpsURLConnection.setSSLSocketFactory(socketFactory);
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
        }
    }

    /* renamed from: b */
    public final String m15305b(InputStream inputStream) throws Throwable {
        byte[] bArrM15303a;
        if (inputStream == null || (bArrM15303a = m15303a(inputStream)) == null) {
            return null;
        }
        if (this.f14285j) {
            bArrM15303a = AbstractC5030c.m15268b(bArrM15303a);
        }
        if (bArrM15303a == null) {
            return null;
        }
        return new String(bArrM15303a);
    }

    /* renamed from: b */
    public String m15306b(String str, String str2) throws Throwable {
        InputStream inputStreamM15307c;
        C5040d.m15309b();
        try {
            try {
                try {
                    m15301a("GET", str);
                    inputStreamM15307c = m15307c(null, str2);
                    if (inputStreamM15307c == null) {
                        if (inputStreamM15307c != null) {
                            try {
                                inputStreamM15307c.close();
                            } catch (Throwable th2) {
                                C5036a.m15290a(th2);
                            }
                        }
                        HttpURLConnection httpURLConnection = this.f14279d;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                            this.f14279d = null;
                        }
                        return null;
                    }
                    try {
                        String strM15305b = m15305b(inputStreamM15307c);
                        try {
                            inputStreamM15307c.close();
                            HttpURLConnection httpURLConnection2 = this.f14279d;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                                this.f14279d = null;
                            }
                        } catch (Throwable th3) {
                            C5036a.m15290a(th3);
                        }
                        return strM15305b;
                    } catch (Throwable th4) {
                        th = th4;
                        if (inputStreamM15307c != null) {
                            try {
                                inputStreamM15307c.close();
                            } catch (Throwable th5) {
                                C5036a.m15290a(th5);
                                throw th;
                            }
                        }
                        HttpURLConnection httpURLConnection3 = this.f14279d;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                            this.f14279d = null;
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamM15307c = null;
                }
            } catch (Throwable th7) {
                C5036a.m15290a(th7);
                C5040d.m15308a();
                return "";
            }
            C5036a.m15290a(th7);
            C5040d.m15308a();
            return "";
        } finally {
            C5040d.m15308a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.net.HttpURLConnection] */
    /* renamed from: a */
    public final HttpURLConnection m15300a(Map<String, String> map, String str) throws Throwable {
        int i11;
        HttpsURLConnection httpsURLConnection = null;
        String property = null;
        httpsURLConnection = null;
        if (this.f14286k) {
            return null;
        }
        if (!TextUtils.isEmpty(this.f14280e) && !TextUtils.isEmpty(this.f14281f)) {
            if (!this.f14280e.equals("POST") && !this.f14280e.equals("GET")) {
                this.f14280e = "POST";
            }
            URL url = new URL(this.f14281f);
            if (C5031d.m15271c(this.f14277b)) {
                i11 = 80;
            } else {
                property = System.getProperties().getProperty("http.proxyHost");
                String property2 = System.getProperties().getProperty("http.proxyPort");
                if (TextUtils.isEmpty(property2)) {
                    i11 = -1;
                } else {
                    try {
                        i11 = Integer.parseInt(property2);
                    } catch (Throwable unused) {
                    }
                }
            }
            if (property != null && i11 > 0) {
                httpsURLConnection = (HttpURLConnection) NBSInstrumentation.openConnectionWithProxy(url.openConnection(new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(property, i11))));
            } else {
                httpsURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            }
            if ("https".equals(url.getProtocol())) {
                m15302a(httpsURLConnection, str);
            }
            httpsURLConnection.setRequestMethod(this.f14280e);
            httpsURLConnection.setDoInput(true);
            if ("POST".equals(this.f14280e)) {
                httpsURLConnection.setDoOutput(true);
            }
            this.f14282g = C5048e.m15340a(m15304b());
            C5036a.m15289a("sdkhttputilcuid====" + this.f14282g);
            httpsURLConnection.setInstanceFollowRedirects(true);
            httpsURLConnection.setConnectTimeout(this.f14283h);
            httpsURLConnection.setReadTimeout(this.f14284i);
            httpsURLConnection.setRequestProperty("x-device-id", this.f14282g);
            String str2 = C5028a.f14268a;
            String strM15269a = C5031d.m15269a(this.f14277b);
            if (!TextUtils.isEmpty(str)) {
                httpsURLConnection.setRequestProperty("Host", str);
            }
            String str3 = "mshield/" + str2 + "/" + strM15269a + "/4.2.4";
            C5036a.m15289a("useragent==" + str3);
            httpsURLConnection.setRequestProperty("User-Agent", str3);
            httpsURLConnection.setRequestProperty(HttpHeaders.PRAGMA, "no-cache");
            httpsURLConnection.setRequestProperty(HttpHeaders.ACCEPT, "*/*");
            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            httpsURLConnection.setRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, Locale.getDefault().getLanguage());
            httpsURLConnection.setRequestProperty("x-sdk-ver", "mshield/4.2.4");
            httpsURLConnection.setRequestProperty("x-plu-ver", "x0/4.2.4");
            httpsURLConnection.setRequestProperty("x-app-ver", this.f14277b.getPackageName() + "/" + strM15269a);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("android/");
            sb2.append(C5034g.m15281b());
            httpsURLConnection.setRequestProperty("x-sys-ver", sb2.toString());
            httpsURLConnection.setRequestProperty("x-sys-dev", C5034g.m15278a(this.f14277b) + "/" + C5034g.m15277a());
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
    public String m15297a(String str) throws Throwable {
        return m15306b(str, "");
    }

    /* renamed from: a */
    public String m15299a(String str, byte[] bArr) throws Throwable {
        return m15298a(str, "", bArr);
    }

    /* renamed from: a */
    public String m15298a(String str, String str2, byte[] bArr) throws Throwable {
        InputStream inputStreamM15295a;
        C5040d.m15309b();
        try {
            m15301a("POST", str);
            try {
                inputStreamM15295a = m15295a(bArr, str2);
                if (inputStreamM15295a == null) {
                    if (inputStreamM15295a != null) {
                        inputStreamM15295a.close();
                    }
                    HttpURLConnection httpURLConnection = this.f14279d;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        this.f14279d = null;
                    }
                    C5040d.m15308a();
                    return null;
                }
                try {
                    String strM15305b = m15305b(inputStreamM15295a);
                    inputStreamM15295a.close();
                    HttpURLConnection httpURLConnection2 = this.f14279d;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                        this.f14279d = null;
                    }
                    C5040d.m15308a();
                    return strM15305b;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStreamM15295a != null) {
                        inputStreamM15295a.close();
                    }
                    HttpURLConnection httpURLConnection3 = this.f14279d;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                        this.f14279d = null;
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamM15295a = null;
            }
        } catch (Throwable th4) {
            C5040d.m15308a();
            throw th4;
        }
    }

    /* renamed from: a */
    public final InputStream m15295a(byte[] bArr, String str) throws Throwable {
        if (C5031d.m15270b(this.f14277b)) {
            HttpURLConnection httpURLConnectionM15300a = m15300a((Map<String, String>) null, str);
            this.f14279d = httpURLConnectionM15300a;
            if (httpURLConnectionM15300a == null) {
                return null;
            }
            if (bArr == null) {
                if ("gzip".equalsIgnoreCase(httpURLConnectionM15300a.getContentEncoding())) {
                    this.f14285j = true;
                } else {
                    this.f14285j = false;
                }
                return this.f14279d.getInputStream();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f14279d.getOutputStream());
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            int responseCode = this.f14279d.getResponseCode();
            try {
                C5036a.m15291b("httpcode:" + responseCode);
                C5036a.m15291b("httpcontent:" + this.f14279d.getContent());
                C5036a.m15291b("httpresponse:" + this.f14279d.getResponseMessage());
            } catch (Throwable th2) {
                C5036a.m15290a(th2);
            }
            if ("gzip".equalsIgnoreCase(this.f14279d.getContentEncoding())) {
                this.f14285j = true;
            } else {
                this.f14285j = false;
            }
            if (responseCode == 200) {
                return this.f14279d.getInputStream();
            }
            throw new C5039c(responseCode);
        }
        throw new NetworkErrorException("requestFromServerStreamByte no network");
    }

    /* renamed from: a */
    public final byte[] m15303a(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i11 = inputStream.read(this.f14278c);
            if (i11 != -1) {
                byteArrayOutputStream.write(this.f14278c, 0, i11);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    /* renamed from: a */
    public String m15296a() {
        return this.f14282g;
    }
}
