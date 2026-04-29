package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Scroller;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SlideListView extends ListView {

    /* renamed from: n */
    public static int f100578n = 0;

    /* renamed from: o */
    public static int f100579o = 1;

    /* renamed from: p */
    public static int f100580p = 2;

    /* renamed from: q */
    public static int f100581q = 3;

    /* renamed from: a */
    public int f100582a;

    /* renamed from: b */
    public int f100583b;

    /* renamed from: c */
    public int f100584c;

    /* renamed from: d */
    public int f100585d;

    /* renamed from: e */
    public int f100586e;

    /* renamed from: f */
    public int f100587f;

    /* renamed from: g */
    public View f100588g;

    /* renamed from: h */
    public Scroller f100589h;

    /* renamed from: i */
    public int f100590i;

    /* renamed from: j */
    public boolean f100591j;

    /* renamed from: k */
    public boolean f100592k;

    /* renamed from: l */
    public boolean f100593l;

    /* renamed from: m */
    public boolean f100594m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.SlideListView$a */
    public class C26156a implements AdapterView.OnItemLongClickListener {
        public C26156a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if ((SlideListView.this.f100588g != null && ViewSwipeListItem.class.isInstance(SlideListView.this.f100588g) && !((ViewSwipeListItem) SlideListView.this.f100588g).m107243a()) || !SlideListView.this.f100594m || !SlideListView.this.f100592k) {
                return false;
            }
            SlideListView.this.m107172k();
            SlideListView.this.f100592k = false;
            return true;
        }
    }

    public SlideListView(Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public final void m107168g() {
        View view;
        this.f100593l = false;
        Scroller scroller = this.f100589h;
        if (scroller != null && (view = this.f100588g) != null) {
            scroller.startScroll(view.getScrollX(), 0, -this.f100588g.getScrollX(), 0, Math.abs(this.f100588g.getScrollX()));
        }
        postInvalidate();
    }

    /* renamed from: i */
    public final void m107170i() {
        this.f100593l = true;
        int scrollX = this.f100584c - this.f100588g.getScrollX();
        this.f100589h.startScroll(this.f100588g.getScrollX(), 0, scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    /* renamed from: j */
    public final void m107171j() {
        this.f100593l = true;
        int scrollX = this.f100583b + this.f100588g.getScrollX();
        this.f100589h.startScroll(this.f100588g.getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    public SlideListView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f100589h.computeScrollOffset()) {
            this.f100588g.scrollTo(this.f100589h.getCurrX(), this.f100589h.getCurrY());
            postInvalidate();
        }
    }

    /* renamed from: e */
    public void m107166e(int mode) {
        this.f100582a = mode;
    }

    /* renamed from: f */
    public boolean m107167f() {
        return this.f100593l;
    }

    /* renamed from: h */
    public final void m107169h() {
        int i11;
        int i12;
        if (this.f100582a == f100578n) {
            return;
        }
        if (this.f100588g.getScrollX() > 0 && ((i12 = this.f100582a) == f100581q || i12 == f100580p)) {
            if (this.f100588g.getScrollX() >= this.f100584c / 2) {
                m107170i();
                return;
            } else {
                m107168g();
                return;
            }
        }
        if (this.f100588g.getScrollX() >= 0 || !((i11 = this.f100582a) == f100581q || i11 == f100579o)) {
            m107168g();
        } else if (this.f100588g.getScrollX() <= (-this.f100583b) / 2) {
            m107171j();
        } else {
            m107168g();
        }
    }

    /* renamed from: k */
    public void m107172k() {
        View view = this.f100588g;
        if (view == null || !ViewSwipeListItem.class.isInstance(view) || ((ViewSwipeListItem) this.f100588g).m107243a()) {
            int i11 = this.f100582a;
            if (i11 == f100580p) {
                m107170i();
            } else if (i11 == f100579o) {
                m107171j();
            }
        }
    }

    public void setOpenLongClickMod(boolean isOpenLongClickMod) {
        this.f100594m = isOpenLongClickMod;
    }

    public void setSlidePosition(int position) {
        this.f100585d = position;
        this.f100588g = getChildAt(position - getFirstVisiblePosition());
    }

    public SlideListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100582a = f100578n;
        this.f100583b = 0;
        this.f100584c = 0;
        this.f100591j = false;
        this.f100592k = false;
        this.f100593l = false;
        this.f100594m = false;
        this.f100589h = new Scroller(context);
        this.f100590i = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setOnItemLongClickListener(new C26156a());
    }

    /* renamed from: l */
    public void m107173l() {
        m107168g();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0108  */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent ev2) {
        View viewFindViewById;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int action = ev2.getAction();
        int x11 = (int) ev2.getX();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    View view2 = this.f100588g;
                    if (view2 != null && ViewSwipeListItem.class.isInstance(view2) && !((ViewSwipeListItem) this.f100588g).m107243a()) {
                        return super.onTouchEvent(ev2);
                    }
                    if (this.f100592k && this.f100585d != -1 && Math.abs(ev2.getX() - this.f100587f) > this.f100590i && Math.abs(ev2.getY() - this.f100586e) < this.f100590i) {
                        int i15 = this.f100587f - x11;
                        if (i15 > 0 && ((i14 = this.f100582a) == f100581q || i14 == f100580p)) {
                            this.f100591j = true;
                        } else if (i15 < 0 && ((i13 = this.f100582a) == f100581q || i13 == f100579o)) {
                            this.f100591j = true;
                        } else {
                            this.f100591j = false;
                        }
                    }
                    if (this.f100591j) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(ev2);
                        motionEventObtain.setAction((ev2.getActionIndex() << 8) | 3);
                        onTouchEvent(motionEventObtain);
                        requestDisallowInterceptTouchEvent(true);
                        int iAbs = this.f100587f - x11;
                        if (iAbs < 0 && ((i12 = this.f100582a) == f100581q || i12 == f100579o)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100583b)) {
                                iAbs = Math.abs(this.f100583b);
                            }
                            this.f100588g.scrollTo(iAbs, 0);
                        } else if (iAbs > 0 && ((i11 = this.f100582a) == f100581q || i11 == f100580p)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100584c)) {
                                iAbs = Math.abs(this.f100584c);
                            }
                            this.f100588g.scrollTo(iAbs, 0);
                        } else {
                            this.f100588g.scrollTo(0, 0);
                        }
                        return true;
                    }
                    view = this.f100588g;
                    if (view == null) {
                    }
                    if (this.f100591j) {
                    }
                }
            } else {
                view = this.f100588g;
                if (view == null && ViewSwipeListItem.class.isInstance(view) && !((ViewSwipeListItem) this.f100588g).m107243a()) {
                    return super.onTouchEvent(ev2);
                }
                if (this.f100591j) {
                    this.f100592k = false;
                    this.f100591j = false;
                    m107169h();
                }
            }
        } else {
            if (this.f100582a == f100578n) {
                return super.onTouchEvent(ev2);
            }
            this.f100587f = (int) ev2.getX();
            int y11 = (int) ev2.getY();
            this.f100586e = y11;
            this.f100585d = pointToPosition(this.f100587f, y11);
            if (this.f100593l) {
                m107168g();
                return false;
            }
            if (!this.f100589h.isFinished()) {
                return false;
            }
            int i16 = this.f100585d;
            if (i16 == -1) {
                return super.onTouchEvent(ev2);
            }
            View childAt = getChildAt(i16 - getFirstVisiblePosition());
            this.f100588g = childAt;
            if (childAt != null && ViewSwipeListItem.class.isInstance(childAt) && !((ViewSwipeListItem) this.f100588g).m107243a()) {
                return super.onTouchEvent(ev2);
            }
            View view3 = this.f100588g;
            if (view3 != null) {
                viewFindViewById = view3.findViewById(C25727R.id.itemContainer);
            } else {
                viewFindViewById = null;
            }
            if (viewFindViewById == null) {
                this.f100592k = false;
                return super.onTouchEvent(ev2);
            }
            this.f100592k = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
            int i17 = this.f100582a;
            if (i17 == f100581q) {
                this.f100583b = -marginLayoutParams.leftMargin;
                this.f100584c = -marginLayoutParams.rightMargin;
            } else if (i17 == f100579o) {
                this.f100583b = -marginLayoutParams.leftMargin;
            } else if (i17 == f100580p) {
                this.f100584c = -marginLayoutParams.rightMargin;
            }
        }
        return super.onTouchEvent(ev2);
    }
}
