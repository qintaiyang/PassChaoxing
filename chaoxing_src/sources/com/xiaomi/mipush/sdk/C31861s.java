package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C31849g;
import com.xiaomi.push.C31891aw;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31861s {
    /* renamed from: a */
    public static AbstractPushManager m128481a(Context context, EnumC31846d enumC31846d) {
        return m128482b(context, enumC31846d);
    }

    /* renamed from: b */
    private static AbstractPushManager m128482b(Context context, EnumC31846d enumC31846d) {
        C31849g.a aVarM128434a = C31849g.m128434a(enumC31846d);
        if (aVarM128434a != null && !TextUtils.isEmpty(aVarM128434a.f121834a) && !TextUtils.isEmpty(aVarM128434a.f121835b)) {
            return (AbstractPushManager) C31891aw.m128705a(aVarM128434a.f121834a, aVarM128434a.f121835b, context);
        }
        return null;
    }
}
