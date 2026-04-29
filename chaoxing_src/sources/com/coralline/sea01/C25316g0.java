package com.coralline.sea01;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25316g0 {

    /* renamed from: a */
    public static String[] f96362a = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.READ_PHONE_STATE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: a */
    public static void m103516a(Activity activity) {
        if (Build.VERSION.SDK_INT < 23 || ((AppOpsManager) activity.getSystemService("appops")).checkOpNoThrow("android:get_usage_stats", Process.myUid(), activity.getPackageName()) == 0) {
            return;
        }
        activity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
    }

    /* renamed from: a */
    public static void m103517a(Activity activity, Boolean bool) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (bool.booleanValue()) {
                m103516a(activity);
                return;
            }
            SharedPreferences sharedPreferences = activity.getSharedPreferences("everisk_start_flag", 0);
            if (sharedPreferences.getBoolean("EVERISK_FIRST", true)) {
                sharedPreferences.edit().putBoolean("EVERISK_FIRST", false).apply();
                m103516a(activity);
            }
        }
    }

    /* renamed from: a */
    public static void m103518a(Activity activity, String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            strArr = f96362a;
        }
        LinkedList linkedList = new LinkedList();
        if (Build.VERSION.SDK_INT >= 23) {
            for (String str : strArr) {
                if (activity.checkSelfPermission(str) != 0) {
                    linkedList.add(str);
                }
            }
            if (linkedList.isEmpty()) {
                return;
            }
            activity.requestPermissions((String[]) linkedList.toArray(new String[linkedList.size()]), 892746);
        }
    }
}
