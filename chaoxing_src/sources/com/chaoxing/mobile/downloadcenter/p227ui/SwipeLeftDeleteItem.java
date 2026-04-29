package com.chaoxing.mobile.downloadcenter.p227ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SwipeLeftDeleteItem extends FrameLayout {

    /* renamed from: n */
    public static final String f41516n = "TopicFolderListItem";

    /* renamed from: a */
    public View f41517a;

    /* renamed from: b */
    public View f41518b;

    /* renamed from: c */
    public int f41519c;

    /* renamed from: d */
    public int f41520d;

    /* renamed from: e */
    public int f41521e;

    /* renamed from: f */
    public ViewDragHelper f41522f;

    /* renamed from: g */
    public boolean f41523g;

    /* renamed from: h */
    public Status f41524h;

    /* renamed from: i */
    public float f41525i;

    /* renamed from: j */
    public int f41526j;

    /* renamed from: k */
    public int f41527k;

    /* renamed from: l */
    public ViewDragHelper.Callback f41528l;

    /* renamed from: m */
    public InterfaceC12066b f41529m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        Close,
        Open,
        Swiping
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.SwipeLeftDeleteItem$a */
    public class C12065a extends ViewDragHelper.Callback {
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            if (xvel == 0.0f && SwipeLeftDeleteItem.this.f41518b.getLeft() < (-SwipeLeftDeleteItem.this.f41519c) * 0.5f) {
                SwipeLeftDeleteItem.this.m46531m();
            } else if (xvel < 0.0f) {
                SwipeLeftDeleteItem.this.m46531m();
            } else {
                SwipeLeftDeleteItem.this.m46524f();
            }
        }

        public C12065a() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View child, int left, int dx2) {
            if (child == SwipeLeftDeleteItem.this.f41518b) {
                if (left < (-SwipeLeftDeleteItem.this.f41519c)) {
                    return -SwipeLeftDeleteItem.this.f41519c;
                }
                if (left > 0) {
                    return 0;
                }
            } else if (child == SwipeLeftDeleteItem.this.f41517a) {
                if (left < SwipeLeftDeleteItem.this.f41520d - SwipeLeftDeleteItem.this.f41519c) {
                    return SwipeLeftDeleteItem.this.f41520d - SwipeLeftDeleteItem.this.f41519c;
                }
                if (left > SwipeLeftDeleteItem.this.f41520d) {
                    return SwipeLeftDeleteItem.this.f41520d;
                }
            }
            return left;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View child) {
            return SwipeLeftDeleteItem.this.f41519c;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View changedView, int left, int top2, int dx2, int dy2) {
            if (changedView == SwipeLeftDeleteItem.this.f41518b) {
                SwipeLeftDeleteItem.this.f41517a.layout(SwipeLeftDeleteItem.this.f41517a.getLeft() + dx2, SwipeLeftDeleteItem.this.f41517a.getTop(), SwipeLeftDeleteItem.this.f41517a.getRight() + dx2, SwipeLeftDeleteItem.this.f41517a.getBottom());
            } else if (changedView == SwipeLeftDeleteItem.this.f41517a) {
                SwipeLeftDeleteItem.this.f41518b.offsetLeftAndRight(dx2);
            }
            SwipeLeftDeleteItem.this.m46528j();
            SwipeLeftDeleteItem.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View child, int pointerId) {
            return SwipeLeftDeleteItem.this.f41523g;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int state) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.ui.SwipeLeftDeleteItem$b */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface InterfaceC12066b {
        /* renamed from: a */
        void mo729a(SwipeLeftDeleteItem layout);

        /* renamed from: b */
        void mo730b(SwipeLeftDeleteItem layout);

        /* renamed from: c */
        void mo731c(SwipeLeftDeleteItem layout);

        /* renamed from: d */
        void mo732d(SwipeLeftDeleteItem layout);
    }

    public SwipeLeftDeleteItem(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public void m46524f() {
        m46525g(true);
    }

    /* renamed from: g */
    public void m46525g(boolean isSmooth) {
        if (!isSmooth) {
            m46530l(false);
        } else if (this.f41522f.smoothSlideViewTo(this.f41518b, 0, 0)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* renamed from: i */
    public final Rect m46527i(boolean isOpen) {
        int i11 = isOpen ? -this.f41519c : 0;
        return new Rect(i11, 0, this.f41520d + i11, this.f41521e);
    }

    /* renamed from: m */
    public void m46531m() {
        m46532n(true);
    }

    public SwipeLeftDeleteItem(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: h */
    public final Rect m46526h(Rect rect) {
        int i11 = rect.right;
        return new Rect(i11, 0, this.f41519c + i11, this.f41521e);
    }

    /* renamed from: j */
    public void m46528j() {
        InterfaceC12066b interfaceC12066b;
        Status status = this.f41524h;
        Status statusM46533o = m46533o();
        this.f41524h = statusM46533o;
        if (status == statusM46533o || (interfaceC12066b = this.f41529m) == null) {
            return;
        }
        Status status2 = Status.Open;
        if (statusM46533o == status2) {
            interfaceC12066b.mo729a(this);
            return;
        }
        Status status3 = Status.Close;
        if (statusM46533o == status3) {
            interfaceC12066b.mo731c(this);
            return;
        }
        if (statusM46533o == Status.Swiping) {
            if (status == status3) {
                interfaceC12066b.mo730b(this);
            } else if (status == status2) {
                interfaceC12066b.mo732d(this);
            }
        }
    }

    /* renamed from: k */
    public boolean m46529k() {
        return this.f41524h == Status.Open;
    }

    /* renamed from: n */
    public void m46532n(boolean isSmooth) {
        int i11 = -this.f41519c;
        if (!isSmooth) {
            m46530l(false);
        } else if (this.f41522f.smoothSlideViewTo(this.f41518b, i11, 0)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* renamed from: o */
    public final Status m46533o() {
        int left = this.f41518b.getLeft();
        return left == 0 ? Status.Close : left == (-this.f41519c) ? Status.Open : Status.Swiping;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.f41522f.processTouchEvent(event);
        return true;
    }

    public void setCanSlide(boolean canSlide) {
        this.f41523g = canSlide;
    }

    public void setOnSwipeListener(InterfaceC12066b onSwipeListener) {
        this.f41529m = onSwipeListener;
    }

    public SwipeLeftDeleteItem(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f41523g = true;
        this.f41524h = Status.Close;
        C12065a c12065a = new C12065a();
        this.f41528l = c12065a;
        this.f41522f = ViewDragHelper.create(this, c12065a);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f41522f.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
            postInvalidate();
        }
    }

    /* renamed from: l */
    public final void m46530l(boolean isOpen) {
        Rect rectM46527i = m46527i(isOpen);
        this.f41518b.layout(rectM46527i.left, rectM46527i.top, rectM46527i.right, rectM46527i.bottom);
        Rect rectM46526h = m46526h(rectM46527i);
        this.f41517a.layout(rectM46526h.left, rectM46526h.top, rectM46526h.right, rectM46526h.bottom);
        bringChildToFront(this.f41518b);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f41517a = getChildAt(0);
        this.f41518b = getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 0) {
            this.f41526j = Math.abs((int) ev2.getX());
            this.f41527k = Math.abs((int) ev2.getY());
        } else if (ev2.getAction() == 2) {
            float fAbs = Math.abs(Math.abs(ev2.getX()) - this.f41526j);
            float fAbs2 = Math.abs(Math.abs(ev2.getY()) - this.f41527k);
            C6335d.m22919d().mo22911w("TopicFolderListItem", "onInterceptTouchEvent: " + fAbs + "dex" + fAbs2 + "dex");
            if (fAbs <= fAbs2) {
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return this.f41522f.shouldInterceptTouchEvent(ev2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        m46530l(false);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f41519c = this.f41517a.getMeasuredWidth();
        this.f41520d = getMeasuredWidth();
        this.f41521e = getMeasuredHeight();
    }
}
