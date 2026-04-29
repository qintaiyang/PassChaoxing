package com.chaoxing.library.app.swipeback;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.swipeback.C8125g;
import com.chaoxing.library.app.swipeback.C8126h;
import com.chaoxing.library.helper.C8162a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SwipeBackLayout extends FrameLayout {

    /* renamed from: A */
    public static final int f26388A = 10;

    /* renamed from: t */
    public static final String f26389t = "ViewDragHelper";

    /* renamed from: u */
    public static final int f26390u = 400;

    /* renamed from: v */
    public static final int f26391v = -1728053248;

    /* renamed from: w */
    public static final int f26392w = 255;

    /* renamed from: x */
    public static final int f26393x = 1;

    /* renamed from: y */
    public static final int f26394y = 2;

    /* renamed from: z */
    public static final float f26395z = 0.3f;

    /* renamed from: a */
    public float f26396a;

    /* renamed from: b */
    public Activity f26397b;

    /* renamed from: c */
    public boolean f26398c;

    /* renamed from: d */
    public boolean f26399d;

    /* renamed from: e */
    public boolean f26400e;

    /* renamed from: f */
    public View f26401f;

    /* renamed from: g */
    public C8126h f26402g;

    /* renamed from: h */
    public float f26403h;

    /* renamed from: i */
    public int f26404i;

    /* renamed from: j */
    public List<InterfaceC8124f> f26405j;

    /* renamed from: k */
    public Drawable f26406k;

    /* renamed from: l */
    public float f26407l;

    /* renamed from: m */
    public int f26408m;

    /* renamed from: n */
    public boolean f26409n;

    /* renamed from: o */
    public Rect f26410o;

    /* renamed from: p */
    public int f26411p;

    /* renamed from: q */
    public boolean f26412q;

    /* renamed from: r */
    public InterfaceC8122d f26413r;

    /* renamed from: s */
    public boolean f26414s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.swipeback.SwipeBackLayout$a */
    public class C8117a implements C8125g.b {
        public C8117a() {
        }

        @Override // com.chaoxing.library.app.swipeback.C8125g.b
        /* renamed from: a */
        public void mo31097a() {
            SwipeBackLayout.this.setPageTranslucent(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.swipeback.SwipeBackLayout$b */
    public class C8118b extends C8126h.c {

        /* renamed from: a */
        public boolean f26416a;

        public C8118b() {
        }

        @Override // com.chaoxing.library.app.swipeback.C8126h.c
        /* renamed from: e */
        public int mo31100e(View child) {
            return 0;
        }

        public /* synthetic */ C8118b(SwipeBackLayout swipeBackLayout, C8117a c8117a) {
            this();
        }

        @Override // com.chaoxing.library.app.swipeback.C8126h.c
        /* renamed from: a */
        public int mo31098a(View child, int left, int dx2) {
            if (SwipeBackLayout.this.f26399d) {
                return 0;
            }
            int iMin = Math.min(child.getWidth(), Math.max(left, 0));
            if (iMin > 0 && !SwipeBackLayout.this.f26412q && SwipeBackLayout.this.f26397b != null) {
                SwipeBackLayout.this.f26412q = true;
                C8162a.m31301a(SwipeBackLayout.this.f26397b.getCurrentFocus());
                if (SwipeBackLayout.this.f26405j != null && !SwipeBackLayout.this.f26405j.isEmpty()) {
                    Iterator it = SwipeBackLayout.this.f26405j.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC8124f) it.next()).onSwipeBegin();
                    }
                }
            }
            return iMin;
        }

        @Override // com.chaoxing.library.app.swipeback.C8126h.c
        /* renamed from: d */
        public int mo31099d(View child) {
            return SwipeBackLayout.this.f26411p;
        }

        @Override // com.chaoxing.library.app.swipeback.C8126h.c
        /* renamed from: f */
        public boolean mo31101f() {
            return SwipeBackLayout.this.m31091s();
        }

        @Override // com.chaoxing.library.app.swipeback.C8126h.c
        /* renamed from: m */
        public void mo31104m(View releasedChild, float xvel, float yvel) {
            if (SwipeBackLayout.this.f26399d) {
                SwipeBackLayout.this.f26399d = false;
                return;
            }
            SwipeBackLayout.this.f26412q = false;
            int width = (xvel > 0.0f || (xvel == 0.0f && SwipeBackLayout.this.f26403h > SwipeBackLayout.this.f26396a)) ? releasedChild.getWidth() + SwipeBackLayout.this.f26406k.getIntrinsicWidth() + 10 : 0;
            if (mo31101f()) {
                SwipeBackLayout.this.f26402g.m31162V(width, 0);
                SwipeBackLayout.this.invalidate();
            } else {
                if (width <= 0 || SwipeBackLayout.this.f26397b.isFinishing()) {
                    return;
                }
                if (SwipeBackLayout.this.f26405j != null && !SwipeBackLayout.this.f26405j.isEmpty()) {
                    Iterator it = SwipeBackLayout.this.f26405j.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC8124f) it.next()).onSwipeToCloseBefore();
                    }
                }
                SwipeBackLayout.this.f26397b.finish();
            }
        }

        @Override // com.chaoxing.library.app.swipeback.C8126h.c
        /* renamed from: n */
        public boolean mo31105n(View view, int i11) {
            boolean zM31148H = SwipeBackLayout.this.f26402g.m31148H(1, i11);
            if (zM31148H) {
                if (SwipeBackLayout.this.f26405j != null && !SwipeBackLayout.this.f26405j.isEmpty()) {
                    Iterator it = SwipeBackLayout.this.f26405j.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC8124f) it.next()).onEdgeTouch();
                    }
                }
                this.f26416a = true;
            }
            return zM31148H;
        }

        @Override // com.chaoxing.library.app.swipeback.C8126h.c
        /* renamed from: g */
        public void mo31102g(int edgeFlags, int pointerId) {
            super.mo31102g(edgeFlags, pointerId);
            SwipeBackLayout.this.m31095w();
        }

        @Override // com.chaoxing.library.app.swipeback.C8126h.c
        /* renamed from: l */
        public void mo31103l(View changedView, int left, int top2, int dx2, int dy2) {
            super.mo31103l(changedView, left, top2, dx2, dy2);
            if (!SwipeBackLayout.this.f26399d) {
                SwipeBackLayout.this.f26403h = Math.abs(left / r3.f26401f.getWidth());
                SwipeBackLayout.this.f26404i = left;
                SwipeBackLayout.this.invalidate();
                if (SwipeBackLayout.this.f26403h < SwipeBackLayout.this.f26396a && !this.f26416a) {
                    this.f26416a = true;
                }
                if (SwipeBackLayout.this.f26405j != null && !SwipeBackLayout.this.f26405j.isEmpty()) {
                    Iterator it = SwipeBackLayout.this.f26405j.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC8124f) it.next()).onSwipe(SwipeBackLayout.this.f26403h, SwipeBackLayout.this.f26404i);
                    }
                }
                if (SwipeBackLayout.this.f26403h >= 1.0f && !SwipeBackLayout.this.f26397b.isFinishing()) {
                    if (SwipeBackLayout.this.f26405j != null && !SwipeBackLayout.this.f26405j.isEmpty() && SwipeBackLayout.this.f26403h >= SwipeBackLayout.this.f26396a && this.f26416a) {
                        this.f26416a = false;
                        Iterator it2 = SwipeBackLayout.this.f26405j.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC8124f) it2.next()).onSwipeToCloseBefore();
                        }
                    }
                    SwipeBackLayout.this.f26397b.finish();
                }
            }
        }
    }

    public SwipeBackLayout(Context context) {
        this(context, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        this.f26409n = true;
        View view = this.f26401f;
        if (view != null) {
            int i11 = this.f26404i;
            view.layout(i11, 0, view.getMeasuredWidth() + i11, this.f26401f.getMeasuredHeight());
        }
        this.f26409n = false;
    }

    /* renamed from: q */
    public void m31089q() {
        this.f26399d = true;
    }

    public void setShadow(Drawable shadow) {
        this.f26406k = shadow;
        invalidate();
    }

    public SwipeBackLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private void setContentView(View view) {
        this.f26401f = view;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f26407l = 1.0f - this.f26403h;
        if (this.f26402g.m31180o(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View child, long drawingTime) {
        boolean z11 = child == this.f26401f;
        boolean zDrawChild = super.drawChild(canvas, child, drawingTime);
        if (this.f26407l > 0.0f && z11 && this.f26402g.m31145E() != 0) {
            m31090r(canvas, child);
        }
        return zDrawChild;
    }

    /* renamed from: o */
    public void m31087o(InterfaceC8124f listener) {
        if (this.f26405j == null) {
            this.f26405j = new ArrayList();
        }
        this.f26405j.add(listener);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        InterfaceC8122d interfaceC8122d;
        if (this.f26398c && !this.f26400e && ((interfaceC8122d = this.f26413r) == null || !interfaceC8122d.mo31115S1())) {
            try {
                return this.f26402g.m31163W(event);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        InterfaceC8122d interfaceC8122d;
        if (this.f26398c && ((interfaceC8122d = this.f26413r) == null || !interfaceC8122d.mo31115S1())) {
            try {
                this.f26402g.m31152L(event);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: r */
    public final void m31090r(Canvas canvas, View child) {
        Rect rect = this.f26410o;
        child.getHitRect(rect);
        Drawable drawable = this.f26406k;
        drawable.setBounds(rect.left - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
        this.f26406k.setAlpha((int) (this.f26407l * 255.0f));
        this.f26406k.draw(canvas);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f26409n) {
            return;
        }
        super.requestLayout();
    }

    /* renamed from: s */
    public boolean m31091s() {
        return this.f26414s;
    }

    public void setDisallowInterceptTouchEvent(boolean disallowIntercept) {
        this.f26400e = disallowIntercept;
    }

    public void setEdgeSize(int size) {
        this.f26411p = size;
    }

    public void setEnableGesture(boolean enable) {
        this.f26398c = enable;
    }

    public void setInterceptor(InterfaceC8122d interceptor) {
        this.f26413r = interceptor;
    }

    public void setPageTranslucent(boolean pageTranslucent) {
        this.f26414s = pageTranslucent;
    }

    public void setScrimColor(int color) {
        this.f26408m = color;
        invalidate();
    }

    public void setScrollThreshold(float threshold) {
        if (threshold >= 1.0f || threshold <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.f26396a = threshold;
    }

    /* renamed from: u */
    public void m31093u(InterfaceC8124f listener) {
        List<InterfaceC8124f> list = this.f26405j;
        if (list == null) {
            return;
        }
        list.remove(listener);
    }

    /* renamed from: v */
    public void m31094v() {
        this.f26402g.m31164X(this.f26401f, this.f26401f.getWidth() + this.f26406k.getIntrinsicWidth() + 10, 0);
        invalidate();
    }

    /* renamed from: x */
    public void m31096x(Context context, float sensitivity) {
        this.f26402g.m31161U(context, sensitivity);
    }

    public SwipeBackLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f26396a = 0.3f;
        this.f26398c = true;
        this.f26400e = false;
        this.f26408m = -1728053248;
        this.f26410o = new Rect();
        this.f26414s = false;
        this.f26402g = C8126h.m31140q(this, new C8118b(this, null));
        setShadow(C8096R.drawable.cl_shadow_left);
        float f11 = getResources().getDisplayMetrics().density * 400.0f;
        setEdgeSize(getResources().getDisplayMetrics().widthPixels);
        this.f26402g.m31160T(f11);
        this.f26402g.m31159S(f11 * 2.0f);
        this.f26402g.m31161U(context, 1.0f);
        this.f26402g.m31158R(1);
    }

    /* renamed from: p */
    public void m31088p(Activity activity) {
        View view;
        if (getParent() != null) {
            return;
        }
        this.f26397b = activity;
        TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{R.attr.windowBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View viewFindViewById = viewGroup.findViewById(R.id.content);
        if (viewFindViewById != null) {
            while (viewFindViewById.getParent() != viewGroup && (view = (View) viewFindViewById.getParent()) != null) {
                viewFindViewById = view;
            }
            viewFindViewById.setBackgroundResource(resourceId);
            viewGroup.removeView(viewFindViewById);
            viewFindViewById.setClickable(true);
            addView(viewFindViewById);
            setContentView(viewFindViewById);
        }
        viewGroup.addView(this);
    }

    public void setEdgeSizePercent(float size) {
        this.f26411p = (int) (getResources().getDisplayMetrics().widthPixels * size);
    }

    public void setShadow(int resId) {
        setShadow(getResources().getDrawable(resId));
    }

    /* renamed from: t */
    public void m31092t(Activity activity) {
        if (getParent() == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getChildAt(0);
        ViewGroup viewGroup2 = (ViewGroup) activity.getWindow().getDecorView();
        viewGroup2.removeView(this);
        removeView(viewGroup);
        viewGroup2.addView(viewGroup);
    }

    /* renamed from: w */
    public void m31095w() {
        if (!m31091s()) {
            C8125g.m31137c(this.f26397b, new C8117a());
        }
    }
}
