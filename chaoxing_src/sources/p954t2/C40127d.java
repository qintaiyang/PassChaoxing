package p954t2;

import android.content.Context;
import java.util.HashMap;
import p871q2.C39171a;
import p907r2.C39382c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40127d {
    /* renamed from: a */
    public static synchronized void m163119a(Context context, String str, String str2, String str3) {
        if (!C39171a.m159571d(str)) {
            if (!C39171a.m159571d(str2) && context != null) {
                try {
                    String strM160169b = C39382c.m160169b(C39382c.m160168a(), str3);
                    HashMap map = new HashMap();
                    map.put(str2, strM160169b);
                    C40128e.m163121b(context, str, map);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
