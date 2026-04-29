package com.umeng.message.proguard;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.message.common.UPLog;
import com.umeng.message.inapp.InAppMessageManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.az */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31027az implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f119759a;

    /* renamed from: b */
    public final /* synthetic */ int f119760b;

    /* renamed from: c */
    public final /* synthetic */ int f119761c;

    /* renamed from: d */
    public final /* synthetic */ int f119762d;

    /* renamed from: e */
    public final /* synthetic */ int f119763e;

    /* renamed from: f */
    public final /* synthetic */ int f119764f;

    /* renamed from: g */
    public final /* synthetic */ int f119765g;

    /* renamed from: h */
    public final /* synthetic */ int f119766h;

    /* renamed from: i */
    public final /* synthetic */ int f119767i;

    /* renamed from: j */
    public final /* synthetic */ C31040bb f119768j;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31027az(C31040bb c31040bb, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f119768j = c31040bb;
        this.f119759a = str;
        this.f119760b = i11;
        this.f119761c = i12;
        this.f119762d = i13;
        this.f119763e = i14;
        this.f119764f = i15;
        this.f119765g = i16;
        this.f119766h = i17;
        this.f119767i = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            UMLog.mutlInfo("UmengInAppMessageTracker", 2, "track in app msg begin");
            if (TextUtils.equals(C31040bb.m126674a(this.f119768j, this.f119759a, this.f119760b, this.f119761c, this.f119762d, this.f119763e, this.f119764f, this.f119765g, this.f119766h, this.f119767i).getString("success"), "ok")) {
                UMLog.mutlInfo("UmengInAppMessageTracker", 2, "track in app msg success");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        } catch (Exception e11) {
            UPLog.m126629w("UmengInAppMessageTracker", "trackInAppMessage error:" + e11.getMessage());
            InAppMessageManager inAppMessageManager = InAppMessageManager.getInstance(this.f119768j.f119803a);
            String str = this.f119759a;
            int i11 = this.f119760b;
            int i12 = this.f119761c;
            int i13 = this.f119762d;
            int i14 = this.f119763e;
            int i15 = this.f119764f;
            int i16 = this.f119765g;
            int i17 = this.f119766h;
            int i18 = this.f119767i;
            inAppMessageManager.getClass();
            if (!TextUtils.isEmpty(str)) {
                AbstractC31173m8.m126779a(new RunnableC30999a7(inAppMessageManager, str, i11, i12, i13, i14, i15, i16, i17, i18));
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
