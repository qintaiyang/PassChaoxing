package tg;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tg.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40289h extends C40283b {

    /* renamed from: h */
    public static C40289h f146768h;

    /* renamed from: l */
    public static synchronized C40289h m163649l(Context context) {
        try {
            if (f146768h == null) {
                f146768h = new C40289h(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146768h;
    }

    public C40289h(Context context) {
        super(context);
    }
}
