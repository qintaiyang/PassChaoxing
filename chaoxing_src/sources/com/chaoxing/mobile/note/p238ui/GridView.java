package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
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
import com.chaoxing.bookshelf.HeaderGridView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class GridView extends HeaderGridView {

    /* renamed from: J */
    public static final int f63843J = 100;

    /* renamed from: A */
    public int f63844A;

    /* renamed from: B */
    public int f63845B;

    /* renamed from: C */
    public int f63846C;

    /* renamed from: D */
    public ArrayList<C17779e> f63847D;

    /* renamed from: E */
    public Rect f63848E;

    /* renamed from: F */
    public InterfaceC17778d f63849F;

    /* renamed from: G */
    public Handler f63850G;

    /* renamed from: H */
    public Runnable f63851H;

    /* renamed from: I */
    public Runnable f63852I;

    /* renamed from: g */
    public long f63853g;

    /* renamed from: h */
    public boolean f63854h;

    /* renamed from: i */
    public int f63855i;

    /* renamed from: j */
    public int f63856j;

    /* renamed from: k */
    public int f63857k;

    /* renamed from: l */
    public int f63858l;

    /* renamed from: m */
    public int f63859m;

    /* renamed from: n */
    public int f63860n;

    /* renamed from: o */
    public int f63861o;

    /* renamed from: p */
    public int[] f63862p;

    /* renamed from: q */
    public View f63863q;

    /* renamed from: r */
    public ImageView f63864r;

    /* renamed from: s */
    public Vibrator f63865s;

    /* renamed from: t */
    public WindowManager f63866t;

    /* renamed from: u */
    public WindowManager.LayoutParams f63867u;

    /* renamed from: v */
    public Bitmap f63868v;

    /* renamed from: w */
    public int f63869w;

    /* renamed from: x */
    public int f63870x;

    /* renamed from: y */
    public int f63871y;

    /* renamed from: z */
    public int f63872z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.GridView$a */
    public class RunnableC17775a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17775a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (GridView.this.f63849F != null) {
                GridView.this.f63849F.m69354c(GridView.this.f63860n);
            }
            GridView.this.f63854h = true;
            GridView.this.f63863q.setVisibility(4);
            int i11 = 0;
            while (i11 < GridView.this.f63847D.size()) {
                ((C17779e) GridView.this.f63847D.get(i11)).m69356b();
                i11++;
            }
            if (GridView.this.f63847D.size() <= GridView.this.getAdapter().getCount()) {
                while (i11 < GridView.this.getAdapter().getCount()) {
                    GridView.this.f63847D.add(GridView.this.new C17779e(null, -1, -1));
                    i11++;
                }
            }
            GridView gridView = GridView.this;
            gridView.m69349y(gridView.f63868v, GridView.this.f63856j, GridView.this.f63857k);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.GridView$b */
    public class RunnableC17776b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17776b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            int top2;
            int bottom;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (GridView.this.f63859m > GridView.this.f63846C) {
                View childAt = GridView.this.getChildAt((r0.getAdapter().getCount() - 1) - GridView.this.getFirstVisiblePosition());
                i11 = 100;
                if (childAt != null && 100 > (bottom = childAt.getBottom() - GridView.this.getHeight())) {
                    i11 = bottom;
                }
                GridView.this.f63850G.postDelayed(GridView.this.f63852I, 50L);
            } else if (GridView.this.f63859m < GridView.this.f63845B) {
                GridView gridView = GridView.this;
                View childAt2 = gridView.getChildAt(0 - gridView.getFirstVisiblePosition());
                i11 = -100;
                if (childAt2 != null && -100 < (top2 = childAt2.getTop())) {
                    i11 = top2;
                }
                GridView.this.f63850G.postDelayed(GridView.this.f63852I, 50L);
            } else {
                GridView.this.f63850G.removeCallbacks(GridView.this.f63852I);
                i11 = 0;
            }
            GridView gridView2 = GridView.this;
            gridView2.m69329I(gridView2.f63858l, GridView.this.f63859m);
            GridView.this.smoothScrollBy(i11, 200);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.GridView$c */
    public class C17777c extends HeaderGridView.C6583b {
        public C17777c(ArrayList<HeaderGridView.C6582a> headerViewInfos, ListAdapter adapter) {
            super(headerViewInfos, adapter);
        }

        @Override // com.chaoxing.bookshelf.HeaderGridView.C6583b, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView != null) {
                convertView.clearAnimation();
                convertView.setVisibility(0);
            }
            if (GridView.this.f63854h) {
                C17779e c17779e = (C17779e) GridView.this.f63847D.get(position);
                if (!c17779e.m69355a()) {
                    if (position == GridView.this.getFirstVisiblePosition() - 1 || position == GridView.this.getLastVisiblePosition() + 1) {
                        c17779e.f63874a.setVisibility(4);
                        c17779e.f63874a.clearAnimation();
                    }
                    c17779e.m69356b();
                }
                if (GridView.this.f63861o > GridView.this.f63860n && position < GridView.this.f63861o && position >= GridView.this.f63860n) {
                    position++;
                } else if (GridView.this.f63861o < GridView.this.f63860n && position > GridView.this.f63861o && position <= GridView.this.f63860n) {
                    position--;
                }
            }
            View view = super.getView(position, convertView, parent);
            if (GridView.this.f63854h && position == GridView.this.f63860n) {
                view.setVisibility(4);
            }
            return view;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.GridView$d */
    public interface InterfaceC17778d {
        /* renamed from: a */
        void m69352a(int startPostion, int stopPosition);

        /* renamed from: b */
        void m69353b(int moveX, int moveY);

        /* renamed from: c */
        void m69354c(int startPosition);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.GridView$e */
    public class C17779e {

        /* renamed from: a */
        public View f63874a;

        /* renamed from: b */
        public int f63875b;

        /* renamed from: c */
        public int f63876c;

        /* renamed from: b */
        public void m69356b() {
            this.f63874a = null;
            this.f63875b = -1;
            this.f63876c = -1;
        }

        public C17779e(View view, int position, int firstVisiblePosition) {
            this.f63874a = view;
            this.f63875b = position;
            this.f63876c = firstVisiblePosition;
        }

        /* renamed from: a */
        public boolean m69355a() {
            return this.f63874a == null || this.f63875b == -1 || this.f63876c == -1;
        }

        /* renamed from: c */
        public void m69357c(View view, int position, int firstVisiblePosition) {
            this.f63874a = view;
            this.f63875b = position;
            this.f63876c = firstVisiblePosition;
        }
    }

    public GridView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: D */
    private boolean m69324D(View dragView, int x11, int y11) {
        if (dragView == null) {
            return false;
        }
        int left = dragView.getLeft();
        int top2 = dragView.getTop();
        return x11 >= left && x11 <= left + dragView.getWidth() && y11 >= top2 && y11 <= top2 + dragView.getHeight();
    }

    /* renamed from: G */
    private void m69327G(int startPosition, int endPosition) {
        boolean z11 = startPosition < endPosition;
        int headerViewCount = getHeaderViewCount() * getNumColumns();
        for (int i11 = 0; i11 < getFirstVisiblePosition() - getNumColumns(); i11++) {
            this.f63847D.get(i11).m69356b();
        }
        for (int lastVisiblePosition = getLastVisiblePosition() + getNumColumns(); lastVisiblePosition < this.f63847D.size(); lastVisiblePosition++) {
            this.f63847D.get(lastVisiblePosition).m69356b();
        }
        for (int iMax = Math.max(getFirstVisiblePosition(), headerViewCount); iMax <= getLastVisiblePosition(); iMax++) {
            C17779e c17779e = this.f63847D.get(iMax);
            if (this.f63847D.get(iMax).m69355a()) {
                c17779e.m69357c(getChildAt(iMax - getFirstVisiblePosition()), iMax - getFirstVisiblePosition(), getFirstVisiblePosition());
            } else if (this.f63847D.get(iMax).f63876c != getFirstVisiblePosition()) {
                c17779e.f63875b += c17779e.f63876c - getFirstVisiblePosition();
                c17779e.f63876c = getFirstVisiblePosition();
            }
        }
        if (z11) {
            C17779e c17779e2 = this.f63847D.get(startPosition);
            for (int i12 = startPosition + 1; i12 <= endPosition; i12++) {
                int firstVisiblePosition = i12 - getFirstVisiblePosition();
                C17779e c17779e3 = this.f63847D.get(i12);
                if (!c17779e3.m69355a()) {
                    Animation animationM69350z = m69350z(firstVisiblePosition, c17779e3.f63875b, z11);
                    View view = c17779e3.f63874a;
                    view.clearAnimation();
                    view.startAnimation(animationM69350z);
                    this.f63847D.set(i12 - 1, c17779e3);
                }
            }
            this.f63847D.set(endPosition, c17779e2);
            return;
        }
        C17779e c17779e4 = this.f63847D.get(startPosition);
        for (int i13 = startPosition - 1; i13 >= endPosition; i13--) {
            int firstVisiblePosition2 = i13 - getFirstVisiblePosition();
            C17779e c17779e5 = this.f63847D.get(i13);
            if (!c17779e5.m69355a()) {
                Animation animationM69350z2 = m69350z(firstVisiblePosition2, c17779e5.f63875b, z11);
                View view2 = c17779e5.f63874a;
                view2.clearAnimation();
                view2.startAnimation(animationM69350z2);
                this.f63847D.set(i13 + 1, c17779e5);
            }
        }
        this.f63847D.set(endPosition, c17779e4);
    }

    public GridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f63853g = 300L;
        this.f63854h = false;
        this.f63863q = null;
        this.f63847D = new ArrayList<>();
        this.f63850G = new Handler();
        this.f63851H = new RunnableC17775a();
        this.f63852I = new RunnableC17776b();
        this.f63865s = (Vibrator) context.getSystemService("vibrator");
        this.f63866t = (WindowManager) context.getSystemService("window");
        this.f63844A = m69322A(context);
        this.f63855i = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* renamed from: A */
    private static int m69322A(Context context) {
        Rect rect = new Rect();
        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        return i11 == 0 ? C6515e.m23599d(context) : i11;
    }

    /* renamed from: E */
    private boolean m69325E(int position) {
        if (this.f63862p != null) {
            int headerViewCount = getHeaderViewCount() * getNumColumns();
            for (int i11 : this.f63862p) {
                if (i11 + headerViewCount == position) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: F */
    private void m69326F(int moveX, int moveY) {
        WindowManager.LayoutParams layoutParams = this.f63867u;
        layoutParams.x = (moveX - this.f63870x) + this.f63872z;
        layoutParams.y = ((moveY - this.f63869w) + this.f63871y) - this.f63844A;
        this.f63866t.updateViewLayout(this.f63864r, layoutParams);
        m69329I(moveX, moveY);
        InterfaceC17778d interfaceC17778d = this.f63849F;
        if (interfaceC17778d != null) {
            interfaceC17778d.m69353b(moveX, moveY);
        }
        this.f63850G.post(this.f63852I);
    }

    /* renamed from: H */
    private void m69328H() {
        if (this.f63849F != null) {
            int headerViewCount = getHeaderViewCount() * getNumColumns();
            this.f63849F.m69352a(this.f63860n - headerViewCount, this.f63861o - headerViewCount);
        }
        m69330J();
    }

    /* renamed from: J */
    private void m69330J() {
        ImageView imageView = this.f63864r;
        if (imageView != null) {
            this.f63866t.removeView(imageView);
            this.f63864r = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m69349y(Bitmap bitmap, int downX, int downY) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f63867u = layoutParams;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.x = (downX - this.f63870x) + this.f63872z;
        layoutParams.y = ((downY - this.f63869w) + this.f63871y) - this.f63844A;
        layoutParams.alpha = 0.55f;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.flags = 24;
        ImageView imageView = new ImageView(getContext());
        this.f63864r = imageView;
        imageView.setImageBitmap(bitmap);
        this.f63866t.addView(this.f63864r, this.f63867u);
    }

    /* renamed from: B */
    public boolean m69351B() {
        return this.f63854h;
    }

    @Override // com.chaoxing.bookshelf.HeaderGridView
    /* renamed from: c */
    public HeaderGridView.C6583b mo23926c(ListAdapter adapter) {
        return new C17777c(this.f20367a, adapter);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f63854h) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (!this.f63854h || this.f63864r == null) {
            return super.onTouchEvent(ev2);
        }
        if (ev2.getAction() != 2) {
            return true;
        }
        this.f63858l = (int) ev2.getX();
        int y11 = (int) ev2.getY();
        this.f63859m = y11;
        m69326F(this.f63858l, y11);
        return true;
    }

    @Override // android.widget.AbsListView
    public int pointToPosition(int x11, int y11) {
        Rect rect = this.f63848E;
        if (rect == null) {
            rect = new Rect();
            this.f63848E = rect;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (!this.f63854h || !m69325E(getFirstVisiblePosition() + childCount)) {
                getChildAt(childCount).getHitRect(rect);
                if (rect.contains(x11, y11)) {
                    return getFirstVisiblePosition() + childCount;
                }
            }
        }
        return -1;
    }

    public void setDragResponseMS(long dragResponseMS) {
        this.f63853g = dragResponseMS;
    }

    public void setOnDragListener(InterfaceC17778d onDragListener) {
        this.f63849F = onDragListener;
    }

    public void setUndragablePositions(int[] positions) {
        this.f63862p = positions;
    }

    /* renamed from: C */
    private boolean m69323C(int position) {
        if (position < getHeaderViewCount() * getNumColumns()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m69329I(int moveX, int moveY) {
        int iPointToPosition = pointToPosition(moveX, moveY);
        if (iPointToPosition != this.f63861o && iPointToPosition != -1 && !m69323C(iPointToPosition)) {
            m69327G(this.f63861o, iPointToPosition);
            this.f63861o = iPointToPosition;
        }
    }

    /* renamed from: z */
    private Animation m69350z(int nowPosition, int realPosition, boolean isUp) {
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

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws Resources.NotFoundException {
        int childCount = getChildCount();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C25727R.dimen.grid_item_height);
        int width = getWidth();
        int height = getHeight();
        int bottom = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof HeaderGridView.FullWidthFixedViewLayout) {
                bottom = childAt.getBottom();
            }
        }
        Rect rect = new Rect(0, bottom, width, bottom + dimensionPixelSize);
        Paint paint = new Paint();
        paint.setColor(0);
        while (bottom < height) {
            canvas.drawRect(rect, paint);
            rect.top += dimensionPixelSize;
            rect.bottom += dimensionPixelSize;
            bottom += dimensionPixelSize;
        }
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
                    if (!m69324D(this.f63863q, x11, y11) || Math.abs(y11 - this.f63857k) > this.f63855i) {
                        this.f63850G.removeCallbacks(this.f63851H);
                    }
                }
            } else {
                this.f63850G.removeCallbacks(this.f63851H);
                this.f63850G.removeCallbacks(this.f63852I);
                if (this.f63854h && this.f63864r != null) {
                    m69328H();
                    this.f63854h = false;
                }
            }
        } else {
            this.f63856j = (int) ev2.getX();
            int y12 = (int) ev2.getY();
            this.f63857k = y12;
            int iPointToPosition = pointToPosition(this.f63856j, y12);
            this.f63861o = iPointToPosition;
            this.f63860n = iPointToPosition;
            if (iPointToPosition != -1 && !m69323C(iPointToPosition) && !m69325E(this.f63861o)) {
                this.f63850G.postDelayed(this.f63851H, this.f63853g);
                View childAt = getChildAt(this.f63861o - getFirstVisiblePosition());
                this.f63863q = childAt;
                this.f63869w = this.f63857k - childAt.getTop();
                this.f63870x = this.f63856j - this.f63863q.getLeft();
                this.f63871y = (int) (ev2.getRawY() - this.f63857k);
                this.f63872z = (int) (ev2.getRawX() - this.f63856j);
                this.f63845B = getHeight() / 4;
                this.f63846C = (getHeight() * 3) / 4;
                this.f63863q.setDrawingCacheEnabled(true);
                this.f63868v = Bitmap.createBitmap(this.f63863q.getDrawingCache());
                this.f63863q.destroyDrawingCache();
            } else {
                return super.dispatchTouchEvent(ev2);
            }
        }
        return super.dispatchTouchEvent(ev2);
    }

    public GridView(Context context) {
        this(context, null);
    }
}
