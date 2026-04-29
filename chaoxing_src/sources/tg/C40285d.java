package tg;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import tg.C40283b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tg.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40285d extends C40283b {

    /* renamed from: i */
    public static C40285d f146763i;

    /* renamed from: h */
    public Map<Long, C40283b.a> f146764h;

    /* renamed from: l */
    public static synchronized C40285d m163645l(Context context) {
        try {
            if (f146763i == null) {
                f146763i = new C40285d(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146763i;
    }

    public C40285d(Context context) {
        super(context);
        this.f146764h = new HashMap();
    }
}
