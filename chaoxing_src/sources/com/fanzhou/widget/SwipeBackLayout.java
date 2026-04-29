package com.fanzhou.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SwipeBackLayout extends FrameLayout {

    /* renamed from: o */
    public static final int f100597o = 1;

    /* renamed from: p */
    public static final int f100598p = 2;

    /* renamed from: q */
    public static final int f100599q = 3;

    /* renamed from: r */
    public static final int f100600r = 0;

    /* renamed from: s */
    public static final int f100601s = 1;

    /* renamed from: t */
    public static final int f100602t = 2;

    /* renamed from: u */
    public static final int f100603u = -1728053248;

    /* renamed from: v */
    public static final int f100604v = 255;

    /* renamed from: w */
    public static final float f100605w = 0.4f;

    /* renamed from: x */
    public static final int f100606x = 10;

    /* renamed from: a */
    public float f100607a;

    /* renamed from: b */
    public ViewDragHelper f100608b;

    /* renamed from: c */
    public float f100609c;

    /* renamed from: d */
    public float f100610d;

    /* renamed from: e */
    public View f100611e;

    /* renamed from: f */
    public Drawable f100612f;

    /* renamed from: g */
    public Drawable f100613g;

    /* renamed from: h */
    public Rect f100614h;

    /* renamed from: i */
    public int f100615i;

    /* renamed from: j */
    public boolean f100616j;

    /* renamed from: k */
    public int f100617k;

    /* renamed from: l */
    public List<InterfaceC26160d> f100618l;

    /* renamed from: m */
    public InterfaceC26159c f100619m;

    /* renamed from: n */
    public InterfaceC26158b f100620n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.fanzhou.widget.SwipeBackLayout$a */
    public @interface InterfaceC26157a {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.SwipeBackLayout$b */
    public interface InterfaceC26158b {
        /* renamed from: a */
        boolean mo31729a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.SwipeBackLayout$c */
    public interface InterfaceC26159c {
        /* renamed from: a */
        void mo31730a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.SwipeBackLayout$d */
    public interface InterfaceC26160d {
        /* renamed from: a */
        void m107197a(int state);

        /* renamed from: b */
        void m107198b(float scrollPercent);

        /* renamed from: c */
        void m107199c(int oritentationEdgeFlag);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.SwipeBackLayout$e */
    public class C26161e extends ViewDragHelper.Callback {
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View child) {
            return 1;
        }

        public C26161e() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View child, int left, int dx2) {
            if ((SwipeBackLayout.this.f100617k & 1) != 0) {
                return Math.min(child.getWidth(), Math.max(left, 0));
            }
            if ((SwipeBackLayout.this.f100617k & 2) != 0) {
                return Math.min(0, Math.max(left, -child.getWidth()));
            }
            return 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View child, int pointerId) {
            boolean zIsEdgeTouched = SwipeBackLayout.this.f100608b.isEdgeTouched(SwipeBackLayout.this.f100615i, pointerId);
            if (zIsEdgeTouched) {
                if (SwipeBackLayout.this.f100608b.isEdgeTouched(1, pointerId)) {
                    SwipeBackLayout.this.f100617k = 1;
                } else if (SwipeBackLayout.this.f100608b.isEdgeTouched(2, pointerId)) {
                    SwipeBackLayout.this.f100617k = 2;
                }
                if (SwipeBackLayout.this.f100618l != null && !SwipeBackLayout.this.f100618l.isEmpty()) {
                    Iterator it = SwipeBackLayout.this.f100618l.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC26160d) it.next()).m107199c(SwipeBackLayout.this.f100617k);
                    }
                }
            }
            return zIsEdgeTouched;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onEdgeTouched(int edgeFlags, int pointerId) {
            super.onEdgeTouched(edgeFlags, pointerId);
            if ((SwipeBackLayout.this.f100615i & edgeFlags) != 0) {
                SwipeBackLayout.this.f100617k = edgeFlags;
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int state) {
            super.onViewDragStateChanged(state);
            if (SwipeBackLayout.this.f100618l != null && !SwipeBackLayout.this.f100618l.isEmpty()) {
                Iterator it = SwipeBackLayout.this.f100618l.iterator();
                while (it.hasNext()) {
                    ((InterfaceC26160d) it.next()).m107197a(state);
                }
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View changedView, int left, int top2, int dx2, int dy2) {
            super.onViewPositionChanged(changedView, left, top2, dx2, dy2);
            if ((SwipeBackLayout.this.f100617k & 1) != 0) {
                SwipeBackLayout.this.f100609c = Math.abs(left / (r4.getWidth() + SwipeBackLayout.this.f100612f.getIntrinsicWidth()));
            } else if ((SwipeBackLayout.this.f100617k & 2) != 0) {
                SwipeBackLayout.this.f100609c = Math.abs(left / (r4.f100611e.getWidth() + SwipeBackLayout.this.f100613g.getIntrinsicWidth()));
            }
            SwipeBackLayout.this.invalidate();
            if (SwipeBackLayout.this.f100618l != null && !SwipeBackLayout.this.f100618l.isEmpty() && SwipeBackLayout.this.f100608b.getViewDragState() == 1 && SwipeBackLayout.this.f100609c <= 1.0f && SwipeBackLayout.this.f100609c > 0.0f) {
                Iterator it = SwipeBackLayout.this.f100618l.iterator();
                while (it.hasNext()) {
                    ((InterfaceC26160d) it.next()).m107198b(SwipeBackLayout.this.f100609c);
                }
            }
            if (SwipeBackLayout.this.f100609c > 1.0f) {
                SwipeBackLayout.this.f100619m.mo31730a();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            int intrinsicWidth;
            int width = releasedChild.getWidth();
            if ((SwipeBackLayout.this.f100617k & 1) != 0) {
                if (xvel > 0.0f || (xvel == 0.0f && SwipeBackLayout.this.f100609c > SwipeBackLayout.this.f100607a)) {
                    intrinsicWidth = width + SwipeBackLayout.this.f100612f.getIntrinsicWidth() + 10;
                } else {
                    intrinsicWidth = 0;
                }
            } else if ((SwipeBackLayout.this.f100617k & 2) != 0 && (xvel < 0.0f || (xvel == 0.0f && SwipeBackLayout.this.f100609c > SwipeBackLayout.this.f100607a))) {
                intrinsicWidth = -(width + SwipeBackLayout.this.f100613g.getIntrinsicWidth() + 10);
            }
            SwipeBackLayout.this.f100608b.settleCapturedViewAt(intrinsicWidth, 0);
            SwipeBackLayout.this.invalidate();
            C6335d.m22919d().mo22905d("Swipe", "onViewReleased(...)");
        }
    }

    public SwipeBackLayout(Context context) {
        this(context, null);
    }

    public SwipeBackLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private void setContentBody(View view) {
        this.f100611e = view;
    }

    @Override // android.view.View
    public void computeScroll() {
        float f11 = 1.0f - this.f100609c;
        this.f100610d = f11;
        if (f11 < 0.0f || !this.f100608b.continueSettling(true)) {
            return;
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View child, long drawingTime) {
        boolean z11 = child == this.f100611e;
        boolean zDrawChild = super.drawChild(canvas, child, drawingTime);
        if (z11 && this.f100610d > 0.0f && this.f100608b.getViewDragState() != 0) {
            m107190o(canvas, child);
        }
        return zDrawChild;
    }

    /* renamed from: l */
    public void m107187l(InterfaceC26160d listener) {
        if (this.f100618l == null) {
            this.f100618l = new ArrayList();
        }
        this.f100618l.add(listener);
    }

    /* renamed from: o */
    public final void m107190o(Canvas canvas, View child) {
        Rect rect = this.f100614h;
        child.getHitRect(rect);
        int i11 = this.f100617k;
        if ((i11 & 1) != 0) {
            Drawable drawable = this.f100612f;
            drawable.setBounds(rect.left - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
            this.f100612f.setAlpha((int) (this.f100610d * 255.0f));
            this.f100612f.draw(canvas);
            return;
        }
        if ((i11 & 2) != 0) {
            Drawable drawable2 = this.f100613g;
            int i12 = rect.right;
            drawable2.setBounds(i12, rect.top, drawable2.getIntrinsicWidth() + i12, rect.bottom);
            this.f100613g.setAlpha((int) (this.f100610d * 255.0f));
            this.f100613g.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        return (!this.f100616j || m107192q()) ? super.onInterceptTouchEvent(ev2) : this.f100608b.shouldInterceptTouchEvent(ev2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.f100616j || m107192q()) {
            return super.onTouchEvent(event);
        }
        this.f100608b.processTouchEvent(event);
        return true;
    }

    /* renamed from: p */
    public final void m107191p() {
        this.f100608b = ViewDragHelper.create(this, new C26161e());
        m107194s(C25727R.drawable.shadow_left, 1);
        setEdgeOrientation(1);
    }

    /* renamed from: q */
    public boolean m107192q() {
        InterfaceC26158b interfaceC26158b = this.f100620n;
        return interfaceC26158b != null && interfaceC26158b.mo31729a();
    }

    /* renamed from: r */
    public void m107193r(InterfaceC26160d listener) {
        List<InterfaceC26160d> list = this.f100618l;
        if (list == null) {
            return;
        }
        list.remove(listener);
    }

    public void setContentView(View view) {
        this.f100611e = view;
    }

    public void setEdgeOrientation(int orientation) {
        this.f100615i = orientation;
        this.f100608b.setEdgeTrackingEnabled(orientation);
        if (orientation == 2 || orientation == 3) {
            m107194s(C25727R.drawable.shadow_right, 2);
        }
    }

    public void setEnableGesture(boolean enable) {
        this.f100616j = enable;
    }

    public void setOnGestureCallback(InterfaceC26158b onGestureCallback) {
        this.f100620n = onGestureCallback;
    }

    public void setOnSwipeBackListener(InterfaceC26159c onSwipeBackListener) {
        this.f100619m = onSwipeBackListener;
    }

    public void setScrollThresHold(float threshold) {
        if (threshold >= 1.0f || threshold <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.f100607a = threshold;
    }

    /* renamed from: t */
    public void m107195t(Drawable shadow, int edgeFlag) {
        if ((edgeFlag & 1) != 0) {
            this.f100612f = shadow;
        } else if ((edgeFlag & 2) != 0) {
            this.f100613g = shadow;
        }
        invalidate();
    }

    /* renamed from: u */
    public void m107196u() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackgroundColor(0);
    }

    public SwipeBackLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100607a = 0.4f;
        this.f100614h = new Rect();
        this.f100616j = true;
        m107191p();
    }

    /* renamed from: m */
    public View m107188m(View view) {
        m107189n(view);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.addView(this);
        return linearLayout;
    }

    /* renamed from: n */
    public void m107189n(View view) {
        addView(view);
        setContentBody(view);
    }

    /* renamed from: s */
    public void m107194s(int resId, int edgeFlag) {
        m107195t(getResources().getDrawable(resId), edgeFlag);
    }
}
