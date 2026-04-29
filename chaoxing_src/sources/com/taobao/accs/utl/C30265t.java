package com.taobao.accs.utl;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.accs.common.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.utl.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30265t {

    /* renamed from: a */
    private static volatile Long f115184a;

    /* renamed from: b */
    private static volatile Integer f115185b;

    /* renamed from: a */
    public static boolean m122563a() {
        return true;
    }

    /* renamed from: b */
    public static boolean m122564b() {
        return true;
    }

    /* renamed from: c */
    public static boolean m122565c() {
        return true;
    }

    /* renamed from: e */
    public static boolean m122567e() {
        return true;
    }

    /* renamed from: a */
    public static long m122560a(Context context) {
        if (f115184a == null) {
            try {
                f115184a = Long.valueOf(context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getLong(Constants.SP_KEY_LAST_LAUNCH_TIME, 0L));
            } catch (Throwable th2) {
                ALog.m122466e("OrangeAdapter", "getLastActiveTime", th2, new Object[0]);
            }
            ALog.m122465d("OrangeAdapter", "getLastActiveTime", "result", f115184a);
        }
        return f115184a.longValue();
    }

    /* renamed from: d */
    public static long m122566d() {
        if (f115185b == null) {
            f115185b = 10000;
            ALog.m122465d("OrangeAdapter", "getConnectTimeout", "result", f115185b);
        }
        return f115185b.intValue();
    }

    /* renamed from: a */
    public static void m122561a(Context context, long j11) {
        try {
            f115184a = Long.valueOf(j11);
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
            editorEdit.putLong(Constants.SP_KEY_LAST_LAUNCH_TIME, j11);
            editorEdit.apply();
        } catch (Throwable th2) {
            ALog.m122466e("OrangeAdapter", "saveLastActiveTime fail:", th2, "lastLaunchTime", Long.valueOf(j11));
        }
    }

    /* renamed from: a */
    public static void m122562a(Context context, String str, int i11) {
        try {
        } catch (Exception e11) {
            ALog.m122466e("OrangeAdapter", "saveConfigToSP fail:", e11, "key", str, "value", Integer.valueOf(i11));
        }
        if (context == null) {
            ALog.m122467e("OrangeAdapter", "saveTLogOffToSP context null", new Object[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
        editorEdit.putInt(str, i11);
        editorEdit.apply();
        ALog.m122468i("OrangeAdapter", "saveConfigToSP", "key", str, "value", Integer.valueOf(i11));
    }
}
