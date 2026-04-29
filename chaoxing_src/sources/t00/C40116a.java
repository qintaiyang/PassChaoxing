package t00;

import com.rkcloud.conferenceengine.device.action.Telephony;
import u00.C40409a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C40116a {

    /* renamed from: a */
    public static final C40116a f146223a = new C40116a();

    /* renamed from: b */
    public static boolean f146224b;

    /* renamed from: c */
    public static long f146225c;

    /* renamed from: b */
    public static final void m163092b(int i11) {
        boolean z11 = i11 != 0;
        if (z11) {
            if (!f146224b) {
                C40409a.f147332a.m164261l("incall");
                C40409a.m164250c(new Telephony("incall", null, 0L, 6, null));
            }
            f146225c = System.currentTimeMillis();
        } else {
            C40409a.f147332a.m164261l("endcall");
            C40409a.m164250c(new Telephony("endcall", null, 0L, 6, null));
        }
        f146224b = z11;
    }

    /* renamed from: a */
    public final long m163093a() {
        return f146225c;
    }
}
