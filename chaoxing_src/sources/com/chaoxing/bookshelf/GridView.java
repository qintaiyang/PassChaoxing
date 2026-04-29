package com.chaoxing.bookshelf;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GridView extends HeaderGridView {

    /* renamed from: J */
    public static final int f20331J = 100;

    /* renamed from: A */
    public int f20332A;

    /* renamed from: B */
    public int f20333B;

    /* renamed from: C */
    public int f20334C;

    /* renamed from: D */
    public ArrayList<C6581e> f20335D;

    /* renamed from: E */
    public Rect f20336E;

    /* renamed from: F */
    public InterfaceC6580d f20337F;

    /* renamed from: G */
    public Handler f20338G;

    /* renamed from: H */
    public Runnable f20339H;

    /* renamed from: I */
    public Runnable f20340I;

    /* renamed from: g */
    public long f20341g;

    /* renamed from: h */
    public boolean f20342h;

    /* renamed from: i */
    public int f20343i;

    /* renamed from: j */
    public int f20344j;

    /* renamed from: k */
    public int f20345k;

    /* renamed from: l */
    public int f20346l;

    /* renamed from: m */
    public int f20347m;

    /* renamed from: n */
    public int f20348n;

    /* renamed from: o */
    public int f20349o;

    /* renamed from: p */
    public int[] f20350p;

    /* renamed from: q */
    public View f20351q;

    /* renamed from: r */
    public ImageView f20352r;

    /* renamed from: s */
    public Vibrator f20353s;

    /* renamed from: t */
    public WindowManager f20354t;

    /* renamed from: u */
    public WindowManager.LayoutParams f20355u;

    /* renamed from: v */
    public Bitmap f20356v;

    /* renamed from: w */
    public int f20357w;

    /* renamed from: x */
    public int f20358x;

    /* renamed from: y */
    public int f20359y;

    /* renamed from: z */
    public int f20360z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.GridView$a */
    public class RunnableC6577a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6577a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (GridView.this.f20337F != null) {
                GridView.this.f20337F.mo23930c(GridView.this.f20348n);
            }
            GridView.this.f20342h = true;
            GridView.this.f20353s.vibrate(50L);
            GridView.this.f20351q.setVisibility(4);
            int i11 = 0;
            while (i11 < GridView.this.f20335D.size()) {
                ((C6581e) GridView.this.f20335D.get(i11)).m23932b();
                i11++;
            }
            if (GridView.this.f20335D.size() <= GridView.this.getAdapter().getCount()) {
                while (i11 < GridView.this.getAdapter().getCount()) {
                    GridView.this.f20335D.add(GridView.this.new C6581e(null, -1, -1));
                    i11++;
                }
            }
            GridView gridView = GridView.this;
            gridView.m23927z(gridView.f20356v, GridView.this.f20344j, GridView.this.f20345k);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.GridView$b */
    public class RunnableC6578b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6578b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            int top2;
            int bottom;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (GridView.this.f20347m > GridView.this.f20334C) {
                View childAt = GridView.this.getChildAt((r0.getAdapter().getCount() - 1) - GridView.this.getFirstVisiblePosition());
                i11 = 100;
                if (childAt != null && 100 > (bottom = childAt.getBottom() - GridView.this.getHeight())) {
                    i11 = bottom;
                }
                GridView.this.f20338G.postDelayed(GridView.this.f20340I, 50L);
            } else if (GridView.this.f20347m < GridView.this.f20333B) {
                GridView gridView = GridView.this;
                View childAt2 = gridView.getChildAt(0 - gridView.getFirstVisiblePosition());
                i11 = -100;
                if (childAt2 != null && -100 < (top2 = childAt2.getTop())) {
                    i11 = top2;
                }
                GridView.this.f20338G.postDelayed(GridView.this.f20340I, 50L);
            } else {
                GridView.this.f20338G.removeCallbacks(GridView.this.f20340I);
                i11 = 0;
            }
            GridView gridView2 = GridView.this;
            gridView2.m23924J(gridView2.f20346l, GridView.this.f20347m);
            GridView.this.smoothScrollBy(i11, 200);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.GridView$c */
    public class C6579c extends HeaderGridView.C6583b {
        public C6579c(ArrayList<HeaderGridView.C6582a> headerViewInfos, ListAdapter adapter) {
            super(headerViewInfos, adapter);
        }

        @Override // com.chaoxing.bookshelf.HeaderGridView.C6583b, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView != null) {
                convertView.clearAnimation();
                convertView.setVisibility(0);
            }
            if (GridView.this.f20342h) {
                C6581e c6581e = (C6581e) GridView.this.f20335D.get(position);
                if (!c6581e.m23931a()) {
                    if (position == GridView.this.getFirstVisiblePosition() - 1 || position == GridView.this.getLastVisiblePosition() + 1) {
                        c6581e.f20362a.setVisibility(4);
                        c6581e.f20362a.clearAnimation();
                    }
                    c6581e.m23932b();
                }
                if (GridView.this.f20349o > GridView.this.f20348n && position < GridView.this.f20349o && position >= GridView.this.f20348n) {
                    position++;
                } else if (GridView.this.f20349o < GridView.this.f20348n && position > GridView.this.f20349o && position <= GridView.this.f20348n) {
                    position--;
                }
            }
            View view = super.getView(position, convertView, parent);
            if (GridView.this.f20342h && position == GridView.this.f20348n) {
                view.setVisibility(4);
            }
            return view;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.GridView$d */
    public interface InterfaceC6580d {
        /* renamed from: a */
        void mo23928a(int startPostion, int stopPosition);

        /* renamed from: b */
        void mo23929b(int moveX, int moveY);

        /* renamed from: c */
        void mo23930c(int startPosition);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.GridView$e */
    public class C6581e {

        /* renamed from: a */
        public View f20362a;

        /* renamed from: b */
        public int f20363b;

        /* renamed from: c */
        public int f20364c;

        /* renamed from: b */
        public void m23932b() {
            this.f20362a = null;
            this.f20363b = -1;
            this.f20364c = -1;
        }

        public C6581e(View view, int position, int firstVisiblePosition) {
            this.f20362a = view;
            this.f20363b = position;
            this.f20364c = firstVisiblePosition;
        }

        /* renamed from: a */
        public boolean m23931a() {
            return this.f20362a == null || this.f20363b == -1 || this.f20364c == -1;
        }

        /* renamed from: c */
        public void m23933c(View view, int position, int firstVisiblePosition) {
            this.f20362a = view;
            this.f20363b = position;
            this.f20364c = firstVisiblePosition;
        }
    }

    public GridView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: E */
    public final boolean m23919E(View dragView, int x11, int y11) {
        if (dragView == null) {
            return false;
        }
        int left = dragView.getLeft();
        int top2 = dragView.getTop();
        return x11 >= left && x11 <= left + dragView.getWidth() && y11 >= top2 && y11 <= top2 + dragView.getHeight();
    }

    /* renamed from: H */
    public final void m23922H(int startPosition, int endPosition) {
        boolean z11 = startPosition < endPosition;
        int headerViewCount = getHeaderViewCount() * getNumColumns();
        for (int i11 = 0; i11 < getFirstVisiblePosition() - getNumColumns(); i11++) {
            this.f20335D.get(i11).m23932b();
        }
        for (int lastVisiblePosition = getLastVisiblePosition() + getNumColumns(); lastVisiblePosition < this.f20335D.size(); lastVisiblePosition++) {
            this.f20335D.get(lastVisiblePosition).m23932b();
        }
        for (int iMax = Math.max(getFirstVisiblePosition(), headerViewCount); iMax <= getLastVisiblePosition(); iMax++) {
            C6581e c6581e = this.f20335D.get(iMax);
            if (this.f20335D.get(iMax).m23931a()) {
                c6581e.m23933c(getChildAt(iMax - getFirstVisiblePosition()), iMax - getFirstVisiblePosition(), getFirstVisiblePosition());
            } else if (this.f20335D.get(iMax).f20364c != getFirstVisiblePosition()) {
                c6581e.f20363b += c6581e.f20364c - getFirstVisiblePosition();
                c6581e.f20364c = getFirstVisiblePosition();
            }
        }
        if (z11) {
            C6581e c6581e2 = this.f20335D.get(startPosition);
            for (int i12 = startPosition + 1; i12 <= endPosition; i12++) {
                int firstVisiblePosition = i12 - getFirstVisiblePosition();
                C6581e c6581e3 = this.f20335D.get(i12);
                if (!c6581e3.m23931a()) {
                    Animation animationM23916A = m23916A(firstVisiblePosition, c6581e3.f20363b, z11);
                    View view = c6581e3.f20362a;
                    view.clearAnimation();
                    view.startAnimation(animationM23916A);
                    this.f20335D.set(i12 - 1, c6581e3);
                }
            }
            this.f20335D.set(endPosition, c6581e2);
            return;
        }
        C6581e c6581e4 = this.f20335D.get(startPosition);
        for (int i13 = startPosition - 1; i13 >= endPosition; i13--) {
            int firstVisiblePosition2 = i13 - getFirstVisiblePosition();
            C6581e c6581e5 = this.f20335D.get(i13);
            if (!c6581e5.m23931a()) {
                Animation animationM23916A2 = m23916A(firstVisiblePosition2, c6581e5.f20363b, z11);
                View view2 = c6581e5.f20362a;
                view2.clearAnimation();
                view2.startAnimation(animationM23916A2);
                this.f20335D.set(i13 + 1, c6581e5);
            }
        }
        this.f20335D.set(endPosition, c6581e4);
    }

    public GridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f20341g = 600L;
        this.f20342h = false;
        this.f20351q = null;
        this.f20335D = new ArrayList<>();
        this.f20338G = new Handler();
        this.f20339H = new RunnableC6577a();
        this.f20340I = new RunnableC6578b();
        this.f20353s = (Vibrator) context.getSystemService("vibrator");
        this.f20354t = (WindowManager) context.getSystemService("window");
        this.f20332A = m23896B(context);
        this.f20343i = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* renamed from: B */
    public static int m23896B(Context context) {
        Rect rect = new Rect();
        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        return i11 == 0 ? C6515e.m23599d(context) : i11;
    }

    /* renamed from: C */
    public boolean m23917C() {
        return this.f20342h;
    }

    /* renamed from: F */
    public final boolean m23920F(int position) {
        if (this.f20350p != null) {
            int headerViewCount = getHeaderViewCount() * getNumColumns();
            for (int i11 : this.f20350p) {
                if (i11 + headerViewCount == position) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: G */
    public final void m23921G(int moveX, int moveY) {
        WindowManager.LayoutParams layoutParams = this.f20355u;
        layoutParams.x = (moveX - this.f20358x) + this.f20360z;
        layoutParams.y = ((moveY - this.f20357w) + this.f20359y) - this.f20332A;
        this.f20354t.updateViewLayout(this.f20352r, layoutParams);
        m23924J(moveX, moveY);
        InterfaceC6580d interfaceC6580d = this.f20337F;
        if (interfaceC6580d != null) {
            interfaceC6580d.mo23929b(moveX, moveY);
        }
        this.f20338G.post(this.f20340I);
    }

    /* renamed from: I */
    public final void m23923I() {
        if (this.f20337F != null) {
            int headerViewCount = getHeaderViewCount() * getNumColumns();
            this.f20337F.mo23928a(this.f20348n - headerViewCount, this.f20349o - headerViewCount);
        }
        m23925K();
    }

    /* renamed from: K */
    public final void m23925K() {
        ImageView imageView = this.f20352r;
        if (imageView != null) {
            this.f20354t.removeView(imageView);
            this.f20352r = null;
        }
    }

    @Override // com.chaoxing.bookshelf.HeaderGridView
    /* renamed from: c */
    public HeaderGridView.C6583b mo23926c(ListAdapter adapter) {
        return new C6579c(this.f20367a, adapter);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f20342h) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (!this.f20342h || this.f20352r == null) {
            return super.onTouchEvent(ev2);
        }
        if (ev2.getAction() != 2) {
            return true;
        }
        this.f20346l = (int) ev2.getX();
        int y11 = (int) ev2.getY();
        this.f20347m = y11;
        m23921G(this.f20346l, y11);
        return true;
    }

    @Override // android.widget.AbsListView
    public int pointToPosition(int x11, int y11) {
        Rect rect = this.f20336E;
        if (rect == null) {
            rect = new Rect();
            this.f20336E = rect;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (!this.f20342h || !m23920F(getFirstVisiblePosition() + childCount)) {
                getChildAt(childCount).getHitRect(rect);
                if (rect.contains(x11, y11)) {
                    return getFirstVisiblePosition() + childCount;
                }
            }
        }
        return -1;
    }

    public void setDragResponseMS(long dragResponseMS) {
        this.f20341g = dragResponseMS;
    }

    public void setOnDragListener(InterfaceC6580d onDragListener) {
        this.f20337F = onDragListener;
    }

    public void setUndragablePositions(int[] positions) {
        this.f20350p = positions;
    }

    /* renamed from: z */
    public final void m23927z(Bitmap bitmap, int downX, int downY) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f20355u = layoutParams;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.x = (downX - this.f20358x) + this.f20360z;
        layoutParams.y = ((downY - this.f20357w) + this.f20359y) - this.f20332A;
        layoutParams.alpha = 0.55f;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.flags = 24;
        ImageView imageView = new ImageView(getContext());
        this.f20352r = imageView;
        imageView.setImageBitmap(bitmap);
        this.f20354t.addView(this.f20352r, this.f20355u);
    }

    /* renamed from: A */
    public final Animation m23916A(int nowPosition, int realPosition, boolean isUp) {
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

    /* renamed from: D */
    public final boolean m23918D(int position) {
        if (position < getHeaderViewCount() * getNumColumns()) {
            return true;
        }
        return false;
    }

    /* renamed from: J */
    public final void m23924J(int moveX, int moveY) {
        int iPointToPosition = pointToPosition(moveX, moveY);
        if (iPointToPosition != this.f20349o && iPointToPosition != -1 && !m23918D(iPointToPosition)) {
            m23922H(this.f20349o, iPointToPosition);
            this.f20349o = iPointToPosition;
        }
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
        paint.setColor(-1);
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
                    if (!m23919E(this.f20351q, x11, y11) || Math.abs(y11 - this.f20345k) > this.f20343i) {
                        this.f20338G.removeCallbacks(this.f20339H);
                    }
                }
            } else {
                this.f20338G.removeCallbacks(this.f20339H);
                this.f20338G.removeCallbacks(this.f20340I);
                if (this.f20342h && this.f20352r != null) {
                    m23923I();
                    this.f20342h = false;
                }
            }
        } else {
            this.f20344j = (int) ev2.getX();
            int y12 = (int) ev2.getY();
            this.f20345k = y12;
            int iPointToPosition = pointToPosition(this.f20344j, y12);
            this.f20349o = iPointToPosition;
            this.f20348n = iPointToPosition;
            if (iPointToPosition != -1 && !m23918D(iPointToPosition) && !m23920F(this.f20349o)) {
                this.f20338G.postDelayed(this.f20339H, this.f20341g);
                View childAt = getChildAt(this.f20349o - getFirstVisiblePosition());
                this.f20351q = childAt;
                this.f20357w = this.f20345k - childAt.getTop();
                this.f20358x = this.f20344j - this.f20351q.getLeft();
                this.f20359y = (int) (ev2.getRawY() - this.f20345k);
                this.f20360z = (int) (ev2.getRawX() - this.f20344j);
                this.f20333B = getHeight() / 4;
                this.f20334C = (getHeight() * 3) / 4;
                this.f20351q.setDrawingCacheEnabled(true);
                this.f20356v = Bitmap.createBitmap(this.f20351q.getDrawingCache());
                this.f20351q.destroyDrawingCache();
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
