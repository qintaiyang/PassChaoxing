package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicFolderListItem extends FrameLayout {

    /* renamed from: o */
    public static final String f54501o = "TopicFolderListItem";

    /* renamed from: p */
    public static ArrayList<TopicFolderListItem> f54502p = new ArrayList<>();

    /* renamed from: a */
    public View f54503a;

    /* renamed from: b */
    public View f54504b;

    /* renamed from: c */
    public int f54505c;

    /* renamed from: d */
    public int f54506d;

    /* renamed from: e */
    public int f54507e;

    /* renamed from: f */
    public ViewDragHelper f54508f;

    /* renamed from: g */
    public boolean f54509g;

    /* renamed from: h */
    public Status f54510h;

    /* renamed from: i */
    public float f54511i;

    /* renamed from: j */
    public int f54512j;

    /* renamed from: k */
    public int f54513k;

    /* renamed from: l */
    public int f54514l;

    /* renamed from: m */
    public ViewDragHelper.Callback f54515m;

    /* renamed from: n */
    public InterfaceC15549b f54516n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        Close,
        Open,
        Swiping
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicFolderListItem$a */
    public class C15548a extends ViewDragHelper.Callback {
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            if (xvel == 0.0f && TopicFolderListItem.this.f54504b.getLeft() < (-TopicFolderListItem.this.f54505c) * 0.5f) {
                TopicFolderListItem.this.m60124l();
            } else if (xvel < 0.0f) {
                TopicFolderListItem.this.m60124l();
            } else {
                TopicFolderListItem.this.m60118f();
            }
        }

        public C15548a() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View child, int left, int dx2) {
            if (child == TopicFolderListItem.this.f54504b) {
                if (left < (-TopicFolderListItem.this.f54505c)) {
                    return -TopicFolderListItem.this.f54505c;
                }
                if (left > 0) {
                    return 0;
                }
            } else if (child == TopicFolderListItem.this.f54503a) {
                if (left < TopicFolderListItem.this.f54506d - TopicFolderListItem.this.f54505c) {
                    return TopicFolderListItem.this.f54506d - TopicFolderListItem.this.f54505c;
                }
                if (left > TopicFolderListItem.this.f54506d) {
                    return TopicFolderListItem.this.f54506d;
                }
            }
            return left;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View child) {
            return TopicFolderListItem.this.f54505c;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View changedView, int left, int top2, int dx2, int dy2) {
            if (changedView == TopicFolderListItem.this.f54504b) {
                TopicFolderListItem.this.f54503a.layout(TopicFolderListItem.this.f54503a.getLeft() + dx2, TopicFolderListItem.this.f54503a.getTop(), TopicFolderListItem.this.f54503a.getRight() + dx2, TopicFolderListItem.this.f54503a.getBottom());
            } else if (changedView == TopicFolderListItem.this.f54503a) {
                TopicFolderListItem.this.f54504b.offsetLeftAndRight(dx2);
            }
            TopicFolderListItem.this.m60122j();
            TopicFolderListItem.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View child, int pointerId) {
            return TopicFolderListItem.this.f54509g;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int state) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicFolderListItem$b */
    public interface InterfaceC15549b {
        /* renamed from: a */
        void m60127a(TopicFolderListItem layout);

        /* renamed from: b */
        void m60128b(TopicFolderListItem layout);

        /* renamed from: c */
        void m60129c(TopicFolderListItem layout);

        /* renamed from: d */
        void m60130d(TopicFolderListItem layout);
    }

    public TopicFolderListItem(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public void m60118f() {
        m60119g(true);
    }

    /* renamed from: g */
    public void m60119g(boolean isSmooth) {
        if (!isSmooth) {
            m60123k(false);
        } else if (this.f54508f.smoothSlideViewTo(this.f54504b, 0, 0)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
        this.f54510h = Status.Close;
    }

    /* renamed from: i */
    public final Rect m60121i(boolean isOpen) {
        int i11 = isOpen ? -this.f54505c : 0;
        return new Rect(i11, 0, this.f54506d + i11, this.f54507e);
    }

    /* renamed from: l */
    public void m60124l() {
        m60125m(true);
    }

    public TopicFolderListItem(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: h */
    public final Rect m60120h(Rect rect) {
        int i11 = rect.right;
        return new Rect(i11, 0, this.f54505c + i11, this.f54507e);
    }

    /* renamed from: j */
    public void m60122j() {
        Status status = this.f54510h;
        Status statusM60126n = m60126n();
        this.f54510h = statusM60126n;
        if (status != statusM60126n) {
            if (statusM60126n == Status.Open) {
                f54502p.add(this);
                return;
            }
            Status status2 = Status.Close;
            if (statusM60126n == status2) {
                f54502p.remove(this);
                return;
            }
            if (statusM60126n == Status.Swiping) {
                f54502p.remove(this);
                if (status != status2 || f54502p.size() <= 0) {
                    return;
                }
                Iterator<TopicFolderListItem> it = f54502p.iterator();
                while (it.hasNext()) {
                    it.next().m60119g(true);
                }
            }
        }
    }

    /* renamed from: m */
    public void m60125m(boolean isSmooth) {
        int i11 = -this.f54505c;
        if (!isSmooth) {
            m60123k(false);
        } else if (this.f54508f.smoothSlideViewTo(this.f54504b, i11, 0)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* renamed from: n */
    public final Status m60126n() {
        int left = this.f54504b.getLeft();
        return left == 0 ? Status.Close : left == (-this.f54505c) ? Status.Open : Status.Swiping;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.f54508f.processTouchEvent(event);
        return true;
    }

    public void setCanSlide(boolean canSlide) {
        this.f54509g = canSlide;
    }

    public TopicFolderListItem(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f54509g = true;
        this.f54510h = Status.Close;
        this.f54515m = new C15548a();
        this.f54514l = (int) C6514d.m23592a(context, 5.0f);
        this.f54508f = ViewDragHelper.create(this, this.f54515m);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f54508f.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
            postInvalidate();
        }
    }

    /* renamed from: k */
    public final void m60123k(boolean isOpen) {
        Rect rectM60121i = m60121i(isOpen);
        this.f54504b.layout(rectM60121i.left, rectM60121i.top, rectM60121i.right, rectM60121i.bottom);
        Rect rectM60120h = m60120h(rectM60121i);
        this.f54503a.layout(rectM60120h.left, rectM60120h.top, rectM60120h.right, rectM60120h.bottom);
        bringChildToFront(this.f54504b);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f54503a = getChildAt(0);
        this.f54504b = getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 0) {
            this.f54512j = (int) ev2.getX();
            this.f54513k = (int) ev2.getY();
        } else if (ev2.getAction() == 2) {
            float x11 = ev2.getX() - this.f54512j;
            float y11 = ev2.getY() - this.f54513k;
            C6335d.m22919d().mo22911w("TopicFolderListItem", "onInterceptTouchEvent: dex:" + x11 + "," + y11 + " ; status:" + this.f54510h.name());
            if (Math.abs(x11) >= this.f54514l && Math.abs(x11) >= Math.abs(y11)) {
                if (x11 <= 0.0f || this.f54510h != Status.Close) {
                    if (x11 >= 0.0f || this.f54510h != Status.Open) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return this.f54508f.shouldInterceptTouchEvent(ev2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        m60123k(false);
        this.f54510h = Status.Close;
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f54505c = this.f54503a.getMeasuredWidth();
        this.f54506d = getMeasuredWidth();
        this.f54507e = getMeasuredHeight();
    }
}
