package com.baidu.xclient.gdid.p206j;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p157b.C5035a;

/* renamed from: com.baidu.xclient.gdid.j.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5383a {
    /* renamed from: a */
    public static String m17121a(Context context) {
        try {
            String strM15287c = C5035a.m15287c(context);
            if (TextUtils.isEmpty(strM15287c)) {
                return C5035a.m15286b(context);
            }
            return strM15287c;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return "";
        }
    }
}
