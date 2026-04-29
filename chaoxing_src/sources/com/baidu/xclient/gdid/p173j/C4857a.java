package com.baidu.xclient.gdid.p173j;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p124b.C4509a;

/* renamed from: com.baidu.xclient.gdid.j.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4857a {
    /* renamed from: a */
    public static String m13840a(Context context) {
        try {
            String strM12006c = C4509a.m12006c(context);
            if (TextUtils.isEmpty(strM12006c)) {
                return C4509a.m12005b(context);
            }
            return strM12006c;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return "";
        }
    }
}
