package com.huawei.hms.framework.network.grs.p311g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p309e.C27371c;
import com.huawei.hms.framework.network.grs.p314h.p315f.C27395a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.HttpHeaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.framework.network.grs.g.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CallableC27382f extends C27377a implements Callable<C27380d> {

    /* renamed from: i */
    private static final String f103132i = "f";
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x004c: MOVE (r6 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:15:0x004c */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27380d call() throws Throwable {
        HttpsURLConnection httpsURLConnectionM110075a;
        long j11;
        HttpURLConnection httpURLConnection;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = f103132i;
        Logger.m109878i(str, "Post call execute");
        long jCurrentTimeMillis2 = 0;
        HttpURLConnection httpURLConnection2 = null;
        InputStream inputStream = null;
        byte[] bArr = null;
        try {
            try {
                try {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                        httpsURLConnectionM110075a = C27395a.m110075a(m109982c(), m109980a(), m109984e());
                        try {
                        } catch (IOException e11) {
                            e = e11;
                            j11 = jCurrentTimeMillis2;
                            jCurrentTimeMillis2 = jElapsedRealtime;
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            Logger.m109883w(f103132i, "RequestCallableV2 run task catch IOException", e);
                            this.f103091a = new C27380d(e, jElapsedRealtime2 - jCurrentTimeMillis2);
                            if (httpsURLConnectionM110075a != null) {
                                try {
                                    httpsURLConnectionM110075a.disconnect();
                                } catch (RuntimeException unused) {
                                    jCurrentTimeMillis2 = j11;
                                    Logger.m109882w(f103132i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
                                    long j12 = jCurrentTimeMillis;
                                    this.f103091a.m110018b(m109982c());
                                    this.f103091a.m110013a(m109983d());
                                    this.f103091a.m110017b(jCurrentTimeMillis2);
                                    this.f103091a.m110014a(j12);
                                    if (m109981b() != null) {
                                    }
                                    C27380d c27380d = this.f103091a;
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return c27380d;
                                } catch (Throwable unused2) {
                                    jCurrentTimeMillis2 = j11;
                                    Logger.m109882w(f103132i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
                                    long j122 = jCurrentTimeMillis;
                                    this.f103091a.m110018b(m109982c());
                                    this.f103091a.m110013a(m109983d());
                                    this.f103091a.m110017b(jCurrentTimeMillis2);
                                    this.f103091a.m110014a(j122);
                                    if (m109981b() != null) {
                                    }
                                    C27380d c27380d2 = this.f103091a;
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return c27380d2;
                                }
                            }
                            jCurrentTimeMillis2 = j11;
                            long j1222 = jCurrentTimeMillis;
                            this.f103091a.m110018b(m109982c());
                            this.f103091a.m110013a(m109983d());
                            this.f103091a.m110017b(jCurrentTimeMillis2);
                            this.f103091a.m110014a(j1222);
                            if (m109981b() != null) {
                            }
                            C27380d c27380d22 = this.f103091a;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return c27380d22;
                        }
                    } catch (IOException e12) {
                        e = e12;
                        httpsURLConnectionM110075a = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (RuntimeException unused3) {
                            Logger.m109882w(f103132i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
                        } catch (Throwable unused4) {
                            Logger.m109882w(f103132i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th;
                }
            } catch (IOException e13) {
                e = e13;
                httpsURLConnectionM110075a = null;
                j11 = 0;
            }
            if (httpsURLConnectionM110075a == null) {
                Logger.m109882w(str, "create HttpsURLConnection instance by url return null.");
                if (httpsURLConnectionM110075a != null) {
                    try {
                        httpsURLConnectionM110075a.disconnect();
                    } catch (RuntimeException unused5) {
                        Logger.m109882w(f103132i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
                    } catch (Throwable unused6) {
                        Logger.m109882w(f103132i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            httpsURLConnectionM110075a.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            httpsURLConnectionM110075a.setRequestProperty("Connection", "close");
            httpsURLConnectionM110075a.setRequestMethod("POST");
            httpsURLConnectionM110075a.setDoOutput(true);
            httpsURLConnectionM110075a.setDoInput(true);
            String strM109995a = m109981b() != null ? m109981b().m109995a() : "";
            if (TextUtils.isEmpty(strM109995a)) {
                strM109995a = "&";
            }
            httpsURLConnectionM110075a.setRequestProperty(HttpHeaders.IF_NONE_MATCH, strM109995a);
            httpsURLConnectionM110075a.connect();
            C27395a.m110076a(httpsURLConnectionM110075a, m109985f().m109946a("services", ""));
            int responseCode = httpsURLConnectionM110075a.getResponseCode();
            Logger.m109878i(str, "httpsURLConnection result code:" + responseCode);
            if (responseCode == 200) {
                try {
                    inputStream = httpsURLConnectionM110075a.getInputStream();
                    byte[] byteArray = IoUtils.toByteArray(inputStream);
                    IoUtils.closeSecure(inputStream);
                    bArr = byteArray;
                } catch (Throwable th3) {
                    IoUtils.closeSecure(inputStream);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th3;
                }
            }
            Map<String, List<String>> headerFields = httpsURLConnectionM110075a.getHeaderFields();
            httpsURLConnectionM110075a.disconnect();
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            jCurrentTimeMillis = System.currentTimeMillis();
            if (bArr == null) {
                bArr = new byte[0];
            }
            this.f103091a = new C27380d(responseCode, headerFields, bArr, jElapsedRealtime3 - jElapsedRealtime);
            try {
                httpsURLConnectionM110075a.disconnect();
            } catch (RuntimeException unused7) {
                Logger.m109882w(f103132i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
                long j12222 = jCurrentTimeMillis;
                this.f103091a.m110018b(m109982c());
                this.f103091a.m110013a(m109983d());
                this.f103091a.m110017b(jCurrentTimeMillis2);
                this.f103091a.m110014a(j12222);
                if (m109981b() != null) {
                }
                C27380d c27380d222 = this.f103091a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return c27380d222;
            } catch (Throwable unused8) {
                Logger.m109882w(f103132i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
                long j122222 = jCurrentTimeMillis;
                this.f103091a.m110018b(m109982c());
                this.f103091a.m110013a(m109983d());
                this.f103091a.m110017b(jCurrentTimeMillis2);
                this.f103091a.m110014a(j122222);
                if (m109981b() != null) {
                }
                C27380d c27380d2222 = this.f103091a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return c27380d2222;
            }
            long j1222222 = jCurrentTimeMillis;
            this.f103091a.m110018b(m109982c());
            this.f103091a.m110013a(m109983d());
            this.f103091a.m110017b(jCurrentTimeMillis2);
            this.f103091a.m110014a(j1222222);
            if (m109981b() != null) {
                m109981b().m109996a(this.f103091a);
            }
            C27380d c27380d22222 = this.f103091a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c27380d22222;
        } catch (Throwable th4) {
            th = th4;
            if (httpURLConnection2 != null) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th;
        }
    }

    public CallableC27382f(String str, int i11, C27379c c27379c, Context context, String str2, GrsBaseInfo grsBaseInfo, C27371c c27371c) {
        super(str, i11, c27379c, context, str2, grsBaseInfo, c27371c);
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ C27380d call() throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        C27380d c27380dCall = call();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c27380dCall;
    }
}
