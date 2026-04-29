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
public class C3218d extends FrameLayout {

    /* renamed from: l */
    public static final String f3994l = "d";

    /* renamed from: m */
    public static final float f3995m = 0.75f;

    /* renamed from: a */
    public Activity f3996a;

    /* renamed from: b */
    public WeakReference<Activity> f3997b;

    /* renamed from: c */
    public ViewGroup f3998c;

    /* renamed from: d */
    public View f3999d;

    /* renamed from: e */
    public ImageView f4000e;

    /* renamed from: f */
    public View f4001f;

    /* renamed from: g */
    public boolean f4002g;

    /* renamed from: h */
    public int f4003h;

    /* renamed from: i */
    public boolean f4004i;

    /* renamed from: j */
    public boolean f4005j;

    /* renamed from: k */
    public boolean f4006k;

    /* renamed from: c */
    public final Bitmap m5633c(View view) {
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache(), 0, 0, C3220f.m5648d(this.f3996a), C3220f.m5647c(this.f3996a) - C3220f.m5646b(this.f3996a));
        view.destroyDrawingCache();
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public void m5631a() {
        Activity activityM5627b;
        if (this.f4006k || this.f3997b != null || (activityM5627b = C3217c.m5626a().m5627b(this.f3996a)) == null) {
            return;
        }
        this.f3997b = new WeakReference<>(activityM5627b);
        ViewGroup viewGroup = (ViewGroup) activityM5627b.getWindow().getDecorView();
        this.f3998c = viewGroup;
        View childAt = viewGroup.getChildAt(0);
        this.f3999d = childAt;
        this.f3998c.removeView(childAt);
        addView(this.f3999d, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: d */
    public void m5634d() {
        View view;
        if (this.f4005j) {
            if (this.f4006k) {
                m5635e(this.f3996a);
            } else {
                View view2 = this.f3999d;
                if (view2 != null) {
                    ViewCompat.setTranslationX(view2, 0.0f);
                }
            }
        } else if (!this.f4006k && (view = this.f3999d) != null) {
            ViewCompat.setTranslationX(view, 0.0f);
        }
        m5643m(false);
    }

    /* renamed from: f */
    public void m5636f(float f11) {
        View view;
        if (!this.f4005j) {
            if (this.f4006k || (view = this.f3999d) == null) {
                return;
            }
            ViewCompat.setTranslationX(view, view.getMeasuredWidth() * (1.0f - f11));
            return;
        }
        if (this.f4006k) {
            m5637g(this.f3996a, f11);
            return;
        }
        View view2 = this.f3999d;
        if (view2 != null) {
            ViewCompat.setTranslationX(view2, view2.getMeasuredWidth() * 0.75f * (1.0f - f11));
        }
    }

    /* renamed from: h */
    public void m5638h(boolean z11) {
        this.f4002g = z11;
        m5644n();
    }

    /* renamed from: i */
    public void m5639i(boolean z11) {
        this.f4004i = z11;
    }

    /* renamed from: j */
    public void m5640j(boolean z11) {
        this.f4005j = z11;
    }

    /* renamed from: k */
    public void m5641k(float f11) {
        if (this.f4002g && this.f4004i) {
            if (this.f4006k) {
                ViewCompat.setAlpha(this, f11);
                return;
            }
            View view = this.f4001f;
            if (view != null) {
                ViewCompat.setAlpha(view, f11);
            }
        }
    }

    /* renamed from: l */
    public void m5642l(@DrawableRes int i11) {
        this.f4003h = i11;
        m5644n();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m5643m(boolean z11) {
        WeakReference<Activity> weakReference;
        Activity activity;
        View view;
        ViewGroup.LayoutParams layoutParams;
        if (this.f4006k || (weakReference = this.f3997b) == null || (activity = weakReference.get()) == null || activity.isFinishing() || this.f3998c == null || (view = this.f3999d) == null) {
            return;
        }
        if (z11 && this.f4000e == null && m5632b((ViewGroup) view)) {
            ImageView imageView = new ImageView(this.f3996a);
            this.f4000e = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            this.f4000e.setImageBitmap(m5633c(this.f3999d));
            addView(this.f4000e, 0, new FrameLayout.LayoutParams(-1, -1));
        }
        removeView(this.f3999d);
        if (!(this.f3999d instanceof BGASwipeBackLayout)) {
            int width = this.f3998c.getWidth();
            int height = this.f3998c.getHeight() - C3220f.m5646b(activity);
            if (!C3220f.m5650f(activity)) {
                width = this.f3998c.getWidth() - C3220f.m5646b(activity);
                height = this.f3998c.getHeight();
            }
            ViewGroup viewGroup = this.f3998c;
            layoutParams = viewGroup instanceof FrameLayout ? new FrameLayout.LayoutParams(width, height) : viewGroup instanceof LinearLayout ? new LinearLayout.LayoutParams(width, height) : viewGroup instanceof RelativeLayout ? new RelativeLayout.LayoutParams(width, height) : null;
        }
        if (layoutParams == null) {
            this.f3998c.addView(this.f3999d, 0);
        } else {
            this.f3998c.addView(this.f3999d, 0, layoutParams);
        }
        this.f3999d = null;
        this.f3997b.clear();
        this.f3997b = null;
    }

    /* renamed from: n */
    public final void m5644n() {
        if (this.f4006k) {
            if (this.f4002g) {
                setBackgroundResource(this.f4003h);
                return;
            } else {
                setBackgroundResource(android.R.color.transparent);
                return;
            }
        }
        if (!this.f4002g) {
            View view = this.f4001f;
            if (view != null) {
                removeView(view);
                return;
            }
            return;
        }
        if (this.f4001f == null) {
            View view2 = new View(getContext());
            this.f4001f = view2;
            addView(view2, getChildCount(), new FrameLayout.LayoutParams(-1, -1));
        }
        this.f4001f.setBackgroundResource(this.f4003h);
    }

    public C3218d(Activity activity) {
        super(activity);
        this.f4002g = true;
        this.f4003h = C3214R.drawable.bga_sbl_shadow;
        this.f4004i = true;
        this.f4005j = true;
        this.f3996a = activity;
        TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowIsTranslucent});
        this.f4006k = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final boolean m5632b(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (C3217c.m5626a().m5629d(childAt)) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && m5632b((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ViewGroup viewGroup;
        super.dispatchDraw(canvas);
        if (!this.f4006k && this.f4000e == null && this.f3999d == null && (viewGroup = this.f3998c) != null) {
            viewGroup.draw(canvas);
        }
    }

    /* renamed from: e */
    public final void m5635e(Activity activity) {
        try {
            Activity activityM5627b = C3217c.m5626a().m5627b(activity);
            if (activityM5627b != null) {
                ViewCompat.setTranslationX(activityM5627b.getWindow().getDecorView(), 0.0f);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public final void m5637g(Activity activity, float f11) {
        try {
            Activity activityM5627b = C3217c.m5626a().m5627b(activity);
            if (activityM5627b != null) {
                ViewCompat.setTranslationX(activityM5627b.getWindow().getDecorView(), (-r3.getMeasuredWidth()) * 0.25f * (1.0f - f11));
            }
        } catch (Exception unused) {
        }
    }
}
