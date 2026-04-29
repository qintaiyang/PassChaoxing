package org.repackage.com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: org.repackage.com.meizu.flyme.openidsdk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class C6382a extends BroadcastReceiver {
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
        C6383b.m21217a("shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra)));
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
            C6383b c6383bM21216a = C6383b.m21216a();
            OpenId openId = "oaid".equals(stringExtra) ? c6383bM21216a.f19593b : "vaid".equals(stringExtra) ? c6383bM21216a.f19595d : "aaid".equals(stringExtra) ? c6383bM21216a.f19594c : "udid".equals(stringExtra) ? c6383bM21216a.f19592a : null;
            if (openId == null) {
                return;
            }
            openId.m21202b();
        }
    }
}
