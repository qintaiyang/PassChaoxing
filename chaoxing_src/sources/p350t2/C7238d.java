package p350t2;

import android.content.Context;
import java.util.HashMap;
import p319q2.C6671a;
import p329r2.C6744c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7238d {
    /* renamed from: a */
    public static synchronized void m24222a(Context context, String str, String str2, String str3) {
        if (!C6671a.m22033d(str)) {
            if (!C6671a.m22033d(str2) && context != null) {
                try {
                    String strM22174b = C6744c.m22174b(C6744c.m22173a(), str3);
                    HashMap map = new HashMap();
                    map.put(str2, strM22174b);
                    C7239e.m24224b(context, str, map);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
