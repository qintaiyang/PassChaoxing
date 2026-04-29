package com.networkbench.agent.impl.floatbtnmanager.p401a;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29351g extends AbstractC29353i {
    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: a */
    public boolean mo118122a() {
        return m118139a(24);
    }

    /* renamed from: a */
    private boolean m118131a(Intent intent) {
        return intent != null && this.f110890a.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: b */
    public Intent mo118123b() {
        Intent intent = new Intent();
        intent.setClassName("com.android.settings", "com.android.settings.Settings$OverlaySettingsActivity");
        intent.setFlags(268435456);
        if (m118131a(intent)) {
            return intent;
        }
        intent.setClassName("com.qihoo360.mobilesafe", "com.qihoo360.mobilesafe.ui.index.AppEnterActivity");
        if (m118131a(intent)) {
            return intent;
        }
        return null;
    }

    public C29351g(Activity activity) {
        super(activity);
    }
}
