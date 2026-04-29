package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.clientreport.data.C31820a;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.manager.ClientReportClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dt */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31969dt {

    /* renamed from: a */
    private static volatile C31969dt f122459a;

    /* renamed from: a */
    private Context f122460a;

    /* renamed from: a */
    public static C31969dt m129410a(Context context) {
        if (f122459a == null) {
            synchronized (C31969dt.class) {
                try {
                    if (f122459a == null) {
                        f122459a = new C31969dt(context);
                    }
                } finally {
                }
            }
        }
        return f122459a;
    }

    /* renamed from: b */
    public void m129418b(String str, String str2, String str3, String str4) {
        m129415a(str, str2, str3, 5001, System.currentTimeMillis(), str4);
    }

    /* renamed from: c */
    public void m129419c(String str, String str2, String str3, String str4) {
        m129415a(str, str2, str3, 4002, System.currentTimeMillis(), str4);
    }

    private C31969dt(Context context) {
        this.f122460a = context;
    }

    /* renamed from: a */
    public void m129415a(String str, String str2, String str3, int i11, long j11, String str4) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        EventClientReport eventClientReportM129397a = C31968ds.m129397a(this.f122460a, str2, str3, i11, j11, str4);
        eventClientReportM129397a.setAppPackageName(str);
        eventClientReportM129397a.setSdkVersion(BuildConfig.VERSION_NAME);
        m129411a(eventClientReportM129397a);
    }

    /* renamed from: a */
    public void m129416a(String str, String str2, String str3, int i11, String str4) {
        m129415a(str, str2, str3, i11, System.currentTimeMillis(), str4);
    }

    /* renamed from: a */
    public void m129413a(String str, Intent intent, int i11, String str2) {
        if (intent == null) {
            return;
        }
        m129415a(str, C31968ds.m129403a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), i11, System.currentTimeMillis(), str2);
    }

    /* renamed from: a */
    public void m129417a(String str, String str2, String str3, String str4) {
        m129415a(str, str2, str3, 5002, System.currentTimeMillis(), str4);
    }

    /* renamed from: a */
    public void m129414a(String str, Intent intent, String str2) {
        if (intent == null) {
            return;
        }
        m129415a(str, C31968ds.m129403a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), 5001, System.currentTimeMillis(), str2);
    }

    /* renamed from: a */
    public void m129412a(String str, int i11, long j11, long j12) {
        if (i11 < 0 || j12 < 0 || j11 <= 0) {
            return;
        }
        PerfClientReport perfClientReportM129400a = C31968ds.m129400a(this.f122460a, i11, j11, j12);
        perfClientReportM129400a.setAppPackageName(str);
        perfClientReportM129400a.setSdkVersion(BuildConfig.VERSION_NAME);
        m129411a(perfClientReportM129400a);
    }

    /* renamed from: a */
    private void m129411a(C31820a c31820a) {
        if (c31820a instanceof PerfClientReport) {
            ClientReportClient.reportPerf(this.f122460a, (PerfClientReport) c31820a);
        } else if (c31820a instanceof EventClientReport) {
            ClientReportClient.reportEvent(this.f122460a, (EventClientReport) c31820a);
        }
    }
}
