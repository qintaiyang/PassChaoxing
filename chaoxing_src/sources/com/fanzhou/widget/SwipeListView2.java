package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Scroller;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SwipeListView2 extends PullToRefreshAndLoadListView {

    /* renamed from: C0 */
    public static int f100657C0 = 0;

    /* renamed from: P0 */
    public static int f100658P0 = 1;

    /* renamed from: V0 */
    public static int f100659V0 = 2;

    /* renamed from: W0 */
    public static int f100660W0 = 3;

    /* renamed from: N */
    public int f100661N;

    /* renamed from: O */
    public int f100662O;

    /* renamed from: P */
    public int f100663P;

    /* renamed from: Q */
    public int f100664Q;

    /* renamed from: R */
    public int f100665R;

    /* renamed from: S */
    public int f100666S;

    /* renamed from: T */
    public View f100667T;

    /* renamed from: U */
    public Scroller f100668U;

    /* renamed from: V */
    public int f100669V;

    /* renamed from: W */
    public boolean f100670W;

    /* renamed from: a0 */
    public boolean f100671a0;

    /* renamed from: b0 */
    public boolean f100672b0;

    /* renamed from: c0 */
    public boolean f100673c0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.SwipeListView2$a */
    public class C26164a implements AdapterView.OnItemLongClickListener {
        public C26164a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if ((SwipeListView2.this.f100667T != null && ViewSwipeListItem.class.isInstance(SwipeListView2.this.f100667T) && !((ViewSwipeListItem) SwipeListView2.this.f100667T).m107243a()) || !SwipeListView2.this.f100673c0 || !SwipeListView2.this.f100671a0) {
                return false;
            }
            SwipeListView2.this.m107232M();
            SwipeListView2.this.f100671a0 = false;
            return true;
        }
    }

    public SwipeListView2(Context context) {
        super(context);
        this.f100661N = f100657C0;
        this.f100662O = 0;
        this.f100663P = 0;
        this.f100670W = false;
        this.f100671a0 = false;
        this.f100672b0 = false;
        this.f100673c0 = false;
        m107231L();
    }

    /* renamed from: H */
    public final void m107227H() {
        View view;
        this.f100672b0 = false;
        Scroller scroller = this.f100668U;
        if (scroller != null && (view = this.f100667T) != null) {
            scroller.startScroll(view.getScrollX(), 0, -this.f100667T.getScrollX(), 0, Math.abs(this.f100667T.getScrollX()));
        }
        postInvalidate();
    }

    /* renamed from: J */
    public final void m107229J() {
        this.f100672b0 = true;
        int scrollX = this.f100663P - this.f100667T.getScrollX();
        this.f100668U.startScroll(this.f100667T.getScrollX(), 0, scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    /* renamed from: K */
    public final void m107230K() {
        this.f100672b0 = true;
        int scrollX = this.f100662O + this.f100667T.getScrollX();
        this.f100668U.startScroll(this.f100667T.getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    /* renamed from: F */
    public void m107225F(int mode) {
        this.f100661N = mode;
    }

    /* renamed from: G */
    public boolean m107226G() {
        return this.f100672b0;
    }

    /* renamed from: I */
    public final void m107228I() {
        int i11;
        int i12;
        if (this.f100661N == f100657C0) {
            return;
        }
        if (this.f100667T.getScrollX() > 0 && ((i12 = this.f100661N) == f100660W0 || i12 == f100659V0)) {
            if (this.f100667T.getScrollX() >= this.f100663P / 2) {
                m107229J();
                return;
            } else {
                m107227H();
                return;
            }
        }
        if (this.f100667T.getScrollX() >= 0 || !((i11 = this.f100661N) == f100660W0 || i11 == f100658P0)) {
            m107227H();
        } else if (this.f100667T.getScrollX() <= (-this.f100662O) / 2) {
            m107230K();
        } else {
            m107227H();
        }
    }

    /* renamed from: L */
    public final void m107231L() {
        this.f100668U = new Scroller(getContext());
        this.f100669V = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setOnItemLongClickListener(new C26164a());
    }

    /* renamed from: M */
    public void m107232M() {
        View view = this.f100667T;
        if (view == null || !ViewSwipeListItem.class.isInstance(view) || ((ViewSwipeListItem) this.f100667T).m107243a()) {
            int i11 = this.f100661N;
            if (i11 == f100659V0) {
                m107229J();
            } else if (i11 == f100658P0) {
                m107230K();
            }
        }
    }

    @Override // com.fanzhou.widget.PullToRefreshListView, android.view.View
    public void computeScroll() {
        if (this.f100668U.computeScrollOffset()) {
            this.f100667T.scrollTo(this.f100668U.getCurrX(), this.f100668U.getCurrY());
            postInvalidate();
        }
        super.computeScroll();
    }

    public void setOpenLongClickMod(boolean isOpenLongClickMod) {
        this.f100673c0 = isOpenLongClickMod;
    }

    public void setSlidePosition(int position) {
        this.f100664Q = position;
        this.f100667T = getChildAt(position - getFirstVisiblePosition());
    }

    /* renamed from: N */
    public void m107233N() {
        m107227H();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0108  */
    @Override // com.fanzhou.widget.PullToRefreshListView, android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent ev2) {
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
                    View view2 = this.f100667T;
                    if (view2 != null && ViewSwipeListItem.class.isInstance(view2) && !((ViewSwipeListItem) this.f100667T).m107243a()) {
                        return super.onTouchEvent(ev2);
                    }
                    if (this.f100671a0 && this.f100664Q != -1 && Math.abs(ev2.getX() - this.f100666S) > this.f100669V && Math.abs(ev2.getY() - this.f100665R) < this.f100669V) {
                        int i15 = this.f100666S - x11;
                        if (i15 > 0 && ((i14 = this.f100661N) == f100660W0 || i14 == f100659V0)) {
                            this.f100670W = true;
                        } else if (i15 < 0 && ((i13 = this.f100661N) == f100660W0 || i13 == f100658P0)) {
                            this.f100670W = true;
                        } else {
                            this.f100670W = false;
                        }
                    }
                    if (this.f100670W) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(ev2);
                        motionEventObtain.setAction((ev2.getActionIndex() << 8) | 3);
                        onTouchEvent(motionEventObtain);
                        requestDisallowInterceptTouchEvent(true);
                        int iAbs = this.f100666S - x11;
                        if (iAbs < 0 && ((i12 = this.f100661N) == f100660W0 || i12 == f100658P0)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100662O)) {
                                iAbs = Math.abs(this.f100662O);
                            }
                            this.f100667T.scrollTo(iAbs, 0);
                        } else if (iAbs > 0 && ((i11 = this.f100661N) == f100660W0 || i11 == f100659V0)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100663P)) {
                                iAbs = Math.abs(this.f100663P);
                            }
                            this.f100667T.scrollTo(iAbs, 0);
                        } else {
                            this.f100667T.scrollTo(0, 0);
                        }
                        return true;
                    }
                    view = this.f100667T;
                    if (view == null) {
                    }
                    if (this.f100670W) {
                    }
                }
            } else {
                view = this.f100667T;
                if (view == null && ViewSwipeListItem.class.isInstance(view) && !((ViewSwipeListItem) this.f100667T).m107243a()) {
                    return super.onTouchEvent(ev2);
                }
                if (this.f100670W) {
                    this.f100671a0 = false;
                    this.f100670W = false;
                    m107228I();
                }
            }
        } else {
            if (this.f100661N == f100657C0) {
                return super.onTouchEvent(ev2);
            }
            this.f100666S = (int) ev2.getX();
            int y11 = (int) ev2.getY();
            this.f100665R = y11;
            this.f100664Q = pointToPosition(this.f100666S, y11);
            if (this.f100672b0) {
                m107227H();
                return false;
            }
            if (!this.f100668U.isFinished()) {
                return false;
            }
            int i16 = this.f100664Q;
            if (i16 == -1) {
                return super.onTouchEvent(ev2);
            }
            View childAt = getChildAt(i16 - getFirstVisiblePosition());
            this.f100667T = childAt;
            if (childAt != null && ViewSwipeListItem.class.isInstance(childAt) && !((ViewSwipeListItem) this.f100667T).m107243a()) {
                return super.onTouchEvent(ev2);
            }
            View view3 = this.f100667T;
            if (view3 != null) {
                View viewFindViewById = view3.findViewById(C25727R.id.itemContainer);
                this.f100667T = viewFindViewById;
                if (viewFindViewById == null) {
                    this.f100671a0 = false;
                    return super.onTouchEvent(ev2);
                }
                this.f100671a0 = true;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
                int i17 = this.f100661N;
                if (i17 == f100660W0) {
                    this.f100662O = -marginLayoutParams.leftMargin;
                    this.f100663P = -marginLayoutParams.rightMargin;
                } else if (i17 == f100658P0) {
                    this.f100662O = -marginLayoutParams.leftMargin;
                } else if (i17 == f100659V0) {
                    this.f100663P = -marginLayoutParams.rightMargin;
                }
            }
        }
        return super.onTouchEvent(ev2);
    }

    public SwipeListView2(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100661N = f100657C0;
        this.f100662O = 0;
        this.f100663P = 0;
        this.f100670W = false;
        this.f100671a0 = false;
        this.f100672b0 = false;
        this.f100673c0 = false;
        m107231L();
    }

    public SwipeListView2(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100661N = f100657C0;
        this.f100662O = 0;
        this.f100663P = 0;
        this.f100670W = false;
        this.f100671a0 = false;
        this.f100672b0 = false;
        this.f100673c0 = false;
        m107231L();
    }
}
