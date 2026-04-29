package f00;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p434rd.animation.type.AbstractC29915a;
import com.p434rd.animation.type.AnimationType;
import com.p434rd.animation.type.C29916b;
import com.p434rd.draw.data.Orientation;
import com.p434rd.draw.data.RtlMode;
import com.p434rd.pageindicatorview.C29925R;
import g00.C33204a;
import k00.C35238b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32937a {

    /* renamed from: b */
    public static final int f126925b = 3000;

    /* renamed from: a */
    public C33204a f126926a;

    /* renamed from: b */
    public final RtlMode m133958b(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? RtlMode.Auto : RtlMode.Auto : RtlMode.Off : RtlMode.On;
    }

    /* renamed from: c */
    public void m133959c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C29925R.styleable.PageIndicatorView, 0, 0);
        m133962f(typedArrayObtainStyledAttributes);
        m133961e(typedArrayObtainStyledAttributes);
        m133960d(typedArrayObtainStyledAttributes);
        m133963g(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    public final void m133960d(@NonNull TypedArray typedArray) {
        boolean z11 = typedArray.getBoolean(C29925R.styleable.PageIndicatorView_piv_interactiveAnimation, false);
        long j11 = typedArray.getInt(C29925R.styleable.PageIndicatorView_piv_animationDuration, AbstractC29915a.f113386d);
        if (j11 < 0) {
            j11 = 0;
        }
        AnimationType animationTypeM133957a = m133957a(typedArray.getInt(C29925R.styleable.PageIndicatorView_piv_animationType, AnimationType.NONE.ordinal()));
        RtlMode rtlModeM133958b = m133958b(typedArray.getInt(C29925R.styleable.PageIndicatorView_piv_rtl_mode, RtlMode.Off.ordinal()));
        boolean z12 = typedArray.getBoolean(C29925R.styleable.PageIndicatorView_piv_fadeOnIdle, false);
        long j12 = typedArray.getInt(C29925R.styleable.PageIndicatorView_piv_idleDuration, 3000);
        this.f126926a.m134844B(j11);
        this.f126926a.m134853K(z11);
        this.f126926a.m134845C(animationTypeM133957a);
        this.f126926a.m134862T(rtlModeM133958b);
        this.f126926a.m134849G(z12);
        this.f126926a.m134852J(j12);
    }

    /* renamed from: e */
    public final void m133961e(@NonNull TypedArray typedArray) {
        int color = typedArray.getColor(C29925R.styleable.PageIndicatorView_piv_unselectedColor, Color.parseColor(C29916b.f113390h));
        int color2 = typedArray.getColor(C29925R.styleable.PageIndicatorView_piv_selectedColor, Color.parseColor(C29916b.f113391i));
        this.f126926a.m134868Z(color);
        this.f126926a.m134864V(color2);
    }

    /* renamed from: f */
    public final void m133962f(@NonNull TypedArray typedArray) {
        int resourceId = typedArray.getResourceId(C29925R.styleable.PageIndicatorView_piv_viewPager, -1);
        boolean z11 = typedArray.getBoolean(C29925R.styleable.PageIndicatorView_piv_autoVisibility, true);
        int i11 = 0;
        boolean z12 = typedArray.getBoolean(C29925R.styleable.PageIndicatorView_piv_dynamicCount, false);
        int i12 = typedArray.getInt(C29925R.styleable.PageIndicatorView_piv_count, -1);
        if (i12 == -1) {
            i12 = 3;
        }
        int i13 = typedArray.getInt(C29925R.styleable.PageIndicatorView_piv_select, 0);
        if (i13 >= 0 && (i12 <= 0 || i13 <= i12 - 1)) {
            i11 = i13;
        }
        this.f126926a.m134870a0(resourceId);
        this.f126926a.m134846D(z11);
        this.f126926a.m134848F(z12);
        this.f126926a.m134847E(i12);
        this.f126926a.m134865W(i11);
        this.f126926a.m134866X(i11);
        this.f126926a.m134854L(i11);
    }

    /* renamed from: g */
    public final void m133963g(@NonNull TypedArray typedArray) {
        int i11 = C29925R.styleable.PageIndicatorView_piv_orientation;
        Orientation orientation = Orientation.HORIZONTAL;
        if (typedArray.getInt(i11, orientation.ordinal()) != 0) {
            orientation = Orientation.VERTICAL;
        }
        int dimension = (int) typedArray.getDimension(C29925R.styleable.PageIndicatorView_piv_radius, C35238b.m140242a(6));
        if (dimension < 0) {
            dimension = 0;
        }
        int dimension2 = (int) typedArray.getDimension(C29925R.styleable.PageIndicatorView_piv_padding, C35238b.m140242a(8));
        if (dimension2 < 0) {
            dimension2 = 0;
        }
        float f11 = typedArray.getFloat(C29925R.styleable.PageIndicatorView_piv_scaleFactor, 0.7f);
        if (f11 < 0.3f) {
            f11 = 0.3f;
        } else if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        int dimension3 = (int) typedArray.getDimension(C29925R.styleable.PageIndicatorView_piv_strokeWidth, C35238b.m140242a(1));
        if (dimension3 > dimension) {
            dimension3 = dimension;
        }
        int i12 = this.f126926a.m134871b() == AnimationType.FILL ? dimension3 : 0;
        this.f126926a.m134861S(dimension);
        this.f126926a.m134855M(orientation);
        this.f126926a.m134856N(dimension2);
        this.f126926a.m134863U(f11);
        this.f126926a.m134867Y(i12);
    }

    public C32937a(@NonNull C33204a c33204a) {
        this.f126926a = c33204a;
    }

    /* renamed from: a */
    public final AnimationType m133957a(int i11) {
        switch (i11) {
            case 0:
                return AnimationType.NONE;
            case 1:
                return AnimationType.COLOR;
            case 2:
                return AnimationType.SCALE;
            case 3:
                return AnimationType.WORM;
            case 4:
                return AnimationType.SLIDE;
            case 5:
                return AnimationType.FILL;
            case 6:
                return AnimationType.THIN_WORM;
            case 7:
                return AnimationType.DROP;
            case 8:
                return AnimationType.SWAP;
            case 9:
                return AnimationType.SCALE_DOWN;
            default:
                return AnimationType.NONE;
        }
    }
}
