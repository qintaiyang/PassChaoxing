package com.chaoxing.bookshelf.view;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookShelfLeftDeleteItem extends FrameLayout {

    /* renamed from: n */
    public static final String f20717n = "TopicFolderListItem";

    /* renamed from: a */
    public View f20718a;

    /* renamed from: b */
    public View f20719b;

    /* renamed from: c */
    public int f20720c;

    /* renamed from: d */
    public int f20721d;

    /* renamed from: e */
    public int f20722e;

    /* renamed from: f */
    public ViewDragHelper f20723f;

    /* renamed from: g */
    public boolean f20724g;

    /* renamed from: h */
    public Status f20725h;

    /* renamed from: i */
    public float f20726i;

    /* renamed from: j */
    public int f20727j;

    /* renamed from: k */
    public int f20728k;

    /* renamed from: l */
    public ViewDragHelper.Callback f20729l;

    /* renamed from: m */
    public InterfaceC6668b f20730m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        Close,
        Open,
        Swiping
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.view.BookShelfLeftDeleteItem$a */
    public class C6667a extends ViewDragHelper.Callback {
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            if (xvel == 0.0f && BookShelfLeftDeleteItem.this.f20719b.getLeft() < (-BookShelfLeftDeleteItem.this.f20720c) * 0.5f) {
                BookShelfLeftDeleteItem.this.m24325m();
            } else if (xvel < 0.0f) {
                BookShelfLeftDeleteItem.this.m24325m();
            } else {
                BookShelfLeftDeleteItem.this.m24318f();
            }
        }

        public C6667a() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View child, int left, int dx2) {
            if (child == BookShelfLeftDeleteItem.this.f20719b) {
                if (left < (-BookShelfLeftDeleteItem.this.f20720c)) {
                    return -BookShelfLeftDeleteItem.this.f20720c;
                }
                if (left > 0) {
                    return 0;
                }
            } else if (child == BookShelfLeftDeleteItem.this.f20718a) {
                if (left < BookShelfLeftDeleteItem.this.f20721d - BookShelfLeftDeleteItem.this.f20720c) {
                    return BookShelfLeftDeleteItem.this.f20721d - BookShelfLeftDeleteItem.this.f20720c;
                }
                if (left > BookShelfLeftDeleteItem.this.f20721d) {
                    return BookShelfLeftDeleteItem.this.f20721d;
                }
            }
            return left;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View child) {
            return BookShelfLeftDeleteItem.this.f20720c;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View changedView, int left, int top2, int dx2, int dy2) {
            if (changedView == BookShelfLeftDeleteItem.this.f20719b) {
                BookShelfLeftDeleteItem.this.f20718a.layout(BookShelfLeftDeleteItem.this.f20718a.getLeft() + dx2, BookShelfLeftDeleteItem.this.f20718a.getTop(), BookShelfLeftDeleteItem.this.f20718a.getRight() + dx2, BookShelfLeftDeleteItem.this.f20718a.getBottom());
            } else if (changedView == BookShelfLeftDeleteItem.this.f20718a) {
                BookShelfLeftDeleteItem.this.f20719b.offsetLeftAndRight(dx2);
            }
            BookShelfLeftDeleteItem.this.m24322j();
            BookShelfLeftDeleteItem.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View child, int pointerId) {
            return BookShelfLeftDeleteItem.this.f20724g;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int state) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.view.BookShelfLeftDeleteItem$b */
    public interface InterfaceC6668b {
        /* renamed from: a */
        void m24328a(BookShelfLeftDeleteItem layout);

        /* renamed from: b */
        void m24329b(BookShelfLeftDeleteItem layout);

        /* renamed from: c */
        void m24330c(BookShelfLeftDeleteItem layout);

        /* renamed from: d */
        void m24331d(BookShelfLeftDeleteItem layout);
    }

    public BookShelfLeftDeleteItem(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public void m24318f() {
        m24319g(true);
    }

    /* renamed from: g */
    public void m24319g(boolean isSmooth) {
        if (!isSmooth) {
            m24324l(false);
        } else if (this.f20723f.smoothSlideViewTo(this.f20719b, 0, 0)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* renamed from: i */
    public final Rect m24321i(boolean isOpen) {
        int i11 = isOpen ? -this.f20720c : 0;
        return new Rect(i11, 0, this.f20721d + i11, this.f20722e);
    }

    /* renamed from: m */
    public void m24325m() {
        m24326n(true);
    }

    public BookShelfLeftDeleteItem(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: h */
    public final Rect m24320h(Rect rect) {
        int i11 = rect.right;
        return new Rect(i11, 0, this.f20720c + i11, this.f20722e);
    }

    /* renamed from: j */
    public void m24322j() {
        InterfaceC6668b interfaceC6668b;
        Status status = this.f20725h;
        Status statusM24327o = m24327o();
        this.f20725h = statusM24327o;
        if (status == statusM24327o || (interfaceC6668b = this.f20730m) == null) {
            return;
        }
        Status status2 = Status.Open;
        if (statusM24327o == status2) {
            interfaceC6668b.m24328a(this);
            return;
        }
        Status status3 = Status.Close;
        if (statusM24327o == status3) {
            interfaceC6668b.m24331d(this);
            return;
        }
        if (statusM24327o == Status.Swiping) {
            if (status == status3) {
                interfaceC6668b.m24329b(this);
            } else if (status == status2) {
                interfaceC6668b.m24330c(this);
            }
        }
    }

    /* renamed from: k */
    public boolean m24323k() {
        return this.f20725h == Status.Open;
    }

    /* renamed from: n */
    public void m24326n(boolean isSmooth) {
        int i11 = -this.f20720c;
        if (!isSmooth) {
            m24324l(false);
        } else if (this.f20723f.smoothSlideViewTo(this.f20719b, i11, 0)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* renamed from: o */
    public final Status m24327o() {
        int left = this.f20719b.getLeft();
        return left == 0 ? Status.Close : left == (-this.f20720c) ? Status.Open : Status.Swiping;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.f20723f.processTouchEvent(event);
        return true;
    }

    public void setCanSlide(boolean canSlide) {
        this.f20724g = canSlide;
    }

    public void setOnSwipeListener(InterfaceC6668b onSwipeListener) {
        this.f20730m = onSwipeListener;
    }

    public BookShelfLeftDeleteItem(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f20724g = true;
        this.f20725h = Status.Close;
        C6667a c6667a = new C6667a();
        this.f20729l = c6667a;
        this.f20723f = ViewDragHelper.create(this, c6667a);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f20723f.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
            postInvalidate();
        }
    }

    /* renamed from: l */
    public final void m24324l(boolean isOpen) {
        Rect rectM24321i = m24321i(isOpen);
        this.f20719b.layout(rectM24321i.left, rectM24321i.top, rectM24321i.right, rectM24321i.bottom);
        Rect rectM24320h = m24320h(rectM24321i);
        this.f20718a.layout(rectM24320h.left, rectM24320h.top, rectM24320h.right, rectM24320h.bottom);
        bringChildToFront(this.f20719b);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f20718a = getChildAt(0);
        this.f20719b = getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 0) {
            this.f20727j = Math.abs((int) ev2.getX());
            this.f20728k = Math.abs((int) ev2.getY());
        } else if (ev2.getAction() == 2) {
            float fAbs = Math.abs(Math.abs(ev2.getX()) - this.f20727j);
            float fAbs2 = Math.abs(Math.abs(ev2.getY()) - this.f20728k);
            C6335d.m22919d().mo22911w("TopicFolderListItem", "onInterceptTouchEvent: " + fAbs + "dex" + fAbs2 + "dex");
            if (fAbs <= fAbs2) {
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return this.f20723f.shouldInterceptTouchEvent(ev2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        m24324l(false);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f20720c = this.f20718a.getMeasuredWidth();
        this.f20721d = getMeasuredWidth();
        this.f20722e = getMeasuredHeight();
    }
}
