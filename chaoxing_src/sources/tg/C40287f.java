package tg;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tg.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40287f extends C40283b {

    /* renamed from: h */
    public static C40287f f146766h;

    /* renamed from: l */
    public static synchronized C40287f m163647l(Context context) {
        try {
            if (f146766h == null) {
                f146766h = new C40287f(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146766h;
    }

    public C40287f(Context context) {
        super(context);
    }
}
