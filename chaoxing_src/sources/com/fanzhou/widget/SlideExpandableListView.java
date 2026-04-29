package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ExpandableListView;
import android.widget.Scroller;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SlideExpandableListView extends ExpandableListView {

    /* renamed from: n */
    public static int f100560n = 0;

    /* renamed from: o */
    public static int f100561o = 1;

    /* renamed from: p */
    public static int f100562p = 2;

    /* renamed from: q */
    public static int f100563q = 3;

    /* renamed from: a */
    public int f100564a;

    /* renamed from: b */
    public int f100565b;

    /* renamed from: c */
    public int f100566c;

    /* renamed from: d */
    public int f100567d;

    /* renamed from: e */
    public int f100568e;

    /* renamed from: f */
    public int f100569f;

    /* renamed from: g */
    public View f100570g;

    /* renamed from: h */
    public Scroller f100571h;

    /* renamed from: i */
    public int f100572i;

    /* renamed from: j */
    public boolean f100573j;

    /* renamed from: k */
    public boolean f100574k;

    /* renamed from: l */
    public boolean f100575l;

    /* renamed from: m */
    public boolean f100576m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.SlideExpandableListView$a */
    public class C26155a implements AdapterView.OnItemLongClickListener {
        public C26155a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if ((SlideExpandableListView.this.f100570g != null && SlideView.class.isInstance(SlideExpandableListView.this.f100570g) && !((SlideView) SlideExpandableListView.this.f100570g).m107174a()) || !SlideExpandableListView.this.f100576m || !SlideExpandableListView.this.f100574k) {
                return false;
            }
            SlideExpandableListView.this.m107160l();
            SlideExpandableListView.this.f100574k = false;
            return true;
        }
    }

    public SlideExpandableListView(Context context) {
        super(context);
        this.f100564a = f100560n;
        this.f100565b = 0;
        this.f100566c = 0;
        this.f100573j = false;
        this.f100574k = false;
        this.f100575l = false;
        this.f100576m = false;
        m107159k();
    }

    /* renamed from: g */
    public final void m107155g() {
        View view;
        this.f100575l = false;
        Scroller scroller = this.f100571h;
        if (scroller != null && (view = this.f100570g) != null) {
            scroller.startScroll(view.getScrollX(), 0, -this.f100570g.getScrollX(), 0, Math.abs(this.f100570g.getScrollX()));
        }
        postInvalidate();
    }

    /* renamed from: i */
    public final void m107157i() {
        this.f100575l = true;
        int scrollX = this.f100566c - this.f100570g.getScrollX();
        this.f100571h.startScroll(this.f100570g.getScrollX(), 0, scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    /* renamed from: j */
    public final void m107158j() {
        this.f100575l = true;
        int scrollX = this.f100565b + this.f100570g.getScrollX();
        this.f100571h.startScroll(this.f100570g.getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f100571h.computeScrollOffset()) {
            this.f100570g.scrollTo(this.f100571h.getCurrX(), this.f100571h.getCurrY());
            postInvalidate();
        }
    }

    /* renamed from: e */
    public void m107153e(int mode) {
        this.f100564a = mode;
    }

    /* renamed from: f */
    public boolean m107154f() {
        return this.f100575l;
    }

    /* renamed from: h */
    public final void m107156h() {
        int i11;
        int i12;
        if (this.f100564a == f100560n) {
            return;
        }
        if (this.f100570g.getScrollX() > 0 && ((i12 = this.f100564a) == f100563q || i12 == f100562p)) {
            if (this.f100570g.getScrollX() >= this.f100566c / 2) {
                m107157i();
                return;
            } else {
                m107155g();
                return;
            }
        }
        if (this.f100570g.getScrollX() >= 0 || !((i11 = this.f100564a) == f100563q || i11 == f100561o)) {
            m107155g();
        } else if (this.f100570g.getScrollX() <= (-this.f100565b) / 2) {
            m107158j();
        } else {
            m107155g();
        }
    }

    /* renamed from: k */
    public final void m107159k() {
        this.f100571h = new Scroller(getContext());
        this.f100572i = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setOnItemLongClickListener(new C26155a());
    }

    /* renamed from: l */
    public void m107160l() {
        View view = this.f100570g;
        if (view == null || !SlideView.class.isInstance(view) || ((SlideView) this.f100570g).m107174a()) {
            int i11 = this.f100564a;
            if (i11 == f100562p) {
                m107157i();
            } else if (i11 == f100561o) {
                m107158j();
            }
        }
    }

    public void setOpenLongClickMod(boolean isOpenLongClickMod) {
        this.f100576m = isOpenLongClickMod;
    }

    public void setSlidePosition(int position) {
        this.f100567d = position;
        this.f100570g = getChildAt(position - getFirstVisiblePosition());
    }

    /* renamed from: m */
    public void m107161m() {
        m107155g();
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
                    View view2 = this.f100570g;
                    if (view2 != null && SlideView.class.isInstance(view2) && !((SlideView) this.f100570g).m107174a()) {
                        return super.onTouchEvent(ev2);
                    }
                    if (this.f100574k && this.f100567d != -1 && Math.abs(ev2.getX() - this.f100569f) > this.f100572i && Math.abs(ev2.getY() - this.f100568e) < this.f100572i) {
                        int i15 = this.f100569f - x11;
                        if (i15 > 0 && ((i14 = this.f100564a) == f100563q || i14 == f100562p)) {
                            this.f100573j = true;
                        } else if (i15 < 0 && ((i13 = this.f100564a) == f100563q || i13 == f100561o)) {
                            this.f100573j = true;
                        } else {
                            this.f100573j = false;
                        }
                    }
                    if (this.f100573j) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(ev2);
                        motionEventObtain.setAction((ev2.getActionIndex() << 8) | 3);
                        onTouchEvent(motionEventObtain);
                        requestDisallowInterceptTouchEvent(true);
                        int iAbs = this.f100569f - x11;
                        if (iAbs < 0 && ((i12 = this.f100564a) == f100563q || i12 == f100561o)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100565b)) {
                                iAbs = Math.abs(this.f100565b);
                            }
                            this.f100570g.scrollTo(iAbs, 0);
                        } else if (iAbs > 0 && ((i11 = this.f100564a) == f100563q || i11 == f100562p)) {
                            if (Math.abs(iAbs) > Math.abs(this.f100566c)) {
                                iAbs = Math.abs(this.f100566c);
                            }
                            this.f100570g.scrollTo(iAbs, 0);
                        } else {
                            this.f100570g.scrollTo(0, 0);
                        }
                        return true;
                    }
                    view = this.f100570g;
                    if (view == null) {
                    }
                    if (this.f100573j) {
                    }
                }
            } else {
                view = this.f100570g;
                if (view == null && SlideView.class.isInstance(view) && !((SlideView) this.f100570g).m107174a()) {
                    return super.onTouchEvent(ev2);
                }
                if (this.f100573j) {
                    this.f100574k = false;
                    this.f100573j = false;
                    m107156h();
                }
            }
        } else {
            if (this.f100564a == f100560n) {
                return super.onTouchEvent(ev2);
            }
            this.f100569f = (int) ev2.getX();
            int y11 = (int) ev2.getY();
            this.f100568e = y11;
            this.f100567d = pointToPosition(this.f100569f, y11);
            if (this.f100575l) {
                m107155g();
                return false;
            }
            if (!this.f100571h.isFinished()) {
                return false;
            }
            int i16 = this.f100567d;
            if (i16 == -1) {
                return super.onTouchEvent(ev2);
            }
            View childAt = getChildAt(i16 - getFirstVisiblePosition());
            this.f100570g = childAt;
            if (childAt != null && SlideView.class.isInstance(childAt) && !((SlideView) this.f100570g).m107174a()) {
                return super.onTouchEvent(ev2);
            }
            View view3 = this.f100570g;
            if (view3 != null) {
                viewFindViewById = view3.findViewById(C25727R.id.item_view);
            } else {
                viewFindViewById = null;
            }
            if (viewFindViewById == null) {
                this.f100574k = false;
                return super.onTouchEvent(ev2);
            }
            this.f100574k = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
            int i17 = this.f100564a;
            if (i17 == f100563q) {
                this.f100565b = -marginLayoutParams.leftMargin;
                this.f100566c = -marginLayoutParams.rightMargin;
            } else if (i17 == f100561o) {
                this.f100565b = -marginLayoutParams.leftMargin;
            } else if (i17 == f100562p) {
                this.f100566c = -marginLayoutParams.rightMargin;
            }
        }
        return super.onTouchEvent(ev2);
    }

    public SlideExpandableListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100564a = f100560n;
        this.f100565b = 0;
        this.f100566c = 0;
        this.f100573j = false;
        this.f100574k = false;
        this.f100575l = false;
        this.f100576m = false;
        m107159k();
    }

    public SlideExpandableListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100564a = f100560n;
        this.f100565b = 0;
        this.f100566c = 0;
        this.f100573j = false;
        this.f100574k = false;
        this.f100575l = false;
        this.f100576m = false;
        m107159k();
    }
}
