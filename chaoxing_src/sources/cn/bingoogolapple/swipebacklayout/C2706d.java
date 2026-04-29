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
public class C2706d extends FrameLayout {

    /* renamed from: l */
    public static final String f2295l = "d";

    /* renamed from: m */
    public static final float f2296m = 0.75f;

    /* renamed from: a */
    public Activity f2297a;

    /* renamed from: b */
    public WeakReference<Activity> f2298b;

    /* renamed from: c */
    public ViewGroup f2299c;

    /* renamed from: d */
    public View f2300d;

    /* renamed from: e */
    public ImageView f2301e;

    /* renamed from: f */
    public View f2302f;

    /* renamed from: g */
    public boolean f2303g;

    /* renamed from: h */
    public int f2304h;

    /* renamed from: i */
    public boolean f2305i;

    /* renamed from: j */
    public boolean f2306j;

    /* renamed from: k */
    public boolean f2307k;

    /* renamed from: c */
    public final Bitmap m2342c(View view) {
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache(), 0, 0, C2708f.m2357d(this.f2297a), C2708f.m2356c(this.f2297a) - C2708f.m2355b(this.f2297a));
        view.destroyDrawingCache();
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public void m2340a() {
        Activity activityM2336b;
        if (this.f2307k || this.f2298b != null || (activityM2336b = C2705c.m2335a().m2336b(this.f2297a)) == null) {
            return;
        }
        this.f2298b = new WeakReference<>(activityM2336b);
        ViewGroup viewGroup = (ViewGroup) activityM2336b.getWindow().getDecorView();
        this.f2299c = viewGroup;
        View childAt = viewGroup.getChildAt(0);
        this.f2300d = childAt;
        this.f2299c.removeView(childAt);
        addView(this.f2300d, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: d */
    public void m2343d() {
        View view;
        if (this.f2306j) {
            if (this.f2307k) {
                m2344e(this.f2297a);
            } else {
                View view2 = this.f2300d;
                if (view2 != null) {
                    ViewCompat.setTranslationX(view2, 0.0f);
                }
            }
        } else if (!this.f2307k && (view = this.f2300d) != null) {
            ViewCompat.setTranslationX(view, 0.0f);
        }
        m2352m(false);
    }

    /* renamed from: f */
    public void m2345f(float f10) {
        View view;
        if (!this.f2306j) {
            if (this.f2307k || (view = this.f2300d) == null) {
                return;
            }
            ViewCompat.setTranslationX(view, view.getMeasuredWidth() * (1.0f - f10));
            return;
        }
        if (this.f2307k) {
            m2346g(this.f2297a, f10);
            return;
        }
        View view2 = this.f2300d;
        if (view2 != null) {
            ViewCompat.setTranslationX(view2, view2.getMeasuredWidth() * 0.75f * (1.0f - f10));
        }
    }

    /* renamed from: h */
    public void m2347h(boolean z9) {
        this.f2303g = z9;
        m2353n();
    }

    /* renamed from: i */
    public void m2348i(boolean z9) {
        this.f2305i = z9;
    }

    /* renamed from: j */
    public void m2349j(boolean z9) {
        this.f2306j = z9;
    }

    /* renamed from: k */
    public void m2350k(float f10) {
        if (this.f2303g && this.f2305i) {
            if (this.f2307k) {
                ViewCompat.setAlpha(this, f10);
                return;
            }
            View view = this.f2302f;
            if (view != null) {
                ViewCompat.setAlpha(view, f10);
            }
        }
    }

    /* renamed from: l */
    public void m2351l(@DrawableRes int i9) {
        this.f2304h = i9;
        m2353n();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m2352m(boolean z9) {
        WeakReference<Activity> weakReference;
        Activity activity;
        View view;
        ViewGroup.LayoutParams layoutParams;
        if (this.f2307k || (weakReference = this.f2298b) == null || (activity = weakReference.get()) == null || activity.isFinishing() || this.f2299c == null || (view = this.f2300d) == null) {
            return;
        }
        if (z9 && this.f2301e == null && m2341b((ViewGroup) view)) {
            ImageView imageView = new ImageView(this.f2297a);
            this.f2301e = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            this.f2301e.setImageBitmap(m2342c(this.f2300d));
            addView(this.f2301e, 0, new FrameLayout.LayoutParams(-1, -1));
        }
        removeView(this.f2300d);
        if (!(this.f2300d instanceof BGASwipeBackLayout)) {
            int width = this.f2299c.getWidth();
            int height = this.f2299c.getHeight() - C2708f.m2355b(activity);
            if (!C2708f.m2359f(activity)) {
                width = this.f2299c.getWidth() - C2708f.m2355b(activity);
                height = this.f2299c.getHeight();
            }
            ViewGroup viewGroup = this.f2299c;
            layoutParams = viewGroup instanceof FrameLayout ? new FrameLayout.LayoutParams(width, height) : viewGroup instanceof LinearLayout ? new LinearLayout.LayoutParams(width, height) : viewGroup instanceof RelativeLayout ? new RelativeLayout.LayoutParams(width, height) : null;
        }
        if (layoutParams == null) {
            this.f2299c.addView(this.f2300d, 0);
        } else {
            this.f2299c.addView(this.f2300d, 0, layoutParams);
        }
        this.f2300d = null;
        this.f2298b.clear();
        this.f2298b = null;
    }

    /* renamed from: n */
    public final void m2353n() {
        if (this.f2307k) {
            if (this.f2303g) {
                setBackgroundResource(this.f2304h);
                return;
            } else {
                setBackgroundResource(android.R.color.transparent);
                return;
            }
        }
        if (!this.f2303g) {
            View view = this.f2302f;
            if (view != null) {
                removeView(view);
                return;
            }
            return;
        }
        if (this.f2302f == null) {
            View view2 = new View(getContext());
            this.f2302f = view2;
            addView(view2, getChildCount(), new FrameLayout.LayoutParams(-1, -1));
        }
        this.f2302f.setBackgroundResource(this.f2304h);
    }

    public C2706d(Activity activity) {
        super(activity);
        this.f2303g = true;
        this.f2304h = C2702R.drawable.bga_sbl_shadow;
        this.f2305i = true;
        this.f2306j = true;
        this.f2297a = activity;
        TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowIsTranslucent});
        this.f2307k = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final boolean m2341b(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            if (C2705c.m2335a().m2338d(childAt)) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && m2341b((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ViewGroup viewGroup;
        super.dispatchDraw(canvas);
        if (!this.f2307k && this.f2301e == null && this.f2300d == null && (viewGroup = this.f2299c) != null) {
            viewGroup.draw(canvas);
        }
    }

    /* renamed from: e */
    public final void m2344e(Activity activity) {
        try {
            Activity activityM2336b = C2705c.m2335a().m2336b(activity);
            if (activityM2336b != null) {
                ViewCompat.setTranslationX(activityM2336b.getWindow().getDecorView(), 0.0f);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public final void m2346g(Activity activity, float f10) {
        try {
            Activity activityM2336b = C2705c.m2335a().m2336b(activity);
            if (activityM2336b != null) {
                ViewCompat.setTranslationX(activityM2336b.getWindow().getDecorView(), (-r3.getMeasuredWidth()) * 0.25f * (1.0f - f10));
            }
        } catch (Exception unused) {
        }
    }
}
