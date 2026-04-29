package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.filter.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30726a extends EventList {

    /* renamed from: a */
    private C30729d f117693a;

    /* renamed from: b */
    private Object f117694b;

    @Override // com.umeng.analytics.filter.EventList
    public void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f117694b) {
            this.f117693a = null;
            this.f117693a = new C30729d(false, this.mEventList);
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zM125075a;
        if (TextUtils.isEmpty(this.mEventList)) {
            return false;
        }
        synchronized (this.f117694b) {
            try {
                if (this.f117693a == null) {
                    this.f117693a = new C30729d(false, this.mEventList);
                }
                zM125075a = this.f117693a.m125075a(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zM125075a;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z11) {
        AnalyticsConfig.CLEAR_EKV_BL = z11;
    }

    public C30726a(String str, String str2) {
        super(str, str2);
        this.f117694b = new Object();
    }
}
