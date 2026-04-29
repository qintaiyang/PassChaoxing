package com.umeng.socialize.tracker.utils;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.socialize.tracker.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31466b {

    /* renamed from: a */
    private static final String f120873a = "HttpClient";

    /* renamed from: b */
    private String f120874b;

    /* renamed from: c */
    private a f120875c;

    /* renamed from: d */
    private Map<String, String> f120876d;

    /* renamed from: e */
    private HttpRequestListener f120877e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.socialize.tracker.utils.b$a */
    public enum a {
        POST,
        GET
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x01ea: IF  (r1 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:87:0x01ef (LINE:488), block:B:85:0x01ea */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0118 A[PHI: r1
  0x0118: PHI (r1v13 javax.net.ssl.HttpsURLConnection) = 
  (r1v7 javax.net.ssl.HttpsURLConnection)
  (r1v8 javax.net.ssl.HttpsURLConnection)
  (r1v9 javax.net.ssl.HttpsURLConnection)
  (r1v10 javax.net.ssl.HttpsURLConnection)
  (r1v11 javax.net.ssl.HttpsURLConnection)
  (r1v12 javax.net.ssl.HttpsURLConnection)
  (r1v17 javax.net.ssl.HttpsURLConnection)
  (r1v17 javax.net.ssl.HttpsURLConnection)
 binds: [B:64:0x013f, B:69:0x0169, B:74:0x0193, B:79:0x01bd, B:83:0x01e6, B:88:0x01f0, B:44:0x00ed, B:45:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m127184a(int i11, String str) {
        HttpsURLConnection httpsURLConnection;
        HttpURLConnection httpURLConnection;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(new URL(this.f120874b).openConnection());
            } finally {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }
        } catch (MalformedURLException unused) {
            httpsURLConnection = null;
        } catch (SocketTimeoutException e11) {
            e = e11;
            httpsURLConnection = null;
        } catch (UnknownHostException e12) {
            e = e12;
            httpsURLConnection = null;
        } catch (SSLHandshakeException e13) {
            e = e13;
            httpsURLConnection = null;
        } catch (IOException e14) {
            e = e14;
            httpsURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            httpsURLConnection = null;
        }
        try {
            httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, new SecureRandom());
            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            Map<String, String> map = this.f120876d;
            if (map != null && !map.isEmpty()) {
                for (String str2 : this.f120876d.keySet()) {
                    if (!TextUtils.isEmpty(str2)) {
                        httpsURLConnection.setRequestProperty(str2, this.f120876d.get(str2));
                    }
                }
            }
            httpsURLConnection.setConnectTimeout(i11);
            httpsURLConnection.setReadTimeout(i11);
            if (this.f120875c == a.POST) {
                httpsURLConnection.setRequestMethod("POST");
            } else {
                httpsURLConnection.setRequestMethod("GET");
            }
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDefaultUseCaches(false);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream());
            outputStreamWriter.write(str);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            HttpRequestListener httpRequestListener = this.f120877e;
            if (httpRequestListener != null) {
                httpRequestListener.mo127178a();
            }
            httpsURLConnection.connect();
        } catch (MalformedURLException unused2) {
            if (httpsURLConnection != null) {
                httpsURLConnection.disconnect();
            }
            return null;
        } catch (SocketTimeoutException e15) {
            e = e15;
            if (this.f120877e != null) {
                this.f120877e.mo127180a(new Throwable(EnumC31465a.Timeout.m127183a() + e.getMessage()));
            }
            if (httpsURLConnection != null) {
            }
            return null;
        } catch (UnknownHostException e16) {
            e = e16;
            if (this.f120877e != null) {
                this.f120877e.mo127180a(new Throwable(EnumC31465a.UnKnownHostException.m127183a() + e.getMessage()));
            }
            if (httpsURLConnection != null) {
                httpsURLConnection.disconnect();
            }
            return null;
        } catch (SSLHandshakeException e17) {
            e = e17;
            if (this.f120877e != null) {
                this.f120877e.mo127180a(new Throwable(EnumC31465a.SSLException.m127183a() + e.getMessage()));
            }
            if (httpsURLConnection != null) {
                httpsURLConnection.disconnect();
            }
            return null;
        } catch (IOException e18) {
            e = e18;
            if (this.f120877e != null) {
                this.f120877e.mo127180a(new Throwable(EnumC31465a.IOException.m127183a() + e.getMessage()));
            }
            if (httpsURLConnection != null) {
                httpsURLConnection.disconnect();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            HttpRequestListener httpRequestListener2 = this.f120877e;
            if (httpRequestListener2 != null) {
                httpRequestListener2.mo127180a(th);
            }
            if (httpsURLConnection != null) {
                httpsURLConnection.disconnect();
            }
            return null;
        }
        if (httpsURLConnection.getResponseCode() != 200) {
            if (this.f120877e != null) {
                this.f120877e.mo127180a(new Throwable(EnumC31465a.HttpError.m127183a() + "Http Response Code:" + httpsURLConnection.getResponseCode()));
            }
            httpsURLConnection.disconnect();
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream(), "utf-8"));
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            stringBuffer.append(line);
        }
        String string = stringBuffer.toString();
        bufferedReader.close();
        HttpRequestListener httpRequestListener3 = this.f120877e;
        if (httpRequestListener3 != null) {
            httpRequestListener3.mo127179a(string);
        }
        httpsURLConnection.disconnect();
        return string;
    }

    public C31466b(String str, a aVar, Map<String, String> map, HttpRequestListener httpRequestListener) {
        this.f120874b = str;
        this.f120875c = aVar;
        this.f120876d = map;
        this.f120877e = httpRequestListener;
    }
}
