package com.networkbench.agent.impl.floatbtnmanager.p401a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29350f extends AbstractC29353i {
    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: a */
    public boolean mo118122a() {
        return m118139a(24);
    }

    /* renamed from: a */
    private static boolean m118130a(Intent intent, Context context) {
        return intent != null && context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    public C29350f(Activity activity) {
        super(activity);
    }

    @Override // com.networkbench.agent.impl.floatbtnmanager.p401a.AbstractC29353i
    /* renamed from: b */
    public Intent mo118123b() throws Throwable {
        int iM118137e = C29352h.m118137e();
        InterfaceC29242e interfaceC29242e = AbstractC29353i.f110889b;
        interfaceC29242e.mo117454a("miui versionCode:" + iM118137e);
        if (iM118137e == 5) {
            String packageName = this.f110890a.getPackageName();
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", packageName, null));
            intent.setFlags(268435456);
            return intent;
        }
        if (iM118137e != 6 && iM118137e != 7) {
            if (iM118137e == 8) {
                Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent2.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
                intent2.putExtra("extra_pkgname", this.f110890a.getPackageName());
                intent2.setFlags(268435456);
                if (m118130a(intent2, this.f110890a)) {
                    this.f110890a.startActivity(intent2);
                    return intent2;
                }
                Intent intent3 = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent3.setPackage("com.miui.securitycenter");
                intent3.putExtra("extra_pkgname", this.f110890a.getPackageName());
                intent3.setFlags(268435456);
                return intent3;
            }
            interfaceC29242e.mo117454a("this is a special MIUI rom version, its version code " + iM118137e);
            return null;
        }
        Intent intent4 = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent4.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        intent4.putExtra("extra_pkgname", this.f110890a.getPackageName());
        intent4.setFlags(268435456);
        return intent4;
    }
}
