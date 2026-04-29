package ie;

import android.content.Context;
import android.util.DisplayMetrics;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ie.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33961g {
    @Deprecated
    /* renamed from: a */
    public static int m137143a(Context context, float dp2) {
        return (int) Math.ceil(dp2 * context.getResources().getDisplayMetrics().density);
    }

    @Deprecated
    /* renamed from: b */
    public static int m137144b(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    @Deprecated
    /* renamed from: c */
    public static int m137145c(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return (int) Math.ceil(displayMetrics.heightPixels / displayMetrics.density);
    }

    @Deprecated
    /* renamed from: d */
    public static int m137146d(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    @Deprecated
    /* renamed from: e */
    public static int m137147e(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return (int) Math.ceil(displayMetrics.widthPixels / displayMetrics.density);
    }

    @Deprecated
    /* renamed from: f */
    public static int m137148f(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @Deprecated
    /* renamed from: g */
    public static int m137149g(Context context, int px2) {
        return (int) Math.ceil(px2 / context.getResources().getDisplayMetrics().density);
    }

    @Deprecated
    /* renamed from: h */
    public static int m137150h(Context context, float px2) {
        return (int) Math.ceil(px2 / context.getResources().getDisplayMetrics().scaledDensity);
    }

    @Deprecated
    /* renamed from: i */
    public static int m137151i(Context context, float sp2) {
        return (int) Math.ceil(sp2 * context.getResources().getDisplayMetrics().scaledDensity);
    }
}
