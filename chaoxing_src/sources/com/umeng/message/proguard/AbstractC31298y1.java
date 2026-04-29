package com.umeng.message.proguard;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HttpDns;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.message.common.UPLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31298y1 {
    /* renamed from: a */
    public static JSONObject m126895a(JSONObject jSONObject, String str, String str2, boolean z11) {
        char c11;
        char c12;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        URL url = new URL(str);
        try {
            c12 = 6;
            try {
                c11 = 5;
                try {
                    JSONObject jSONObject2 = new JSONObject(m126893a(jSONObject.toString(), (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection()), str2));
                    if (UPLog.isEnable() && z11) {
                        UPLog.m126627i("Net", "req:", url, "\n", jSONObject, "\nresp:\n", jSONObject2, "\nconsume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    }
                    return jSONObject2;
                } catch (Throwable th2) {
                    th = th2;
                    if (UPLog.isEnable() && z11) {
                        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        Object[] objArr = new Object[8];
                        objArr[0] = "req:";
                        objArr[1] = url;
                        objArr[2] = "\n";
                        objArr[3] = jSONObject;
                        objArr[4] = "\nresp:\n";
                        objArr[c11] = null;
                        objArr[c12] = "\nconsume:";
                        objArr[7] = lValueOf;
                        UPLog.m126627i("Net", objArr);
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

    /* renamed from: b */
    public static void m126897b(JSONObject jSONObject, String str, String str2) throws Exception {
        InputStream inputStream;
        OutputStream outputStream;
        String string = jSONObject.toString();
        byte[] bytes = str2.getBytes();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        AbstractC31258u5.m126839a(string.getBytes(), byteArrayOutputStream);
        byte[] bArrM126769a = AbstractC31156l2.m126769a(byteArrayOutputStream.toByteArray(), bytes);
        SystemClock.elapsedRealtime();
        HttpURLConnection httpURLConnection = null;
        InputStream errorStream = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            try {
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setReadTimeout(60000);
                httpURLConnection2.setConnectTimeout(60000);
                httpURLConnection2.addRequestProperty("Content-Type", "application/octet-stream");
                httpURLConnection2.addRequestProperty("Connection", "close");
                httpURLConnection2.addRequestProperty("appkey", str2);
                httpURLConnection2.setFixedLengthStreamingMode(bArrM126769a.length);
                httpURLConnection2.setDoOutput(true);
                outputStream = httpURLConnection2.getOutputStream();
                try {
                    outputStream.write(bArrM126769a);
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
                    AbstractC31273v9.m126865a(outputStream);
                    AbstractC31273v9.m126865a(errorStream);
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable unused) {
                    }
                    if (responseCode == 200) {
                        return;
                    }
                    throw new Exception("response code:" + responseCode);
                } catch (Throwable th2) {
                    th = th2;
                    InputStream inputStream2 = errorStream;
                    httpURLConnection = httpURLConnection2;
                    inputStream = inputStream2;
                    AbstractC31273v9.m126865a(outputStream);
                    AbstractC31273v9.m126865a(inputStream);
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
                httpURLConnection = httpURLConnection2;
                inputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            outputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016d A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m126894a(JSONObject jSONObject, String str, String str2) {
        String str3;
        String ipByHostAsync;
        String str4;
        char c11;
        String str5 = "\nconsume:";
        try {
            return m126895a(jSONObject, str, str2, true);
        } catch (UnknownHostException unused) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String host = new URL(str).getHost();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            try {
                HttpDnsService service = HttpDns.getService(AbstractC31313z5.m126914a(), "174658");
                service.setExpiredIPEnabled(true);
                service.setHTTPSRequestEnabled(true);
                ipByHostAsync = null;
                int i11 = 0;
                while (true) {
                    try {
                        ipByHostAsync = service.getIpByHostAsync(host);
                        if (ipByHostAsync != null) {
                            str3 = str5;
                            c11 = 1;
                            break;
                        }
                        Thread.sleep(500L);
                        c11 = 1;
                        int i12 = i11 + 1;
                        str3 = str5;
                        if (i12 >= 5) {
                            break;
                        }
                        i11 = i12;
                        str5 = str3;
                    } catch (Throwable th2) {
                        th = th2;
                        str3 = str5;
                        try {
                            UPLog.m126627i("HttpDns", "host parse error:", th.getMessage());
                            UPLog.m126627i("HttpDns", "host:", host, "ip:", ipByHostAsync, "consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
                            str4 = ipByHostAsync;
                            if (str4 != null) {
                                return null;
                            }
                            URL url = new URL(str.replaceFirst(host, str4));
                            String string = jSONObject.toString();
                            try {
                                HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                                httpURLConnection.setRequestProperty("Host", host);
                                if (httpURLConnection instanceof HttpsURLConnection) {
                                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C31297y0(httpURLConnection));
                                }
                                JSONObject jSONObject2 = new JSONObject(m126893a(string, httpURLConnection, str2));
                                if (UPLog.isEnable()) {
                                    UPLog.m126627i("Net", "req:", url, "\n", jSONObject, "\nresp:\n", jSONObject2, str3, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                                }
                                return jSONObject2;
                            } catch (Throwable th3) {
                                if (UPLog.isEnable()) {
                                    UPLog.m126627i("Net", "req:", url, "\n", jSONObject, "\nresp:\n", null, str3, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                                }
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            UPLog.m126627i("HttpDns", "host:", host, "ip:", ipByHostAsync, "consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
                            throw th4;
                        }
                    }
                }
                Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2);
                Object[] objArr = new Object[6];
                objArr[0] = "host:";
                objArr[c11] = host;
                objArr[2] = "ip:";
                objArr[3] = ipByHostAsync;
                objArr[4] = "consume:";
                objArr[5] = lValueOf;
                UPLog.m126627i("HttpDns", objArr);
            } catch (Throwable th5) {
                th = th5;
                str3 = "\nconsume:";
                ipByHostAsync = null;
            }
            str4 = ipByHostAsync;
            if (str4 != null) {
            }
        }
    }

    /* renamed from: a */
    public static String m126893a(String str, HttpURLConnection httpURLConnection, String str2) throws Throwable {
        OutputStream outputStream;
        InputStream errorStream;
        byte[] bytes = str2.getBytes();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        AbstractC31258u5.m126839a(str.getBytes(), byteArrayOutputStream);
        byte[] bArrM126769a = AbstractC31156l2.m126769a(byteArrayOutputStream.toByteArray(), bytes);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.addRequestProperty("Content-Type", "application/octet-stream");
        httpURLConnection.addRequestProperty("Content-Encoding", "xgzip");
        httpURLConnection.addRequestProperty("Connection", "close");
        httpURLConnection.addRequestProperty("appkey", str2);
        httpURLConnection.setFixedLengthStreamingMode(bArrM126769a.length);
        httpURLConnection.setDoOutput(true);
        try {
            outputStream = httpURLConnection.getOutputStream();
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
        try {
            outputStream.write(bArrM126769a);
            AbstractC31273v9.m126865a(outputStream);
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
                        AbstractC31273v9.m126865a(errorStream);
                    }
                }
            }
            try {
                httpURLConnection.disconnect();
            } catch (Throwable unused) {
            }
            if (responseCode == 200 && TextUtils.equals("xgzip", httpURLConnection.getHeaderField("Content-Encoding"))) {
                byte[] bArrM126769a2 = AbstractC31156l2.m126769a(byteArrayOutputStream.toByteArray(), bytes);
                byteArrayOutputStream.reset();
                AbstractC31258u5.m126840b(bArrM126769a2, byteArrayOutputStream);
            }
            String string = byteArrayOutputStream.toString();
            if (responseCode == 200) {
                return string;
            }
            throw new IOException("code:" + responseCode + "msg:" + string);
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m126896a(JSONObject jSONObject, String str, File file) throws Exception {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        InputStream errorStream;
        String string = jSONObject.toString();
        byte[] bytes = str.getBytes();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        AbstractC31258u5.m126839a(string.getBytes(), byteArrayOutputStream);
        byte[] bArrM126769a = AbstractC31156l2.m126769a(byteArrayOutputStream.toByteArray(), bytes);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        byte[] bytes2 = C33144d.f127409i.getBytes();
        byte[] bytes3 = "\r\n".getBytes();
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) NBSInstrumentation.openConnection(new URL("https://offmsg.umeng.com/log/upload").openConnection());
            try {
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setReadTimeout(60000);
                httpURLConnection2.setConnectTimeout(60000);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.addRequestProperty("Content-Type", "multipart/form-data;boundary=----WebKitFormBoundary7MA4YWxkTrZu0gW");
                httpURLConnection2.addRequestProperty("appkey", str);
                httpURLConnection2.addRequestProperty("Connection", "close");
                httpURLConnection2.setDoOutput(true);
                outputStream = httpURLConnection2.getOutputStream();
                try {
                    outputStream.write(bytes2);
                    outputStream.write("----WebKitFormBoundary7MA4YWxkTrZu0gW".getBytes());
                    outputStream.write(bytes3);
                    outputStream.write("Content-Disposition: form-data; name=\"msg\"".getBytes());
                    outputStream.write(bytes3);
                    outputStream.write(bytes3);
                    outputStream.write(C30997a5.m126643a(bArrM126769a));
                    outputStream.write(bytes3);
                    outputStream.write(bytes2);
                    outputStream.write("----WebKitFormBoundary7MA4YWxkTrZu0gW".getBytes());
                    outputStream.write(bytes3);
                    outputStream.write(("Content-Disposition: form-data; name=\"file\"; filename=\"" + file.getName() + "\"").getBytes());
                    outputStream.write(bytes3);
                    outputStream.write("Content-Type: application/octet-stream".getBytes());
                    outputStream.write(bytes3);
                    outputStream.write(bytes3);
                    FileInputStream fileInputStream = new FileInputStream(file);
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 == -1) {
                            break;
                        } else {
                            outputStream.write(bArr, 0, i11);
                        }
                    }
                    fileInputStream.close();
                    outputStream.write(bytes3);
                    outputStream.write(bytes2);
                    outputStream.write("----WebKitFormBoundary7MA4YWxkTrZu0gW".getBytes());
                    outputStream.write(bytes2);
                    outputStream.write(bytes3);
                    int responseCode = httpURLConnection2.getResponseCode();
                    if (responseCode < 400) {
                        errorStream = httpURLConnection2.getInputStream();
                    } else {
                        errorStream = httpURLConnection2.getErrorStream();
                    }
                    InputStream inputStream2 = errorStream;
                    try {
                        byteArrayOutputStream.reset();
                        if (inputStream2 != null) {
                            while (true) {
                                int i12 = inputStream2.read(bArr);
                                if (i12 == -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream.write(bArr, 0, i12);
                                }
                            }
                        }
                        AbstractC31273v9.m126865a(outputStream);
                        AbstractC31273v9.m126865a(inputStream2);
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Throwable unused) {
                        }
                        if (responseCode == 200 && TextUtils.equals("xgzip", httpURLConnection2.getHeaderField("Content-Encoding"))) {
                            byte[] bArrM126769a2 = AbstractC31156l2.m126769a(byteArrayOutputStream.toByteArray(), bytes);
                            byteArrayOutputStream.reset();
                            AbstractC31258u5.m126840b(bArrM126769a2, byteArrayOutputStream);
                        }
                        String string2 = byteArrayOutputStream.toString();
                        if (UPLog.isEnable()) {
                            UPLog.m126627i("Net", "req:", "https://offmsg.umeng.com/log/upload", "\n", string, "\nresp:\n", string2, "\nconsume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        }
                        if (responseCode == 200) {
                            new JSONObject(string2);
                        } else {
                            throw new Exception("response code:" + responseCode);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStream2;
                        httpURLConnection = httpURLConnection2;
                        AbstractC31273v9.m126865a(outputStream);
                        AbstractC31273v9.m126865a(inputStream);
                        if (httpURLConnection != null) {
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    inputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = httpURLConnection2;
                inputStream = null;
                outputStream = null;
                AbstractC31273v9.m126865a(outputStream);
                AbstractC31273v9.m126865a(inputStream);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            httpURLConnection = null;
        }
    }
}
