package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.clientreport.manager.C31821a;
import com.xiaomi.push.C31873ae;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31905bj extends C31873ae.a {

    /* renamed from: a */
    private Context f122055a;

    @Override // com.xiaomi.push.C31873ae.a
    /* renamed from: a */
    public String mo128271a() {
        return "100887";
    }

    /* renamed from: a */
    private boolean m128795a() {
        return C31821a.m128246a(this.f122055a).m128261a().isPerfUploadSwitchOpen();
    }

    public C31905bj(Context context) {
        this.f122055a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m128795a()) {
                C31821a.m128246a(this.f122055a).m128270c();
                AbstractC31818b.m128239c(this.f122055a.getPackageName() + " perf begin upload");
            }
        } catch (Exception e11) {
            AbstractC31818b.m128241d("fail to send perf data. " + e11);
        }
    }
}
