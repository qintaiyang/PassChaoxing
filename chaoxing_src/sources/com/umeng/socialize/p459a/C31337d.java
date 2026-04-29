package com.umeng.socialize.p459a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.socialize.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31337d {

    /* renamed from: a */
    private static final String f120543a = "NetClient";

    /* renamed from: a */
    public static JSONObject m126978a(JSONObject jSONObject, String str, String str2, boolean z11) throws Exception {
        char c11;
        char c12;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        URL url = new URL(str);
        try {
            c12 = 6;
            try {
                c11 = 5;
                try {
                    JSONObject jSONObject2 = new JSONObject(m126977a(jSONObject.toString(), (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection()), str2));
                    if (C31348o.m127035a() && z11) {
                        C31348o.m127033a(f120543a, "req: ", url, "\n", jSONObject, "\nresp:\n", jSONObject2, "\nconsume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    }
                    return jSONObject2;
                } catch (Throwable th2) {
                    th = th2;
                    if (C31348o.m127035a() && z11) {
                        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        Object[] objArr = new Object[8];
                        objArr[0] = "req: ";
                        objArr[1] = url;
                        objArr[2] = "\n";
                        objArr[3] = jSONObject;
                        objArr[4] = "\nresp:\n";
                        objArr[c11] = null;
                        objArr[c12] = "\nconsume:";
                        objArr[7] = lValueOf;
                        C31348o.m127033a(f120543a, objArr);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                c11 = 5;
            }
        } catch (Throwable th4) {
            th = th4;
            c11 = 5;
            c12 = 6;
        }
    }

    /* renamed from: a */
    private static String m126977a(String str, HttpURLConnection httpURLConnection, String str2) throws Exception {
        OutputStream outputStream;
        InputStream errorStream;
        byte[] bytes = str2.getBytes();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C31347n.m127027a(str.getBytes(), byteArrayOutputStream);
        byte[] bArrM127010a = C31344k.m127010a(byteArrayOutputStream.toByteArray(), bytes);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.addRequestProperty("Content-Type", "application/octet-stream");
        httpURLConnection.addRequestProperty("Content-Encoding", "xgzip");
        httpURLConnection.addRequestProperty("appkey", str2);
        httpURLConnection.setFixedLengthStreamingMode(bArrM127010a.length);
        httpURLConnection.setDoOutput(true);
        try {
            outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArrM127010a);
                C31336c.m126972a(outputStream);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 400) {
                    errorStream = httpURLConnection.getInputStream();
                } else {
                    errorStream = httpURLConnection.getErrorStream();
                }
                byteArrayOutputStream.reset();
                if (errorStream != null) {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        try {
                            int i11 = errorStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i11);
                        } finally {
                            C31336c.m126972a(errorStream);
                        }
                    }
                }
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused) {
                }
                if (responseCode == 200 && TextUtils.equals("xgzip", httpURLConnection.getHeaderField("Content-Encoding"))) {
                    byte[] bArrM127010a2 = C31344k.m127010a(byteArrayOutputStream.toByteArray(), bytes);
                    byteArrayOutputStream.reset();
                    C31347n.m127028b(bArrM127010a2, byteArrayOutputStream);
                }
                String string = byteArrayOutputStream.toString();
                if (responseCode == 200) {
                    return string;
                }
                throw new IOException("code:" + responseCode + " msg:" + string);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m126979a(JSONObject jSONObject, String str, String str2) throws Exception {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        OutputStream outputStream;
        String string = jSONObject.toString();
        byte[] bytes = str2.getBytes();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C31347n.m127027a(string.getBytes(), byteArrayOutputStream);
        byte[] bArrM127010a = C31344k.m127010a(byteArrayOutputStream.toByteArray(), bytes);
        SystemClock.elapsedRealtime();
        InputStream errorStream = null;
        try {
            httpURLConnection2 = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            try {
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setReadTimeout(60000);
                httpURLConnection2.setConnectTimeout(60000);
                httpURLConnection2.addRequestProperty("Content-Type", "application/octet-stream");
                httpURLConnection2.addRequestProperty("appkey", str2);
                httpURLConnection2.setFixedLengthStreamingMode(bArrM127010a.length);
                httpURLConnection2.setDoOutput(true);
                outputStream = httpURLConnection2.getOutputStream();
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnection2;
                inputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            httpURLConnection = null;
        }
        try {
            outputStream.write(bArrM127010a);
            int responseCode = httpURLConnection2.getResponseCode();
            if (responseCode < 400) {
                errorStream = httpURLConnection2.getInputStream();
            } else {
                errorStream = httpURLConnection2.getErrorStream();
            }
            byteArrayOutputStream.reset();
            if (errorStream != null) {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = errorStream.read(bArr);
                    if (i11 == -1) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i11);
                    }
                }
            }
            C31336c.m126972a(outputStream);
            C31336c.m126972a(errorStream);
            try {
                httpURLConnection2.disconnect();
            } catch (Throwable unused) {
            }
            if (responseCode == 200) {
                return;
            }
            throw new Exception("response code " + responseCode);
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = httpURLConnection2;
            inputStream = errorStream;
            errorStream = outputStream;
            C31336c.m126972a(errorStream);
            C31336c.m126972a(inputStream);
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }
}
