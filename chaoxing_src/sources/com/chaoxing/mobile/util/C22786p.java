package com.chaoxing.mobile.util;

import android.content.Context;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22786p {

    /* renamed from: a */
    public static final String f84195a = "oplus.hardware.type.fold";

    /* renamed from: a */
    public static boolean m91441a(Context context) {
        try {
            if (m91444d() || m91443c() || m91442b(context)) {
                return true;
            }
            return m91445e();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m91443c() {
        try {
            Object obj = System.getProperties().get("msc.config.hw_fold_disp");
            if (obj != null) {
                return !TextUtils.isEmpty(obj.toString());
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m91444d() {
        try {
            Object obj = System.getProperties().get("ro.config.hw_fold_disp");
            if (obj != null) {
                return !TextUtils.isEmpty(obj.toString());
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m91445e() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            objInvoke = cls.getDeclaredMethod("hasFeature", String.class).invoke(cls.getMethod("getInstance", null).invoke(null, null), f84195a);
        } catch (Exception unused) {
        }
        return objInvoke instanceof Boolean ? ((Boolean) objInvoke).booleanValue() : false;
    }

    /* renamed from: b */
    public static boolean m91442b(Context context) {
        return context.getPackageManager().hasSystemFeature(f84195a);
    }
}
