package com.alipay.apmobilesecuritysdk.p116f;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;
import p871q2.C39171a;
import p907r2.C39382c;
import p954t2.C40125b;
import p954t2.C40126c;
import p954t2.C40128e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4483a {
    /* renamed from: a */
    public static String m11961a(Context context, String str, String str2) {
        if (context != null && !C39171a.m159571d(str) && !C39171a.m159571d(str2)) {
            try {
                String strM163120a = C40128e.m163120a(context, str, str2, "");
                if (C39171a.m159571d(strM163120a)) {
                    return null;
                }
                return C39382c.m160172e(C39382c.m160168a(), strM163120a);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m11962a(String str, String str2) {
        synchronized (C4483a.class) {
            if (!C39171a.m159571d(str) && !C39171a.m159571d(str2)) {
                try {
                    String strM163116a = C40125b.m163116a(str);
                    if (!C39171a.m159571d(strM163116a)) {
                        String string = new JSONObject(strM163116a).getString(str2);
                        if (!C39171a.m159571d(string)) {
                            return C39382c.m160172e(C39382c.m160168a(), string);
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
    public static void m11963a(Context context, String str, String str2, String str3) {
        if (C39171a.m159571d(str) || C39171a.m159571d(str2) || context == null) {
            return;
        }
        try {
            String strM160169b = C39382c.m160169b(C39382c.m160168a(), str3);
            HashMap map = new HashMap();
            map.put(str2, strM160169b);
            C40128e.m163121b(context, str, map);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m11964a(String str, String str2, String str3) {
        synchronized (C4483a.class) {
            try {
                if (C39171a.m159571d(str) || C39171a.m159571d(str2)) {
                    return;
                }
                try {
                    String strM163116a = C40125b.m163116a(str);
                    JSONObject jSONObject = new JSONObject();
                    if (C39171a.m159574g(strM163116a)) {
                        try {
                            jSONObject = new JSONObject(strM163116a);
                        } catch (Exception unused) {
                            jSONObject = new JSONObject();
                        }
                    }
                    jSONObject.put(str2, C39382c.m160169b(C39382c.m160168a(), str3));
                    jSONObject.toString();
                    try {
                        System.clearProperty(str);
                    } catch (Throwable unused2) {
                    }
                    if (C40126c.m163118b()) {
                        String str4 = ".SystemConfig" + File.separator + str;
                        if (C40126c.m163118b()) {
                            File file = new File(Environment.getExternalStorageDirectory(), str4);
                            if (file.exists() && file.isFile()) {
                                file.delete();
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
