package cn.bingoogolapple.swipebacklayout;

import android.app.Activity;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.DrawableRes;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cn.bingoogolapple.swipebacklayout.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2623d extends FrameLayout {

    /* renamed from: l */
    public static final String f2053l = "d";

    /* renamed from: m */
    public static final float f2054m = 0.75f;

    /* renamed from: a */
    public Activity f2055a;

    /* renamed from: b */
    public WeakReference<Activity> f2056b;

    /* renamed from: c */
    public ViewGroup f2057c;

    /* renamed from: d */
    public View f2058d;

    /* renamed from: e */
    public ImageView f2059e;

    /* renamed from: f */
    public View f2060f;

    /* renamed from: g */
    public boolean f2061g;

    /* renamed from: h */
    public int f2062h;

    /* renamed from: i */
    public boolean f2063i;

    /* renamed from: j */
    public boolean f2064j;

    /* renamed from: k */
    public boolean f2065k;

    /* renamed from: c */
    public final Bitmap m2037c(View view) {
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache(), 0, 0, C2625f.m2052d(this.f2055a), C2625f.m2051c(this.f2055a) - C2625f.m2050b(this.f2055a));
        view.destroyDrawingCache();
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public void m2035a() {
        Activity activityM2031b;
        if (this.f2065k || this.f2056b != null || (activityM2031b = C2622c.m2030a().m2031b(this.f2055a)) == null) {
            return;
        }
        this.f2056b = new WeakReference<>(activityM2031b);
        ViewGroup viewGroup = (ViewGroup) activityM2031b.getWindow().getDecorView();
        this.f2057c = viewGroup;
        View childAt = viewGroup.getChildAt(0);
        this.f2058d = childAt;
        this.f2057c.removeView(childAt);
        addView(this.f2058d, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: d */
    public void m2038d() {
        View view;
        if (this.f2064j) {
            if (this.f2065k) {
                m2039e(this.f2055a);
            } else {
                View view2 = this.f2058d;
                if (view2 != null) {
                    ViewCompat.setTranslationX(view2, 0.0f);
                }
            }
        } else if (!this.f2065k && (view = this.f2058d) != null) {
            ViewCompat.setTranslationX(view, 0.0f);
        }
        m2047m(false);
    }

    /* renamed from: f */
    public void m2040f(float f2) {
        View view;
        if (!this.f2064j) {
            if (this.f2065k || (view = this.f2058d) == null) {
                return;
            }
            ViewCompat.setTranslationX(view, view.getMeasuredWidth() * (1.0f - f2));
            return;
        }
        if (this.f2065k) {
            m2041g(this.f2055a, f2);
            return;
        }
        View view2 = this.f2058d;
        if (view2 != null) {
            ViewCompat.setTranslationX(view2, view2.getMeasuredWidth() * 0.75f * (1.0f - f2));
        }
    }

    /* renamed from: h */
    public void m2042h(boolean z) {
        this.f2061g = z;
        m2048n();
    }

    /* renamed from: i */
    public void m2043i(boolean z) {
        this.f2063i = z;
    }

    /* renamed from: j */
    public void m2044j(boolean z) {
        this.f2064j = z;
    }

    /* renamed from: k */
    public void m2045k(float f2) {
        if (this.f2061g && this.f2063i) {
            if (this.f2065k) {
                ViewCompat.setAlpha(this, f2);
                return;
            }
            View view = this.f2060f;
            if (view != null) {
                ViewCompat.setAlpha(view, f2);
            }
        }
    }

    /* renamed from: l */
    public void m2046l(@DrawableRes int i2) {
        this.f2062h = i2;
        m2048n();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m2047m(boolean z) {
        WeakReference<Activity> weakReference;
        Activity activity;
        View view;
        ViewGroup.LayoutParams layoutParams;
        if (this.f2065k || (weakReference = this.f2056b) == null || (activity = weakReference.get()) == null || activity.isFinishing() || this.f2057c == null || (view = this.f2058d) == null) {
            return;
        }
        if (z && this.f2059e == null && m2036b((ViewGroup) view)) {
            ImageView imageView = new ImageView(this.f2055a);
            this.f2059e = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            this.f2059e.setImageBitmap(m2037c(this.f2058d));
            addView(this.f2059e, 0, new FrameLayout.LayoutParams(-1, -1));
        }
        removeView(this.f2058d);
        if (!(this.f2058d instanceof BGASwipeBackLayout)) {
            int width = this.f2057c.getWidth();
            int height = this.f2057c.getHeight() - C2625f.m2050b(activity);
            if (!C2625f.m2054f(activity)) {
                width = this.f2057c.getWidth() - C2625f.m2050b(activity);
                height = this.f2057c.getHeight();
            }
            ViewGroup viewGroup = this.f2057c;
            layoutParams = viewGroup instanceof FrameLayout ? new FrameLayout.LayoutParams(width, height) : viewGroup instanceof LinearLayout ? new LinearLayout.LayoutParams(width, height) : viewGroup instanceof RelativeLayout ? new RelativeLayout.LayoutParams(width, height) : null;
        }
        if (layoutParams == null) {
            this.f2057c.addView(this.f2058d, 0);
        } else {
            this.f2057c.addView(this.f2058d, 0, layoutParams);
        }
        this.f2058d = null;
        this.f2056b.clear();
        this.f2056b = null;
    }

    /* renamed from: n */
    public final void m2048n() {
        if (this.f2065k) {
            if (this.f2061g) {
                setBackgroundResource(this.f2062h);
                return;
            } else {
                setBackgroundResource(android.R.color.transparent);
                return;
            }
        }
        if (!this.f2061g) {
            View view = this.f2060f;
            if (view != null) {
                removeView(view);
                return;
            }
            return;
        }
        if (this.f2060f == null) {
            View view2 = new View(getContext());
            this.f2060f = view2;
            addView(view2, getChildCount(), new FrameLayout.LayoutParams(-1, -1));
        }
        this.f2060f.setBackgroundResource(this.f2062h);
    }

    public C2623d(Activity activity) {
        super(activity);
        this.f2061g = true;
        this.f2062h = C2619R.drawable.bga_sbl_shadow;
        this.f2063i = true;
        this.f2064j = true;
        this.f2055a = activity;
        TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowIsTranslucent});
        this.f2065k = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final boolean m2036b(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (C2622c.m2030a().m2033d(childAt)) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && m2036b((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ViewGroup viewGroup;
        super.dispatchDraw(canvas);
        if (!this.f2065k && this.f2059e == null && this.f2058d == null && (viewGroup = this.f2057c) != null) {
            viewGroup.draw(canvas);
        }
    }

    /* renamed from: e */
    public final void m2039e(Activity activity) {
        try {
            Activity activityM2031b = C2622c.m2030a().m2031b(activity);
            if (activityM2031b != null) {
                ViewCompat.setTranslationX(activityM2031b.getWindow().getDecorView(), 0.0f);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public final void m2041g(Activity activity, float f2) {
        try {
            Activity activityM2031b = C2622c.m2030a().m2031b(activity);
            if (activityM2031b != null) {
                ViewCompat.setTranslationX(activityM2031b.getWindow().getDecorView(), (-r3.getMeasuredWidth()) * 0.25f * (1.0f - f2));
            }
        } catch (Exception unused) {
        }
    }
}
