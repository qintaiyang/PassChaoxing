package com.efs.sdk.fluttersdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FlutterManager {
    public static final String TAG = "FlutterManager";

    /* renamed from: a */
    private static EfsReporter f97299a = null;

    /* renamed from: b */
    private static FlutterConfigManager f97300b = null;

    /* renamed from: c */
    private static Context f97301c = null;
    public static boolean isDebug = true;

    public static Map<String, Object> getCloudConfig() {
        FlutterConfigManager flutterConfigManager = f97300b;
        if (flutterConfigManager != null) {
            return flutterConfigManager.getCloudConfig();
        }
        return null;
    }

    public static FlutterConfigManager getFlutterConfigManager() {
        return f97300b;
    }

    public static long getLongValue(String str) {
        Context context = f97301c;
        if (context == null) {
            Log.m104355e(TAG, "Flutter Manager not init!");
            return 0L;
        }
        try {
            return context.getSharedPreferences("efs_flutter_bridge", 0).getLong(str, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static Map<String, Object> getNativeParams() {
        FlutterConfigManager flutterConfigManager = f97300b;
        if (flutterConfigManager != null) {
            return flutterConfigManager.getNativeParams();
        }
        return null;
    }

    public static EfsReporter getReporter() {
        return f97299a;
    }

    public static void init(Context context, EfsReporter efsReporter) {
        if (context == null || efsReporter == null) {
            Log.m104355e(TAG, "init Flutter manager error! parameter is null!");
            return;
        }
        f97301c = context;
        f97299a = efsReporter;
        f97300b = new FlutterConfigManager(context, efsReporter);
    }

    public static boolean putLongValue(String str, long j11) {
        Context context = f97301c;
        if (context == null) {
            Log.m104355e(TAG, "Flutter Manager not init!");
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("efs_flutter_bridge", 0).edit();
            editorEdit.putLong(str, j11);
            editorEdit.apply();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
