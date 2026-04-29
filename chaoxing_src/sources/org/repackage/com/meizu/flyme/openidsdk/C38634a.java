package org.repackage.com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;
import p1096xr.C41468i;

/* renamed from: org.repackage.com.meizu.flyme.openidsdk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class C38634a extends BroadcastReceiver {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        boolean zContains = false;
        int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
        C38635b.m158205a("shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra)));
        if (intExtra == 1) {
            if (TextUtils.equals(intent.getStringExtra("openIdPackage"), context.getPackageName())) {
                zContains = true;
            }
        } else if (intExtra == 2) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
            if (stringArrayListExtra != null) {
                zContains = stringArrayListExtra.contains(context.getPackageName());
            }
        } else if (intExtra == 0) {
        }
        if (zContains) {
            String stringExtra = intent.getStringExtra("openIdType");
            C38635b c38635bM158204a = C38635b.m158204a();
            OpenId openId = C41468i.f150785a.equals(stringExtra) ? c38635bM158204a.f141380b : "vaid".equals(stringExtra) ? c38635bM158204a.f141382d : "aaid".equals(stringExtra) ? c38635bM158204a.f141381c : "udid".equals(stringExtra) ? c38635bM158204a.f141379a : null;
            if (openId == null) {
                return;
            }
            openId.m158190b();
        }
    }
}
