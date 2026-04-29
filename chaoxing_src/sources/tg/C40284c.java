package tg;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40284c extends C40283b {

    /* renamed from: h */
    public static C40284c f146762h;

    /* renamed from: l */
    public static synchronized C40284c m163644l(Context context) {
        try {
            if (f146762h == null) {
                f146762h = new C40284c(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146762h;
    }

    public C40284c(Context context) {
        super(context);
    }
}
