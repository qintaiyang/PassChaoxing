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
public class SwipeExpandableListView extends PullToRefreshAndLoadExpandableListView {

    /* renamed from: C0 */
    public static int f100622C0 = 3;

    /* renamed from: a0 */
    public static int f100623a0 = 0;

    /* renamed from: b0 */
    public static int f100624b0 = 1;

    /* renamed from: c0 */
    public static int f100625c0 = 2;

    /* renamed from: L */
    public int f100626L;

    /* renamed from: M */
    public int f100627M;

    /* renamed from: N */
    public int f100628N;

    /* renamed from: O */
    public int f100629O;

    /* renamed from: P */
    public int f100630P;

    /* renamed from: Q */
    public int f100631Q;

    /* renamed from: R */
    public View f100632R;

    /* renamed from: S */
    public Scroller f100633S;

    /* renamed from: T */
    public int f100634T;

    /* renamed from: U */
    public boolean f100635U;

    /* renamed from: V */
    public boolean f100636V;

    /* renamed from: W */
    public boolean f100637W;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.SwipeExpandableListView$a */
    public class C26162a implements AdapterView.OnItemLongClickListener {
        public C26162a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (!SwipeExpandableListView.this.f100637W) {
                return false;
            }
            SwipeExpandableListView.this.m107202B();
            return true;
        }
    }

    public SwipeExpandableListView(Context context) {
        this(context, null);
    }

    /* renamed from: A */
    public final void m107201A() {
        this.f100636V = true;
        int scrollX = this.f100627M + this.f100632R.getScrollX();
        this.f100633S.startScroll(this.f100632R.getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    /* renamed from: x */
    public final void m107205x() {
        View view;
        this.f100636V = false;
        Scroller scroller = this.f100633S;
        if (scroller != null && (view = this.f100632R) != null) {
            scroller.startScroll(view.getScrollX(), 0, -this.f100632R.getScrollX(), 0, Math.abs(this.f100632R.getScrollX()));
        }
        postInvalidate();
    }

    /* renamed from: z */
    public final void m107207z() {
        this.f100636V = true;
        int scrollX = this.f100628N - this.f100632R.getScrollX();
        this.f100633S.startScroll(this.f100632R.getScrollX(), 0, scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    public SwipeExpandableListView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: B */
    public void m107202B() {
        int i11 = this.f100626L;
        if (i11 == f100625c0) {
            m107207z();
        } else if (i11 == f100624b0) {
            m107201A();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f100633S.computeScrollOffset()) {
            this.f100632R.scrollTo(this.f100633S.getCurrX(), this.f100633S.getCurrY());
            postInvalidate();
        }
    }

    public void setOpenLongClickMod(boolean isOpenLongClickMod) {
        this.f100637W = isOpenLongClickMod;
    }

    /* renamed from: w */
    public void m107204w(int mode) {
        this.f100626L = mode;
    }

    /* renamed from: y */
    public final void m107206y() {
        int i11;
        int i12;
        if (this.f100626L == f100623a0) {
            return;
        }
        if (this.f100632R.getScrollX() > 0 && ((i12 = this.f100626L) == f100622C0 || i12 == f100625c0)) {
            if (this.f100632R.getScrollX() >= this.f100628N / 2) {
                m107207z();
                return;
            } else {
                m107205x();
                return;
            }
        }
        if (this.f100632R.getScrollX() >= 0 || !((i11 = this.f100626L) == f100622C0 || i11 == f100624b0)) {
            m107205x();
        } else if (this.f100632R.getScrollX() <= (-this.f100627M) / 2) {
            m107201A();
        } else {
            m107205x();
        }
    }

    public SwipeExpandableListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100626L = f100623a0;
        this.f100627M = 0;
        this.f100628N = 0;
        this.f100635U = false;
        this.f100636V = false;
        this.f100637W = false;
        this.f100633S = new Scroller(context);
        this.f100634T = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setOnItemLongClickListener(new C26162a());
    }

    /* renamed from: C */
    public void m107203C() {
        m107205x();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4  */
    @Override // com.fanzhou.widget.PullToRefreshExpandableListView, android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent ev2) {
        int i11;
        int i12;
        int i13;
        int i14;
        int action = ev2.getAction();
        int x11 = (int) ev2.getX();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.f100635U && this.f100629O != -1 && Math.abs(ev2.getX() - this.f100631Q) > this.f100634T && Math.abs(ev2.getY() - this.f100630P) < this.f100634T) {
                        int i15 = this.f100631Q - x11;
                        if (i15 > 0 && ((i14 = this.f100626L) == f100622C0 || i14 == f100625c0)) {
                            this.f100635U = true;
                        } else if (i15 < 0 && ((i13 = this.f100626L) == f100622C0 || i13 == f100624b0)) {
                            this.f100635U = true;
                        } else {
                            this.f100635U = false;
                        }
                    }
                    if (this.f100635U) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(ev2);
                        motionEventObtain.setAction((ev2.getActionIndex() << 8) | 3);
                        onTouchEvent(motionEventObtain);
                        requestDisallowInterceptTouchEvent(true);
                        int iAbs = this.f100631Q - x11;
                        if (iAbs < 0 && ((i12 = this.f100626L) == f100622C0 || i12 == f100624b0)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100627M)) {
                                iAbs = Math.abs(this.f100627M);
                            }
                            this.f100632R.scrollTo(iAbs, 0);
                        } else if (iAbs > 0 && ((i11 = this.f100626L) == f100622C0 || i11 == f100625c0)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100628N)) {
                                iAbs = Math.abs(this.f100628N);
                            }
                            this.f100632R.scrollTo(iAbs, 0);
                        } else {
                            this.f100632R.scrollTo(0, 0);
                        }
                        return true;
                    }
                    if (this.f100635U) {
                    }
                }
            } else if (this.f100635U) {
                this.f100635U = false;
                m107206y();
            }
        } else {
            System.out.println("touch-->down");
            if (this.f100626L == f100623a0) {
                return super.onTouchEvent(ev2);
            }
            this.f100631Q = (int) ev2.getX();
            int y11 = (int) ev2.getY();
            this.f100630P = y11;
            this.f100629O = pointToPosition(this.f100631Q, y11);
            if (this.f100636V) {
                m107205x();
                return false;
            }
            if (!this.f100633S.isFinished()) {
                return false;
            }
            int i16 = this.f100629O;
            if (i16 == -1) {
                return super.onTouchEvent(ev2);
            }
            View childAt = getChildAt(i16 - getFirstVisiblePosition());
            this.f100632R = childAt;
            View viewFindViewById = childAt.findViewById(C25727R.id.itemContainer);
            if (viewFindViewById == null) {
                this.f100635U = false;
                return super.onTouchEvent(ev2);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
            int i17 = this.f100626L;
            if (i17 == f100622C0) {
                this.f100627M = -marginLayoutParams.leftMargin;
                this.f100628N = -marginLayoutParams.rightMargin;
            } else if (i17 == f100624b0) {
                this.f100627M = -marginLayoutParams.leftMargin;
            } else if (i17 == f100625c0) {
                this.f100628N = -marginLayoutParams.rightMargin;
            }
        }
        return super.onTouchEvent(ev2);
    }
}
