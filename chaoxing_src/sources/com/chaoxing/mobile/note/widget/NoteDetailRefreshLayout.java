package com.chaoxing.mobile.note.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.note.util.C18594l;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteDetailRefreshLayout extends LinearLayout {

    /* renamed from: H */
    public static final String f68704H = "NoteDetailRefreshLayout";

    /* renamed from: A */
    public boolean f68705A;

    /* renamed from: B */
    public boolean f68706B;

    /* renamed from: C */
    public Handler f68707C;

    /* renamed from: D */
    public InterfaceC18851j f68708D;

    /* renamed from: E */
    public int f68709E;

    /* renamed from: F */
    public long f68710F;

    /* renamed from: G */
    public Runnable f68711G;

    /* renamed from: a */
    public AbstractC18973b0 f68712a;

    /* renamed from: b */
    public LinearLayout f68713b;

    /* renamed from: c */
    public View f68714c;

    /* renamed from: d */
    public View f68715d;

    /* renamed from: e */
    public boolean f68716e;

    /* renamed from: f */
    public int f68717f;

    /* renamed from: g */
    public RefreshStatus f68718g;

    /* renamed from: h */
    public View f68719h;

    /* renamed from: i */
    public int f68720i;

    /* renamed from: j */
    public InterfaceC18850i f68721j;

    /* renamed from: k */
    public int f68722k;

    /* renamed from: l */
    public int f68723l;

    /* renamed from: m */
    public int f68724m;

    /* renamed from: n */
    public boolean f68725n;

    /* renamed from: o */
    public AbsListView f68726o;

    /* renamed from: p */
    public ScrollView f68727p;

    /* renamed from: q */
    public RecyclerView f68728q;

    /* renamed from: r */
    public View f68729r;

    /* renamed from: s */
    public WebView f68730s;

    /* renamed from: t */
    public NoteDetailStickyNavLayout f68731t;

    /* renamed from: u */
    public View f68732u;

    /* renamed from: v */
    public float f68733v;

    /* renamed from: w */
    public float f68734w;

    /* renamed from: x */
    public int f68735x;

    /* renamed from: y */
    public int f68736y;

    /* renamed from: z */
    public boolean f68737z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RefreshStatus {
        IDLE,
        PULL_DOWN,
        RELEASE_REFRESH,
        REFRESHING
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$a */
    public class C18842a implements ValueAnimator.AnimatorUpdateListener {
        public C18842a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            NoteDetailRefreshLayout.this.f68713b.setPadding(0, ((Integer) animation.getAnimatedValue()).intValue(), 0, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$b */
    public class C18843b extends RecyclerView.OnScrollListener {
        public C18843b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0 || newState == 2) {
                NoteDetailRefreshLayout noteDetailRefreshLayout = NoteDetailRefreshLayout.this;
                if (noteDetailRefreshLayout.m74350H(noteDetailRefreshLayout.f68728q)) {
                    NoteDetailRefreshLayout.this.m74356k();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$c */
    public class C18844c implements AbsListView.OnScrollListener {

        /* renamed from: a */
        public final /* synthetic */ AbsListView.OnScrollListener f68740a;

        public C18844c(final AbsListView.OnScrollListener val$onScrollListener) {
            this.f68740a = val$onScrollListener;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            AbsListView.OnScrollListener onScrollListener = this.f68740a;
            if (onScrollListener != null) {
                onScrollListener.onScroll(view, firstVisibleItem, visibleItemCount, totalItemCount);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int scrollState) {
            if (scrollState == 0 || scrollState == 2) {
                NoteDetailRefreshLayout noteDetailRefreshLayout = NoteDetailRefreshLayout.this;
                if (noteDetailRefreshLayout.m74348F(noteDetailRefreshLayout.f68726o)) {
                    NoteDetailRefreshLayout.this.m74356k();
                }
            }
            AbsListView.OnScrollListener onScrollListener = this.f68740a;
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChanged(absListView, scrollState);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$d */
    public class C18845d implements ValueAnimator.AnimatorUpdateListener {
        public C18845d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            NoteDetailRefreshLayout.this.f68713b.setPadding(0, 0, 0, ((Integer) animation.getAnimatedValue()).intValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$e */
    public class C18846e implements Animator.AnimatorListener {
        public C18846e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            NoteDetailRefreshLayout.this.f68718g = RefreshStatus.REFRESHING;
            NoteDetailRefreshLayout.this.m74358m();
            NoteDetailRefreshLayout.this.m74363s();
            NoteDetailRefreshLayout.this.f68721j.mo71823x8(NoteDetailRefreshLayout.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$f */
    public class C18847f implements ValueAnimator.AnimatorUpdateListener {
        public C18847f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            NoteDetailRefreshLayout.this.f68713b.setPadding(0, ((Integer) animation.getAnimatedValue()).intValue(), 0, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$g */
    public class C18848g implements ValueAnimator.AnimatorUpdateListener {
        public C18848g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            NoteDetailRefreshLayout.this.f68713b.setPadding(0, ((Integer) animation.getAnimatedValue()).intValue(), 0, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$h */
    public class RunnableC18849h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18849h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteDetailRefreshLayout.this.f68725n = false;
            NoteDetailRefreshLayout.this.f68712a.m74666n();
            NoteDetailRefreshLayout.this.f68719h.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$i */
    public interface InterfaceC18850i {
        /* renamed from: r2 */
        boolean mo71811r2(NoteDetailRefreshLayout refreshLayout);

        /* renamed from: x8 */
        void mo71823x8(NoteDetailRefreshLayout refreshLayout);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout$j */
    public interface InterfaceC18851j {
        /* renamed from: a */
        void m74371a(float scale, int moveYDistance);
    }

    public NoteDetailRefreshLayout(Context context) {
        this(context, null);
    }

    /* renamed from: n */
    public static int m74342n(Context context, int dpValue) {
        return (int) TypedValue.applyDimension(1, dpValue, context.getResources().getDisplayMetrics());
    }

    public NoteDetailRefreshLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68716e = false;
        this.f68718g = RefreshStatus.IDLE;
        this.f68722k = -1;
        this.f68725n = false;
        this.f68733v = -1.0f;
        this.f68734w = -1.0f;
        this.f68735x = 0;
        this.f68736y = -1;
        this.f68737z = false;
        this.f68705A = true;
        this.f68706B = true;
        this.f68710F = 0L;
        this.f68711G = new RunnableC18849h();
        setOrientation(1);
        this.f68709E = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f68707C = new Handler(Looper.getMainLooper());
        m74367w();
    }

    /* renamed from: A */
    public final boolean m74343A() {
        if (this.f68715d == null || !this.f68716e) {
            return true;
        }
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int i11 = iArr[1];
        this.f68713b.getLocationOnScreen(iArr);
        return iArr[1] + this.f68713b.getMeasuredHeight() <= i11;
    }

    /* renamed from: B */
    public void m74344B() {
        if (this.f68718g != RefreshStatus.IDLE || this.f68721j == null) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f68713b.getPaddingTop(), this.f68724m);
        valueAnimatorOfInt.setDuration(this.f68712a.m74665l());
        valueAnimatorOfInt.addUpdateListener(new C18845d());
        valueAnimatorOfInt.start();
        valueAnimatorOfInt.addListener(new C18846e());
    }

    /* renamed from: C */
    public final void m74345C() throws NoSuchFieldException, SecurityException {
        if (this.f68726o != null) {
            try {
                Field declaredField = AbsListView.class.getDeclaredField("mOnScrollListener");
                declaredField.setAccessible(true);
                this.f68726o.setOnScrollListener(new C18844c((AbsListView.OnScrollListener) declaredField.get(this.f68726o)));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: D */
    public void m74346D(View customHeaderView, boolean scrollable) {
        View view = this.f68715d;
        if (view != null && view.getParent() != null) {
            ((ViewGroup) this.f68715d.getParent()).removeView(this.f68715d);
        }
        this.f68715d = customHeaderView;
        if (customHeaderView != null) {
            customHeaderView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            this.f68713b.addView(this.f68715d);
            this.f68716e = scrollable;
        }
    }

    /* renamed from: E */
    public final void m74347E() {
        RecyclerView recyclerView = this.f68728q;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new C18843b());
        }
    }

    /* renamed from: F */
    public boolean m74348F(AbsListView absListView) {
        if (this.f68725n || this.f68718g == RefreshStatus.REFRESHING || this.f68719h == null || this.f68721j == null || absListView == null || absListView.getAdapter() == null || ((ListAdapter) absListView.getAdapter()).getCount() == 0) {
            return false;
        }
        return C18594l.m73156d(absListView);
    }

    /* renamed from: G */
    public final boolean m74349G() {
        if (!this.f68725n && this.f68718g != RefreshStatus.REFRESHING && this.f68719h != null && this.f68721j != null) {
            if (this.f68729r != null || C18594l.m73163k(this.f68730s) || C18594l.m73161i(this.f68727p)) {
                return true;
            }
            AbsListView absListView = this.f68726o;
            if (absListView != null) {
                return m74348F(absListView);
            }
            RecyclerView recyclerView = this.f68728q;
            if (recyclerView != null) {
                return m74350H(recyclerView);
            }
            NoteDetailStickyNavLayout noteDetailStickyNavLayout = this.f68731t;
            if (noteDetailStickyNavLayout != null) {
                return noteDetailStickyNavLayout.m74383l();
            }
        }
        return false;
    }

    /* renamed from: H */
    public boolean m74350H(RecyclerView recyclerView) {
        if (this.f68725n || this.f68718g == RefreshStatus.REFRESHING || this.f68719h == null || this.f68721j == null || recyclerView.getAdapter() == null || recyclerView.getAdapter().getItemCount() == 0) {
            return false;
        }
        return C18594l.m73158f(recyclerView);
    }

    /* renamed from: I */
    public final boolean m74351I() {
        if (!this.f68706B || this.f68725n || this.f68718g == RefreshStatus.REFRESHING || this.f68714c == null || this.f68721j == null) {
            return false;
        }
        return m74368x();
    }

    /* renamed from: L */
    public final void m74354L() {
        this.f68712a.m74660c();
        this.f68719h.setVisibility(0);
        C18594l.m73165m(this.f68727p);
        C18594l.m73166n(this.f68728q);
        C18594l.m73164l(this.f68726o);
        NoteDetailStickyNavLayout noteDetailStickyNavLayout = this.f68731t;
        if (noteDetailStickyNavLayout != null) {
            noteDetailStickyNavLayout.m74382k();
        }
    }

    /* renamed from: M */
    public void m74355M(int distance) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f68713b.getPaddingTop(), this.f68713b.getPaddingTop() - distance);
        valueAnimatorOfInt.setDuration(this.f68712a.m74665l());
        valueAnimatorOfInt.addUpdateListener(new C18842a());
        valueAnimatorOfInt.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (!this.f68716e || m74343A()) {
            return super.dispatchTouchEvent(ev2);
        }
        super.dispatchTouchEvent(ev2);
        return true;
    }

    public RefreshStatus getCurrentRefreshStatus() {
        return this.f68718g;
    }

    public long getLastRefreshTime() {
        return this.f68710F;
    }

    /* renamed from: k */
    public void m74356k() {
        InterfaceC18850i interfaceC18850i;
        if (this.f68725n || this.f68719h == null || (interfaceC18850i = this.f68721j) == null || !interfaceC18850i.mo71811r2(this)) {
            return;
        }
        this.f68725n = true;
        if (this.f68705A) {
            m74354L();
        }
    }

    /* renamed from: l */
    public void m74357l() {
        RefreshStatus refreshStatus = this.f68718g;
        RefreshStatus refreshStatus2 = RefreshStatus.REFRESHING;
        if (refreshStatus == refreshStatus2 || this.f68721j == null) {
            return;
        }
        this.f68718g = refreshStatus2;
        m74358m();
        m74363s();
        this.f68721j.mo71823x8(this);
    }

    /* renamed from: m */
    public final void m74358m() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f68713b.getPaddingTop(), 0);
        valueAnimatorOfInt.setDuration(this.f68712a.m74665l());
        valueAnimatorOfInt.addUpdateListener(new C18848g());
        valueAnimatorOfInt.start();
    }

    /* renamed from: o */
    public void m74359o() {
        if (this.f68725n) {
            if (this.f68705A) {
                this.f68707C.postDelayed(this.f68711G, 300L);
            } else {
                this.f68725n = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f68714c != null) {
            int action = event.getAction();
            if (action == 0) {
                this.f68722k = (int) event.getY();
                if (this.f68715d != null) {
                    this.f68735x = this.f68713b.getPaddingTop();
                }
                if (this.f68715d == null || !this.f68716e) {
                    this.f68736y = (int) event.getY();
                }
                if (m74343A()) {
                    this.f68736y = (int) event.getY();
                    return true;
                }
            } else if (action == 1) {
                if (m74362r(event)) {
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                }
            } else if (m74361q(event)) {
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    /* renamed from: p */
    public void m74360p() {
        if (this.f68718g == RefreshStatus.REFRESHING) {
            this.f68718g = RefreshStatus.IDLE;
            m74364t();
            m74363s();
            this.f68712a.mo74648o();
            this.f68710F = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m74361q(MotionEvent event) {
        if (this.f68718g != RefreshStatus.REFRESHING && !this.f68725n) {
            if ((this.f68715d == null || !this.f68716e) && this.f68736y == -1) {
                this.f68736y = (int) event.getY();
            }
            if (this.f68715d != null && this.f68716e && m74369y() && this.f68736y == -1) {
                this.f68736y = (int) event.getY();
            }
            int y11 = (int) ((((int) event.getY()) - this.f68736y) / this.f68712a.m74662h());
            if (y11 > 0 && m74351I() && m74369y()) {
                int i11 = this.f68723l + y11;
                if (i11 > 0) {
                    RefreshStatus refreshStatus = this.f68718g;
                    RefreshStatus refreshStatus2 = RefreshStatus.RELEASE_REFRESH;
                    if (refreshStatus != refreshStatus2) {
                        this.f68718g = refreshStatus2;
                        m74363s();
                        this.f68712a.mo74647m(1.0f, y11);
                        InterfaceC18851j interfaceC18851j = this.f68708D;
                        if (interfaceC18851j != null) {
                            interfaceC18851j.m74371a(1.0f, y11);
                        }
                    } else if (i11 < 0) {
                        RefreshStatus refreshStatus3 = this.f68718g;
                        RefreshStatus refreshStatus4 = RefreshStatus.PULL_DOWN;
                        if (refreshStatus3 != refreshStatus4) {
                            boolean z11 = refreshStatus3 != RefreshStatus.IDLE;
                            this.f68718g = refreshStatus4;
                            if (z11) {
                                m74363s();
                            }
                        }
                        float f11 = 1.0f - ((i11 * 1.0f) / this.f68723l);
                        this.f68712a.mo74647m(f11, y11);
                        InterfaceC18851j interfaceC18851j2 = this.f68708D;
                        if (interfaceC18851j2 != null) {
                            interfaceC18851j2.m74371a(f11, y11);
                        }
                    }
                }
                this.f68713b.setPadding(0, Math.min(i11, this.f68724m), 0, 0);
                if (this.f68712a.m74659a()) {
                    this.f68722k = -1;
                    this.f68736y = -1;
                    m74357l();
                }
                return true;
            }
            if (this.f68715d != null && this.f68716e) {
                if (this.f68722k == -1) {
                    this.f68722k = (int) event.getY();
                    if (this.f68715d != null) {
                        this.f68735x = this.f68713b.getPaddingTop();
                    }
                }
                int y12 = ((int) event.getY()) - this.f68722k;
                if ((this.f68706B && !m74343A()) || ((y12 > 0 && m74352J()) || (y12 < 0 && m74353K()))) {
                    int measuredHeight = this.f68735x + y12;
                    if (measuredHeight < this.f68723l - this.f68715d.getMeasuredHeight()) {
                        measuredHeight = this.f68723l - this.f68715d.getMeasuredHeight();
                    }
                    this.f68713b.setPadding(0, measuredHeight, 0, 0);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: r */
    public final boolean m74362r(MotionEvent event) {
        View view = this.f68715d;
        boolean z11 = true;
        boolean z12 = (view == null || !(view == null || this.f68716e)) && this.f68713b.getPaddingTop() != this.f68723l;
        RefreshStatus refreshStatus = this.f68718g;
        if (refreshStatus == RefreshStatus.PULL_DOWN || refreshStatus == RefreshStatus.IDLE) {
            View view2 = this.f68715d;
            if (view2 == null || (view2 != null && this.f68713b.getPaddingTop() < 0 && this.f68713b.getPaddingTop() > this.f68723l)) {
                m74364t();
            }
            this.f68718g = RefreshStatus.IDLE;
            m74363s();
        } else if (refreshStatus == RefreshStatus.RELEASE_REFRESH) {
            m74357l();
        }
        if (this.f68736y == -1) {
            this.f68736y = (int) event.getY();
        }
        int y11 = ((int) event.getY()) - this.f68736y;
        if (!m74349G() || y11 > 0) {
            z11 = z12;
        } else {
            m74356k();
        }
        this.f68722k = -1;
        this.f68736y = -1;
        return z11;
    }

    /* renamed from: s */
    public final void m74363s() {
        int iOrdinal = this.f68718g.ordinal();
        if (iOrdinal == 0) {
            this.f68712a.mo74642b();
            return;
        }
        if (iOrdinal == 1) {
            this.f68712a.mo74643d();
        } else if (iOrdinal == 2) {
            this.f68712a.mo74645f();
        } else {
            if (iOrdinal != 3) {
                return;
            }
            this.f68712a.mo74644e();
        }
    }

    public void setDelegate(InterfaceC18850i delegate) {
        this.f68721j = delegate;
    }

    public void setIsShowLoadingMoreView(boolean isShowLoadingMoreView) {
        this.f68705A = isShowLoadingMoreView;
    }

    public void setPullDownRefreshEnable(boolean pullDownRefreshEnable) {
        this.f68706B = pullDownRefreshEnable;
    }

    public void setRefreshScaleDelegate(InterfaceC18851j refreshScaleDelegate) {
        this.f68708D = refreshScaleDelegate;
    }

    public void setRefreshViewHolder(AbstractC18973b0 refreshViewHolder) {
        this.f68712a = refreshViewHolder;
        refreshViewHolder.m74671t(this);
        m74366v();
        m74365u();
    }

    /* renamed from: u */
    public final void m74365u() {
        View viewM74661g = this.f68712a.m74661g();
        this.f68719h = viewM74661g;
        if (viewM74661g != null) {
            viewM74661g.measure(0, 0);
            this.f68720i = this.f68719h.getMeasuredHeight();
            this.f68719h.setVisibility(8);
        }
    }

    /* renamed from: v */
    public final void m74366v() {
        View viewMo74646i = this.f68712a.mo74646i();
        this.f68714c = viewMo74646i;
        if (viewMo74646i != null) {
            viewMo74646i.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            int iM74663j = this.f68712a.m74663j();
            this.f68717f = iM74663j;
            this.f68723l = -iM74663j;
            this.f68724m = (int) (iM74663j * this.f68712a.m74664k());
            this.f68713b.setPadding(0, this.f68723l, 0, 0);
            this.f68713b.addView(this.f68714c, 0);
        }
    }

    /* renamed from: w */
    public final void m74367w() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f68713b = linearLayout;
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f68713b.setOrientation(1);
        this.f68713b.setBackgroundColor(-1);
        addView(this.f68713b);
    }

    /* renamed from: x */
    public final boolean m74368x() {
        return this.f68729r != null || C18594l.m73160h(this.f68730s) || C18594l.m73160h(this.f68727p) || C18594l.m73157e(this.f68726o) || C18594l.m73159g(this.f68728q) || C18594l.m73162j(this.f68731t);
    }

    /* renamed from: y */
    public final boolean m74369y() {
        if (this.f68715d == null) {
            return true;
        }
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int i11 = iArr[1];
        this.f68715d.getLocationOnScreen(iArr);
        return i11 <= iArr[1];
    }

    /* renamed from: z */
    public boolean m74370z() {
        return this.f68725n;
    }

    /* renamed from: J */
    public final boolean m74352J() {
        if (m74368x() && this.f68715d != null && this.f68716e && !m74369y()) {
            return true;
        }
        return false;
    }

    /* renamed from: K */
    public final boolean m74353K() {
        if (m74368x() && this.f68715d != null && this.f68716e && !m74343A()) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws NoSuchFieldException, SecurityException {
        super.onAttachedToWindow();
        if (!this.f68737z && this.f68719h != null) {
            m74347E();
            m74345C();
            addView(this.f68719h, getChildCount());
            this.f68737z = true;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() == 2) {
            View childAt = getChildAt(1);
            this.f68732u = childAt;
            if (childAt instanceof AbsListView) {
                this.f68726o = (AbsListView) childAt;
                return;
            }
            if (childAt instanceof RecyclerView) {
                this.f68728q = (RecyclerView) childAt;
                return;
            }
            if (childAt instanceof ScrollView) {
                this.f68727p = (ScrollView) childAt;
                return;
            }
            if (childAt instanceof WebView) {
                this.f68730s = (WebView) childAt;
                return;
            }
            if (childAt instanceof NoteDetailStickyNavLayout) {
                NoteDetailStickyNavLayout noteDetailStickyNavLayout = (NoteDetailStickyNavLayout) childAt;
                this.f68731t = noteDetailStickyNavLayout;
                noteDetailStickyNavLayout.setRefreshLayout(this);
                return;
            } else {
                if (childAt instanceof FrameLayout) {
                    View childAt2 = ((FrameLayout) childAt).getChildAt(0);
                    if (childAt2 instanceof RecyclerView) {
                        this.f68728q = (RecyclerView) childAt2;
                        return;
                    }
                    return;
                }
                this.f68729r = childAt;
                childAt.setClickable(true);
                return;
            }
        }
        throw new RuntimeException(NoteDetailRefreshLayout.class.getSimpleName() + "必须有且只有一个子控件");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008a  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else if (!this.f68725n && this.f68718g != RefreshStatus.REFRESHING) {
                    if (this.f68733v == -1.0f) {
                        this.f68733v = (int) event.getRawX();
                    }
                    if (this.f68734w == -1.0f) {
                        this.f68734w = (int) event.getRawY();
                    }
                    int rawY = (int) (event.getRawY() - this.f68734w);
                    if (Math.abs(event.getRawX() - this.f68733v) < Math.abs(rawY) && this.f68714c != null && ((rawY > this.f68709E && m74351I()) || ((rawY < (-this.f68709E) && m74349G()) || ((rawY < (-this.f68709E) && !m74343A()) || (rawY > this.f68709E && m74352J()))))) {
                        event.setAction(3);
                        super.onInterceptTouchEvent(event);
                        return true;
                    }
                }
            } else {
                this.f68733v = -1.0f;
                this.f68734w = -1.0f;
            }
        } else {
            this.f68733v = event.getRawX();
            this.f68734w = event.getRawY();
        }
        return super.onInterceptTouchEvent(event);
    }

    /* renamed from: t */
    public final void m74364t() {
        this.f68710F = System.currentTimeMillis();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f68713b.getPaddingTop(), this.f68723l);
        valueAnimatorOfInt.setDuration(this.f68712a.m74665l());
        valueAnimatorOfInt.addUpdateListener(new C18847f());
        valueAnimatorOfInt.start();
    }
}
