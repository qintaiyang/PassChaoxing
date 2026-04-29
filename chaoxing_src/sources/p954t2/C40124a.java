package p954t2;

import android.content.Context;
import java.util.HashMap;
import p871q2.C39171a;
import p907r2.C39382c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40124a {
    /* renamed from: a */
    public static String m163114a(Context context, String str, String str2) {
        String strM163120a;
        synchronized (C40124a.class) {
            String strM160172e = null;
            if (context != null) {
                if (!C39171a.m159571d(str) && !C39171a.m159571d(str2)) {
                    try {
                        strM163120a = C40128e.m163120a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (!C39171a.m159571d(strM163120a)) {
                        strM160172e = C39382c.m160172e(C39382c.m160168a(), strM163120a);
                        return strM160172e;
                    }
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public static void m163115b(Context context, String str, String str2, String str3) {
        synchronized (C40124a.class) {
            try {
                if (C39171a.m159571d(str) || C39171a.m159571d(str2) || context == null) {
                    return;
                }
                try {
                    String strM160169b = C39382c.m160169b(C39382c.m160168a(), str3);
                    HashMap map = new HashMap();
                    map.put(str2, strM160169b);
                    C40128e.m163121b(context, str, map);
                } catch (Throwable unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
