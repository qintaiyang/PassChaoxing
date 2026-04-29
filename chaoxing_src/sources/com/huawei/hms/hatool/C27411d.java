package com.huawei.hms.hatool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ApplySharedPref"})
/* renamed from: com.huawei.hms.hatool.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27411d {
    /* renamed from: a */
    public static long m110157a(Context context, String str, String str2, long j11) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C27460v.m110479f("hmsSdk", "context is null or spName empty or spkey is empty");
            return j11;
        }
        SharedPreferences sharedPreferencesM110161b = m110161b(context, str);
        return sharedPreferencesM110161b != null ? sharedPreferencesM110161b.getLong(str2, j11) : j11;
    }

    /* renamed from: b */
    private static SharedPreferences m110161b(Context context, String str) {
        return context.getSharedPreferences(m110164c(context, str), 0);
    }

    /* renamed from: a */
    public static String m110158a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C27460v.m110479f("hmsSdk", "context is null or spName empty or spkey is empty");
            return str3;
        }
        SharedPreferences sharedPreferencesM110161b = m110161b(context, str);
        return sharedPreferencesM110161b != null ? sharedPreferencesM110161b.getString(str2, str3) : str3;
    }

    /* renamed from: b */
    public static void m110162b(Context context, String str, String str2, long j11) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C27460v.m110479f("hmsSdk", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences sharedPreferencesM110161b = m110161b(context, str);
        if (sharedPreferencesM110161b != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM110161b.edit();
            editorEdit.putLong(str2, j11);
            editorEdit.commit();
        }
    }

    /* renamed from: a */
    public static Map<String, ?> m110159a(Context context, String str) {
        return m110161b(context, str).getAll();
    }

    /* renamed from: b */
    public static void m110163b(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C27460v.m110478e("hmsSdk", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences sharedPreferencesM110161b = m110161b(context, str);
        if (sharedPreferencesM110161b != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM110161b.edit();
            editorEdit.putString(str2, str3);
            editorEdit.commit();
        }
    }

    /* renamed from: c */
    public static String m110164c(Context context, String str) {
        String packageName = context.getPackageName();
        String strM110121n = AbstractC27404a1.m110121n("_hms_config_tag", "oper");
        if (TextUtils.isEmpty(strM110121n)) {
            return "hms_" + str + "_" + packageName;
        }
        return "hms_" + str + "_" + packageName + "_" + strM110121n;
    }

    /* renamed from: a */
    public static void m110160a(Context context, String str, String... strArr) {
        if (context == null || TextUtils.isEmpty(str)) {
            C27460v.m110479f("hmsSdk", "clearData(): parameter error.context,spname");
            return;
        }
        if (strArr == null) {
            C27460v.m110479f("hmsSdk", "clearData(): No data need to be deleted,keys is null");
            return;
        }
        SharedPreferences sharedPreferencesM110161b = m110161b(context, str);
        if (sharedPreferencesM110161b != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM110161b.edit();
            if (strArr.length == 0) {
                editorEdit.clear();
                editorEdit.commit();
                return;
            }
            for (String str2 : strArr) {
                if (sharedPreferencesM110161b.contains(str2)) {
                    editorEdit.remove(str2);
                    editorEdit.commit();
                }
            }
        }
    }
}
