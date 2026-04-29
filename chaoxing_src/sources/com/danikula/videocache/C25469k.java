package com.danikula.videocache;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import p774n2.C37850f;
import p840ov.C38837a;
import p840ov.InterfaceC38838b;
import p865pv.C39139d;
import p865pv.InterfaceC39138c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.danikula.videocache.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25469k implements InterfaceC25476r {

    /* renamed from: h */
    public static final int f97051h = 5;

    /* renamed from: a */
    public final InterfaceC39138c f97052a;

    /* renamed from: b */
    public final InterfaceC38838b f97053b;

    /* renamed from: c */
    public final HostnameVerifier f97054c;

    /* renamed from: d */
    public final TrustManager[] f97055d;

    /* renamed from: e */
    public C25477s f97056e;

    /* renamed from: f */
    public HttpURLConnection f97057f;

    /* renamed from: g */
    public InputStream f97058g;

    public C25469k(String str, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, C39139d.m159360a(), hostnameVerifier, trustManagerArr);
    }

    @Override // com.danikula.videocache.InterfaceC25476r
    /* renamed from: a */
    public void mo104109a(long j11) throws NoSuchAlgorithmException, KeyManagementException, ProxyCacheException {
        try {
            HttpURLConnection httpURLConnectionM104195g = m104195g(j11, -1);
            this.f97057f = httpURLConnectionM104195g;
            String contentType = httpURLConnectionM104195g.getContentType();
            this.f97058g = new BufferedInputStream(this.f97057f.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f97057f;
            C25477s c25477s = new C25477s(this.f97056e.f97079a, m104196h(httpURLConnection, j11, httpURLConnection.getResponseCode()), contentType);
            this.f97056e = c25477s;
            this.f97052a.mo159357a(c25477s.f97079a, c25477s);
        } catch (IOException e11) {
            throw new ProxyCacheException("Error opening connection for " + this.f97056e.f97079a + " with offset " + j11, e11);
        }
    }

    /* renamed from: d */
    public synchronized String m104192d() throws ProxyCacheException {
        try {
            if (TextUtils.isEmpty(this.f97056e.f97081c)) {
                m104190b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f97056e.f97081c;
    }

    @Override // com.danikula.videocache.InterfaceC25476r
    public synchronized long length() throws ProxyCacheException {
        try {
            if (this.f97056e.f97080b == -2147483648L) {
                m104190b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f97056e.f97080b;
    }

    public C25469k(String str, InterfaceC39138c interfaceC39138c, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, interfaceC39138c, new C38837a(), hostnameVerifier, trustManagerArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m104190b() throws Throwable {
        HttpURLConnection httpURLConnectionM104195g;
        InputStream inputStream = null;
        try {
            httpURLConnectionM104195g = m104195g(0L, 10000);
            try {
                try {
                    long jM104191c = m104191c(httpURLConnectionM104195g);
                    String contentType = httpURLConnectionM104195g.getContentType();
                    inputStream = httpURLConnectionM104195g.getInputStream();
                    C25477s c25477s = new C25477s(this.f97056e.f97079a, jM104191c, contentType);
                    this.f97056e = c25477s;
                    this.f97052a.mo159357a(c25477s.f97079a, c25477s);
                    C25474p.m104226c(inputStream);
                    httpURLConnectionM104195g.disconnect();
                } catch (IOException e11) {
                    e = e11;
                    C25466h.m104142e("Error fetching info from " + this.f97056e.f97079a, e);
                    C25474p.m104226c(inputStream);
                    if (httpURLConnectionM104195g != null) {
                        httpURLConnectionM104195g.disconnect();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                C25474p.m104226c(inputStream);
                if (httpURLConnectionM104195g != null) {
                    httpURLConnectionM104195g.disconnect();
                }
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
            httpURLConnectionM104195g = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnectionM104195g = null;
            C25474p.m104226c(inputStream);
            if (httpURLConnectionM104195g != null) {
            }
            throw th;
        }
    }

    /* renamed from: c */
    public final long m104191c(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    @Override // com.danikula.videocache.InterfaceC25476r
    public void close() throws ProxyCacheException {
        HttpURLConnection httpURLConnection = this.f97057f;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e11) {
                C25466h.m104142e("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e11);
            } catch (IllegalArgumentException e12) {
                e = e12;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me https://github.com/danikula or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e13) {
                e = e13;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me https://github.com/danikula or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    /* renamed from: e */
    public String m104193e() {
        return this.f97056e.f97079a;
    }

    /* renamed from: f */
    public final void m104194f(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> mapMo158618a = this.f97053b.mo158618a(str);
        if (mapMo158618a == null) {
            return;
        }
        C25466h.m104141d("****** injectCustomHeaders ****** :" + mapMo158618a.size());
        for (Map.Entry<String, String> entry : mapMo158618a.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: g */
    public final HttpURLConnection m104195g(long j11, int i11) throws NoSuchAlgorithmException, IOException, KeyManagementException, ProxyCacheException {
        HttpURLConnection httpURLConnection;
        boolean z11;
        String headerField = this.f97056e.f97079a;
        int i12 = 0;
        do {
            if (!headerField.startsWith("https") || this.f97054c == null || this.f97055d == null) {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(headerField).openConnection());
            } else {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(headerField).openConnection());
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f97054c);
                try {
                    SSLContext sSLContext = SSLContext.getInstance("SSL");
                    sSLContext.init(null, this.f97055d, new SecureRandom());
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f97054c);
                } catch (KeyManagementException | NoSuchAlgorithmException e11) {
                    e11.printStackTrace();
                }
            }
            m104194f(httpURLConnection, headerField);
            if (j11 > 0) {
                if (j11 > 2147483647L) {
                    String strValueOf = String.valueOf(j11);
                    httpURLConnection.setRequestProperty("Range", "bytes=" + (strValueOf.contains(C3734b.f7400h) ? Long.valueOf(strValueOf.substring(0, strValueOf.indexOf(C3734b.f7400h))).longValue() : j11) + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                } else {
                    httpURLConnection.setRequestProperty("Range", "bytes=" + ((int) j11) + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
            }
            if (i11 > 0) {
                httpURLConnection.setConnectTimeout(i11);
                httpURLConnection.setReadTimeout(i11);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z11 = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z11) {
                headerField = httpURLConnection.getHeaderField("Location");
                i12++;
                httpURLConnection.disconnect();
            }
            if (i12 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i12);
            }
        } while (z11);
        return httpURLConnection;
    }

    @Override // com.danikula.videocache.InterfaceC25476r
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.f97058g;
        if (inputStream == null) {
            throw new ProxyCacheException("Error reading data from " + this.f97056e.f97079a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e11) {
            throw new InterruptedProxyCacheException("Reading source " + this.f97056e.f97079a + " is interrupted", e11);
        } catch (IOException e12) {
            throw new ProxyCacheException("Error reading data from " + this.f97056e.f97079a, e12);
        }
    }

    @NonNull
    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f97056e + C37850f.f139769d;
    }

    public C25469k(String str, InterfaceC39138c interfaceC39138c, InterfaceC38838b interfaceC38838b, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f97052a = (InterfaceC39138c) C25472n.m104208d(interfaceC39138c);
        this.f97053b = (InterfaceC38838b) C25472n.m104208d(interfaceC38838b);
        this.f97054c = hostnameVerifier;
        this.f97055d = trustManagerArr;
        C25477s c25477s = interfaceC39138c.get(str);
        this.f97056e = c25477s == null ? new C25477s(str, -2147483648L, C25474p.m104230g(str)) : c25477s;
    }

    /* renamed from: h */
    public final long m104196h(HttpURLConnection httpURLConnection, long j11, int i11) throws IOException {
        long jM104191c = m104191c(httpURLConnection);
        if (i11 == 200) {
            return jM104191c;
        }
        if (i11 == 206) {
            return jM104191c + j11;
        }
        return this.f97056e.f97080b;
    }

    public C25469k(C25469k c25469k) {
        this.f97056e = c25469k.f97056e;
        this.f97052a = c25469k.f97052a;
        this.f97053b = c25469k.f97053b;
        this.f97055d = c25469k.f97055d;
        this.f97054c = c25469k.f97054c;
    }
}
