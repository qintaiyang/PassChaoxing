package tc;

import android.content.Context;
import android.util.DisplayMetrics;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40271b {

    /* renamed from: a */
    public static DisplayMetrics f146647a;

    /* renamed from: b */
    public static int m163509b(Context context, float f11) {
        if (context == null) {
            return (int) f11;
        }
        m163510c(context);
        return (int) (f11 * f146647a.density);
    }

    /* renamed from: c */
    public static DisplayMetrics m163510c(Context context) {
        if (f146647a == null) {
            f146647a = context.getResources().getDisplayMetrics();
        }
        return f146647a;
    }

    /* renamed from: a */
    public static int m163508a(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: d */
    public static int m163511d(Context context) {
        m163510c(context);
        return f146647a.heightPixels;
    }

    /* renamed from: e */
    public static int m163512e(Context context, float f11) {
        return (int) ((f11 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
