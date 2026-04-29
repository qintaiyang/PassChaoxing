package com.networkbench.agent.impl.floatbtnmanager.p401a;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29348d extends AbstractC29353i {
    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: a */
    public boolean mo118122a() {
        return m118139a(24);
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: b */
    public Intent mo118123b() {
        Intent intent = new Intent();
        try {
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity"));
            if (C29352h.m118138f() == 3.1d) {
                return intent;
            }
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.notificationmanager.ui.NotificationManagmentActivity"));
            return intent;
        } catch (ActivityNotFoundException unused) {
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.Android.settings", "com.android.settings.permission.TabItem"));
            return intent;
        } catch (SecurityException unused2) {
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            return intent;
        } catch (Exception e11) {
            AbstractC29353i.f110889b.mo117454a("error:" + e11.getMessage());
            return null;
        }
    }

    public C29348d(Activity activity) {
        super(activity);
    }
}
