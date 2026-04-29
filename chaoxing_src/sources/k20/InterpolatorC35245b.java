package k20;

import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32697a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k20.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class InterpolatorC35245b implements Interpolator {

    /* renamed from: b */
    public static int f133138b = 0;

    /* renamed from: c */
    public static int f133139c = 1;

    /* renamed from: d */
    public static float f133140d = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: e */
    public static final float f133141e = 8.0f;

    /* renamed from: f */
    public static final float f133142f;

    /* renamed from: g */
    public static final float f133143g;

    /* renamed from: a */
    public int f133144a;

    /* renamed from: a */
    public static boolean m140255a(@NonNull View view, PointF pointF, boolean z11) {
        if (view.canScrollVertically(1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !m140260f(view)) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (m140261g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    Object tag = childAt.getTag(C30134R.id.srl_tag);
                    if ("fixed".equals(tag) || "fixed-top".equals(tag)) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean zM140255a = m140255a(childAt, pointF, z11);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return zM140255a;
                }
            }
        }
        return z11 || view.canScrollVertically(-1);
    }

    /* renamed from: b */
    public static boolean m140256b(@NonNull View view, PointF pointF) {
        if (view.canScrollVertically(-1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(view instanceof ViewGroup) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        PointF pointF2 = new PointF();
        for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            if (m140261g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                Object tag = childAt.getTag(C30134R.id.srl_tag);
                if ("fixed".equals(tag) || "fixed-bottom".equals(tag)) {
                    return false;
                }
                pointF.offset(pointF2.x, pointF2.y);
                boolean zM140256b = m140256b(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return zM140256b;
            }
        }
        return true;
    }

    /* renamed from: i */
    public static float m140263i(int i11) {
        return i11 / f133140d;
    }

    /* renamed from: c */
    public static int m140257c(float f11) {
        return (int) ((f11 * f133140d) + 0.5f);
    }

    /* renamed from: d */
    public static void m140258d(View view, int i11) {
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i11);
            return;
        }
        if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i11);
            return;
        }
        if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i11);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).fling(i11);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i11);
        }
    }

    /* renamed from: e */
    public static boolean m140259e(View view) {
        if (view instanceof InterfaceC32697a) {
            return false;
        }
        return m140260f(view) || (view instanceof ViewPager) || (view instanceof NestedScrollingParent);
    }

    /* renamed from: f */
    public static boolean m140260f(View view) {
        if (view instanceof InterfaceC32697a) {
            return false;
        }
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof ScrollingView) || (view instanceof WebView) || (view instanceof NestedScrollingChild);
    }

    /* renamed from: k */
    public static float m140265k(float f11) {
        float f12 = f11 * 8.0f;
        return f12 < 1.0f ? f12 - (1.0f - ((float) Math.exp(-f12))) : ((1.0f - ((float) Math.exp(1.0f - f12))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        if (this.f133144a == f133139c) {
            float f12 = 1.0f - f11;
            return 1.0f - (f12 * f12);
        }
        float fM140265k = f133142f * m140265k(f11);
        return fM140265k > 0.0f ? fM140265k + f133143g : fM140265k;
    }

    static {
        float fM140265k = 1.0f / m140265k(1.0f);
        f133142f = fM140265k;
        f133143g = 1.0f - (fM140265k * m140265k(1.0f));
    }

    public InterpolatorC35245b(int i11) {
        this.f133144a = i11;
    }

    /* renamed from: g */
    public static boolean m140261g(@NonNull View view, @NonNull View view2, float f11, float f12, PointF pointF) {
        boolean z11;
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f11, f12};
        fArr[0] = (view.getScrollX() - view2.getLeft()) + f11;
        float scrollY = fArr[1] + (view.getScrollY() - view2.getTop());
        fArr[1] = scrollY;
        float f13 = fArr[0];
        if (f13 >= 0.0f && scrollY >= 0.0f && f13 < view2.getWidth() && fArr[1] < view2.getHeight()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && pointF != null) {
            pointF.set(fArr[0] - f11, fArr[1] - f12);
        }
        return z11;
    }

    /* renamed from: h */
    public static int m140262h(View view) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i11 = layoutParams.height;
        if (i11 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, iMakeMeasureSpec);
        return view.getMeasuredHeight();
    }

    /* renamed from: j */
    public static void m140264j(@NonNull AbsListView absListView, int i11) {
        absListView.scrollListBy(i11);
    }
}
