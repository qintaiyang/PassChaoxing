package com.mobeta.android.dslv;

import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.mobeta.android.dslv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ViewOnTouchListenerC29081b extends C29082c implements View.OnTouchListener, GestureDetector.OnGestureListener {

    /* renamed from: D */
    public static final int f109516D = 0;

    /* renamed from: E */
    public static final int f109517E = 1;

    /* renamed from: F */
    public static final int f109518F = 2;

    /* renamed from: G */
    public static final int f109519G = 0;

    /* renamed from: H */
    public static final int f109520H = 1;

    /* renamed from: I */
    public static final int f109521I = -1;

    /* renamed from: A */
    public DragSortListView f109522A;

    /* renamed from: B */
    public int f109523B;

    /* renamed from: C */
    public GestureDetector.OnGestureListener f109524C;

    /* renamed from: e */
    public int f109525e;

    /* renamed from: f */
    public boolean f109526f;

    /* renamed from: g */
    public int f109527g;

    /* renamed from: h */
    public boolean f109528h;

    /* renamed from: i */
    public boolean f109529i;

    /* renamed from: j */
    public GestureDetector f109530j;

    /* renamed from: k */
    public GestureDetector f109531k;

    /* renamed from: l */
    public int f109532l;

    /* renamed from: m */
    public int f109533m;

    /* renamed from: n */
    public int f109534n;

    /* renamed from: o */
    public int f109535o;

    /* renamed from: p */
    public int[] f109536p;

    /* renamed from: q */
    public int f109537q;

    /* renamed from: r */
    public int f109538r;

    /* renamed from: s */
    public int f109539s;

    /* renamed from: t */
    public int f109540t;

    /* renamed from: u */
    public boolean f109541u;

    /* renamed from: v */
    public float f109542v;

    /* renamed from: w */
    public int f109543w;

    /* renamed from: x */
    public int f109544x;

    /* renamed from: y */
    public int f109545y;

    /* renamed from: z */
    public boolean f109546z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.b$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            if (ViewOnTouchListenerC29081b.this.f109528h && ViewOnTouchListenerC29081b.this.f109529i) {
                int width = ViewOnTouchListenerC29081b.this.f109522A.getWidth() / 5;
                if (velocityX > ViewOnTouchListenerC29081b.this.f109542v) {
                    if (ViewOnTouchListenerC29081b.this.f109523B > (-width)) {
                        ViewOnTouchListenerC29081b.this.f109522A.m116568C0(true, velocityX);
                    }
                } else if (velocityX < (-ViewOnTouchListenerC29081b.this.f109542v) && ViewOnTouchListenerC29081b.this.f109523B < width) {
                    ViewOnTouchListenerC29081b.this.f109522A.m116568C0(true, velocityX);
                }
                ViewOnTouchListenerC29081b.this.f109529i = false;
            }
            return false;
        }
    }

    public ViewOnTouchListenerC29081b(DragSortListView dslv) {
        this(dslv, 0, 0, 1);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        int i11;
        if (e12 != null && e22 != null) {
            int x11 = (int) e12.getX();
            int y11 = (int) e12.getY();
            int x12 = (int) e22.getX();
            int y12 = (int) e22.getY();
            int i12 = x12 - this.f109537q;
            int i13 = y12 - this.f109538r;
            if (this.f109546z && !this.f109541u && ((i11 = this.f109533m) != -1 || this.f109534n != -1)) {
                if (i11 != -1) {
                    if (this.f109525e == 1 && Math.abs(y12 - y11) > this.f109532l && this.f109526f) {
                        m116647x(this.f109533m, i12, i13);
                    } else if (this.f109525e != 0 && Math.abs(x12 - x11) > this.f109532l && this.f109528h) {
                        this.f109529i = true;
                        m116647x(this.f109534n, i12, i13);
                    }
                } else if (this.f109534n != -1) {
                    if (Math.abs(x12 - x11) > this.f109532l && this.f109528h) {
                        this.f109529i = true;
                        m116647x(this.f109534n, i12, i13);
                    } else if (Math.abs(y12 - y11) > this.f109532l) {
                        this.f109546z = false;
                    }
                }
            }
        }
        return false;
    }

    public ViewOnTouchListenerC29081b(DragSortListView dslv, int dragHandleId, int dragInitMode, int removeMode) {
        this(dslv, dragHandleId, dragInitMode, removeMode, 0);
    }

    @Override // com.mobeta.android.dslv.C29082c, com.mobeta.android.dslv.DragSortListView.InterfaceC29072k
    /* renamed from: c */
    public void mo116619c(View floatView, Point position, Point touch) {
        if (this.f109528h && this.f109529i) {
            this.f109523B = position.x;
        }
    }

    /* renamed from: k */
    public int m116634k(MotionEvent ev2) {
        return m116633A(ev2, this.f109543w);
    }

    /* renamed from: l */
    public int m116635l(MotionEvent ev2) {
        return m116633A(ev2, this.f109545y);
    }

    /* renamed from: m */
    public int m116636m() {
        return this.f109525e;
    }

    /* renamed from: n */
    public int m116637n() {
        return this.f109527g;
    }

    /* renamed from: o */
    public boolean m116638o() {
        return this.f109528h;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent ev2) {
        if (this.f109528h && this.f109527g == 0) {
            this.f109535o = m116633A(ev2, this.f109544x);
        }
        int iM116648y = m116648y(ev2);
        this.f109533m = iM116648y;
        if (iM116648y != -1 && this.f109525e == 0) {
            m116647x(iM116648y, ((int) ev2.getX()) - this.f109537q, ((int) ev2.getY()) - this.f109538r);
        }
        this.f109529i = false;
        this.f109546z = true;
        this.f109523B = 0;
        this.f109534n = m116649z(ev2);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
        if (this.f109533m == -1 || this.f109525e != 2) {
            return;
        }
        this.f109522A.performHapticFeedback(0);
        m116647x(this.f109533m, this.f109539s - this.f109537q, this.f109540t - this.f109538r);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent ev2) {
        int i11;
        if (!this.f109528h || this.f109527g != 0 || (i11 = this.f109535o) == -1) {
            return true;
        }
        DragSortListView dragSortListView = this.f109522A;
        dragSortListView.m116604t0(i11 - dragSortListView.getHeaderViewsCount());
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent ev2) {
        if (this.f109522A.m116595k0() && !this.f109522A.m116596l0()) {
            this.f109530j.onTouchEvent(ev2);
            if (this.f109528h && this.f109541u && this.f109527g == 1) {
                this.f109531k.onTouchEvent(ev2);
            }
            int action = ev2.getAction() & 255;
            if (action != 0) {
                if (action != 1) {
                    if (action == 3) {
                    }
                } else if (this.f109528h && this.f109529i) {
                    int i11 = this.f109523B;
                    if (i11 < 0) {
                        i11 = -i11;
                    }
                    if (i11 > this.f109522A.getWidth() / 2) {
                        this.f109522A.m116568C0(true, 0.0f);
                    }
                }
                this.f109529i = false;
                this.f109541u = false;
            } else {
                this.f109539s = (int) ev2.getX();
                this.f109540t = (int) ev2.getY();
            }
        }
        return false;
    }

    /* renamed from: p */
    public boolean m116639p() {
        return this.f109526f;
    }

    /* renamed from: q */
    public void m116640q(int id2) {
        this.f109544x = id2;
    }

    /* renamed from: r */
    public void m116641r(int id2) {
        this.f109543w = id2;
    }

    /* renamed from: s */
    public void m116642s(int mode) {
        this.f109525e = mode;
    }

    /* renamed from: t */
    public void m116643t(int id2) {
        this.f109545y = id2;
    }

    /* renamed from: u */
    public void m116644u(boolean enabled) {
        this.f109528h = enabled;
    }

    /* renamed from: v */
    public void m116645v(int mode) {
        this.f109527g = mode;
    }

    /* renamed from: w */
    public void m116646w(boolean enabled) {
        this.f109526f = enabled;
    }

    /* renamed from: x */
    public boolean m116647x(int position, int deltaX, int deltaY) {
        int i11 = (!this.f109526f || this.f109529i) ? 0 : 12;
        if (this.f109528h && this.f109529i) {
            i11 |= 3;
        }
        DragSortListView dragSortListView = this.f109522A;
        boolean zM116608y0 = dragSortListView.m116608y0(position - dragSortListView.getHeaderViewsCount(), i11, deltaX, deltaY);
        this.f109541u = zM116608y0;
        return zM116608y0;
    }

    /* renamed from: z */
    public int m116649z(MotionEvent ev2) {
        if (this.f109527g == 1) {
            return m116635l(ev2);
        }
        return -1;
    }

    public ViewOnTouchListenerC29081b(DragSortListView dslv, int dragHandleId, int dragInitMode, int removeMode, int clickRemoveId) {
        this(dslv, dragHandleId, dragInitMode, removeMode, clickRemoveId, 0);
    }

    /* renamed from: A */
    public int m116633A(MotionEvent ev2, int id2) {
        View viewFindViewById;
        int iPointToPosition = this.f109522A.pointToPosition((int) ev2.getX(), (int) ev2.getY());
        int headerViewsCount = this.f109522A.getHeaderViewsCount();
        int footerViewsCount = this.f109522A.getFooterViewsCount();
        int count = this.f109522A.getCount();
        if (iPointToPosition != -1 && iPointToPosition >= headerViewsCount && iPointToPosition < count - footerViewsCount) {
            DragSortListView dragSortListView = this.f109522A;
            View childAt = dragSortListView.getChildAt(iPointToPosition - dragSortListView.getFirstVisiblePosition());
            int rawX = (int) ev2.getRawX();
            int rawY = (int) ev2.getRawY();
            if (id2 == 0) {
                viewFindViewById = childAt;
            } else {
                viewFindViewById = childAt.findViewById(id2);
            }
            if (viewFindViewById != null) {
                viewFindViewById.getLocationOnScreen(this.f109536p);
                int[] iArr = this.f109536p;
                int i11 = iArr[0];
                if (rawX > i11 && rawY > iArr[1] && rawX < i11 + viewFindViewById.getWidth() && rawY < this.f109536p[1] + viewFindViewById.getHeight()) {
                    this.f109537q = childAt.getLeft();
                    this.f109538r = childAt.getTop();
                    return iPointToPosition;
                }
            }
        }
        return -1;
    }

    /* renamed from: y */
    public int m116648y(MotionEvent ev2) {
        return m116634k(ev2);
    }

    public ViewOnTouchListenerC29081b(DragSortListView dslv, int dragHandleId, int dragInitMode, int removeMode, int clickRemoveId, int flingHandleId) {
        super(dslv);
        this.f109525e = 0;
        this.f109526f = true;
        this.f109528h = false;
        this.f109529i = false;
        this.f109533m = -1;
        this.f109534n = -1;
        this.f109535o = -1;
        this.f109536p = new int[2];
        this.f109541u = false;
        this.f109542v = 500.0f;
        this.f109524C = new a();
        this.f109522A = dslv;
        this.f109530j = new GestureDetector(dslv.getContext(), this);
        GestureDetector gestureDetector = new GestureDetector(dslv.getContext(), this.f109524C);
        this.f109531k = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f109532l = ViewConfiguration.get(dslv.getContext()).getScaledTouchSlop();
        this.f109543w = dragHandleId;
        this.f109544x = clickRemoveId;
        this.f109545y = flingHandleId;
        m116645v(removeMode);
        m116642s(dragInitMode);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent ev2) {
    }
}
