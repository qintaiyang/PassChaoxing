package com.meizu.p335c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.meizu.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28881b {

    /* renamed from: a */
    private static final String f108739a = "b";

    /* renamed from: b */
    private static final Object f108740b = new Object();

    /* renamed from: c */
    private static C28881b f108741c;

    /* renamed from: a */
    public static C28881b m115463a(Context context) {
        if (f108741c == null) {
            synchronized (f108740b) {
                try {
                    if (f108741c == null) {
                        f108741c = new C28881b(context);
                    }
                } finally {
                }
            }
        }
        return f108741c;
    }

    /* renamed from: b */
    public C28882c m115470b(String str, Map<String, String> map, String str2) {
        try {
            return m115464a(str, m115465a(map), str2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a A[EXC_TOP_SPLITTER, PHI: r0 r1
  0x011a: PHI (r0v3 com.meizu.c.c) = (r0v7 com.meizu.c.c), (r0v5 com.meizu.c.c) binds: [B:46:0x0139, B:42:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x011a: PHI (r1v5 java.io.InputStream) = (r1v4 java.io.InputStream), (r1v8 java.io.InputStream) binds: [B:46:0x0139, B:42:0x0118] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C28882c m115464a(String str, Map<String, String> map, String str2) throws Exception {
        InputStream inputStream;
        byte[] bArrM115468a;
        InputStream inputStream2 = null;
        c28882c = null;
        C28882c c28882c = null;
        if (str2 != null) {
            byte[] bArrM115459a = C28880a.m115457e().m115459a(str2.getBytes());
            String str3 = bArrM115459a != null ? new String(Base64.encode(bArrM115459a, 2)) : null;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(PushConstants.URL_UPLOAD_DATA).openConnection());
                httpURLConnection.setRequestMethod(str);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setRequestProperty("Connection", "keep-alive");
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                if (map != null && map.size() > 0) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                try {
                    if (str3 != null) {
                        try {
                            m115466a(httpURLConnection, str3.getBytes());
                        } catch (Exception e11) {
                            e = e11;
                            inputStream = null;
                            DebugLogger.m115483e(f108739a, "realStringPartRequest error " + e.getMessage());
                            if (inputStream != null) {
                            }
                            httpURLConnection.disconnect();
                            return c28882c;
                        } catch (Throwable th2) {
                            th = th2;
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (IOException unused) {
                                }
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    String str4 = f108739a;
                    DebugLogger.m115482d(str4, "code = " + responseCode);
                    m115469b(httpURLConnection);
                    m115467a(httpURLConnection);
                    inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        try {
                            bArrM115468a = m115468a(inputStream);
                            if (bArrM115468a != null) {
                                String str5 = new String(bArrM115468a);
                                DebugLogger.m115482d(str4, "body = " + str5);
                                try {
                                    new JSONObject(str5).getInt("code");
                                } catch (JSONException e12) {
                                    e12.printStackTrace();
                                }
                            }
                        } catch (Exception e13) {
                            e = e13;
                            DebugLogger.m115483e(f108739a, "realStringPartRequest error " + e.getMessage());
                            if (inputStream != null) {
                            }
                            httpURLConnection.disconnect();
                            return c28882c;
                        }
                    } else {
                        bArrM115468a = null;
                    }
                    c28882c = bArrM115468a != null ? new C28882c(responseCode, new String(bArrM115468a)) : new C28882c(responseCode, null);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    httpURLConnection.disconnect();
                    return c28882c;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream2 = str3;
                }
            } catch (MalformedURLException e14) {
                e14.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m115469b(URLConnection uRLConnection) {
        try {
            String headerField = uRLConnection.getHeaderField("X-S-Key");
            DebugLogger.m115482d(f108739a, "get x_s_key = " + headerField);
            if (TextUtils.isEmpty(headerField)) {
                return;
            }
            C28880a.m115457e().m115460c(headerField);
        } catch (NullPointerException unused) {
        }
    }

    private C28881b(Context context) {
        try {
            System.setProperty("sun.net.http.allowRestrictedHeaders", C40111a.f146200j);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C28880a.m115450a(context);
    }

    /* renamed from: a */
    private Map<String, String> m115465a(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>(2);
        }
        byte[] bArrM115462g = C28880a.m115457e().m115462g();
        if (bArrM115462g != null && bArrM115462g.length > 0) {
            String str = new String(bArrM115462g);
            DebugLogger.m115482d(f108739a, "attach x_s_key: " + str);
            map.put("X-S-Key", str);
            return map;
        }
        byte[] bArrM115461f = C28880a.m115457e().m115461f();
        if (bArrM115461f != null && bArrM115461f.length > 0) {
            String str2 = new String(C28880a.m115457e().m115461f());
            DebugLogger.m115482d(f108739a, "attach x_a_key: " + str2);
            map.put("X-A-Key", str2);
        }
        return map;
    }

    /* renamed from: a */
    private void m115466a(HttpURLConnection httpURLConnection, byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        try {
            gZIPOutputStream = new GZIPOutputStream(httpURLConnection.getOutputStream());
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.flush();
                try {
                    gZIPOutputStream.close();
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (gZIPOutputStream != null) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
        }
    }

    /* renamed from: a */
    private void m115467a(URLConnection uRLConnection) {
        try {
            String headerField = uRLConnection.getHeaderField("Key-Timeout");
            DebugLogger.m115482d(f108739a, "get keyTimeout = " + headerField);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: a */
    private byte[] m115468a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int i11 = inputStream.read();
                if (i11 == -1) {
                    break;
                }
                byteArrayOutputStream.write(i11);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused2) {
        }
        return byteArray;
    }
}
