package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27107a;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27409c0 {
    /* renamed from: a */
    public static boolean m110146a(Context context) {
        return System.currentTimeMillis() - C27411d.m110157a(context, "Privacy_MY", "flashKeyTime", -1L) > C27107a.f102059g;
    }

    /* renamed from: a */
    public static boolean m110147a(Context context, String str) {
        if (context == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
                return false;
            }
            C27460v.m110479f("hmsSdk", "not have read phone permission!");
            return true;
        }
        if (context.checkSelfPermission(str) == 0) {
            return false;
        }
        C27460v.m110479f("hmsSdk", "not have read phone permission!");
        return true;
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    public static boolean m110148a(Context context, String str, int i11) {
        String str2 = C27411d.m110164c(context, str) + ".xml";
        File file = new File(context.getFilesDir(), "../shared_prefs/" + str2);
        if (!file.exists()) {
            String str3 = context.getPackageName() + "_" + str2;
            file = new File(context.getFilesDir(), "../../shared_prefs/" + str3);
        }
        long length = file.length();
        if (length <= i11) {
            return false;
        }
        C27460v.m110474c("hmsSdk", String.format("reach local file limited size - file len: %d limitedSize: %d", Long.valueOf(length), Integer.valueOf(i11)));
        return true;
    }

    /* renamed from: a */
    public static boolean m110149a(String str, long j11, long j12) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return j11 - Long.parseLong(str) > j12;
        } catch (NumberFormatException unused) {
            C27460v.m110479f("hmsSdk", "isTimeExpired(): Data type conversion error : number format !");
            return true;
        }
    }
}
