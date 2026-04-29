package com.huawei.hms.push;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.huawei.hms.support.log.HMSLog;
import java.lang.reflect.Field;
import p849p3.C38895s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27547s {
    /* renamed from: a */
    public static int m110819a(Context context, String str, String str2) throws NoSuchFieldException, NumberFormatException {
        try {
            int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
            if (identifier != 0) {
                return identifier;
            }
            Field field = Class.forName(context.getPackageName() + ".R$" + str).getField(str2);
            int i11 = Integer.parseInt(field.get(field.getName()).toString());
            if (i11 != 0) {
                return i11;
            }
            HMSLog.m112536i(C38895s.f141866c, "Error-resourceType=" + str + "--resourceName=" + str2 + "--resourceId =" + i11);
            return i11;
        } catch (ClassNotFoundException e11) {
            HMSLog.m112535e(C38895s.f141866c, "!!!! ResourceLoader: ClassNotFoundException-resourceType=" + str + "--resourceName=" + str2, e11);
            return 0;
        } catch (IllegalAccessException e12) {
            HMSLog.m112535e(C38895s.f141866c, "!!!! ResourceLoader: IllegalAccessException-resourceType=" + str + "--resourceName=" + str2, e12);
            return 0;
        } catch (NoSuchFieldException e13) {
            HMSLog.m112535e(C38895s.f141866c, "!!!! ResourceLoader: NoSuchFieldException-resourceType=" + str + "--resourceName=" + str2, e13);
            return 0;
        } catch (NumberFormatException e14) {
            HMSLog.m112535e(C38895s.f141866c, "!!!! ResourceLoader: NumberFormatException-resourceType=" + str + "--resourceName=" + str2, e14);
            return 0;
        } catch (IllegalArgumentException e15) {
            HMSLog.m112535e(C38895s.f141866c, "!!!! ResourceLoader: IllegalArgumentException-resourceType=" + str + "--resourceName=" + str2, e15);
            return 0;
        }
    }

    /* renamed from: a */
    public static int m110818a(Context context, String str) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return 0;
            }
            return bundle.getInt(str);
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m112537w(C38895s.f141866c, "load meta data resource failed.");
            return 0;
        }
    }
}
