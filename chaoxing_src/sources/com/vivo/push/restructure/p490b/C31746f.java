package com.vivo.push.restructure.p490b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31792k;
import com.vivo.push.util.C31802u;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31746f implements InterfaceC31742b {
    @Override // com.vivo.push.util.InterfaceC31796o
    /* renamed from: a */
    public final List<String> mo127977a(Context context) {
        C31792k.m128103a("findAllCoreClientPush");
        List<ResolveInfo> listQueryIntentServices = null;
        if (!C31723a.m127910a().m127915e().mo127971l().isAgreePrivacyStatement()) {
            C31802u.m128151d("PushSystemRelyImpl", " findAllCorePush  isAgreePrivacyStatement() is false ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("com.vivo.pushservice.action.PUSH_SERVICE"), 576);
        } catch (Exception unused) {
        }
        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
            int size = listQueryIntentServices.size();
            for (int i11 = 0; i11 < size; i11++) {
                ResolveInfo resolveInfo = listQueryIntentServices.get(i11);
                if (resolveInfo != null) {
                    String str = resolveInfo.serviceInfo.packageName;
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            C31802u.m128151d("PushSystemRelyImpl", "get all push packages is null");
        }
        return arrayList;
    }
}
