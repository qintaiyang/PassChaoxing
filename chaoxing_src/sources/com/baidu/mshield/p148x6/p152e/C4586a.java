package com.baidu.mshield.p148x6.p152e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p153f.C4599f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4586a {
    /* renamed from: a */
    public static boolean m12618a(Context context, String str) {
        return m12622b(context, str, true);
    }

    /* renamed from: b */
    public static boolean m12622b(Context context, String str, boolean z9) {
        try {
            return m12620a(context, str, z9);
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return z9;
        }
    }

    /* renamed from: a */
    public static boolean m12620a(Context context, String str, boolean z9) {
        try {
            String strM12496a = new C4580b(context).m12496a(str);
            return TextUtils.isEmpty(strM12496a) ? z9 : new JSONObject(strM12496a).getInt("1") != 0;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return z9;
        }
    }

    /* renamed from: b */
    public static JSONObject m12621b(Context context, String str) {
        try {
            return new JSONObject(new C4580b(context).m12496a(str)).optJSONObject("2");
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return new JSONObject();
        }
    }

    /* renamed from: a */
    public static int m12617a(Context context) {
        try {
            int iM12551o = new C4580b(context).m12551o();
            if (iM12551o <= 0) {
                iM12551o = 60;
            }
            return iM12551o / 60;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return 1;
        }
    }

    /* renamed from: a */
    public static boolean m12619a(Context context, String str, String str2, boolean z9) {
        try {
            JSONObject jSONObjectM12621b = m12621b(context, str);
            return jSONObjectM12621b.has(str2) ? jSONObjectM12621b.optInt(str2, z9 ? 1 : 0) == 1 : z9;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return z9;
        }
    }
}
