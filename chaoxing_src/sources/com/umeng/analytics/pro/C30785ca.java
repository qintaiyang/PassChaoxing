package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.analytics.pro.ca */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30785ca {

    /* renamed from: a */
    private static final String f118145a = "HttpClient";

    /* renamed from: f */
    private static HostnameVerifier f118146f;

    /* renamed from: b */
    private String f118147b;

    /* renamed from: c */
    private a f118148c;

    /* renamed from: d */
    private Map<String, String> f118149d;

    /* renamed from: e */
    private InterfaceC30786cb f118150e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.ca$a */
    public enum a {
        POST,
        GET
    }

    /* renamed from: a */
    private static HostnameVerifier m125397a() {
        if (f118146f == null) {
            f118146f = new HostnameVerifier() { // from class: com.umeng.analytics.pro.ca.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    if (!TextUtils.isEmpty(str) && C30782by.f118122a.equalsIgnoreCase(str)) {
                        return true;
                    }
                    return false;
                }
            };
        }
        return f118146f;
    }

    public C30785ca(String str, a aVar, Map<String, String> map, InterfaceC30786cb interfaceC30786cb) {
        this.f118147b = str;
        this.f118148c = aVar;
        this.f118149d = map;
        this.f118150e = interfaceC30786cb;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e4 A[PHI: r1
  0x00e4: PHI (r1v12 javax.net.ssl.HttpsURLConnection) = 
  (r1v6 javax.net.ssl.HttpsURLConnection)
  (r1v7 javax.net.ssl.HttpsURLConnection)
  (r1v8 javax.net.ssl.HttpsURLConnection)
  (r1v9 javax.net.ssl.HttpsURLConnection)
  (r1v10 javax.net.ssl.HttpsURLConnection)
  (r1v11 javax.net.ssl.HttpsURLConnection)
  (r1v16 javax.net.ssl.HttpsURLConnection)
 binds: [B:52:0x00fa, B:54:0x00fd, B:56:0x0100, B:58:0x0103, B:60:0x0106, B:62:0x0109, B:28:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m125398a(int i11, String str) {
        HttpsURLConnection httpsURLConnection;
        try {
            httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(new URL(this.f118147b).openConnection());
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, new SecureRandom());
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection.setHostnameVerifier(m125397a());
                Map<String, String> map = this.f118149d;
                if (map != null && !map.isEmpty()) {
                    for (String str2 : this.f118149d.keySet()) {
                        if (!TextUtils.isEmpty(str2)) {
                            httpsURLConnection.setRequestProperty(str2, this.f118149d.get(str2));
                        }
                    }
                }
                httpsURLConnection.setConnectTimeout(i11);
                httpsURLConnection.setReadTimeout(i11);
                if (this.f118148c == a.POST) {
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setDefaultUseCaches(false);
                    if (!TextUtils.isEmpty(str)) {
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream());
                        outputStreamWriter.write(str);
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                    }
                    httpsURLConnection.connect();
                } else {
                    httpsURLConnection.setRequestMethod("GET");
                }
                if (httpsURLConnection.getResponseCode() == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                    String str3 = "";
                    if (streamToByteArray != null) {
                        try {
                            if (streamToByteArray.length > 1) {
                                str3 = new String(streamToByteArray);
                            }
                        } catch (Throwable th2) {
                            HelperUtils.safeClose(inputStream);
                            throw th2;
                        }
                    }
                    InterfaceC30786cb interfaceC30786cb = this.f118150e;
                    if (interfaceC30786cb != null) {
                        interfaceC30786cb.mo125400a(str3);
                    }
                    HelperUtils.safeClose(inputStream);
                    httpsURLConnection.disconnect();
                    return str3;
                }
            } catch (MalformedURLException unused) {
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                }
                return null;
            } catch (SocketTimeoutException unused2) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (UnknownHostException unused3) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (SSLHandshakeException unused4) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (IOException unused5) {
                if (httpsURLConnection != null) {
                }
                return null;
            } catch (Throwable unused6) {
                if (httpsURLConnection != null) {
                }
                return null;
            }
        } catch (MalformedURLException unused7) {
            httpsURLConnection = null;
        } catch (SocketTimeoutException unused8) {
            httpsURLConnection = null;
        } catch (UnknownHostException unused9) {
            httpsURLConnection = null;
        } catch (SSLHandshakeException unused10) {
            httpsURLConnection = null;
        } catch (IOException unused11) {
            httpsURLConnection = null;
        } catch (Throwable unused12) {
            httpsURLConnection = null;
        }
        httpsURLConnection.disconnect();
        return null;
    }
}
