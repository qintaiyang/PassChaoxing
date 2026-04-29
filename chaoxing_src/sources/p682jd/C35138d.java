package p682jd;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import androidx.annotation.ColorInt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jd.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35138d {

    /* renamed from: a */
    public Float f132692a;

    /* renamed from: b */
    public Integer f132693b;

    /* renamed from: c */
    @ColorInt
    public Integer f132694c;

    /* renamed from: e */
    public static C35138d m139334e(float f11) {
        C35138d c35138d = new C35138d();
        c35138d.f132692a = Float.valueOf(f11);
        return c35138d;
    }

    /* renamed from: f */
    public static C35138d m139335f(float f11, int i11, @ColorInt int i12) {
        C35138d c35138d = new C35138d();
        c35138d.f132692a = Float.valueOf(f11);
        c35138d.f132693b = Integer.valueOf(i11);
        c35138d.f132694c = Integer.valueOf(i12);
        return c35138d;
    }

    /* renamed from: g */
    public static C35138d m139336g(int i11, @ColorInt int i12) {
        C35138d c35138d = new C35138d();
        c35138d.f132693b = Integer.valueOf(i11);
        c35138d.f132694c = Integer.valueOf(i12);
        return c35138d;
    }

    /* renamed from: a */
    public Drawable m139337a(Drawable drawable) {
        if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            Float f11 = this.f132692a;
            if (f11 != null) {
                gradientDrawable.setCornerRadius(f11.floatValue());
            }
            Integer num = this.f132693b;
            if (num != null && this.f132694c != null) {
                gradientDrawable.setStroke(num.intValue(), this.f132694c.intValue());
            }
        }
        return drawable;
    }

    /* renamed from: b */
    public GradientDrawable m139338b(@ColorInt int i11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i11);
        Float f11 = this.f132692a;
        if (f11 != null) {
            gradientDrawable.setCornerRadius(f11.floatValue());
        }
        Integer num = this.f132693b;
        if (num != null && this.f132694c != null) {
            gradientDrawable.setStroke(num.intValue(), this.f132694c.intValue());
        }
        return gradientDrawable;
    }

    /* renamed from: c */
    public Drawable m139339c(@ColorInt int i11, @ColorInt int i12) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, m139338b(i12));
        stateListDrawable.addState(new int[0], m139338b(i11));
        return stateListDrawable;
    }

    /* renamed from: d */
    public Drawable m139340d(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, m139337a(drawable2));
        stateListDrawable.addState(new int[0], m139337a(drawable));
        return stateListDrawable;
    }
}
