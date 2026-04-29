package com.baidu.mshield.p181x6.p185e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p186f.C5125f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5112a {
    /* renamed from: a */
    public static boolean m15899a(Context context, String str) {
        return m15903b(context, str, true);
    }

    /* renamed from: b */
    public static boolean m15903b(Context context, String str, boolean z11) {
        try {
            return m15901a(context, str, z11);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return z11;
        }
    }

    /* renamed from: a */
    public static boolean m15901a(Context context, String str, boolean z11) {
        try {
            String strM15777a = new C5106b(context).m15777a(str);
            return TextUtils.isEmpty(strM15777a) ? z11 : new JSONObject(strM15777a).getInt("1") != 0;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return z11;
        }
    }

    /* renamed from: b */
    public static JSONObject m15902b(Context context, String str) {
        try {
            return new JSONObject(new C5106b(context).m15777a(str)).optJSONObject("2");
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return new JSONObject();
        }
    }

    /* renamed from: a */
    public static int m15898a(Context context) {
        try {
            int iM15832o = new C5106b(context).m15832o();
            if (iM15832o <= 0) {
                iM15832o = 60;
            }
            return iM15832o / 60;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return 1;
        }
    }

    /* renamed from: a */
    public static boolean m15900a(Context context, String str, String str2, boolean z11) {
        try {
            JSONObject jSONObjectM15902b = m15902b(context, str);
            return jSONObjectM15902b.has(str2) ? jSONObjectM15902b.optInt(str2, z11 ? 1 : 0) == 1 : z11;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return z11;
        }
    }
}
