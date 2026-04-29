package com.baidu.mshield.p169x0.p171d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.p169x0.p180l.C5102c;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5082e {
    /* renamed from: b */
    public static String m15628b(Context context) {
        try {
            C5102c c5102c = new C5102c(context);
            String strM15754f = c5102c.m15754f();
            if (!TextUtils.isEmpty(strM15754f)) {
                return strM15754f;
            }
            if (Build.VERSION.SDK_INT > 25) {
                return "";
            }
            String strM15627a = m15627a(context);
            if (TextUtils.isEmpty("") && TextUtils.isEmpty(strM15627a)) {
                return "";
            }
            byte[] bytes = ("" + Constants.COLON_SEPARATOR + strM15627a).getBytes();
            for (int i11 = 0; i11 < bytes.length; i11++) {
                bytes[i11] = (byte) (bytes[i11] ^ 246);
            }
            String strM15343c = C5048e.m15343c(bytes);
            if (TextUtils.isEmpty(strM15343c)) {
                return "";
            }
            c5102c.m15755f(strM15343c);
            return strM15343c;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static String m15627a(Context context) {
        return EngineImpl.getInstance(context).getPropertyByType("arid");
    }
}
