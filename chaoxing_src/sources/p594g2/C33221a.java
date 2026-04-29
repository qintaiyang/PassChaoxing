package p594g2;

import android.content.Context;
import android.os.SystemClock;
import p056c2.C3086a;
import p731l2.C37308b;
import p774n2.C37848d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33221a {

    /* renamed from: a */
    public static long f127644a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g2.a$a */
    public interface a {
        /* renamed from: a */
        void m134909a(String str);
    }

    /* renamed from: a */
    public static boolean m134907a(Context context) {
        try {
            C37308b.m153502e().m153505b(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (jElapsedRealtime - f127644a < 600) {
                return false;
            }
            f127644a = jElapsedRealtime;
            C3086a.m4967a(context);
            return true;
        } catch (Exception e11) {
            C37848d.m155690e(e11);
            return false;
        }
    }

    /* renamed from: b */
    public static void m134908b(a aVar) {
        C37848d.m155687b(aVar);
    }
}
