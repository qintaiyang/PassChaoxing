package tg;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tg.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40288g extends C40283b {

    /* renamed from: h */
    public static C40288g f146767h;

    /* renamed from: l */
    public static synchronized C40288g m163648l(Context context) {
        try {
            if (f146767h == null) {
                f146767h = new C40288g(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146767h;
    }

    public C40288g(Context context) {
        super(context);
    }
}
