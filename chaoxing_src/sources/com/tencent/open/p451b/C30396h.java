package com.tencent.open.p451b;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.SLog;
import com.tencent.open.p450a.C30385f;
import com.tencent.open.p450a.InterfaceC30386g;
import com.tencent.open.utils.C30419g;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30422j;
import com.tencent.open.utils.C30425m;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.HttpUtils;
import com.umeng.analytics.pro.C30777bt;
import java.io.IOException;
import java.io.Serializable;
import java.net.SocketTimeoutException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30396h {

    /* renamed from: a */
    protected static C30396h f115689a;

    /* renamed from: e */
    protected HandlerThread f115693e;

    /* renamed from: f */
    protected Handler f115694f;

    /* renamed from: b */
    protected Random f115690b = new SecureRandom();

    /* renamed from: d */
    protected List<Serializable> f115692d = Collections.synchronizedList(new ArrayList());

    /* renamed from: c */
    protected List<Serializable> f115691c = Collections.synchronizedList(new ArrayList());

    /* renamed from: g */
    protected Executor f115695g = C30425m.m123264b();

    /* renamed from: h */
    protected Executor f115696h = C30425m.m123264b();

    /* renamed from: a */
    public static synchronized C30396h m123085a() {
        try {
            if (f115689a == null) {
                f115689a = new C30396h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f115689a;
    }

    /* renamed from: c */
    public Map<String, String> m123094c() {
        List<Serializable> listM123084b = C30395g.m123084b("report_via");
        if (listM123084b != null) {
            this.f115692d.addAll(listM123084b);
        }
        SLog.m123114d("openSDK_LOG.ReportManager", "-->prepareViaData, mViaList size: " + this.f115692d.size());
        if (this.f115692d.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Serializable serializable : this.f115692d) {
            JSONObject jSONObject = new JSONObject();
            C30391c c30391c = (C30391c) serializable;
            for (String str : c30391c.f115685a.keySet()) {
                try {
                    String str2 = c30391c.f115685a.get(str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put(str, str2);
                } catch (JSONException e11) {
                    SLog.m123117e("openSDK_LOG.ReportManager", "-->prepareViaData, put bundle to json array exception", e11);
                }
            }
            jSONArray.put(jSONObject);
        }
        SLog.m123122v("openSDK_LOG.ReportManager", "-->prepareViaData, JSONArray array: " + jSONArray.toString());
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("data", jSONArray);
            HashMap map = new HashMap();
            map.put("data", jSONObject2.toString());
            return map;
        } catch (JSONException e12) {
            SLog.m123117e("openSDK_LOG.ReportManager", "-->prepareViaData, put bundle to json array exception", e12);
            return null;
        }
    }

    private C30396h() {
        this.f115693e = null;
        if (this.f115693e == null) {
            HandlerThread handlerThread = new HandlerThread("opensdk.report.handlerthread", 10);
            this.f115693e = handlerThread;
            handlerThread.start();
        }
        if (this.f115693e.isAlive() && this.f115693e.getLooper() != null) {
            this.f115694f = new Handler(this.f115693e.getLooper()) { // from class: com.tencent.open.b.h.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    int i11 = message.what;
                    if (i11 != 1000) {
                        if (i11 == 1001) {
                            C30396h.this.m123095d();
                        }
                    } else {
                        C30396h.this.m123093b();
                    }
                    super.handleMessage(message);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
        }
    }

    /* renamed from: d */
    public void m123095d() {
        if (!C30426n.m123297b(C30420h.m123213a())) {
            return;
        }
        this.f115695g.execute(new Runnable() { // from class: com.tencent.open.b.h.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
            
                r21 = r5;
                r27 = r8;
                r25 = r9;
                r23 = r14;
                r7 = true;
             */
            /* JADX WARN: Removed duplicated region for block: B:77:0x00e4 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:81:? A[LOOP:0: B:9:0x0037->B:81:?, LOOP_END, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                Map<String, String> mapM123094c;
                int i11;
                long j11;
                long j12;
                int iMo123033d;
                long j13;
                long j14;
                long j15;
                InterfaceC30386g interfaceC30386gM123044b;
                JSONObject jSONObjectM123304d;
                long jMo123032c;
                long jMo123031b;
                int i12;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    mapM123094c = C30396h.this.m123094c();
                } catch (Throwable th2) {
                    SLog.m123117e("openSDK_LOG.ReportManager", "-->doReportVia, exception in serial executor.", th2);
                }
                if (mapM123094c == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                SLog.m123114d("openSDK_LOG.ReportManager", "-->doReportVia, params: " + mapM123094c.toString());
                int iM123079a = C30394f.m123079a();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int i13 = 0;
                int errorCodeFromException = 0;
                while (true) {
                    int i14 = i13 + 1;
                    try {
                        try {
                            interfaceC30386gM123044b = C30385f.m123036a().m123044b("https://appsupport.qq.com/cgi-bin/appstage/mstats_batch_report", mapM123094c);
                            SLog.m123118i("openSDK_LOG.ReportManager", "-->reportVia: statusCode " + interfaceC30386gM123044b.mo123033d());
                            jSONObjectM123304d = C30426n.m123304d(interfaceC30386gM123044b.mo123030a());
                            jMo123032c = (long) interfaceC30386gM123044b.mo123032c();
                            i11 = i14;
                            jMo123031b = interfaceC30386gM123044b.mo123031b();
                        } catch (Exception unused) {
                            j11 = 0;
                        }
                        try {
                            j11 = 0;
                        } catch (SocketTimeoutException unused2) {
                            j11 = 0;
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                            errorCodeFromException = -8;
                            i13 = i11;
                            j12 = j11;
                            if (i13 < iM123079a) {
                            }
                        } catch (IOException e11) {
                            e = e11;
                            j11 = 0;
                            errorCodeFromException = HttpUtils.getErrorCodeFromException(e);
                            i13 = i11;
                            j12 = j11;
                            if (i13 < iM123079a) {
                            }
                        } catch (JSONException unused3) {
                            j11 = 0;
                            i13 = i11;
                            j12 = j11;
                            errorCodeFromException = -4;
                            if (i13 < iM123079a) {
                            }
                        }
                    } catch (SocketTimeoutException unused4) {
                        i11 = i14;
                    } catch (IOException e12) {
                        e = e12;
                        i11 = i14;
                    } catch (JSONException unused5) {
                        i11 = i14;
                    }
                    if (interfaceC30386gM123044b.mo123033d() != 200) {
                        try {
                            try {
                                j15 = jElapsedRealtime;
                                iMo123033d = interfaceC30386gM123044b.mo123033d();
                                j13 = jMo123031b;
                                j14 = jMo123032c;
                                break;
                            } catch (JSONException unused6) {
                                i13 = i11;
                                j12 = j11;
                                errorCodeFromException = -4;
                                if (i13 < iM123079a) {
                                }
                            }
                        } catch (SocketTimeoutException unused7) {
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                            errorCodeFromException = -8;
                            i13 = i11;
                            j12 = j11;
                            if (i13 < iM123079a) {
                            }
                        } catch (IOException e13) {
                            e = e13;
                            errorCodeFromException = HttpUtils.getErrorCodeFromException(e);
                            i13 = i11;
                            j12 = j11;
                            if (i13 < iM123079a) {
                            }
                        } catch (Exception unused8) {
                            errorCodeFromException = -6;
                            i13 = iM123079a;
                            j12 = j11;
                            if (i13 < iM123079a) {
                            }
                        }
                    } else {
                        try {
                            i12 = jSONObjectM123304d.getInt(SpeechUtility.TAG_RESOURCE_RET);
                        } catch (JSONException unused9) {
                            i12 = -4;
                        }
                        if (i12 == 0 || jMo123031b != 0) {
                            break;
                        }
                        j11 = jMo123031b;
                        j12 = jMo123032c;
                        i13 = i11;
                        if (i13 < iM123079a) {
                            j15 = jElapsedRealtime;
                            iMo123033d = errorCodeFromException;
                            j14 = j12;
                            j13 = j11;
                            break;
                        }
                    }
                }
                boolean z11 = false;
                C30396h.this.m123089a("mapp_apptrace_sdk", j15, j14, j13, iMo123033d, null, false);
                int i15 = iMo123033d;
                if (z11) {
                    C30395g.m123082a("report_via");
                } else {
                    C30395g.m123083a("report_via", C30396h.this.f115692d);
                }
                C30396h.this.f115692d.clear();
                SLog.m123118i("openSDK_LOG.ReportManager", "-->doReportVia, uploadSuccess: " + z11 + " resultCode: " + i15);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    public void m123087a(final Bundle bundle, String str, final boolean z11) {
        if (bundle == null) {
            return;
        }
        SLog.m123122v("openSDK_LOG.ReportManager", "-->reportVia, bundle: " + bundle.toString());
        if (m123092a("report_via", str) || z11) {
            this.f115695g.execute(new Runnable() { // from class: com.tencent.open.b.h.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("uin", Constants.DEFAULT_UIN);
                        bundle2.putString("platform", "1");
                        bundle2.putString("os_ver", Build.VERSION.RELEASE);
                        bundle2.putString("position", "");
                        bundle2.putString(Constant.NETWORK_KEY, C30389a.m123052a(C30420h.m123213a()));
                        bundle2.putString("language", C30392d.m123072a());
                        bundle2.putString("resolution", C30392d.m123073a(C30420h.m123213a()));
                        bundle2.putString("apn", C30389a.m123053b(C30420h.m123213a()));
                        bundle2.putString(Constants.PARAM_MN, C30419g.m123206a().m123211c());
                        bundle2.putString(C30777bt.f117936M, TimeZone.getDefault().getID());
                        bundle2.putString("sdk_ver", Constants.SDK_VERSION);
                        bundle2.putString("qz_ver", C30426n.m123303d(C30420h.m123213a(), Constants.PACKAGE_QZONE));
                        bundle2.putString(Constants.PARAM_QQ_VER, C30426n.m123300c(C30420h.m123213a(), "com.tencent.mobileqq"));
                        bundle2.putString("qua", C30426n.m123306e(C30420h.m123213a(), C30420h.m123216b()));
                        bundle2.putString(NewHtcHomeBadger.f139265c, C30420h.m123216b());
                        bundle2.putString(Constants.PARAM_APP_VER, C30426n.m123303d(C30420h.m123213a(), C30420h.m123216b()));
                        Bundle bundle3 = bundle;
                        if (bundle3 != null) {
                            bundle2.putAll(bundle3);
                        }
                        C30396h.this.f115692d.add(new C30391c(bundle2));
                        int size = C30396h.this.f115692d.size();
                        int iM123233a = C30422j.m123224a(C30420h.m123213a(), (String) null).m123233a("Agent_ReportTimeInterval");
                        if (iM123233a == 0) {
                            iM123233a = 10000;
                        }
                        if (!C30396h.this.m123091a("report_via", size) && !z11) {
                            if (!C30396h.this.f115694f.hasMessages(1001)) {
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 1001;
                                C30396h.this.f115694f.sendMessageDelayed(messageObtain, iM123233a);
                            }
                        } else {
                            C30396h.this.m123095d();
                            C30396h.this.f115694f.removeMessages(1001);
                        }
                    } catch (Exception e11) {
                        SLog.m123117e("openSDK_LOG.ReportManager", "--> reporVia, exception in sub thread.", e11);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* renamed from: a */
    public void m123088a(String str, long j11, long j12, long j13, int i11) {
        m123089a(str, j11, j12, j13, i11, "", false);
    }

    /* renamed from: a */
    public void m123089a(String str, long j11, long j12, long j13, int i11, String str2, boolean z11) {
        SLog.m123122v("openSDK_LOG.ReportManager", "-->reportCgi, command: " + str + " | startTime: " + j11 + " | reqSize:" + j12 + " | rspSize: " + j13 + " | responseCode: " + i11 + " | detail: " + str2);
    }

    /* renamed from: a */
    public boolean m123092a(String str, String str2) {
        int iM123086a;
        SLog.m123114d("openSDK_LOG.ReportManager", "-->availableFrequency, report: " + str + " | ext: " + str2);
        boolean z11 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i11 = 100;
        if (str.equals("report_cgi")) {
            try {
                iM123086a = m123086a(Integer.parseInt(str2));
                if (this.f115690b.nextInt(100) < iM123086a) {
                    z11 = true;
                }
            } catch (Exception unused) {
                return false;
            }
        } else {
            if (str.equals("report_via")) {
                iM123086a = C30394f.m123080a(str2);
                if (this.f115690b.nextInt(100) < iM123086a) {
                    i11 = iM123086a;
                    z11 = true;
                }
            }
            SLog.m123114d("openSDK_LOG.ReportManager", "-->availableFrequency, result: " + z11 + " | frequency: " + i11);
            return z11;
        }
        i11 = iM123086a;
        SLog.m123114d("openSDK_LOG.ReportManager", "-->availableFrequency, result: " + z11 + " | frequency: " + i11);
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[PHI: r0
  0x001e: PHI (r0v9 int) = (r0v6 int), (r0v12 int) binds: [B:11:0x0038, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m123091a(String str, int i11) {
        int iM123233a;
        int i12 = 5;
        if (str.equals("report_cgi")) {
            iM123233a = C30422j.m123224a(C30420h.m123213a(), (String) null).m123233a("Common_CGIReportMaxcount");
            if (iM123233a != 0) {
                i12 = iM123233a;
            }
        } else if (str.equals("report_via")) {
            iM123233a = C30422j.m123224a(C30420h.m123213a(), (String) null).m123233a("Agent_ReportBatchCount");
            if (iM123233a != 0) {
            }
        } else {
            i12 = 0;
        }
        SLog.m123114d("openSDK_LOG.ReportManager", "-->availableCount, report: " + str + " | dataSize: " + i11 + " | maxcount: " + i12);
        return i11 >= i12;
    }

    /* renamed from: b */
    public void m123093b() {
    }

    /* renamed from: a */
    public int m123086a(int i11) {
        if (i11 == 0) {
            int iM123233a = C30422j.m123224a(C30420h.m123213a(), (String) null).m123233a("Common_CGIReportFrequencySuccess");
            if (iM123233a == 0) {
                return 10;
            }
            return iM123233a;
        }
        int iM123233a2 = C30422j.m123224a(C30420h.m123213a(), (String) null).m123233a("Common_CGIReportFrequencyFailed");
        if (iM123233a2 == 0) {
            return 100;
        }
        return iM123233a2;
    }

    /* renamed from: a */
    public void m123090a(final String str, final Map<String, String> map) {
        if (C30426n.m123297b(C30420h.m123213a())) {
            C30425m.m123265b(new Runnable() { // from class: com.tencent.open.b.h.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        int iM123079a = C30394f.m123079a();
                        if (iM123079a == 0) {
                            iM123079a = 3;
                        }
                        SLog.m123114d("openSDK_LOG.ReportManager", "-->httpRequest, retryCount: " + iM123079a);
                        int i11 = 0;
                        do {
                            i11++;
                            try {
                                SLog.m123118i("openSDK_LOG.ReportManager", "-->httpRequest, statusCode: " + C30385f.m123036a().m123040a(str, map).mo123033d());
                            } catch (SocketTimeoutException e11) {
                                SLog.m123117e("openSDK_LOG.ReportManager", "-->ReportCenter httpRequest SocketTimeoutException:", e11);
                            } catch (Exception e12) {
                                SLog.m123117e("openSDK_LOG.ReportManager", "-->ReportCenter httpRequest Exception:", e12);
                            }
                            break;
                        } while (i11 < iM123079a);
                        break;
                        break;
                    } catch (Exception e13) {
                        SLog.m123117e("openSDK_LOG.ReportManager", "-->httpRequest, exception in serial executor:", e13);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }
}
