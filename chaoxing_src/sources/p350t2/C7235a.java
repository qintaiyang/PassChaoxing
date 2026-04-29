package p350t2;

import android.content.Context;
import java.util.HashMap;
import p319q2.C6671a;
import p329r2.C6744c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7235a {
    /* renamed from: a */
    public static String m24217a(Context context, String str, String str2) {
        String strM24223a;
        synchronized (C7235a.class) {
            String strM22177e = null;
            if (context != null) {
                if (!C6671a.m22033d(str) && !C6671a.m22033d(str2)) {
                    try {
                        strM24223a = C7239e.m24223a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (!C6671a.m22033d(strM24223a)) {
                        strM22177e = C6744c.m22177e(C6744c.m22173a(), strM24223a);
                        return strM22177e;
                    }
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public static void m24218b(Context context, String str, String str2, String str3) {
        synchronized (C7235a.class) {
            try {
                if (C6671a.m22033d(str) || C6671a.m22033d(str2) || context == null) {
                    return;
                }
                try {
                    String strM22174b = C6744c.m22174b(C6744c.m22173a(), str3);
                    HashMap map = new HashMap();
                    map.put(str2, strM22174b);
                    C7239e.m24224b(context, str, map);
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
