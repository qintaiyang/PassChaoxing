package com.umeng.p465ut.p466a.p468b;

import android.text.TextUtils;
import com.umeng.p465ut.p466a.p469c.C31507b;
import com.umeng.p465ut.p466a.p469c.C31510e;
import com.umeng.p465ut.p470b.p471a.p472a.C31511a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31499a {

    /* renamed from: a */
    public int f120926a = -1;
    public long timestamp = 0;
    public String signature = "";
    public byte[] data = null;

    /* renamed from: b */
    public long f120927b = 0;

    /* renamed from: a */
    public static boolean m127245a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                C31510e.m127268b("", "result", str, "signature", str2);
                if (str2.equals(C31511a.m127271a(C31507b.m127256c(str).getBytes(), 2))) {
                    C31510e.m127265a("", "signature is ok");
                    return true;
                }
                C31510e.m127265a("", "signature is error");
            }
        } catch (Exception e11) {
            C31510e.m127265a("", e11);
        }
        return false;
    }
}
