package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31893ay;
import com.xiaomi.push.C32057h;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32064hg;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32078hu;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32197l {
    /* renamed from: a */
    public static void m131008a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("ext_fcm_container_buffer");
        String stringExtra2 = intent.getStringExtra("mipush_app_package");
        if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2)) {
            return;
        }
        try {
            byte[] bArrM131011b = m131011b(Base64.decode(stringExtra, 2), context.getSharedPreferences("mipush_apps_scrt", 0).getString(stringExtra2, null));
            if (bArrM131011b != null) {
                C32211x.m131197a(context, C32208u.m131129a(bArrM131011b), bArrM131011b);
            } else {
                AbstractC31818b.m128227a("notify fcm notification error ：dencrypt failed");
            }
        } catch (Throwable th2) {
            AbstractC31818b.m128229a("notify fcm notification error ", th2);
        }
    }

    /* renamed from: b */
    public static byte[] m131011b(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC31818b.m128227a("secret is empty, return null");
            return null;
        }
        try {
            return C32057h.m130122a(C31893ay.m128721a(str), bArr);
        } catch (Exception e11) {
            AbstractC31818b.m128229a("dencryption error. ", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m131010a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC31818b.m128227a("secret is empty, return null");
            return null;
        }
        try {
            return C32057h.m130123b(C31893ay.m128721a(str), bArr);
        } catch (Exception e11) {
            AbstractC31818b.m128229a("encryption error. ", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static C32064hg m131007a(C32059hb c32059hb) {
        byte[] bArrM130157a = c32059hb.m130157a();
        C32064hg c32064hg = new C32064hg();
        try {
            C32073hp.m130447a(c32064hg, bArrM130157a);
            return c32064hg;
        } catch (C32078hu unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m131009a(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        context.getSharedPreferences("mipush_apps_scrt", 0).edit().putString(str, str2).apply();
    }
}
