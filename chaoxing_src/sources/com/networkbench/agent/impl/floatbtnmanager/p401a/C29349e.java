package com.networkbench.agent.impl.floatbtnmanager.p401a;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29349e extends AbstractC29353i {
    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: a */
    public boolean mo118122a() {
        return m118139a(24);
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: b */
    public Intent mo118123b() {
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        intent.setClassName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity");
        intent.putExtra("packageName", this.f110890a.getPackageName());
        intent.setFlags(268435456);
        return intent;
    }

    public C29349e(Activity activity) {
        super(activity);
    }
}
