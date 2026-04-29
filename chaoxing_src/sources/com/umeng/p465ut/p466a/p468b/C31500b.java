package com.umeng.p465ut.p466a.p468b;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.p465ut.p466a.C31496a;
import com.umeng.p465ut.p466a.p469c.C31507b;
import com.umeng.p465ut.p466a.p469c.C31510e;
import com.umeng.p465ut.p470b.p471a.p472a.C31511a;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import javax.net.ssl.HttpsURLConnection;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.ut.a.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31500b {

    /* renamed from: a */
    private static C31502d f120928a;

    /* renamed from: a */
    private static C31503e f120929a;

    static {
        System.setProperty("http.keepAlive", C40111a.f146200j);
        f120929a = null;
        f120928a = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0259 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C31499a m127246a(String str, String str2, boolean z11) throws Throwable {
        DataOutputStream dataOutputStream;
        Throwable th2;
        DataInputStream dataInputStream;
        C31499a c31499a = new C31499a();
        if (!TextUtils.isEmpty(str)) {
            Context contextM127238a = C31496a.m127236a().m127238a();
            String appkey = UMUtils.getAppkey(contextM127238a);
            if (!TextUtils.isEmpty(appkey)) {
                try {
                    URL url = new URL(str);
                    if (!TextUtils.isEmpty(url.getHost())) {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                        if (httpURLConnection instanceof HttpsURLConnection) {
                            if (f120929a == null) {
                                f120929a = new C31503e(url.getHost());
                            }
                            if (f120928a == null) {
                                f120928a = new C31502d(url.getHost());
                            }
                            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f120929a);
                            ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f120928a);
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.setDoInput(true);
                            if (z11) {
                                httpURLConnection.setDoOutput(true);
                                try {
                                    httpURLConnection.setRequestMethod("POST");
                                } catch (ProtocolException e11) {
                                    C31510e.m127264a("", e11, new Object[0]);
                                    return c31499a;
                                }
                            } else {
                                try {
                                    httpURLConnection.setRequestMethod("GET");
                                } catch (ProtocolException e12) {
                                    C31510e.m127264a("", e12, new Object[0]);
                                }
                            }
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.setConnectTimeout(10000);
                            httpURLConnection.setReadTimeout(10000);
                            httpURLConnection.setInstanceFollowRedirects(true);
                            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            httpURLConnection.setRequestProperty("Charset", "UTF-8");
                            StringBuilder sb2 = new StringBuilder();
                            httpURLConnection.setRequestProperty("x-audid-appkey", appkey);
                            sb2.append(appkey);
                            String packageName = contextM127238a.getPackageName();
                            if (!TextUtils.isEmpty(packageName)) {
                                try {
                                    httpURLConnection.setRequestProperty("x-audid-appname", URLEncoder.encode(packageName, "UTF-8"));
                                    sb2.append(packageName);
                                } catch (Exception unused) {
                                }
                            }
                            httpURLConnection.setRequestProperty("x-audid-sdk", "1.0.0");
                            sb2.append("1.0.0");
                            String strM127239a = C31496a.m127236a().m127239a();
                            httpURLConnection.setRequestProperty("x-audid-timestamp", strM127239a);
                            C31510e.m127265a("", "timestamp:" + strM127239a);
                            sb2.append(strM127239a);
                            sb2.append(str2);
                            httpURLConnection.setRequestProperty("signature", C31511a.m127271a(C31507b.m127256c(sb2.toString()).getBytes(), 2));
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            DataOutputStream dataOutputStream2 = null;
                            DataInputStream dataInputStream2 = null;
                            DataInputStream dataInputStream3 = null;
                            try {
                                httpURLConnection.connect();
                                if (str2 == null || str2.length() <= 0) {
                                    dataOutputStream = null;
                                } else {
                                    dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                                    try {
                                        dataOutputStream.writeBytes(str2);
                                        dataOutputStream.flush();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        dataOutputStream2 = dataOutputStream;
                                        try {
                                            C31510e.m127265a("", th);
                                            c31499a.f120927b = System.currentTimeMillis() - jCurrentTimeMillis;
                                            if (dataOutputStream2 != null) {
                                                try {
                                                    dataOutputStream2.close();
                                                } catch (IOException e13) {
                                                    C31510e.m127265a("", e13);
                                                }
                                            }
                                            return c31499a;
                                        } finally {
                                        }
                                    }
                                }
                                if (dataOutputStream != null) {
                                    try {
                                        dataOutputStream.close();
                                    } catch (IOException e14) {
                                        C31510e.m127265a("", e14);
                                    }
                                }
                                try {
                                    c31499a.f120926a = httpURLConnection.getResponseCode();
                                    c31499a.signature = httpURLConnection.getHeaderField("signature");
                                } catch (Exception e15) {
                                    C31510e.m127265a("", e15);
                                }
                                try {
                                    c31499a.timestamp = Long.parseLong(httpURLConnection.getHeaderField("x-audid-timestamp"));
                                    C31510e.m127265a("", "repsonse.timestamp:" + c31499a.timestamp);
                                    long jM127237a = C31496a.m127236a().m127237a();
                                    long j11 = c31499a.timestamp;
                                    if (j11 > 0 && (j11 > jM127237a + 1800000 || j11 < jM127237a - 1800000)) {
                                        C31496a.m127236a().m127240a(c31499a.timestamp);
                                    }
                                } catch (Exception unused2) {
                                }
                                c31499a.f120927b = System.currentTimeMillis() - jCurrentTimeMillis;
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    try {
                                        dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        if (dataInputStream2 != null) {
                                            throw th2;
                                        }
                                        try {
                                            dataInputStream2.close();
                                            throw th2;
                                        } catch (Exception e16) {
                                            C31510e.m127265a("", e16);
                                            throw th2;
                                        }
                                    }
                                    try {
                                        try {
                                            byte[] bArr = new byte[2048];
                                            while (true) {
                                                int i11 = dataInputStream.read(bArr, 0, 2048);
                                                if (i11 != -1) {
                                                    byteArrayOutputStream.write(bArr, 0, i11);
                                                } else {
                                                    try {
                                                        break;
                                                    } catch (Exception e17) {
                                                        C31510e.m127265a("", e17);
                                                    }
                                                }
                                            }
                                            dataInputStream.close();
                                        } catch (IOException e18) {
                                            e = e18;
                                            dataInputStream3 = dataInputStream;
                                            C31510e.m127265a("", e);
                                            try {
                                                dataInputStream = new DataInputStream(httpURLConnection.getErrorStream());
                                            } catch (Exception e19) {
                                                e = e19;
                                            }
                                            try {
                                                byte[] bArr2 = new byte[2048];
                                                while (true) {
                                                    int i12 = dataInputStream.read(bArr2, 0, 2048);
                                                    if (i12 != -1) {
                                                        byteArrayOutputStream.write(bArr2, 0, i12);
                                                    } else {
                                                        try {
                                                            break;
                                                        } catch (Exception e21) {
                                                            C31510e.m127265a("", e21);
                                                        }
                                                    }
                                                }
                                                dataInputStream.close();
                                                if (byteArrayOutputStream.size() > 0) {
                                                }
                                            } catch (Exception e22) {
                                                e = e22;
                                                dataInputStream3 = dataInputStream;
                                                C31510e.m127265a("", e);
                                                if (dataInputStream3 != null) {
                                                    try {
                                                        dataInputStream3.close();
                                                    } catch (Exception e23) {
                                                        C31510e.m127265a("", e23);
                                                    }
                                                }
                                                return c31499a;
                                            }
                                            return c31499a;
                                        }
                                    } catch (Throwable th5) {
                                        th2 = th5;
                                        dataInputStream2 = dataInputStream;
                                        if (dataInputStream2 != null) {
                                        }
                                    }
                                } catch (IOException e24) {
                                    e = e24;
                                }
                                if (byteArrayOutputStream.size() > 0) {
                                    c31499a.data = byteArrayOutputStream.toByteArray();
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        }
                    }
                } catch (MalformedURLException e25) {
                    C31510e.m127264a("", e25, new Object[0]);
                    return c31499a;
                } catch (IOException e26) {
                    C31510e.m127264a("", e26, new Object[0]);
                    return c31499a;
                } catch (Throwable th7) {
                    C31510e.m127264a("", th7, new Object[0]);
                    return c31499a;
                }
            }
        }
        return c31499a;
    }
}
