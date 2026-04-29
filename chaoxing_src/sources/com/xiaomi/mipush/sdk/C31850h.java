package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31891aw;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31850h {

    /* renamed from: a */
    private static int f121836a = -1;

    /* renamed from: a */
    public static EnumC31859q m128438a(Context context) {
        return m128440a(context) ? EnumC31859q.HUAWEI : m128442c(context) ? EnumC31859q.OPPO : m128443d(context) ? EnumC31859q.VIVO : EnumC31859q.OTHER;
    }

    /* renamed from: b */
    public static boolean m128441b(Context context) {
        Object objM128703a = C31891aw.m128703a(C31891aw.m128705a("com.google.android.gms.common.GoogleApiAvailability", "getInstance", new Object[0]), "isGooglePlayServicesAvailable", context);
        Object objM128704a = C31891aw.m128704a("com.google.android.gms.common.ConnectionResult", "SUCCESS");
        if (objM128704a == null || !(objM128704a instanceof Integer)) {
            AbstractC31818b.m128239c("google service is not avaliable");
            f121836a = 0;
            return false;
        }
        int iIntValue = ((Integer) Integer.class.cast(objM128704a)).intValue();
        if (objM128703a != null) {
            if (objM128703a instanceof Integer) {
                f121836a = ((Integer) Integer.class.cast(objM128703a)).intValue() == iIntValue ? 1 : 0;
            } else {
                f121836a = 0;
                AbstractC31818b.m128239c("google service is not avaliable");
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("is google service can be used");
        sb2.append(f121836a > 0);
        AbstractC31818b.m128239c(sb2.toString());
        return f121836a > 0;
    }

    /* renamed from: c */
    public static boolean m128442c(Context context) {
        boolean zBooleanValue = false;
        Object objM128705a = C31891aw.m128705a("com.xiaomi.assemble.control.COSPushManager", "isSupportPush", context);
        if (objM128705a != null && (objM128705a instanceof Boolean)) {
            zBooleanValue = ((Boolean) Boolean.class.cast(objM128705a)).booleanValue();
        }
        AbstractC31818b.m128239c("color os push  is avaliable ? :" + zBooleanValue);
        return zBooleanValue;
    }

    /* renamed from: d */
    public static boolean m128443d(Context context) {
        boolean zBooleanValue = false;
        Object objM128705a = C31891aw.m128705a("com.xiaomi.assemble.control.FTOSPushManager", "isSupportPush", context);
        if (objM128705a != null && (objM128705a instanceof Boolean)) {
            zBooleanValue = ((Boolean) Boolean.class.cast(objM128705a)).booleanValue();
        }
        AbstractC31818b.m128239c("fun touch os push  is avaliable ? :" + zBooleanValue);
        return zBooleanValue;
    }

    /* renamed from: a */
    public static boolean m128440a(Context context) {
        try {
            if (context.getPackageManager().getServiceInfo(new ComponentName("com.huawei.hwid", "com.huawei.hms.core.service.HMSCoreService"), 128) != null) {
                if (m128439a()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m128439a() {
        try {
            String str = (String) C31891aw.m128705a("android.os.SystemProperties", C40592d.f148095f, "ro.build.hw_emui_api_level", "");
            if (!TextUtils.isEmpty(str)) {
                if (Integer.parseInt(str) >= 9) {
                    return true;
                }
            }
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
        }
        return false;
    }
}
