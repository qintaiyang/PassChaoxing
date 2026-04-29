package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ai */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30739ai implements InterfaceC30733ac {

    /* renamed from: a */
    private int f117736a;

    @Override // com.umeng.analytics.pro.InterfaceC30733ac
    /* renamed from: a */
    public boolean mo125116a() {
        long j11 = 0;
        try {
            SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM125189a != null) {
                j11 = sharedPreferencesM125189a.getLong(C30751au.f117796a, 0L);
                if (j11 >= this.f117736a) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "launch times skipped. times: " + j11 + " ; config: " + this.f117736a);
        return false;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30733ac
    /* renamed from: c */
    public long mo125118c() {
        return 0L;
    }

    public C30739ai(int i11) {
        this.f117736a = i11;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30733ac
    /* renamed from: b */
    public boolean mo125117b() {
        return !mo125116a();
    }
}
