package com.fanzhou.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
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
public abstract class PullToRefreshBase<T extends View> extends LinearLayout {

    /* renamed from: r */
    public static final float f100420r = 2.0f;

    /* renamed from: s */
    public static final int f100421s = 0;

    /* renamed from: t */
    public static final int f100422t = 1;

    /* renamed from: u */
    public static final int f100423u = 2;

    /* renamed from: v */
    public static final int f100424v = 3;

    /* renamed from: w */
    public static final int f100425w = 1;

    /* renamed from: x */
    public static final int f100426x = 2;

    /* renamed from: y */
    public static final int f100427y = 3;

    /* renamed from: a */
    public int f100428a;

    /* renamed from: b */
    public float f100429b;

    /* renamed from: c */
    public float f100430c;

    /* renamed from: d */
    public float f100431d;

    /* renamed from: e */
    public boolean f100432e;

    /* renamed from: f */
    public int f100433f;

    /* renamed from: g */
    public int f100434g;

    /* renamed from: h */
    public int f100435h;

    /* renamed from: i */
    public boolean f100436i;

    /* renamed from: j */
    public T f100437j;

    /* renamed from: k */
    public boolean f100438k;

    /* renamed from: l */
    public LoadingLayout f100439l;

    /* renamed from: m */
    public LoadingLayout f100440m;

    /* renamed from: n */
    public int f100441n;

    /* renamed from: o */
    public final Handler f100442o;

    /* renamed from: p */
    public InterfaceC26143b f100443p;

    /* renamed from: q */
    public PullToRefreshBase<T>.RunnableC26144c f100444q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshBase$a */
    public interface InterfaceC26142a {
        /* renamed from: a */
        void m107089a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.PullToRefreshBase$b */
    public interface InterfaceC26143b {
        void onRefresh();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.PullToRefreshBase$c */
    public final class RunnableC26144c implements Runnable {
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

        public RunnableC26144c(Handler handler, int fromY, int toY) {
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
                PullToRefreshBase.this.setHeaderScroll(iRound);
            }
            if (this.continueRunning && this.scrollToY != this.currentY) {
                this.handler.postDelayed(this, 16L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public PullToRefreshBase(Context context) {
        super(context);
        this.f100432e = false;
        this.f100433f = 0;
        this.f100434g = 1;
        this.f100436i = true;
        this.f100438k = true;
        this.f100442o = new Handler();
        m107078d(context, null);
    }

    /* renamed from: b */
    public abstract T mo107076b(Context context, AttributeSet attrs);

    /* renamed from: d */
    public final void m107078d(Context context, AttributeSet attributeSet) {
        Context context2;
        setOrientation(1);
        this.f100428a = ViewConfiguration.getTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C25727R.styleable.PullToRefresh);
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_modes)) {
            this.f100434g = typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.PullToRefresh_modes, 1);
        }
        T t11 = (T) mo107076b(context, attributeSet);
        this.f100437j = t11;
        mo107045a(context, t11);
        String string = context.getString(C25727R.string.pull_to_refresh_pull_label);
        String string2 = context.getString(C25727R.string.pull_to_refresh_refreshing_label);
        String string3 = context.getString(C25727R.string.pull_to_refresh_release_label);
        int i11 = this.f100434g;
        if (i11 == 1 || i11 == 3) {
            context2 = context;
            LoadingLayout loadingLayout = new LoadingLayout(context2, 1, string3, string, string2);
            this.f100439l = loadingLayout;
            addView(loadingLayout, 0, new LinearLayout.LayoutParams(-1, -2));
            m107083k(this.f100439l);
            this.f100441n = this.f100439l.getMeasuredHeight();
        } else {
            context2 = context;
        }
        int i12 = this.f100434g;
        if (i12 == 2 || i12 == 3) {
            LoadingLayout loadingLayout2 = new LoadingLayout(context2, 2, string3, string, string2);
            this.f100440m = loadingLayout2;
            addView(loadingLayout2, new LinearLayout.LayoutParams(-1, -2));
            m107083k(this.f100440m);
            this.f100441n = this.f100440m.getMeasuredHeight();
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_headerTextColor)) {
            int color = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.PullToRefresh_headerTextColor, -16777216);
            LoadingLayout loadingLayout3 = this.f100439l;
            if (loadingLayout3 != null) {
                loadingLayout3.setTextColor(color);
            }
            LoadingLayout loadingLayout4 = this.f100440m;
            if (loadingLayout4 != null) {
                loadingLayout4.setTextColor(color);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_headerBackgrounds)) {
            setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.PullToRefresh_headerBackgrounds, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_adapterViewBackground)) {
            this.f100437j.setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.PullToRefresh_adapterViewBackground, -1));
        }
        typedArrayObtainStyledAttributes.recycle();
        int i13 = this.f100434g;
        if (i13 == 2) {
            setPadding(0, 0, 0, -this.f100441n);
        } else if (i13 != 3) {
            setPadding(0, -this.f100441n, 0, 0);
        } else {
            int i14 = this.f100441n;
            setPadding(0, -i14, 0, -i14);
        }
        int i15 = this.f100434g;
        if (i15 != 3) {
            this.f100435h = i15;
        }
    }

    /* renamed from: h */
    public abstract boolean mo107046h();

    /* renamed from: i */
    public abstract boolean mo107047i();

    /* renamed from: n */
    public void m107086n() {
        this.f100433f = 0;
        this.f100432e = false;
        m107088p(0);
    }

    /* renamed from: o */
    public final void m107087o() {
        setRefreshing(true);
    }

    public final void setHeaderScroll(int y11) {
        scrollTo(0, y11);
        if (y11 == 0) {
            LoadingLayout loadingLayout = this.f100439l;
            if (loadingLayout != null) {
                loadingLayout.m107030e();
            }
            LoadingLayout loadingLayout2 = this.f100440m;
            if (loadingLayout2 != null) {
                loadingLayout2.m107030e();
            }
        }
    }

    public void setRefreshingInternal(boolean doScroll) {
        this.f100433f = 2;
        LoadingLayout loadingLayout = this.f100439l;
        if (loadingLayout != null) {
            loadingLayout.m107028c();
        }
        LoadingLayout loadingLayout2 = this.f100440m;
        if (loadingLayout2 != null) {
            loadingLayout2.m107028c();
        }
        if (doScroll) {
            m107088p(this.f100435h == 1 ? -this.f100441n : this.f100441n);
        }
    }

    /* renamed from: a */
    public void mo107045a(Context context, T refreshableView) {
        addView(refreshableView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }

    /* renamed from: c */
    public final boolean m107077c() {
        return this.f100435h != 2;
    }

    /* renamed from: e */
    public final boolean m107079e() {
        return this.f100436i;
    }

    /* renamed from: f */
    public final boolean m107080f() {
        return this.f100438k;
    }

    /* renamed from: g */
    public final boolean m107081g() {
        int i11 = this.f100434g;
        if (i11 == 1) {
            return mo107046h();
        }
        if (i11 == 2) {
            return mo107047i();
        }
        if (i11 != 3) {
            return false;
        }
        return mo107047i() || mo107046h();
    }

    public final T getAdapterView() {
        return this.f100437j;
    }

    public final int getCurrentMode() {
        return this.f100435h;
    }

    public final LoadingLayout getFooterLayout() {
        return this.f100440m;
    }

    public final int getHeaderHeight() {
        return this.f100441n;
    }

    public final LoadingLayout getHeaderLayout() {
        return this.f100439l;
    }

    public final int getMode() {
        return this.f100434g;
    }

    public final T getRefreshableView() {
        return this.f100437j;
    }

    /* renamed from: j */
    public final boolean m107082j() {
        int i11 = this.f100433f;
        return i11 == 2 || i11 == 3;
    }

    /* renamed from: l */
    public final void m107084l() {
        if (this.f100433f != 0) {
            m107086n();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        if (!this.f100438k) {
            return false;
        }
        if (m107082j() && this.f100436i) {
            return true;
        }
        int action = event.getAction();
        if (action == 3 || action == 1) {
            this.f100432e = false;
            return false;
        }
        if (action != 0 && this.f100432e) {
            return true;
        }
        if (action != 0) {
            if (action == 2 && m107081g()) {
                float y11 = event.getY();
                float f11 = y11 - this.f100431d;
                float fAbs = Math.abs(f11);
                float fAbs2 = Math.abs(event.getX() - this.f100430c);
                if (fAbs > this.f100428a && fAbs > fAbs2) {
                    int i11 = this.f100434g;
                    if ((i11 == 1 || i11 == 3) && f11 >= 1.0E-4f && mo107046h()) {
                        this.f100431d = y11;
                        this.f100432e = true;
                        if (this.f100434g == 3) {
                            this.f100435h = 1;
                        }
                    } else {
                        int i12 = this.f100434g;
                        if ((i12 == 2 || i12 == 3) && f11 <= 1.0E-4f && mo107047i()) {
                            this.f100431d = y11;
                            this.f100432e = true;
                            if (this.f100434g == 3) {
                                this.f100435h = 2;
                            }
                        }
                    }
                }
            }
        } else if (m107081g()) {
            float y12 = event.getY();
            this.f100429b = y12;
            this.f100431d = y12;
            this.f100430c = event.getX();
            this.f100432e = false;
        }
        return this.f100432e;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent event) {
        if (!this.f100438k) {
            return false;
        }
        if (m107082j() && this.f100436i) {
            return true;
        }
        if (event.getAction() == 0 && event.getEdgeFlags() != 0) {
            return false;
        }
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                if (this.f100432e) {
                    this.f100432e = false;
                    if (this.f100433f != 1 || this.f100443p == null) {
                        m107088p(0);
                    } else {
                        setRefreshingInternal(true);
                        this.f100443p.onRefresh();
                    }
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                }
            } else if (this.f100432e) {
                this.f100431d = event.getY();
                m107085m();
                return true;
            }
        } else if (m107081g()) {
            float y11 = event.getY();
            this.f100429b = y11;
            this.f100431d = y11;
            return true;
        }
        return false;
    }

    /* renamed from: p */
    public final void m107088p(int y11) {
        PullToRefreshBase<T>.RunnableC26144c runnableC26144c = this.f100444q;
        if (runnableC26144c != null) {
            runnableC26144c.stop();
        }
        if (getScrollY() != y11) {
            PullToRefreshBase<T>.RunnableC26144c runnableC26144c2 = new RunnableC26144c(this.f100442o, getScrollY(), y11);
            this.f100444q = runnableC26144c2;
            this.f100442o.post(runnableC26144c2);
        }
    }

    public final void setDisableScrollingWhileRefreshing(boolean disableScrollingWhileRefreshing) {
        this.f100436i = disableScrollingWhileRefreshing;
    }

    public final void setOnRefreshListener(InterfaceC26143b listener) {
        this.f100443p = listener;
    }

    public void setPullLabel(String pullLabel) {
        LoadingLayout loadingLayout = this.f100439l;
        if (loadingLayout != null) {
            loadingLayout.setPullLabel(pullLabel);
        }
        LoadingLayout loadingLayout2 = this.f100440m;
        if (loadingLayout2 != null) {
            loadingLayout2.setPullLabel(pullLabel);
        }
    }

    public final void setPullToRefreshEnabled(boolean enable) {
        this.f100438k = enable;
    }

    public void setRefreshingLabel(String refreshingLabel) {
        LoadingLayout loadingLayout = this.f100439l;
        if (loadingLayout != null) {
            loadingLayout.setRefreshingLabel(refreshingLabel);
        }
        LoadingLayout loadingLayout2 = this.f100440m;
        if (loadingLayout2 != null) {
            loadingLayout2.setRefreshingLabel(refreshingLabel);
        }
    }

    public void setReleaseLabel(String releaseLabel) {
        LoadingLayout loadingLayout = this.f100439l;
        if (loadingLayout != null) {
            loadingLayout.setReleaseLabel(releaseLabel);
        }
        LoadingLayout loadingLayout2 = this.f100440m;
        if (loadingLayout2 != null) {
            loadingLayout2.setReleaseLabel(releaseLabel);
        }
    }

    /* renamed from: k */
    public final void m107083k(View child) {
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
    public final boolean m107085m() {
        int iRound;
        int scrollY = getScrollY();
        if (this.f100435h != 2) {
            iRound = Math.round(Math.min(this.f100429b - this.f100431d, 0.0f) / 2.0f);
        } else {
            iRound = Math.round(Math.max(this.f100429b - this.f100431d, 0.0f) / 2.0f);
        }
        setHeaderScroll(iRound);
        if (iRound != 0) {
            if (this.f100433f == 0 && this.f100441n < Math.abs(iRound)) {
                this.f100433f = 1;
                int i11 = this.f100435h;
                if (i11 != 1) {
                    if (i11 == 2) {
                        this.f100440m.m107029d();
                    }
                } else {
                    this.f100439l.m107029d();
                }
                return true;
            }
            if (this.f100433f == 1 && this.f100441n >= Math.abs(iRound)) {
                this.f100433f = 0;
                int i12 = this.f100435h;
                if (i12 != 1) {
                    if (i12 == 2) {
                        this.f100440m.m107027b();
                    }
                } else {
                    this.f100439l.m107027b();
                }
                return true;
            }
        }
        if (scrollY == iRound) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public void setLongClickable(boolean longClickable) {
        getRefreshableView().setLongClickable(longClickable);
    }

    public final void setRefreshing(boolean doScroll) {
        if (!m107082j()) {
            setRefreshingInternal(doScroll);
            this.f100433f = 3;
        }
    }

    public PullToRefreshBase(Context context, int mode) {
        super(context);
        this.f100432e = false;
        this.f100433f = 0;
        this.f100434g = 1;
        this.f100436i = true;
        this.f100438k = true;
        this.f100442o = new Handler();
        this.f100434g = mode;
        m107078d(context, null);
    }

    public PullToRefreshBase(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100432e = false;
        this.f100433f = 0;
        this.f100434g = 1;
        this.f100436i = true;
        this.f100438k = true;
        this.f100442o = new Handler();
        m107078d(context, attrs);
    }
}
