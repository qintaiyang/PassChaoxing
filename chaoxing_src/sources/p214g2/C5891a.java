package p214g2;

import android.content.Context;
import android.os.SystemClock;
import p026c2.C2655a;
import p264l2.C6121b;
import p284n2.C6271d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5891a {

    /* renamed from: a */
    public static long f18519a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g2.a$a */
    public interface a {
        /* renamed from: a */
        void m19898a(String str);
    }

    /* renamed from: a */
    public static boolean m19896a(Context context) {
        try {
            C6121b.m20536e().m20539b(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (jElapsedRealtime - f18519a < 600) {
                return false;
            }
            f18519a = jElapsedRealtime;
            C2655a.m2061a(context);
            return true;
        } catch (Exception e10) {
            C6271d.m20878e(e10);
            return false;
        }
    }

    /* renamed from: b */
    public static void m19897b(a aVar) {
        C6271d.m20875b(aVar);
    }
}
