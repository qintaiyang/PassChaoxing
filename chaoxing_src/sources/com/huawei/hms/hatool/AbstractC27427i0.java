package com.huawei.hms.hatool;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27427i0 {
    /* renamed from: b */
    public static String m110254b(Context context, String str, String str2) {
        if (str2.equals("oper")) {
            return m110256d(context, str, str2);
        }
        if (str2.equals("maint")) {
            return m110256d(context, str, str2);
        }
        if (str2.equals("diffprivacy")) {
            return m110256d(context, str, str2);
        }
        if (str2.equals("preins")) {
            return m110256d(context, str, str2);
        }
        C27460v.m110479f("hmsSdk", "getChannel(): Invalid type: " + str2);
        return "";
    }

    /* renamed from: a */
    public static String m110253a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(AbstractC27468z.m110510a(str, str2))) {
            return AbstractC27468z.m110510a(str, str2);
        }
        C27460v.m110474c("hmsSdk", "getAndroidId(): to getConfigByType()");
        return m110255c(context, str, str2);
    }

    /* renamed from: c */
    private static String m110255c(Context context, String str, String str2) {
        if (AbstractC27468z.m110511b(str, str2)) {
            if (TextUtils.isEmpty(AbstractC27451q0.m110390d())) {
                C27454s.m110415c().m110420b().m110208b(AbstractC27444o.m110348a(context));
            }
            return AbstractC27451q0.m110390d();
        }
        return "";
    }

    /* renamed from: d */
    private static String m110256d(Context context, String str, String str2) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(AbstractC27404a1.m110111d(str, str2))) {
            return AbstractC27404a1.m110111d(str, str2);
        }
        C27422g1 c27422g1M110420b = C27454s.m110415c().m110420b();
        if (TextUtils.isEmpty(c27422g1M110420b.m110219h())) {
            String strM110352b = AbstractC27444o.m110352b(context);
            if (!C27416e1.m110187a("channel", strM110352b, 256)) {
                strM110352b = "";
            }
            c27422g1M110420b.m110216f(strM110352b);
        }
        return c27422g1M110420b.m110219h();
    }
}
