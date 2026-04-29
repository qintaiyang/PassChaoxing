package com.efs.sdk.memoryinfo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.memoryinfo.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
class C25685e {

    /* renamed from: B */
    final List<EfsJSONLog> f98245B = new ArrayList();

    /* renamed from: C */
    volatile boolean f98246C;

    /* renamed from: a */
    private final EfsReporter f98247a;

    /* renamed from: b */
    public static /* synthetic */ boolean m105060b(C25685e c25685e) {
        c25685e.f98246C = true;
        return true;
    }

    public C25685e(final Context context, EfsReporter efsReporter) {
        this.f98247a = efsReporter;
        String uMId = UMUtils.getUMId(context);
        this.f98246C = !TextUtils.isEmpty(uMId);
        if (!this.f98246C) {
            ImprintHandler.getImprintService(context).registImprintCallback("umid", new UMImprintChangeCallback() { // from class: com.efs.sdk.memoryinfo.e.1
                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public final void onImprintValueChanged(String str, String str2) {
                    try {
                        if ("umid".equals(str)) {
                            HashMap map = new HashMap(1);
                            map.put(UMCrash.KEY_HEADER_UMID, str2);
                            C25685e.this.f98247a.addPublicParams(map);
                            synchronized (C25685e.class) {
                                C25685e.m105060b(C25685e.this);
                            }
                            Iterator it = C25685e.this.f98245B.iterator();
                            while (it.hasNext()) {
                                C25685e.this.m105062a((EfsJSONLog) it.next());
                            }
                            String str3 = "send cache:" + C25685e.this.f98245B.size();
                            if (C25681a.DEBUG) {
                                Log.d("MemoryCollect", str3);
                            }
                            C25685e.this.f98245B.clear();
                            ImprintHandler.getImprintService(context).unregistImprintCallback("umid", this);
                        }
                    } catch (Throwable th2) {
                        C25686f.m105065a("umid ", th2);
                    }
                }
            });
            return;
        }
        HashMap map = new HashMap(1);
        map.put(UMCrash.KEY_HEADER_UMID, uMId);
        efsReporter.addPublicParams(map);
    }

    /* renamed from: a */
    public final void m105062a(EfsJSONLog efsJSONLog) {
        try {
            this.f98247a.send(efsJSONLog);
        } catch (Throwable th2) {
            C25686f.m105065a("send", th2);
        }
    }
}
