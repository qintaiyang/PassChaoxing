package com.efs.sdk.memoryinfo;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.memoryinfo.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25682b {

    /* renamed from: a */
    final EfsReporter f98214a;

    /* renamed from: b */
    boolean f98215b = false;
    final Context mContext;

    /* renamed from: a */
    public static /* synthetic */ void m105057a(C25682b c25682b, C25685e c25685e, String str) {
        C25683c c25683c = new C25683c(c25682b.mContext);
        EfsJSONLog efsJSONLog = new EfsJSONLog("memperf");
        efsJSONLog.put("w_pgid", str);
        efsJSONLog.put("crver", "0.0.4.umeng");
        efsJSONLog.put("k_st", c25683c.f98230bg);
        efsJSONLog.put("w_url", c25683c.activity);
        efsJSONLog.put("wl_tpss", Long.valueOf(c25683c.f98231n));
        efsJSONLog.put("wl_jpss", Long.valueOf(c25683c.f98232o));
        efsJSONLog.put("wl_npss", Long.valueOf(c25683c.f98233p));
        efsJSONLog.put("wl_heap", Long.valueOf(c25683c.f98234q));
        efsJSONLog.put("wf_heap_used_rate", Float.valueOf(c25683c.f98235r));
        efsJSONLog.put("wl_graphics", Long.valueOf(c25683c.f98236s));
        efsJSONLog.put("wl_vmsize", Long.valueOf(c25683c.f98237t));
        synchronized (C25685e.class) {
            try {
                if (c25685e.f98246C) {
                    c25685e.m105062a(efsJSONLog);
                } else {
                    c25685e.f98245B.add(efsJSONLog);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C25682b(Context context, EfsReporter efsReporter) {
        this.mContext = context.getApplicationContext();
        this.f98214a = efsReporter;
    }
}
