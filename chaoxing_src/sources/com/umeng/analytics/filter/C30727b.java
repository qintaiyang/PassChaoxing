package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.filter.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30727b extends EventList {

    /* renamed from: a */
    private C30729d f117695a;

    /* renamed from: b */
    private Object f117696b;

    @Override // com.umeng.analytics.filter.EventList
    public void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f117696b) {
            this.f117695a = null;
            this.f117695a = new C30729d(true, this.mEventList);
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zM125075a;
        if (TextUtils.isEmpty(this.mEventList)) {
            return true;
        }
        synchronized (this.f117696b) {
            try {
                if (this.f117695a == null) {
                    this.f117695a = new C30729d(true, this.mEventList);
                }
                zM125075a = this.f117695a.m125075a(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zM125075a;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z11) {
        AnalyticsConfig.CLEAR_EKV_WL = z11;
    }

    public C30727b(String str, String str2) {
        super(str, str2);
        this.f117696b = new Object();
    }
}
