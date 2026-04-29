package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30856z implements InterfaceC30855y {

    /* renamed from: a */
    private long f118699a = AnalyticsConfig.kContinueSessionMillis;

    @Override // com.umeng.analytics.pro.InterfaceC30855y
    /* renamed from: a */
    public void mo125827a(long j11) {
        this.f118699a = j11;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30855y
    /* renamed from: a */
    public long mo125825a() {
        return this.f118699a;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30855y
    /* renamed from: a */
    public String mo125826a(Context context) {
        String appkey = UMUtils.getAppkey(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (appkey != null) {
            return UMUtils.MD5(jCurrentTimeMillis + appkey + "02:00:00:00:00:00");
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    @Override // com.umeng.analytics.pro.InterfaceC30855y
    /* renamed from: a */
    public boolean mo125829a(long j11, long j12) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (j11 == 0 || jCurrentTimeMillis - j11 >= this.f118699a) && j12 > 0 && jCurrentTimeMillis - j12 > this.f118699a;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30855y
    /* renamed from: a */
    public void mo125828a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString("session_id", str);
            editorEdit.putLong(C30853w.f118680b, 0L);
            editorEdit.putLong(C30853w.f118683e, jCurrentTimeMillis);
            editorEdit.putLong(C30853w.f118684f, 0L);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
