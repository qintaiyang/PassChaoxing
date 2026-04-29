package tg;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tg.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40290i extends C40283b {

    /* renamed from: h */
    public static C40290i f146769h;

    /* renamed from: l */
    public static synchronized C40290i m163650l(Context context) {
        try {
            if (f146769h == null) {
                f146769h = new C40290i(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146769h;
    }

    public C40290i(Context context) {
        super(context);
    }
}
