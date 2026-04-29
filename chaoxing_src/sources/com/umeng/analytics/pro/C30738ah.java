package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ah */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30738ah implements InterfaceC30733ac {

    /* renamed from: a */
    private String f117734a;

    /* renamed from: b */
    private long f117735b;

    @Override // com.umeng.analytics.pro.InterfaceC30733ac
    /* renamed from: a */
    public boolean mo125116a() {
        try {
            String str = C30751au.f117797b + this.f117734a;
            SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM125189a == null) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - sharedPreferencesM125189a.getLong(str, 0L);
            if (jCurrentTimeMillis > this.f117735b * 1000) {
                return true;
            }
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "internal period skipped. elapse: " + jCurrentTimeMillis + "; config: " + (this.f117735b * 1000));
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30733ac
    /* renamed from: c */
    public long mo125118c() {
        return 0L;
    }

    public C30738ah(String str, long j11) {
        this.f117734a = str;
        this.f117735b = j11;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30733ac
    /* renamed from: b */
    public boolean mo125117b() {
        return !mo125116a();
    }
}
