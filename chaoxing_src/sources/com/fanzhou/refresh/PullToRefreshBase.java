package com.fanzhou.refresh;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import aw.C2813b;
import aw.C2814c;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.internal.FlipLoadingLayout;
import com.fanzhou.refresh.internal.LoadingLayout;
import com.fanzhou.refresh.internal.RotateLoadingLayout;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class PullToRefreshBase<T extends View> extends LinearLayout implements InterfaceC25873b<T> {

    /* renamed from: A */
    public static final String f98895A = "PullToRefresh";

    /* renamed from: B */
    public static final float f98896B = 2.0f;

    /* renamed from: C */
    public static final int f98897C = 200;

    /* renamed from: D */
    public static final int f98898D = 325;

    /* renamed from: E */
    public static final int f98899E = 225;

    /* renamed from: F */
    public static final String f98900F = "ptr_state";

    /* renamed from: G */
    public static final String f98901G = "ptr_mode";

    /* renamed from: H */
    public static final String f98902H = "ptr_current_mode";

    /* renamed from: I */
    public static final String f98903I = "ptr_disable_scrolling";

    /* renamed from: J */
    public static final String f98904J = "ptr_show_refreshing_view";

    /* renamed from: K */
    public static final String f98905K = "ptr_super";

    /* renamed from: y */
    public static final boolean f98906y = true;

    /* renamed from: z */
    public static final boolean f98907z = false;

    /* renamed from: a */
    public int f98908a;

    /* renamed from: b */
    public float f98909b;

    /* renamed from: c */
    public float f98910c;

    /* renamed from: d */
    public float f98911d;

    /* renamed from: e */
    public float f98912e;

    /* renamed from: f */
    public boolean f98913f;

    /* renamed from: g */
    public State f98914g;

    /* renamed from: h */
    public Mode f98915h;

    /* renamed from: i */
    public Mode f98916i;

    /* renamed from: j */
    public T f98917j;

    /* renamed from: k */
    public FrameLayout f98918k;

    /* renamed from: l */
    public boolean f98919l;

    /* renamed from: m */
    public boolean f98920m;

    /* renamed from: n */
    public boolean f98921n;

    /* renamed from: o */
    public boolean f98922o;

    /* renamed from: p */
    public boolean f98923p;

    /* renamed from: q */
    public Interpolator f98924q;

    /* renamed from: r */
    public AnimationStyle f98925r;

    /* renamed from: s */
    public LoadingLayout f98926s;

    /* renamed from: t */
    public LoadingLayout f98927t;

    /* renamed from: u */
    public InterfaceC25858h<T> f98928u;

    /* renamed from: v */
    public InterfaceC25857g<T> f98929v;

    /* renamed from: w */
    public InterfaceC25856f<T> f98930w;

    /* renamed from: x */
    public PullToRefreshBase<T>.RunnableC25860j f98931x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AnimationStyle {
        ROTATE,
        FLIP;

        public static AnimationStyle mapIntToValue(int modeInt) {
            return modeInt != 1 ? FLIP : ROTATE;
        }

        public static AnimationStyle getDefault() {
            return FLIP;
        }

        public LoadingLayout createLoadingLayout(Context context, Mode mode, Orientation scrollDirection, TypedArray attrs) {
            return C25854d.f98937d[ordinal()] != 2 ? new FlipLoadingLayout(context, mode, scrollDirection, attrs) : new RotateLoadingLayout(context, mode, scrollDirection, attrs);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.fanzhou.refresh.PullToRefreshBase$Mode, still in use, count: 1, list:
  (r0v1 com.fanzhou.refresh.PullToRefreshBase$Mode) from 0x003d: SPUT (r0v1 com.fanzhou.refresh.PullToRefreshBase$Mode) (LINE:58) com.fanzhou.refresh.PullToRefreshBase.Mode.PULL_DOWN_TO_REFRESH com.fanzhou.refresh.PullToRefreshBase$Mode
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Mode {
        DISABLED(0),
        PULL_FROM_START(1),
        PULL_FROM_END(2),
        BOTH(3),
        MANUAL_REFRESH_ONLY(4);

        private int mIntValue;
        public static Mode PULL_DOWN_TO_REFRESH = new Mode(1);
        public static Mode PULL_UP_TO_REFRESH = new Mode(2);

        static {
        }

        public static Mode getDefault() {
            return PULL_FROM_START;
        }

        public static Mode valueOf(String name) {
            return (Mode) Enum.valueOf(Mode.class, name);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        public int getIntValue() {
            return this.mIntValue;
        }

        public boolean permitsPullToRefresh() {
            return (this == DISABLED || this == MANUAL_REFRESH_ONLY) ? false : true;
        }

        public boolean showFooterLoadingLayout() {
            return this == PULL_FROM_END || this == BOTH || this == MANUAL_REFRESH_ONLY;
        }

        public boolean showHeaderLoadingLayout() {
            return this == PULL_FROM_START || this == BOTH;
        }

        private Mode(int modeInt) {
            this.mIntValue = modeInt;
        }

        public static Mode mapIntToValue(final int modeInt) {
            for (Mode mode : values()) {
                if (modeInt == mode.getIntValue()) {
                    return mode;
                }
            }
            return getDefault();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Orientation {
        VERTICAL,
        HORIZONTAL
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        RESET(0),
        PULL_TO_REFRESH(1),
        RELEASE_TO_REFRESH(2),
        REFRESHING(8),
        MANUAL_REFRESHING(9),
        OVERSCROLLING(16);

        private int mIntValue;

        public int getIntValue() {
            return this.mIntValue;
        }

        State(int intValue) {
            this.mIntValue = intValue;
        }

        public static State mapIntToValue(final int stateInt) {
            for (State state : values()) {
                if (stateInt == state.getIntValue()) {
                    return state;
                }
            }
            return RESET;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$a */
    public class C25851a implements InterfaceC25859i {
        public C25851a() {
        }

        @Override // com.fanzhou.refresh.PullToRefreshBase.InterfaceC25859i
        /* renamed from: a */
        public void mo105672a() {
            PullToRefreshBase.this.m105663o();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$b */
    public class RunnableC25852b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC25852b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            PullToRefreshBase.this.requestLayout();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$c */
    public class C25853c implements InterfaceC25859i {
        public C25853c() {
        }

        @Override // com.fanzhou.refresh.PullToRefreshBase.InterfaceC25859i
        /* renamed from: a */
        public void mo105672a() {
            PullToRefreshBase.this.m105648P(0, 200L, 225L, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$e */
    public interface InterfaceC25855e {
        /* renamed from: a */
        void m105673a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$f */
    public interface InterfaceC25856f<V extends View> {
        /* renamed from: a */
        void mo105674a(final PullToRefreshBase<V> refreshView, State state, Mode direction);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$g */
    public interface InterfaceC25857g<V extends View> {
        /* renamed from: a */
        void mo63574a(final PullToRefreshBase<V> refreshView);

        /* renamed from: b */
        void mo63575b(final PullToRefreshBase<V> refreshView);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$h */
    public interface InterfaceC25858h<V extends View> {
        /* renamed from: a */
        void mo48316a(final PullToRefreshBase<V> refreshView);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$i */
    public interface InterfaceC25859i {
        /* renamed from: a */
        void mo105672a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$j */
    public final class RunnableC25860j implements Runnable {
        private final long mDuration;
        private final Interpolator mInterpolator;
        private InterfaceC25859i mListener;
        private final int mScrollFromY;
        private final int mScrollToY;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private boolean mContinueRunning = true;
        private long mStartTime = -1;
        private int mCurrentY = -1;

        public void stop() {
            this.mContinueRunning = false;
            PullToRefreshBase.this.removeCallbacks(this);
        }

        public RunnableC25860j(int fromY, int toY, long duration, InterfaceC25859i listener) {
            this.mScrollFromY = fromY;
            this.mScrollToY = toY;
            this.mInterpolator = PullToRefreshBase.this.f98924q;
            this.mDuration = duration;
            this.mListener = listener;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.mStartTime == -1) {
                this.mStartTime = System.currentTimeMillis();
            } else {
                int iRound = this.mScrollFromY - Math.round((this.mScrollFromY - this.mScrollToY) * this.mInterpolator.getInterpolation(Math.max(Math.min(((System.currentTimeMillis() - this.mStartTime) * 1000) / this.mDuration, 1000L), 0L) / 1000.0f));
                this.mCurrentY = iRound;
                PullToRefreshBase.this.setHeaderScroll(iRound);
            }
            if (this.mContinueRunning && this.mScrollToY != this.mCurrentY) {
                C2814c.m2953a(PullToRefreshBase.this, this);
            } else {
                InterfaceC25859i interfaceC25859i = this.mListener;
                if (interfaceC25859i != null) {
                    interfaceC25859i.mo105672a();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public PullToRefreshBase(Context context) {
        super(context);
        this.f98913f = false;
        this.f98914g = State.RESET;
        this.f98915h = Mode.getDefault();
        this.f98919l = true;
        this.f98920m = false;
        this.f98921n = true;
        this.f98922o = true;
        this.f98923p = true;
        this.f98925r = AnimationStyle.getDefault();
        m105668u(context, null);
    }

    /* renamed from: E */
    public void mo105624E() {
        this.f98913f = false;
        this.f98923p = true;
        this.f98926s.m105717k();
        this.f98927t.m105717k();
        m105646N(0);
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final InterfaceC25872a getLoadingLayoutProxy() {
        return mo105656h(true, true);
    }

    public abstract Orientation getPullToRefreshScrollDirection();

    @Override // com.fanzhou.refresh.InterfaceC25873b
    /* renamed from: i */
    public final void mo105657i() {
        setRefreshing(true);
    }

    /* renamed from: n */
    public final void m105662n(View child, ViewGroup.LayoutParams params) {
        super.addView(child, -1, params);
    }

    /* renamed from: r */
    public abstract T mo105666r(Context context, AttributeSet attrs, int viewType);

    /* renamed from: s */
    public final void m105667s() {
        this.f98923p = false;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final void setOnRefreshListener(InterfaceC25858h<T> listener) {
        this.f98928u = listener;
        this.f98929v = null;
    }

    /* renamed from: x */
    public abstract boolean mo105632x();

    /* renamed from: y */
    public abstract boolean mo105633y();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.PullToRefreshBase$d */
    public static /* synthetic */ class C25854d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98934a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f98935b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f98936c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f98937d;

        static {
            int[] iArr = new int[AnimationStyle.values().length];
            f98937d = iArr;
            try {
                iArr[AnimationStyle.FLIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98937d[AnimationStyle.ROTATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Mode.values().length];
            f98936c = iArr2;
            try {
                iArr2[Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f98936c[Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f98936c[Mode.MANUAL_REFRESH_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f98936c[Mode.BOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[State.values().length];
            f98935b = iArr3;
            try {
                iArr3[State.RESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f98935b[State.PULL_TO_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f98935b[State.RELEASE_TO_REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f98935b[State.REFRESHING.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f98935b[State.MANUAL_REFRESHING.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f98935b[State.OVERSCROLLING.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr4 = new int[Orientation.values().length];
            f98934a = iArr4;
            try {
                iArr4[Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f98934a[Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private LinearLayout.LayoutParams getLoadingLayoutLayoutParams() {
        return C25854d.f98934a[getPullToRefreshScrollDirection().ordinal()] != 1 ? new LinearLayout.LayoutParams(-1, -2) : new LinearLayout.LayoutParams(-2, -1);
    }

    private int getMaximumPullScroll() {
        return C25854d.f98934a[getPullToRefreshScrollDirection().ordinal()] != 1 ? Math.round(getHeight() / 2.0f) : Math.round(getWidth() / 2.0f);
    }

    /* renamed from: B */
    public void mo105621B() {
        int i11 = C25854d.f98936c[this.f98916i.ordinal()];
        if (i11 == 1) {
            this.f98927t.m105714e();
        } else {
            if (i11 != 2) {
                return;
            }
            this.f98926s.m105714e();
        }
    }

    /* renamed from: C */
    public void mo105622C(final boolean doScroll) {
        if (this.f98915h.showHeaderLoadingLayout()) {
            this.f98926s.m105715g();
        }
        if (this.f98915h.showFooterLoadingLayout()) {
            this.f98927t.m105715g();
        }
        if (!doScroll) {
            m105663o();
            return;
        }
        if (!this.f98919l) {
            m105646N(0);
            return;
        }
        C25851a c25851a = new C25851a();
        int i11 = C25854d.f98936c[this.f98916i.ordinal()];
        if (i11 == 1 || i11 == 3) {
            m105649Q(getFooterSize(), c25851a);
        } else {
            m105649Q(-getHeaderSize(), c25851a);
        }
    }

    /* renamed from: D */
    public void mo105623D() {
        int i11 = C25854d.f98936c[this.f98916i.ordinal()];
        if (i11 == 1) {
            this.f98927t.m105716i();
        } else {
            if (i11 != 2) {
                return;
            }
            this.f98926s.m105716i();
        }
    }

    /* renamed from: F */
    public final void m105638F() {
        float f11;
        float f12;
        int iRound;
        int footerSize;
        if (C25854d.f98934a[getPullToRefreshScrollDirection().ordinal()] != 1) {
            f11 = this.f98912e;
            f12 = this.f98910c;
        } else {
            f11 = this.f98911d;
            f12 = this.f98909b;
        }
        int[] iArr = C25854d.f98936c;
        if (iArr[this.f98916i.ordinal()] != 1) {
            iRound = Math.round(Math.min(f11 - f12, 0.0f) / 2.0f);
            footerSize = getHeaderSize();
        } else {
            iRound = Math.round(Math.max(f11 - f12, 0.0f) / 2.0f);
            footerSize = getFooterSize();
        }
        setHeaderScroll(iRound);
        if (iRound == 0 || mo105652d()) {
            return;
        }
        float fAbs = Math.abs(iRound) / footerSize;
        if (iArr[this.f98916i.ordinal()] != 1) {
            this.f98926s.m105713c(fAbs);
        } else {
            this.f98927t.m105713c(fAbs);
        }
        State state = this.f98914g;
        State state2 = State.PULL_TO_REFRESH;
        if (state != state2 && footerSize >= Math.abs(iRound)) {
            m105645M(state2, new boolean[0]);
            return;
        }
        State state3 = this.f98914g;
        if ((state3 == state2 || state3 == State.RESET) && footerSize < Math.abs(iRound)) {
            m105645M(State.RELEASE_TO_REFRESH, new boolean[0]);
        }
    }

    /* renamed from: H */
    public final void m105640H(int width, int height) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f98918k.getLayoutParams();
        int i11 = C25854d.f98934a[getPullToRefreshScrollDirection().ordinal()];
        if (i11 == 1) {
            if (layoutParams.width != width) {
                layoutParams.width = width;
                this.f98918k.requestLayout();
                return;
            }
            return;
        }
        if (i11 == 2 && layoutParams.height != height) {
            layoutParams.height = height;
            this.f98918k.requestLayout();
        }
    }

    /* renamed from: M */
    public final void m105645M(State state, final boolean... params) {
        this.f98914g = state;
        C6335d.m22919d().mo22905d("PullToRefresh", "State: " + this.f98914g.name());
        switch (C25854d.f98935b[this.f98914g.ordinal()]) {
            case 1:
                mo105624E();
                break;
            case 2:
                mo105621B();
                break;
            case 3:
                mo105623D();
                break;
            case 4:
            case 5:
                mo105622C(params[0]);
                break;
            case 6:
                m105645M(State.MANUAL_REFRESHING, true);
                break;
        }
        InterfaceC25856f<T> interfaceC25856f = this.f98930w;
        if (interfaceC25856f != null) {
            interfaceC25856f.mo105674a(this, this.f98914g, this.f98916i);
        }
    }

    /* renamed from: O */
    public final void m105647O(int scrollValue, long duration) {
        m105648P(scrollValue, duration, 0L, null);
    }

    /* renamed from: P */
    public final void m105648P(int newScrollValue, long duration, long delayMillis, InterfaceC25859i listener) {
        PullToRefreshBase<T>.RunnableC25860j runnableC25860j = this.f98931x;
        if (runnableC25860j != null) {
            runnableC25860j.stop();
        }
        int scrollY = C25854d.f98934a[getPullToRefreshScrollDirection().ordinal()] != 1 ? getScrollY() : getScrollX();
        if (scrollY != newScrollValue) {
            if (this.f98924q == null) {
                this.f98924q = new DecelerateInterpolator();
            }
            PullToRefreshBase<T>.RunnableC25860j runnableC25860j2 = new RunnableC25860j(scrollY, newScrollValue, duration, listener);
            this.f98931x = runnableC25860j2;
            if (delayMillis > 0) {
                postDelayed(runnableC25860j2, delayMillis);
            } else {
                post(runnableC25860j2);
            }
        }
    }

    /* renamed from: R */
    public final void m105650R(int y11) {
        m105648P(y11, 200L, 0L, new C25853c());
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    /* renamed from: d */
    public final boolean mo105652d() {
        State state = this.f98914g;
        return state == State.REFRESHING || state == State.MANUAL_REFRESHING;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    /* renamed from: e */
    public final boolean mo105653e() {
        if (this.f98915h.showHeaderLoadingLayout() && mo105633y()) {
            m105650R((-getHeaderSize()) * 2);
            return true;
        }
        if (!this.f98915h.showFooterLoadingLayout() || !mo105632x()) {
            return false;
        }
        m105650R(getFooterSize() * 2);
        return true;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    /* renamed from: f */
    public final boolean mo105654f() {
        return this.f98920m;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    /* renamed from: g */
    public final boolean mo105655g() {
        return this.f98915h.permitsPullToRefresh();
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final Mode getCurrentMode() {
        return this.f98916i;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final boolean getFilterTouchEvents() {
        return this.f98921n;
    }

    public final LoadingLayout getFooterLayout() {
        return this.f98927t;
    }

    public final int getFooterSize() {
        return this.f98927t.getContentSize();
    }

    public final LoadingLayout getHeaderLayout() {
        return this.f98926s;
    }

    public final int getHeaderSize() {
        return this.f98926s.getContentSize();
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final Mode getMode() {
        return this.f98915h;
    }

    public int getPullToRefreshScrollDuration() {
        return 200;
    }

    public int getPullToRefreshScrollDurationLonger() {
        return f98898D;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final T getRefreshableView() {
        return this.f98917j;
    }

    public FrameLayout getRefreshableViewWrapper() {
        return this.f98918k;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final boolean getShowViewWhileRefreshing() {
        return this.f98919l;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final State getState() {
        return this.f98914g;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    /* renamed from: k */
    public final boolean mo105659k() {
        return this.f98922o && C25875d.m105689a(this.f98917j);
    }

    /* renamed from: l */
    public final void m105660l(Context context, T refreshableView) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.f98918k = frameLayout;
        frameLayout.addView(refreshableView, -1, -1);
        m105662n(this.f98918k, new LinearLayout.LayoutParams(-1, -1));
    }

    /* renamed from: o */
    public final void m105663o() {
        InterfaceC25858h<T> interfaceC25858h = this.f98928u;
        if (interfaceC25858h != null) {
            interfaceC25858h.mo48316a(this);
            return;
        }
        InterfaceC25857g<T> interfaceC25857g = this.f98929v;
        if (interfaceC25857g != null) {
            Mode mode = this.f98916i;
            if (mode == Mode.PULL_FROM_START) {
                interfaceC25857g.mo63574a(this);
            } else if (mode == Mode.PULL_FROM_END) {
                interfaceC25857g.mo63575b(this);
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof Bundle)) {
            super.onRestoreInstanceState(state);
            return;
        }
        Bundle bundle = (Bundle) state;
        setMode(Mode.mapIntToValue(bundle.getInt(f98901G, 0)));
        this.f98916i = Mode.mapIntToValue(bundle.getInt(f98902H, 0));
        this.f98920m = bundle.getBoolean(f98903I, false);
        this.f98919l = bundle.getBoolean(f98904J, true);
        super.onRestoreInstanceState(bundle.getParcelable(f98905K));
        State stateMapIntToValue = State.mapIntToValue(bundle.getInt(f98900F, 0));
        if (stateMapIntToValue == State.REFRESHING || stateMapIntToValue == State.MANUAL_REFRESHING) {
            m105645M(stateMapIntToValue, true);
        }
        mo105671z(bundle);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        mo105637A(bundle);
        bundle.putInt(f98900F, this.f98914g.getIntValue());
        bundle.putInt(f98901G, this.f98915h.getIntValue());
        bundle.putInt(f98902H, this.f98916i.getIntValue());
        bundle.putBoolean(f98903I, this.f98920m);
        bundle.putBoolean(f98904J, this.f98919l);
        bundle.putParcelable(f98905K, super.onSaveInstanceState());
        return bundle;
    }

    /* renamed from: p */
    public LoadingLayout m105664p(Context context, Mode mode, TypedArray attrs) {
        LoadingLayout loadingLayoutCreateLoadingLayout = this.f98925r.createLoadingLayout(context, mode, getPullToRefreshScrollDirection(), attrs);
        loadingLayoutCreateLoadingLayout.setVisibility(4);
        return loadingLayoutCreateLoadingLayout;
    }

    /* renamed from: q */
    public C25874c mo105665q(final boolean includeStart, final boolean includeEnd) {
        C25874c c25874c = new C25874c();
        if (includeStart && this.f98915h.showHeaderLoadingLayout()) {
            c25874c.m105688a(this.f98926s);
        }
        if (includeEnd && this.f98915h.showFooterLoadingLayout()) {
            c25874c.m105688a(this.f98927t);
        }
        return c25874c;
    }

    public void setDisableScrollingWhileRefreshing(boolean disableScrollingWhileRefreshing) {
        setScrollingWhileRefreshingEnabled(!disableScrollingWhileRefreshing);
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final void setFilterTouchEvents(boolean filterEvents) {
        this.f98921n = filterEvents;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final void setMode(Mode mode) {
        if (mode != this.f98915h) {
            C6335d.m22919d().mo22905d("PullToRefresh", "Setting mode to: " + mode);
            this.f98915h = mode;
            mo105625T();
        }
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public void setOnPullEventListener(InterfaceC25856f<T> listener) {
        this.f98930w = listener;
    }

    public final void setPullToRefreshEnabled(boolean enable) {
        setMode(enable ? Mode.getDefault() : Mode.DISABLED);
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final void setPullToRefreshOverScrollEnabled(boolean enabled) {
        this.f98922o = enabled;
    }

    public void setReleaseLabel(CharSequence releaseLabel) {
        m105644L(releaseLabel, Mode.BOTH);
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public void setScrollAnimationInterpolator(Interpolator interpolator) {
        this.f98924q = interpolator;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final void setScrollingWhileRefreshingEnabled(boolean allowScrollingWhileRefreshing) {
        this.f98920m = allowScrollingWhileRefreshing;
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final void setShowViewWhileRefreshing(boolean showView) {
        this.f98919l = showView;
    }

    /* renamed from: u */
    public final void m105668u(Context context, AttributeSet attributeSet) {
        if (C25854d.f98934a[getPullToRefreshScrollDirection().ordinal()] != 1) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
        setGravity(17);
        this.f98908a = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C25727R.styleable.PullToRefresh);
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_ptrMode)) {
            this.f98915h = Mode.mapIntToValue(typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.PullToRefresh_ptrMode, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_ptrAnimationStyle)) {
            this.f98925r = AnimationStyle.mapIntToValue(typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.PullToRefresh_ptrAnimationStyle, 0));
        }
        T t11 = (T) mo105666r(context, attributeSet, typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_ptrListView) ? typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.PullToRefresh_ptrListView, 0) : 0);
        this.f98917j = t11;
        m105660l(context, t11);
        this.f98926s = m105664p(context, Mode.PULL_FROM_START, typedArrayObtainStyledAttributes);
        this.f98927t = m105664p(context, Mode.PULL_FROM_END, typedArrayObtainStyledAttributes);
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_ptrRefreshableViewBackground)) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.PullToRefresh_ptrRefreshableViewBackground);
            if (drawable != null) {
                this.f98917j.setBackgroundDrawable(drawable);
            }
        } else if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_ptrAdapterViewBackground)) {
            C2813b.m2952a("ptrAdapterViewBackground", "ptrRefreshableViewBackground");
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.PullToRefresh_ptrAdapterViewBackground);
            if (drawable2 != null) {
                this.f98917j.setBackgroundDrawable(drawable2);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_ptrOverScroll)) {
            this.f98922o = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.PullToRefresh_ptrOverScroll, true);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.PullToRefresh_ptrScrollingWhileRefreshingEnabled)) {
            this.f98920m = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.PullToRefresh_ptrScrollingWhileRefreshingEnabled, false);
        }
        mo105631t(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        mo105625T();
    }

    /* renamed from: w */
    public final boolean m105670w() {
        int i11 = C25854d.f98936c[this.f98915h.ordinal()];
        if (i11 == 1) {
            return mo105632x();
        }
        if (i11 == 2) {
            return mo105633y();
        }
        if (i11 != 4) {
            return false;
        }
        return mo105632x() || mo105633y();
    }

    /* renamed from: G */
    public final void m105639G() {
        int maximumPullScroll = (int) (getMaximumPullScroll() * 1.2f);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i11 = C25854d.f98934a[getPullToRefreshScrollDirection().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                if (this.f98915h.showHeaderLoadingLayout()) {
                    this.f98926s.setHeight(maximumPullScroll);
                    paddingTop = -maximumPullScroll;
                } else {
                    paddingTop = 0;
                }
                if (this.f98915h.showFooterLoadingLayout()) {
                    this.f98927t.setHeight(maximumPullScroll);
                    paddingBottom = -maximumPullScroll;
                } else {
                    paddingBottom = 0;
                }
            }
        } else {
            if (this.f98915h.showHeaderLoadingLayout()) {
                this.f98926s.setWidth(maximumPullScroll);
                paddingLeft = -maximumPullScroll;
            } else {
                paddingLeft = 0;
            }
            if (this.f98915h.showFooterLoadingLayout()) {
                this.f98927t.setWidth(maximumPullScroll);
                paddingRight = -maximumPullScroll;
            } else {
                paddingRight = 0;
            }
        }
        C6335d.m22919d().mo22905d("PullToRefresh", String.format("Setting Padding. L: %d, T: %d, R: %d, B: %d", Integer.valueOf(paddingLeft), Integer.valueOf(paddingTop), Integer.valueOf(paddingRight), Integer.valueOf(paddingBottom)));
        setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    /* renamed from: I */
    public void m105641I(Drawable drawable, Mode mode) {
        mo105656h(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setLoadingDrawable(drawable);
    }

    /* renamed from: J */
    public void m105642J(CharSequence pullLabel, Mode mode) {
        mo105656h(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setPullLabel(pullLabel);
    }

    /* renamed from: K */
    public void m105643K(CharSequence refreshingLabel, Mode mode) {
        mo105656h(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setRefreshingLabel(refreshingLabel);
    }

    /* renamed from: L */
    public void m105644L(CharSequence releaseLabel, Mode mode) {
        mo105656h(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setReleaseLabel(releaseLabel);
    }

    /* renamed from: N */
    public final void m105646N(int scrollValue) {
        m105647O(scrollValue, getPullToRefreshScrollDuration());
    }

    /* renamed from: Q */
    public final void m105649Q(int scrollValue, InterfaceC25859i listener) {
        m105648P(scrollValue, getPullToRefreshScrollDuration(), 0L, listener);
    }

    /* renamed from: S */
    public final void m105651S(int scrollValue) {
        m105647O(scrollValue, getPullToRefreshScrollDurationLonger());
    }

    /* renamed from: T */
    public void mo105625T() {
        LinearLayout.LayoutParams loadingLayoutLayoutParams = getLoadingLayoutLayoutParams();
        if (this == this.f98926s.getParent()) {
            removeView(this.f98926s);
        }
        if (this.f98915h.showHeaderLoadingLayout()) {
            m105661m(this.f98926s, 0, loadingLayoutLayoutParams);
        }
        if (this == this.f98927t.getParent()) {
            removeView(this.f98927t);
        }
        if (this.f98915h.showFooterLoadingLayout()) {
            m105662n(this.f98927t, loadingLayoutLayoutParams);
        }
        m105639G();
        Mode mode = this.f98915h;
        if (mode == Mode.BOTH) {
            mode = Mode.PULL_FROM_START;
        }
        this.f98916i = mode;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        C6335d.m22919d().mo22905d("PullToRefresh", "addView: " + child.getClass().getSimpleName());
        View refreshableView = getRefreshableView();
        if (refreshableView instanceof ViewGroup) {
            ((ViewGroup) refreshableView).addView(child, index, params);
            return;
        }
        throw new UnsupportedOperationException("Refreshable View is not a ViewGroup so can't addView");
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    /* renamed from: h */
    public final InterfaceC25872a mo105656h(boolean includeStart, boolean includeEnd) {
        return mo105665q(includeStart, includeEnd);
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    /* renamed from: j */
    public final void mo105658j() {
        if (mo105652d()) {
            m105645M(State.RESET, new boolean[0]);
        }
    }

    /* renamed from: m */
    public final void m105661m(View child, int index, ViewGroup.LayoutParams params) {
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        float f11;
        float f12;
        if (!mo105655g()) {
            return false;
        }
        int action = event.getAction();
        if (action != 3 && action != 1) {
            if (action != 0 && this.f98913f) {
                return true;
            }
            if (action != 0) {
                if (action == 2) {
                    if (!this.f98920m && mo105652d()) {
                        return true;
                    }
                    if (m105670w()) {
                        float y11 = event.getY();
                        float x11 = event.getX();
                        if (C25854d.f98934a[getPullToRefreshScrollDirection().ordinal()] != 1) {
                            f11 = y11 - this.f98910c;
                            f12 = x11 - this.f98909b;
                        } else {
                            f11 = x11 - this.f98909b;
                            f12 = y11 - this.f98910c;
                        }
                        float fAbs = Math.abs(f11);
                        if (fAbs > this.f98908a && (!this.f98921n || fAbs > Math.abs(f12))) {
                            if (this.f98915h.showHeaderLoadingLayout() && f11 >= 1.0f && mo105633y()) {
                                this.f98910c = y11;
                                this.f98909b = x11;
                                this.f98913f = true;
                                if (this.f98915h == Mode.BOTH) {
                                    this.f98916i = Mode.PULL_FROM_START;
                                }
                            } else if (this.f98915h.showFooterLoadingLayout() && f11 <= -1.0f && mo105632x()) {
                                this.f98910c = y11;
                                this.f98909b = x11;
                                this.f98913f = true;
                                if (this.f98915h == Mode.BOTH) {
                                    this.f98916i = Mode.PULL_FROM_END;
                                }
                            }
                        }
                    }
                }
            } else if (m105670w()) {
                float y12 = event.getY();
                this.f98912e = y12;
                this.f98910c = y12;
                float x12 = event.getX();
                this.f98911d = x12;
                this.f98909b = x12;
                this.f98913f = false;
            }
            return this.f98913f;
        }
        this.f98913f = false;
        return false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        C6335d.m22919d().mo22905d("PullToRefresh", String.format("onSizeChanged. W: %d, H: %d", Integer.valueOf(w11), Integer.valueOf(h11)));
        super.onSizeChanged(w11, h11, oldw, oldh);
        m105639G();
        m105640H(w11, h11);
        post(new RunnableC25852b());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent event) {
        if (!mo105655g()) {
            return false;
        }
        if (!this.f98920m && mo105652d()) {
            return true;
        }
        if (event.getAction() == 0 && event.getEdgeFlags() != 0) {
            return false;
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else if (this.f98913f) {
                    this.f98910c = event.getY();
                    this.f98909b = event.getX();
                    m105638F();
                    return true;
                }
            } else if (this.f98913f) {
                this.f98913f = false;
                if (this.f98914g == State.RELEASE_TO_REFRESH && (this.f98928u != null || this.f98929v != null)) {
                    m105645M(State.REFRESHING, true);
                    return true;
                }
                if (mo105652d()) {
                    m105646N(0);
                    return true;
                }
                m105645M(State.RESET, new boolean[0]);
                return true;
            }
        } else if (m105670w()) {
            float y11 = event.getY();
            this.f98912e = y11;
            this.f98910c = y11;
            float x11 = event.getX();
            this.f98911d = x11;
            this.f98909b = x11;
            return true;
        }
        return false;
    }

    public final void setHeaderScroll(int value) {
        C6335d.m22919d().mo22905d("PullToRefresh", "setHeaderScroll: " + value);
        int maximumPullScroll = getMaximumPullScroll();
        int iMin = Math.min(maximumPullScroll, Math.max(-maximumPullScroll, value));
        if (this.f98923p) {
            if (iMin < 0) {
                this.f98926s.setVisibility(0);
            } else if (iMin > 0) {
                this.f98927t.setVisibility(0);
            } else {
                this.f98926s.setVisibility(4);
                this.f98927t.setVisibility(4);
            }
        }
        int i11 = C25854d.f98934a[getPullToRefreshScrollDirection().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            scrollTo(0, iMin);
            return;
        }
        scrollTo(iMin, 0);
    }

    public void setLastUpdatedLabel(CharSequence label) {
        getLoadingLayoutProxy().setLastUpdatedLabel(label);
    }

    public void setLoadingDrawable(Drawable drawable) {
        getLoadingLayoutProxy().setLoadingDrawable(drawable);
    }

    @Override // android.view.View
    public void setLongClickable(boolean longClickable) {
        getRefreshableView().setLongClickable(longClickable);
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final void setOnRefreshListener(InterfaceC25857g<T> listener) {
        this.f98929v = listener;
        this.f98928u = null;
    }

    public void setPullLabel(CharSequence pullLabel) {
        getLoadingLayoutProxy().setPullLabel(pullLabel);
    }

    @Override // com.fanzhou.refresh.InterfaceC25873b
    public final void setRefreshing(boolean doScroll) {
        if (!mo105652d()) {
            m105645M(State.MANUAL_REFRESHING, doScroll);
        }
    }

    public void setRefreshingLabel(CharSequence refreshingLabel) {
        getLoadingLayoutProxy().setRefreshingLabel(refreshingLabel);
    }

    /* renamed from: v */
    public final boolean m105669v() {
        return !mo105654f();
    }

    public PullToRefreshBase(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f98913f = false;
        this.f98914g = State.RESET;
        this.f98915h = Mode.getDefault();
        this.f98919l = true;
        this.f98920m = false;
        this.f98921n = true;
        this.f98922o = true;
        this.f98923p = true;
        this.f98925r = AnimationStyle.getDefault();
        m105668u(context, attrs);
    }

    /* renamed from: A */
    public void mo105637A(Bundle saveState) {
    }

    /* renamed from: t */
    public void mo105631t(TypedArray a11) {
    }

    /* renamed from: z */
    public void mo105671z(Bundle savedInstanceState) {
    }

    public PullToRefreshBase(Context context, Mode mode) {
        super(context);
        this.f98913f = false;
        this.f98914g = State.RESET;
        this.f98915h = Mode.getDefault();
        this.f98919l = true;
        this.f98920m = false;
        this.f98921n = true;
        this.f98922o = true;
        this.f98923p = true;
        this.f98925r = AnimationStyle.getDefault();
        this.f98915h = mode;
        m105668u(context, null);
    }

    public PullToRefreshBase(Context context, Mode mode, AnimationStyle animStyle) {
        super(context);
        this.f98913f = false;
        this.f98914g = State.RESET;
        this.f98915h = Mode.getDefault();
        this.f98919l = true;
        this.f98920m = false;
        this.f98921n = true;
        this.f98922o = true;
        this.f98923p = true;
        AnimationStyle.getDefault();
        this.f98915h = mode;
        this.f98925r = animStyle;
        m105668u(context, null);
    }
}
