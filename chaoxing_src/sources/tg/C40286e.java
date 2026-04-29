package tg;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tg.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40286e extends C40283b {

    /* renamed from: h */
    public static C40286e f146765h;

    /* renamed from: l */
    public static synchronized C40286e m163646l(Context context) {
        try {
            if (f146765h == null) {
                f146765h = new C40286e(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146765h;
    }

    public C40286e(Context context) {
        super(context);
    }
}
