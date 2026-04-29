package com.chaoxing.mobile.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.ListAdapter;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.widget.HeaderGridView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DragGridView extends HeaderGridView {

    /* renamed from: K */
    public static final int f86201K = 100;

    /* renamed from: A */
    public int f86202A;

    /* renamed from: B */
    public int f86203B;

    /* renamed from: C */
    public int f86204C;

    /* renamed from: D */
    public boolean f86205D;

    /* renamed from: E */
    public ArrayList<C23376e> f86206E;

    /* renamed from: F */
    public Rect f86207F;

    /* renamed from: G */
    public InterfaceC23375d f86208G;

    /* renamed from: H */
    public Handler f86209H;

    /* renamed from: I */
    public Runnable f86210I;

    /* renamed from: J */
    public Runnable f86211J;

    /* renamed from: g */
    public long f86212g;

    /* renamed from: h */
    public boolean f86213h;

    /* renamed from: i */
    public int f86214i;

    /* renamed from: j */
    public int f86215j;

    /* renamed from: k */
    public int f86216k;

    /* renamed from: l */
    public int f86217l;

    /* renamed from: m */
    public int f86218m;

    /* renamed from: n */
    public int f86219n;

    /* renamed from: o */
    public int f86220o;

    /* renamed from: p */
    public int[] f86221p;

    /* renamed from: q */
    public View f86222q;

    /* renamed from: r */
    public ImageView f86223r;

    /* renamed from: s */
    public Vibrator f86224s;

    /* renamed from: t */
    public WindowManager f86225t;

    /* renamed from: u */
    public WindowManager.LayoutParams f86226u;

    /* renamed from: v */
    public Bitmap f86227v;

    /* renamed from: w */
    public int f86228w;

    /* renamed from: x */
    public int f86229x;

    /* renamed from: y */
    public int f86230y;

    /* renamed from: z */
    public int f86231z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.DragGridView$a */
    public class RunnableC23372a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC23372a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (DragGridView.this.f86208G != null) {
                DragGridView.this.f86208G.mo66288c(DragGridView.this.f86219n);
            }
            DragGridView.this.f86213h = true;
            DragGridView.this.f86224s.vibrate(50L);
            DragGridView.this.f86222q.setVisibility(4);
            int i11 = 0;
            while (i11 < DragGridView.this.f86206E.size()) {
                ((C23376e) DragGridView.this.f86206E.get(i11)).m93730b();
                i11++;
            }
            if (DragGridView.this.f86206E.size() <= DragGridView.this.getAdapter().getCount()) {
                while (i11 < DragGridView.this.getAdapter().getCount()) {
                    DragGridView.this.f86206E.add(DragGridView.this.new C23376e(null, -1, -1));
                    i11++;
                }
            }
            DragGridView dragGridView = DragGridView.this;
            dragGridView.m93728z(dragGridView.f86227v, DragGridView.this.f86215j, DragGridView.this.f86216k);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.DragGridView$b */
    public class RunnableC23373b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC23373b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            int top2;
            int bottom;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (DragGridView.this.f86218m > DragGridView.this.f86204C) {
                View childAt = DragGridView.this.getChildAt((r0.getAdapter().getCount() - 1) - DragGridView.this.getFirstVisiblePosition());
                i11 = 100;
                if (childAt != null && 100 > (bottom = childAt.getBottom() - DragGridView.this.getHeight())) {
                    i11 = bottom;
                }
                DragGridView.this.f86209H.postDelayed(DragGridView.this.f86211J, 50L);
            } else if (DragGridView.this.f86218m < DragGridView.this.f86203B) {
                DragGridView dragGridView = DragGridView.this;
                View childAt2 = dragGridView.getChildAt(0 - dragGridView.getFirstVisiblePosition());
                i11 = -100;
                if (childAt2 != null && -100 < (top2 = childAt2.getTop())) {
                    i11 = top2;
                }
                DragGridView.this.f86209H.postDelayed(DragGridView.this.f86211J, 50L);
            } else {
                DragGridView.this.f86209H.removeCallbacks(DragGridView.this.f86211J);
                i11 = 0;
            }
            DragGridView dragGridView2 = DragGridView.this;
            dragGridView2.m93725K(dragGridView2.f86217l, DragGridView.this.f86218m);
            DragGridView.this.smoothScrollBy(i11, 200);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.DragGridView$c */
    public class C23374c extends HeaderGridView.C23386b {
        public C23374c(ArrayList<HeaderGridView.C23385a> headerViewInfos, ListAdapter adapter) {
            super(headerViewInfos, adapter);
        }

        @Override // com.chaoxing.mobile.widget.HeaderGridView.C23386b, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView != null) {
                convertView.clearAnimation();
                convertView.setVisibility(0);
            }
            if (DragGridView.this.f86213h) {
                C23376e c23376e = (C23376e) DragGridView.this.f86206E.get(position);
                if (!c23376e.m93729a()) {
                    if (position == DragGridView.this.getFirstVisiblePosition() - 1 || position == DragGridView.this.getLastVisiblePosition() + 1) {
                        c23376e.f86233a.setVisibility(4);
                        c23376e.f86233a.clearAnimation();
                    }
                    c23376e.m93730b();
                }
                if (DragGridView.this.f86220o > DragGridView.this.f86219n && position < DragGridView.this.f86220o && position >= DragGridView.this.f86219n) {
                    position++;
                } else if (DragGridView.this.f86220o < DragGridView.this.f86219n && position > DragGridView.this.f86220o && position <= DragGridView.this.f86219n) {
                    position--;
                }
            }
            View view = super.getView(position, convertView, parent);
            if (DragGridView.this.f86213h && position == DragGridView.this.f86219n) {
                view.setVisibility(4);
            }
            return view;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.DragGridView$d */
    public interface InterfaceC23375d {
        /* renamed from: a */
        void mo66286a(int startPostion, int stopPosition);

        /* renamed from: b */
        void mo66287b(int moveX, int moveY);

        /* renamed from: c */
        void mo66288c(int startPosition);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.DragGridView$e */
    public class C23376e {

        /* renamed from: a */
        public View f86233a;

        /* renamed from: b */
        public int f86234b;

        /* renamed from: c */
        public int f86235c;

        /* renamed from: b */
        public void m93730b() {
            this.f86233a = null;
            this.f86234b = -1;
            this.f86235c = -1;
        }

        public C23376e(View view, int position, int firstVisiblePosition) {
            this.f86233a = view;
            this.f86234b = position;
            this.f86235c = firstVisiblePosition;
        }

        /* renamed from: a */
        public boolean m93729a() {
            return this.f86233a == null || this.f86234b == -1 || this.f86235c == -1;
        }

        /* renamed from: c */
        public void m93731c(View view, int position, int firstVisiblePosition) {
            this.f86233a = view;
            this.f86234b = position;
            this.f86235c = firstVisiblePosition;
        }
    }

    public DragGridView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: F */
    public final boolean m93720F(View dragView, int x11, int y11) {
        if (dragView == null) {
            return false;
        }
        int left = dragView.getLeft();
        int top2 = dragView.getTop();
        return x11 >= left && x11 <= left + dragView.getWidth() && y11 >= top2 && y11 <= top2 + dragView.getHeight();
    }

    /* renamed from: I */
    public final void m93723I(int startPosition, int endPosition) {
        boolean z11 = startPosition < endPosition;
        int headerViewCount = getHeaderViewCount() * getNumColumns();
        for (int i11 = 0; i11 < getFirstVisiblePosition() - getNumColumns(); i11++) {
            this.f86206E.get(i11).m93730b();
        }
        for (int lastVisiblePosition = getLastVisiblePosition() + getNumColumns(); lastVisiblePosition < this.f86206E.size(); lastVisiblePosition++) {
            this.f86206E.get(lastVisiblePosition).m93730b();
        }
        for (int iMax = Math.max(getFirstVisiblePosition(), headerViewCount); iMax <= getLastVisiblePosition(); iMax++) {
            C23376e c23376e = this.f86206E.get(iMax);
            if (this.f86206E.get(iMax).m93729a()) {
                c23376e.m93731c(getChildAt(iMax - getFirstVisiblePosition()), iMax - getFirstVisiblePosition(), getFirstVisiblePosition());
            } else if (this.f86206E.get(iMax).f86235c != getFirstVisiblePosition()) {
                c23376e.f86234b += c23376e.f86235c - getFirstVisiblePosition();
                c23376e.f86235c = getFirstVisiblePosition();
            }
        }
        if (z11) {
            C23376e c23376e2 = this.f86206E.get(startPosition);
            for (int i12 = startPosition + 1; i12 <= endPosition; i12++) {
                int firstVisiblePosition = i12 - getFirstVisiblePosition();
                C23376e c23376e3 = this.f86206E.get(i12);
                if (!c23376e3.m93729a()) {
                    Animation animationM93716A = m93716A(firstVisiblePosition, c23376e3.f86234b, z11);
                    View view = c23376e3.f86233a;
                    view.clearAnimation();
                    view.startAnimation(animationM93716A);
                    this.f86206E.set(i12 - 1, c23376e3);
                }
            }
            this.f86206E.set(endPosition, c23376e2);
            return;
        }
        C23376e c23376e4 = this.f86206E.get(startPosition);
        for (int i13 = startPosition - 1; i13 >= endPosition; i13--) {
            int firstVisiblePosition2 = i13 - getFirstVisiblePosition();
            C23376e c23376e5 = this.f86206E.get(i13);
            if (!c23376e5.m93729a()) {
                Animation animationM93716A2 = m93716A(firstVisiblePosition2, c23376e5.f86234b, z11);
                View view2 = c23376e5.f86233a;
                view2.clearAnimation();
                view2.startAnimation(animationM93716A2);
                this.f86206E.set(i13 + 1, c23376e5);
            }
        }
        this.f86206E.set(endPosition, c23376e4);
    }

    public DragGridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f86212g = 600L;
        this.f86213h = false;
        this.f86222q = null;
        this.f86205D = true;
        this.f86206E = new ArrayList<>();
        this.f86209H = new Handler();
        this.f86210I = new RunnableC23372a();
        this.f86211J = new RunnableC23373b();
        this.f86224s = (Vibrator) context.getSystemService("vibrator");
        this.f86225t = (WindowManager) context.getSystemService("window");
        this.f86202A = m93696B(context);
        this.f86214i = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* renamed from: B */
    public static int m93696B(Context context) {
        Rect rect = new Rect();
        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        return i11 == 0 ? C6515e.m23599d(context) : i11;
    }

    /* renamed from: C */
    public boolean m93717C() {
        return this.f86205D;
    }

    /* renamed from: D */
    public boolean m93718D() {
        return this.f86213h;
    }

    /* renamed from: G */
    public final boolean m93721G(int position) {
        if (this.f86221p != null) {
            int headerViewCount = getHeaderViewCount() * getNumColumns();
            for (int i11 : this.f86221p) {
                if (i11 + headerViewCount == position) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: H */
    public final void m93722H(int moveX, int moveY) {
        WindowManager.LayoutParams layoutParams = this.f86226u;
        layoutParams.x = (moveX - this.f86229x) + this.f86231z;
        layoutParams.y = ((moveY - this.f86228w) + this.f86230y) - this.f86202A;
        this.f86225t.updateViewLayout(this.f86223r, layoutParams);
        m93725K(moveX, moveY);
        InterfaceC23375d interfaceC23375d = this.f86208G;
        if (interfaceC23375d != null) {
            interfaceC23375d.mo66287b(moveX, moveY);
        }
        this.f86209H.post(this.f86211J);
    }

    /* renamed from: J */
    public final void m93724J() {
        if (this.f86208G != null) {
            int headerViewCount = getHeaderViewCount() * getNumColumns();
            this.f86208G.mo66286a(this.f86219n - headerViewCount, this.f86220o - headerViewCount);
        }
        m93726L();
    }

    /* renamed from: L */
    public final void m93726L() {
        ImageView imageView = this.f86223r;
        if (imageView != null) {
            this.f86225t.removeView(imageView);
            this.f86223r = null;
        }
    }

    @Override // com.chaoxing.mobile.widget.HeaderGridView
    /* renamed from: c */
    public HeaderGridView.C23386b mo93727c(ListAdapter adapter) {
        return new C23374c(this.f86331a, adapter);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f86213h) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (!this.f86213h || this.f86223r == null) {
            return super.onTouchEvent(ev2);
        }
        if (ev2.getAction() != 2) {
            return true;
        }
        this.f86217l = (int) ev2.getX();
        int y11 = (int) ev2.getY();
        this.f86218m = y11;
        m93722H(this.f86217l, y11);
        return true;
    }

    @Override // android.widget.AbsListView
    public int pointToPosition(int x11, int y11) {
        Rect rect = this.f86207F;
        if (rect == null) {
            rect = new Rect();
            this.f86207F = rect;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (!this.f86213h || !m93721G(getFirstVisiblePosition() + childCount)) {
                getChildAt(childCount).getHitRect(rect);
                if (rect.contains(x11, y11)) {
                    return getFirstVisiblePosition() + childCount;
                }
            }
        }
        return -1;
    }

    public void setDragResponseMS(long dragResponseMS) {
        this.f86212g = dragResponseMS;
    }

    public void setIsCanLongPress(boolean isCanLongPress) {
        this.f86205D = isCanLongPress;
    }

    public void setOnDragListener(InterfaceC23375d onDragListener) {
        this.f86208G = onDragListener;
    }

    public void setUndragablePositions(int[] positions) {
        this.f86221p = positions;
    }

    /* renamed from: z */
    public final void m93728z(Bitmap bitmap, int downX, int downY) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f86226u = layoutParams;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.x = (downX - this.f86229x) + this.f86231z;
        layoutParams.y = ((downY - this.f86228w) + this.f86230y) - this.f86202A;
        layoutParams.alpha = 0.55f;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.flags = 24;
        ImageView imageView = new ImageView(getContext());
        this.f86223r = imageView;
        imageView.setImageBitmap(bitmap);
        this.f86225t.addView(this.f86223r, this.f86226u);
    }

    /* renamed from: A */
    public final Animation m93716A(int nowPosition, int realPosition, boolean isUp) {
        int i11;
        int numColumns = getNumColumns();
        if (isUp) {
            i11 = nowPosition - 1;
        } else {
            i11 = nowPosition + 1;
        }
        int i12 = realPosition % numColumns;
        int i13 = realPosition / numColumns;
        TranslateAnimation translateAnimation = new TranslateAnimation(1, (nowPosition % numColumns) - i12, 1, (i11 % numColumns) - i12, 1, (nowPosition / numColumns) - i13, 1, (i11 / numColumns) - i13);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        return translateAnimation;
    }

    /* renamed from: E */
    public final boolean m93719E(int position) {
        if (position < getHeaderViewCount() * getNumColumns()) {
            return true;
        }
        return false;
    }

    /* renamed from: K */
    public final void m93725K(int moveX, int moveY) {
        int iPointToPosition = pointToPosition(moveX, moveY);
        if (iPointToPosition != this.f86220o && iPointToPosition != -1 && !m93719E(iPointToPosition)) {
            m93723I(this.f86220o, iPointToPosition);
            this.f86220o = iPointToPosition;
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        int action = ev2.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int x11 = (int) ev2.getX();
                    int y11 = (int) ev2.getY();
                    if (!m93720F(this.f86222q, x11, y11) || Math.abs(y11 - this.f86216k) > this.f86214i) {
                        this.f86209H.removeCallbacks(this.f86210I);
                    }
                }
            } else {
                this.f86209H.removeCallbacks(this.f86210I);
                this.f86209H.removeCallbacks(this.f86211J);
                if (this.f86213h && this.f86223r != null) {
                    m93724J();
                    this.f86213h = false;
                }
            }
        } else {
            this.f86215j = (int) ev2.getX();
            int y12 = (int) ev2.getY();
            this.f86216k = y12;
            int iPointToPosition = pointToPosition(this.f86215j, y12);
            this.f86220o = iPointToPosition;
            this.f86219n = iPointToPosition;
            if (iPointToPosition != -1 && !m93719E(iPointToPosition) && !m93721G(this.f86220o)) {
                if (!this.f86205D) {
                    return super.dispatchTouchEvent(ev2);
                }
                this.f86209H.postDelayed(this.f86210I, this.f86212g);
                View childAt = getChildAt(this.f86220o - getFirstVisiblePosition());
                this.f86222q = childAt;
                this.f86228w = this.f86216k - childAt.getTop();
                this.f86229x = this.f86215j - this.f86222q.getLeft();
                this.f86230y = (int) (ev2.getRawY() - this.f86216k);
                this.f86231z = (int) (ev2.getRawX() - this.f86215j);
                this.f86203B = getHeight() / 4;
                this.f86204C = (getHeight() * 3) / 4;
                this.f86222q.setDrawingCacheEnabled(true);
                this.f86227v = Bitmap.createBitmap(this.f86222q.getDrawingCache());
                this.f86222q.destroyDrawingCache();
            } else {
                return super.dispatchTouchEvent(ev2);
            }
        }
        return super.dispatchTouchEvent(ev2);
    }

    public DragGridView(Context context) {
        this(context, null);
    }
}
