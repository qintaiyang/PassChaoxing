package com.alipay.apmobilesecuritysdk.p083f;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;
import p319q2.C6671a;
import p329r2.C6744c;
import p350t2.C7236b;
import p350t2.C7237c;
import p350t2.C7239e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3957a {
    /* renamed from: a */
    public static String m8679a(Context context, String str, String str2) {
        if (context != null && !C6671a.m22033d(str) && !C6671a.m22033d(str2)) {
            try {
                String strM24223a = C7239e.m24223a(context, str, str2, "");
                if (C6671a.m22033d(strM24223a)) {
                    return null;
                }
                return C6744c.m22177e(C6744c.m22173a(), strM24223a);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m8680a(String str, String str2) {
        synchronized (C3957a.class) {
            if (!C6671a.m22033d(str) && !C6671a.m22033d(str2)) {
                try {
                    String strM24219a = C7236b.m24219a(str);
                    if (!C6671a.m22033d(strM24219a)) {
                        String string = new JSONObject(strM24219a).getString(str2);
                        if (!C6671a.m22033d(string)) {
                            return C6744c.m22177e(C6744c.m22173a(), string);
                        }
                    }
                } catch (Throwable unused) {
                    return null;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static void m8681a(Context context, String str, String str2, String str3) {
        if (C6671a.m22033d(str) || C6671a.m22033d(str2) || context == null) {
            return;
        }
        try {
            String strM22174b = C6744c.m22174b(C6744c.m22173a(), str3);
            HashMap map = new HashMap();
            map.put(str2, strM22174b);
            C7239e.m24224b(context, str, map);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m8682a(String str, String str2, String str3) {
        synchronized (C3957a.class) {
            try {
                if (C6671a.m22033d(str) || C6671a.m22033d(str2)) {
                    return;
                }
                try {
                    String strM24219a = C7236b.m24219a(str);
                    JSONObject jSONObject = new JSONObject();
                    if (C6671a.m22036g(strM24219a)) {
                        try {
                            jSONObject = new JSONObject(strM24219a);
                        } catch (Exception unused) {
                            jSONObject = new JSONObject();
                        }
                    }
                    jSONObject.put(str2, C6744c.m22174b(C6744c.m22173a(), str3));
                    jSONObject.toString();
                    try {
                        System.clearProperty(str);
                    } catch (Throwable unused2) {
                    }
                    if (C7237c.m24221b()) {
                        String str4 = ".SystemConfig" + File.separator + str;
                        if (C7237c.m24221b()) {
                            File file = new File(Environment.getExternalStorageDirectory(), str4);
                            if (file.exists() && file.isFile()) {
                                file.delete();
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
