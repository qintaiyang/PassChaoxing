package com.fanzhou.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PullToRefreshBaseView extends LinearLayout {

    /* renamed from: r */
    public static final float f100445r = 4.0f;

    /* renamed from: s */
    public static final int f100446s = 0;

    /* renamed from: t */
    public static final int f100447t = 1;

    /* renamed from: u */
    public static final int f100448u = 2;

    /* renamed from: v */
    public static final int f100449v = 3;

    /* renamed from: w */
    public static final int f100450w = 1;

    /* renamed from: x */
    public static final int f100451x = 2;

    /* renamed from: y */
    public static final int f100452y = 3;

    /* renamed from: a */
    public int f100453a;

    /* renamed from: b */
    public float f100454b;

    /* renamed from: c */
    public float f100455c;

    /* renamed from: d */
    public float f100456d;

    /* renamed from: e */
    public boolean f100457e;

    /* renamed from: f */
    public int f100458f;

    /* renamed from: g */
    public int f100459g;

    /* renamed from: h */
    public int f100460h;

    /* renamed from: i */
    public boolean f100461i;

    /* renamed from: j */
    public View f100462j;

    /* renamed from: k */
    public boolean f100463k;

    /* renamed from: l */
    public LoadingLayout2 f100464l;

    /* renamed from: m */
    public LoadingLayout f100465m;

    /* renamed from: n */
    public int f100466n;

    /* renamed from: o */
    public final Handler f100467o;

    /* renamed from: p */
    public InterfaceC26146b f100468p;

    /* renamed from: q */
    public RunnableC26147c f100469q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshBaseView$a */
    public interface InterfaceC26145a {
        /* renamed from: a */
        void m107106a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshBaseView$b */
    public interface InterfaceC26146b {
        void onRefresh();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.PullToRefreshBaseView$c */
    public final class RunnableC26147c implements Runnable {
        static final int ANIMATION_DURATION_MS = 190;
        static final int ANIMATION_FPS = 16;
        private final Handler handler;
        private final int scrollFromY;
        private final int scrollToY;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private boolean continueRunning = true;
        private long startTime = -1;
        private int currentY = -1;
        private final Interpolator interpolator = new AccelerateDecelerateInterpolator();

        public void stop() {
            this.continueRunning = false;
            this.handler.removeCallbacks(this);
        }

        public RunnableC26147c(Handler handler, int fromY, int toY) {
            this.handler = handler;
            this.scrollFromY = fromY;
            this.scrollToY = toY;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.startTime == -1) {
                this.startTime = System.currentTimeMillis();
            } else {
                int iRound = this.scrollFromY - Math.round((this.scrollFromY - this.scrollToY) * this.interpolator.getInterpolation(Math.max(Math.min(((System.currentTimeMillis() - this.startTime) * 1000) / 190, 1000L), 0L) / 1000.0f));
                this.currentY = iRound;
                PullToRefreshBaseView.this.setHeaderScroll(iRound);
            }
            if (this.continueRunning && this.scrollToY != this.currentY) {
                this.handler.postDelayed(this, 16L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public PullToRefreshBaseView(Context context) {
        super(context);
        this.f100457e = false;
        this.f100458f = 0;
        this.f100459g = 1;
        this.f100461i = true;
        this.f100463k = true;
        this.f100467o = new Handler();
        m107093d(context, null);
    }

    /* renamed from: d */
    public final void m107093d(Context context, AttributeSet attrs) {
        Context context2;
        setOrientation(1);
        this.f100453a = ViewConfiguration.getTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.PullToRefresh);
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_modes)) {
            this.f100459g = typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.PullToRefresh_modes, 1);
        }
        String string = context.getString(C25727R.string.pull_to_refresh_pull_label);
        String string2 = context.getString(C25727R.string.pull_to_refresh_refreshing_label);
        String string3 = context.getString(C25727R.string.pull_to_refresh_release_label);
        int i11 = this.f100459g;
        if (i11 == 1 || i11 == 3) {
            context2 = context;
            LoadingLayout2 loadingLayout2 = new LoadingLayout2(context2, 1, string3, string, string2);
            this.f100464l = loadingLayout2;
            addView(loadingLayout2, 0, new LinearLayout.LayoutParams(-1, -2));
            m107100k(this.f100464l);
            this.f100466n = this.f100464l.getMeasuredHeight();
        } else {
            context2 = context;
        }
        int i12 = this.f100459g;
        if (i12 == 2 || i12 == 3) {
            LoadingLayout loadingLayout = new LoadingLayout(context2, 2, string3, string, string2);
            this.f100465m = loadingLayout;
            addView(loadingLayout, new LinearLayout.LayoutParams(-1, -2));
            m107100k(this.f100465m);
            this.f100466n = this.f100465m.getMeasuredHeight();
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_headerTextColor)) {
            int color = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.PullToRefresh_headerTextColor, -16777216);
            LoadingLayout2 loadingLayout22 = this.f100464l;
            if (loadingLayout22 != null) {
                loadingLayout22.setTextColor(color);
            }
            LoadingLayout loadingLayout3 = this.f100465m;
            if (loadingLayout3 != null) {
                loadingLayout3.setTextColor(color);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_headerBackgrounds)) {
            setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.PullToRefresh_headerBackgrounds, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_adapterViewBackground)) {
            this.f100462j.setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.PullToRefresh_adapterViewBackground, -1));
        }
        typedArrayObtainStyledAttributes.recycle();
        int i13 = this.f100459g;
        if (i13 == 2) {
            setPadding(0, 0, 0, -this.f100466n);
        } else if (i13 != 3) {
            setPadding(0, -this.f100466n, 0, 0);
        } else {
            int i14 = this.f100466n;
            setPadding(0, -i14, 0, -i14);
        }
        int i15 = this.f100459g;
        if (i15 != 3) {
            this.f100460h = i15;
        }
    }

    /* renamed from: h */
    public boolean m107097h() {
        return true;
    }

    /* renamed from: i */
    public boolean m107098i() {
        return false;
    }

    /* renamed from: n */
    public void m107103n() {
        this.f100458f = 0;
        this.f100457e = false;
        m107105p(0);
    }

    /* renamed from: o */
    public void m107104o() {
        setRefreshing(true);
    }

    public void setHeaderScroll(int y11) {
        scrollTo(0, y11);
        if (y11 == 0) {
            LoadingLayout2 loadingLayout2 = this.f100464l;
            if (loadingLayout2 != null) {
                loadingLayout2.m107035e();
            }
            LoadingLayout loadingLayout = this.f100465m;
            if (loadingLayout != null) {
                loadingLayout.m107030e();
            }
        }
    }

    public void setRefreshingInternal(boolean doScroll) {
        this.f100458f = 2;
        LoadingLayout2 loadingLayout2 = this.f100464l;
        if (loadingLayout2 != null) {
            loadingLayout2.m107033c();
        }
        LoadingLayout loadingLayout = this.f100465m;
        if (loadingLayout != null) {
            loadingLayout.m107028c();
        }
        if (doScroll) {
            m107105p(this.f100460h == 1 ? -this.f100466n : this.f100466n);
        }
    }

    /* renamed from: a */
    public void m107090a(Context context, View refreshableView) {
        addView(refreshableView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }

    /* renamed from: c */
    public boolean m107092c() {
        return this.f100460h != 2;
    }

    /* renamed from: e */
    public boolean m107094e() {
        return this.f100461i;
    }

    /* renamed from: f */
    public boolean m107095f() {
        return this.f100463k;
    }

    /* renamed from: g */
    public final boolean m107096g() {
        int i11 = this.f100459g;
        if (i11 == 1) {
            return m107097h();
        }
        if (i11 == 2) {
            return m107098i();
        }
        if (i11 != 3) {
            return false;
        }
        return m107098i() || m107097h();
    }

    public int getCurrentMode() {
        return this.f100460h;
    }

    public LoadingLayout getFooterLayout() {
        return this.f100465m;
    }

    public int getHeaderHeight() {
        return this.f100466n;
    }

    public LoadingLayout2 getHeaderLayout() {
        return this.f100464l;
    }

    public int getMode() {
        return this.f100459g;
    }

    /* renamed from: j */
    public boolean m107099j() {
        int i11 = this.f100458f;
        return i11 == 2 || i11 == 3;
    }

    /* renamed from: l */
    public void m107101l() {
        if (this.f100458f != 0) {
            m107103n();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (!this.f100463k) {
            return false;
        }
        if (m107099j() && this.f100461i) {
            return true;
        }
        int action = event.getAction();
        if (action == 3 || action == 1) {
            this.f100457e = false;
            return false;
        }
        if (action != 0 && this.f100457e) {
            return true;
        }
        if (action != 0) {
            if (action == 2 && m107096g()) {
                float y11 = event.getY();
                float f11 = y11 - this.f100456d;
                float fAbs = Math.abs(f11);
                float fAbs2 = Math.abs(event.getX() - this.f100455c);
                if (fAbs > this.f100453a && fAbs > fAbs2) {
                    int i11 = this.f100459g;
                    if ((i11 == 1 || i11 == 3) && f11 >= 1.0E-4f && m107097h()) {
                        this.f100456d = y11;
                        this.f100457e = true;
                        if (this.f100459g == 3) {
                            this.f100460h = 1;
                        }
                    } else {
                        int i12 = this.f100459g;
                        if ((i12 == 2 || i12 == 3) && f11 <= 1.0E-4f && m107098i()) {
                            this.f100456d = y11;
                            this.f100457e = true;
                            if (this.f100459g == 3) {
                                this.f100460h = 2;
                            }
                        }
                    }
                }
            }
        } else if (m107096g()) {
            float y12 = event.getY();
            this.f100454b = y12;
            this.f100456d = y12;
            this.f100455c = event.getX();
            this.f100457e = false;
        }
        return this.f100457e;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.f100463k) {
            return false;
        }
        if (m107099j() && this.f100461i) {
            return true;
        }
        if (event.getAction() == 0 && event.getEdgeFlags() != 0) {
            return false;
        }
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                if (this.f100457e) {
                    this.f100457e = false;
                    if (this.f100458f != 1 || this.f100468p == null) {
                        m107105p(0);
                    } else {
                        setRefreshingInternal(false);
                        this.f100468p.onRefresh();
                    }
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                }
            } else if (this.f100457e) {
                this.f100456d = event.getY();
                m107102m();
                return true;
            }
        } else if (m107096g()) {
            float y11 = event.getY();
            this.f100454b = y11;
            this.f100456d = y11;
            return true;
        }
        return false;
    }

    /* renamed from: p */
    public void m107105p(int y11) {
        RunnableC26147c runnableC26147c = this.f100469q;
        if (runnableC26147c != null) {
            runnableC26147c.stop();
        }
        if (getScrollY() != y11) {
            RunnableC26147c runnableC26147c2 = new RunnableC26147c(this.f100467o, getScrollY(), y11);
            this.f100469q = runnableC26147c2;
            this.f100467o.post(runnableC26147c2);
        }
    }

    public void setDisableScrollingWhileRefreshing(boolean disableScrollingWhileRefreshing) {
        this.f100461i = disableScrollingWhileRefreshing;
    }

    public void setOnRefreshListener(InterfaceC26146b listener) {
        this.f100468p = listener;
    }

    public void setPullLabel(String pullLabel) {
        LoadingLayout2 loadingLayout2 = this.f100464l;
        if (loadingLayout2 != null) {
            loadingLayout2.setPullLabel(pullLabel);
        }
        LoadingLayout loadingLayout = this.f100465m;
        if (loadingLayout != null) {
            loadingLayout.setPullLabel(pullLabel);
        }
    }

    public void setPullToRefreshEnabled(boolean enable) {
        this.f100463k = enable;
    }

    public void setRefreshingLabel(String refreshingLabel) {
        LoadingLayout2 loadingLayout2 = this.f100464l;
        if (loadingLayout2 != null) {
            loadingLayout2.setRefreshingLabel(refreshingLabel);
        }
        LoadingLayout loadingLayout = this.f100465m;
        if (loadingLayout != null) {
            loadingLayout.setRefreshingLabel(refreshingLabel);
        }
    }

    public void setReleaseLabel(String releaseLabel) {
        LoadingLayout2 loadingLayout2 = this.f100464l;
        if (loadingLayout2 != null) {
            loadingLayout2.setReleaseLabel(releaseLabel);
        }
        LoadingLayout loadingLayout = this.f100465m;
        if (loadingLayout != null) {
            loadingLayout.setReleaseLabel(releaseLabel);
        }
    }

    /* renamed from: b */
    public final View m107091b() {
        return LayoutInflater.from(getContext()).inflate(C25727R.layout.pull_to_refresh_header1, (ViewGroup) null);
    }

    /* renamed from: k */
    public final void m107100k(View child) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i11 = layoutParams.height;
        if (i11 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        child.measure(childMeasureSpec, iMakeMeasureSpec);
    }

    /* renamed from: m */
    public final boolean m107102m() {
        int iRound;
        int scrollY = getScrollY();
        if (this.f100460h != 2) {
            iRound = Math.round(Math.min(this.f100454b - this.f100456d, 0.0f) / 4.0f);
        } else {
            iRound = Math.round(Math.max(this.f100454b - this.f100456d, 0.0f) / 4.0f);
        }
        setHeaderScroll(iRound);
        if (iRound != 0) {
            if (this.f100458f == 0 && this.f100466n < Math.abs(iRound)) {
                this.f100458f = 1;
                int i11 = this.f100460h;
                if (i11 != 1) {
                    if (i11 == 2) {
                        this.f100465m.m107029d();
                    }
                } else {
                    this.f100464l.m107034d();
                }
                return true;
            }
            if (this.f100458f == 1 && this.f100466n >= Math.abs(iRound)) {
                this.f100458f = 0;
                int i12 = this.f100460h;
                if (i12 != 1) {
                    if (i12 == 2) {
                        this.f100465m.m107027b();
                    }
                } else {
                    this.f100464l.m107032b();
                }
                return true;
            }
        }
        if (scrollY == iRound) {
            return false;
        }
        return true;
    }

    public void setRefreshing(boolean doScroll) {
        if (!m107099j()) {
            setRefreshingInternal(doScroll);
            this.f100458f = 3;
        }
    }

    public PullToRefreshBaseView(Context context, int mode) {
        super(context);
        this.f100457e = false;
        this.f100458f = 0;
        this.f100459g = 1;
        this.f100461i = true;
        this.f100463k = true;
        this.f100467o = new Handler();
        this.f100459g = mode;
        m107093d(context, null);
    }

    public PullToRefreshBaseView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100457e = false;
        this.f100458f = 0;
        this.f100459g = 1;
        this.f100461i = true;
        this.f100463k = true;
        this.f100467o = new Handler();
        m107093d(context, attrs);
    }

    @Override // android.view.View
    public void setLongClickable(boolean longClickable) {
    }
}
