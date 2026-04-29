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
public class SwipeListView extends PullToRefreshAndLoadListView {

    /* renamed from: C0 */
    public static int f100639C0 = 0;

    /* renamed from: P0 */
    public static int f100640P0 = 1;

    /* renamed from: V0 */
    public static int f100641V0 = 2;

    /* renamed from: W0 */
    public static int f100642W0 = 3;

    /* renamed from: N */
    public int f100643N;

    /* renamed from: O */
    public int f100644O;

    /* renamed from: P */
    public int f100645P;

    /* renamed from: Q */
    public int f100646Q;

    /* renamed from: R */
    public int f100647R;

    /* renamed from: S */
    public int f100648S;

    /* renamed from: T */
    public View f100649T;

    /* renamed from: U */
    public Scroller f100650U;

    /* renamed from: V */
    public int f100651V;

    /* renamed from: W */
    public boolean f100652W;

    /* renamed from: a0 */
    public boolean f100653a0;

    /* renamed from: b0 */
    public boolean f100654b0;

    /* renamed from: c0 */
    public boolean f100655c0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.SwipeListView$a */
    public class C26163a implements AdapterView.OnItemLongClickListener {
        public C26163a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if ((SwipeListView.this.f100649T != null && ViewSwipeListItem.class.isInstance(SwipeListView.this.f100649T) && !((ViewSwipeListItem) SwipeListView.this.f100649T).m107243a()) || !SwipeListView.this.f100655c0 || !SwipeListView.this.f100653a0) {
                return false;
            }
            SwipeListView.this.m107219M();
            SwipeListView.this.f100653a0 = false;
            return true;
        }
    }

    public SwipeListView(Context context) {
        super(context);
        this.f100643N = f100639C0;
        this.f100644O = 0;
        this.f100645P = 0;
        this.f100652W = false;
        this.f100653a0 = false;
        this.f100654b0 = false;
        this.f100655c0 = false;
        m107216L();
    }

    /* renamed from: H */
    private void m107212H() {
        View view;
        this.f100654b0 = false;
        Scroller scroller = this.f100650U;
        if (scroller != null && (view = this.f100649T) != null) {
            scroller.startScroll(view.getScrollX(), 0, -this.f100649T.getScrollX(), 0, Math.abs(this.f100649T.getScrollX()));
        }
        postInvalidate();
    }

    /* renamed from: J */
    private void m107214J() {
        this.f100654b0 = true;
        int scrollX = this.f100645P - this.f100649T.getScrollX();
        this.f100650U.startScroll(this.f100649T.getScrollX(), 0, scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    /* renamed from: K */
    private void m107215K() {
        this.f100654b0 = true;
        int scrollX = this.f100644O + this.f100649T.getScrollX();
        this.f100650U.startScroll(this.f100649T.getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    /* renamed from: I */
    private void m107213I() {
        int i11;
        int i12;
        if (this.f100643N == f100639C0) {
            return;
        }
        if (this.f100649T.getScrollX() > 0 && ((i12 = this.f100643N) == f100642W0 || i12 == f100641V0)) {
            if (this.f100649T.getScrollX() >= this.f100645P / 2) {
                m107214J();
                return;
            } else {
                m107212H();
                return;
            }
        }
        if (this.f100649T.getScrollX() >= 0 || !((i11 = this.f100643N) == f100642W0 || i11 == f100640P0)) {
            m107212H();
        } else if (this.f100649T.getScrollX() <= (-this.f100644O) / 2) {
            m107215K();
        } else {
            m107212H();
        }
    }

    /* renamed from: L */
    private void m107216L() {
        this.f100650U = new Scroller(getContext());
        this.f100651V = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setOnItemLongClickListener(new C26163a());
    }

    /* renamed from: F */
    public void m107217F(int mode) {
        this.f100643N = mode;
    }

    /* renamed from: G */
    public boolean m107218G() {
        return this.f100654b0;
    }

    /* renamed from: M */
    public void m107219M() {
        View view = this.f100649T;
        if (view == null || !ViewSwipeListItem.class.isInstance(view) || ((ViewSwipeListItem) this.f100649T).m107243a()) {
            int i11 = this.f100643N;
            if (i11 == f100641V0) {
                m107214J();
            } else if (i11 == f100640P0) {
                m107215K();
            }
        }
    }

    @Override // com.fanzhou.widget.PullToRefreshListView, android.view.View
    public void computeScroll() {
        if (this.f100650U.computeScrollOffset()) {
            this.f100649T.scrollTo(this.f100650U.getCurrX(), this.f100650U.getCurrY());
            postInvalidate();
        }
        super.computeScroll();
    }

    public void setOpenLongClickMod(boolean isOpenLongClickMod) {
        this.f100655c0 = isOpenLongClickMod;
    }

    public void setSlidePosition(int position) {
        this.f100646Q = position;
        this.f100649T = getChildAt(position - getFirstVisiblePosition());
    }

    /* renamed from: N */
    public void m107220N() {
        m107212H();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0108  */
    @Override // com.fanzhou.widget.PullToRefreshListView, android.widget.AbsListView, android.view.View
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
                    View view2 = this.f100649T;
                    if (view2 != null && ViewSwipeListItem.class.isInstance(view2) && !((ViewSwipeListItem) this.f100649T).m107243a()) {
                        return super.onTouchEvent(ev2);
                    }
                    if (this.f100653a0 && this.f100646Q != -1 && Math.abs(ev2.getX() - this.f100648S) > this.f100651V && Math.abs(ev2.getY() - this.f100647R) < this.f100651V) {
                        int i15 = this.f100648S - x11;
                        if (i15 > 0 && ((i14 = this.f100643N) == f100642W0 || i14 == f100641V0)) {
                            this.f100652W = true;
                        } else if (i15 < 0 && ((i13 = this.f100643N) == f100642W0 || i13 == f100640P0)) {
                            this.f100652W = true;
                        } else {
                            this.f100652W = false;
                        }
                    }
                    if (this.f100652W) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(ev2);
                        motionEventObtain.setAction((ev2.getActionIndex() << 8) | 3);
                        onTouchEvent(motionEventObtain);
                        requestDisallowInterceptTouchEvent(true);
                        int iAbs = this.f100648S - x11;
                        if (iAbs < 0 && ((i12 = this.f100643N) == f100642W0 || i12 == f100640P0)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100644O)) {
                                iAbs = Math.abs(this.f100644O);
                            }
                            this.f100649T.scrollTo(iAbs, 0);
                        } else if (iAbs > 0 && ((i11 = this.f100643N) == f100642W0 || i11 == f100641V0)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100645P)) {
                                iAbs = Math.abs(this.f100645P);
                            }
                            this.f100649T.scrollTo(iAbs, 0);
                        } else {
                            this.f100649T.scrollTo(0, 0);
                        }
                        return true;
                    }
                    view = this.f100649T;
                    if (view == null) {
                    }
                    if (this.f100652W) {
                    }
                }
            } else {
                view = this.f100649T;
                if (view == null && ViewSwipeListItem.class.isInstance(view) && !((ViewSwipeListItem) this.f100649T).m107243a()) {
                    return super.onTouchEvent(ev2);
                }
                if (this.f100652W) {
                    this.f100653a0 = false;
                    this.f100652W = false;
                    m107213I();
                }
            }
        } else {
            if (this.f100643N == f100639C0) {
                return super.onTouchEvent(ev2);
            }
            this.f100648S = (int) ev2.getX();
            int y11 = (int) ev2.getY();
            this.f100647R = y11;
            this.f100646Q = pointToPosition(this.f100648S, y11);
            if (this.f100654b0) {
                m107212H();
                return false;
            }
            if (!this.f100650U.isFinished()) {
                return false;
            }
            int i16 = this.f100646Q;
            if (i16 == -1) {
                return super.onTouchEvent(ev2);
            }
            View childAt = getChildAt(i16 - getFirstVisiblePosition());
            this.f100649T = childAt;
            if (childAt != null && ViewSwipeListItem.class.isInstance(childAt) && !((ViewSwipeListItem) this.f100649T).m107243a()) {
                return super.onTouchEvent(ev2);
            }
            View view3 = this.f100649T;
            if (view3 != null) {
                viewFindViewById = view3.findViewById(C25727R.id.itemContainer);
            } else {
                viewFindViewById = null;
            }
            if (viewFindViewById == null) {
                this.f100653a0 = false;
                return super.onTouchEvent(ev2);
            }
            this.f100653a0 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
            int i17 = this.f100643N;
            if (i17 == f100642W0) {
                this.f100644O = -marginLayoutParams.leftMargin;
                this.f100645P = -marginLayoutParams.rightMargin;
            } else if (i17 == f100640P0) {
                this.f100644O = -marginLayoutParams.leftMargin;
            } else if (i17 == f100641V0) {
                this.f100645P = -marginLayoutParams.rightMargin;
            }
        }
        return super.onTouchEvent(ev2);
    }

    public SwipeListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100643N = f100639C0;
        this.f100644O = 0;
        this.f100645P = 0;
        this.f100652W = false;
        this.f100653a0 = false;
        this.f100654b0 = false;
        this.f100655c0 = false;
        m107216L();
    }

    public SwipeListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100643N = f100639C0;
        this.f100644O = 0;
        this.f100645P = 0;
        this.f100652W = false;
        this.f100653a0 = false;
        this.f100654b0 = false;
        this.f100655c0 = false;
        m107216L();
    }
}
