package com.networkbench.agent.impl.floatbtnmanager.p401a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29345a extends AbstractC29353i {
    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: a */
    public boolean mo118122a() {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                return ((Boolean) Settings.class.getDeclaredMethod("canDrawOverlays", Context.class).invoke(null, this.f110890a)).booleanValue();
            } catch (Throwable th2) {
                AbstractC29353i.f110889b.mo117454a("error:" + th2.getMessage());
            }
        }
        return true;
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: b */
    public Intent mo118123b() {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("package:" + this.f110890a.getPackageName()));
        return intent;
    }

    public C29345a(Activity activity) {
        super(activity);
    }
}
