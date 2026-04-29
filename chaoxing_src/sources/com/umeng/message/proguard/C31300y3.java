package com.umeng.message.proguard;

import com.umeng.message.api.UPushMessageNotifyApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.y3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31300y3 implements UPushMessageNotifyApi {

    /* renamed from: b */
    public static final C31300y3 f120378b = new C31300y3();

    /* renamed from: a */
    public final C31301y4 f120379a = new C31301y4();

    @Override // com.umeng.message.api.UPushMessageNotifyApi
    public final boolean isEnabled() {
        return this.f120379a.f120380a.f120381a.m126878a(true, "e_u");
    }

    @Override // com.umeng.message.api.UPushMessageNotifyApi
    public final void setEnable(boolean z11) {
        C31301y4 c31301y4 = this.f120379a;
        if (c31301y4.f120380a.f120381a.m126878a(true, "e_u") == z11) {
            return;
        }
        C31286x0.m126872b(c31301y4.f120380a.f120381a.m126875a("e_u"), String.valueOf(z11));
    }

    @Override // com.umeng.message.api.UPushMessageNotifyApi
    public final void setCallback(UPushMessageNotifyApi.Callback callback) {
    }
}
