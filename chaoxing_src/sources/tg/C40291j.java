package tg;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tg.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40291j extends C40283b {

    /* renamed from: h */
    public static C40291j f146770h;

    /* renamed from: l */
    public static synchronized C40291j m163651l(Context context) {
        try {
            if (f146770h == null) {
                f146770h = new C40291j(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146770h;
    }

    public C40291j(Context context) {
        super(context);
    }
}
