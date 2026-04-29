package com.baidu.mshield.p136x0.p138d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.p136x0.p147l.C4576c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4556e {
    /* renamed from: b */
    public static String m12347b(Context context) {
        try {
            C4576c c4576c = new C4576c(context);
            String strM12473f = c4576c.m12473f();
            if (!TextUtils.isEmpty(strM12473f)) {
                return strM12473f;
            }
            if (Build.VERSION.SDK_INT > 25) {
                return "";
            }
            String strM12346a = m12346a(context);
            if (TextUtils.isEmpty("") && TextUtils.isEmpty(strM12346a)) {
                return "";
            }
            byte[] bytes = (":" + strM12346a).getBytes();
            for (int i9 = 0; i9 < bytes.length; i9++) {
                bytes[i9] = (byte) (bytes[i9] ^ 246);
            }
            String strM12062c = C4522e.m12062c(bytes);
            if (TextUtils.isEmpty(strM12062c)) {
                return "";
            }
            c4576c.m12474f(strM12062c);
            return strM12062c;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m12346a(Context context) {
        return EngineImpl.getInstance(context).getPropertyByType("arid");
    }
}
