package com.umeng.p465ut.p466a.p467a;

import android.text.TextUtils;
import com.umeng.p465ut.p466a.p469c.C31509d;
import com.umeng.p465ut.p466a.p469c.C31510e;
import com.umeng.p465ut.p470b.p471a.p472a.C31511a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31498b {
    /* renamed from: b */
    public static String m127244b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(C31511a.m127272a(C31509d.m127260b(str.getBytes()), 2), "UTF-8");
        } catch (Exception e11) {
            C31510e.m127264a("", e11, new Object[0]);
            return "";
        }
    }
}
