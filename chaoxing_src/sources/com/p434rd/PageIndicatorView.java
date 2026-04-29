package com.p434rd;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.text.TextUtilsCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.p434rd.C29912a;
import com.p434rd.animation.type.AnimationType;
import com.p434rd.draw.data.Orientation;
import com.p434rd.draw.data.PositionSavedState;
import com.p434rd.draw.data.RtlMode;
import f00.C32938b;
import g00.C33204a;
import k00.C35237a;
import k00.C35238b;
import k00.C35239c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PageIndicatorView extends View implements ViewPager.OnPageChangeListener, C29912a.a, ViewPager.OnAdapterChangeListener, View.OnTouchListener {

    /* renamed from: f */
    public static final Handler f113366f = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public C29912a f113367a;

    /* renamed from: b */
    public DataSetObserver f113368b;

    /* renamed from: c */
    public ViewPager f113369c;

    /* renamed from: d */
    public boolean f113370d;

    /* renamed from: e */
    public Runnable f113371e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.PageIndicatorView$a */
    public class C29909a extends DataSetObserver {
        public C29909a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PageIndicatorView.this.m121013x();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.rd.PageIndicatorView$b */
    public class RunnableC29910b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC29910b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            PageIndicatorView.this.f113367a.m121036d().m134851I(true);
            PageIndicatorView.this.m121020j();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public PageIndicatorView(Context context) {
        super(context);
        this.f113371e = new RunnableC29910b();
        m121021k(null);
    }

    public void setPadding(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        this.f113367a.m121036d().m134856N(C35238b.m140242a(i11));
        invalidate();
    }

    public void setRadius(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        this.f113367a.m121036d().m134861S(C35238b.m140242a(i11));
        invalidate();
    }

    public void setStrokeWidth(float f11) {
        int iM134883m = this.f113367a.m121036d().m134883m();
        if (f11 < 0.0f) {
            f11 = 0.0f;
        } else {
            float f12 = iM134883m;
            if (f11 > f12) {
                f11 = f12;
            }
        }
        this.f113367a.m121036d().m134867Y((int) f11);
        invalidate();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.PageIndicatorView$c */
    public static /* synthetic */ class C29911c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113373a;

        static {
            int[] iArr = new int[RtlMode.values().length];
            f113373a = iArr;
            try {
                iArr[RtlMode.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113373a[RtlMode.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113373a[RtlMode.Auto.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: m */
    private boolean m121012m() {
        int i11 = C29911c.f113373a[this.f113367a.m121036d().m134884n().ordinal()];
        if (i11 != 1) {
            return i11 == 3 && TextUtilsCompat.getLayoutDirectionFromLocale(getContext().getResources().getConfiguration().locale) == 1;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m121013x() {
        ViewPager viewPager = this.f113369c;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        int count = this.f113369c.getAdapter().getCount();
        int currentItem = m121012m() ? (count - 1) - this.f113369c.getCurrentItem() : this.f113369c.getCurrentItem();
        this.f113367a.m121036d().m134865W(currentItem);
        this.f113367a.m121036d().m134866X(currentItem);
        this.f113367a.m121036d().m134854L(currentItem);
        this.f113367a.m121036d().m134847E(count);
        this.f113367a.m121034b().m85b();
        m121033y();
        requestLayout();
    }

    /* renamed from: e */
    public final int m121015e(int i11) {
        int iM134873c = this.f113367a.m121036d().m134873c() - 1;
        if (i11 < 0) {
            return 0;
        }
        return i11 > iM134873c ? iM134873c : i11;
    }

    /* renamed from: f */
    public void m121016f() {
        C33204a c33204aM121036d = this.f113367a.m121036d();
        c33204aM121036d.m134853K(false);
        c33204aM121036d.m134854L(-1);
        c33204aM121036d.m134866X(-1);
        c33204aM121036d.m134865W(-1);
        this.f113367a.m121034b().m84a();
    }

    public long getAnimationDuration() {
        return this.f113367a.m121036d().m134869a();
    }

    public int getCount() {
        return this.f113367a.m121036d().m134873c();
    }

    public int getPadding() {
        return this.f113367a.m121036d().m134878h();
    }

    public int getRadius() {
        return this.f113367a.m121036d().m134883m();
    }

    public float getScaleFactor() {
        return this.f113367a.m121036d().m134885o();
    }

    public int getSelectedColor() {
        return this.f113367a.m121036d().m134886p();
    }

    public int getSelection() {
        return this.f113367a.m121036d().m134887q();
    }

    public int getStrokeWidth() {
        return this.f113367a.m121036d().m134889s();
    }

    public int getUnselectedColor() {
        return this.f113367a.m121036d().m134890t();
    }

    /* renamed from: i */
    public final void m121019i(@Nullable ViewParent viewParent) {
        if (viewParent == null || !(viewParent instanceof ViewGroup) || ((ViewGroup) viewParent).getChildCount() <= 0) {
            return;
        }
        ViewPager viewPagerM121018h = m121018h((ViewGroup) viewParent, this.f113367a.m121036d().m134891u());
        if (viewPagerM121018h != null) {
            setViewPager(viewPagerM121018h);
        } else {
            m121019i(viewParent.getParent());
        }
    }

    /* renamed from: l */
    public final void m121022l(@Nullable AttributeSet attributeSet) {
        C29912a c29912a = new C29912a(this);
        this.f113367a = c29912a;
        c29912a.m121035c().m132886c(getContext(), attributeSet);
        C33204a c33204aM121036d = this.f113367a.m121036d();
        c33204aM121036d.m134858P(getPaddingLeft());
        c33204aM121036d.m134860R(getPaddingTop());
        c33204aM121036d.m134859Q(getPaddingRight());
        c33204aM121036d.m134857O(getPaddingBottom());
        this.f113370d = c33204aM121036d.m134843A();
    }

    /* renamed from: o */
    public final void m121024o(int i11, float f11) {
        C33204a c33204aM121036d = this.f113367a.m121036d();
        AnimationType animationTypeM134871b = c33204aM121036d.m134871b();
        boolean zM134843A = c33204aM121036d.m134843A();
        if (m121023n() && zM134843A && animationTypeM134871b != AnimationType.NONE) {
            Pair<Integer, Float> pairM140238e = C35237a.m140238e(c33204aM121036d, i11, f11, m121012m());
            m121028s(((Integer) pairM140238e.first).intValue(), ((Float) pairM140238e.second).floatValue());
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
    public void onAdapterChanged(@NonNull ViewPager viewPager, @Nullable PagerAdapter pagerAdapter, @Nullable PagerAdapter pagerAdapter2) {
        DataSetObserver dataSetObserver;
        if (this.f113367a.m121036d().m134894x()) {
            if (pagerAdapter != null && (dataSetObserver = this.f113368b) != null) {
                pagerAdapter.unregisterDataSetObserver(dataSetObserver);
                this.f113368b = null;
            }
            m121026q();
        }
        m121013x();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f113367a.m121035c().m132884a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        Pair<Integer, Integer> pairM132887d = this.f113367a.m121035c().m132887d(i11, i12);
        setMeasuredDimension(((Integer) pairM132887d.first).intValue(), ((Integer) pairM132887d.second).intValue());
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
        if (i11 == 0) {
            this.f113367a.m121036d().m134853K(this.f113370d);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof PositionSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C33204a c33204aM121036d = this.f113367a.m121036d();
        PositionSavedState positionSavedState = (PositionSavedState) parcelable;
        c33204aM121036d.m134865W(positionSavedState.getSelectedPosition());
        c33204aM121036d.m134866X(positionSavedState.getSelectingPosition());
        c33204aM121036d.m134854L(positionSavedState.getLastSelectedPosition());
        super.onRestoreInstanceState(positionSavedState.getSuperState());
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C33204a c33204aM121036d = this.f113367a.m121036d();
        PositionSavedState positionSavedState = new PositionSavedState(super.onSaveInstanceState());
        positionSavedState.setSelectedPosition(c33204aM121036d.m134887q());
        positionSavedState.setSelectingPosition(c33204aM121036d.m134888r());
        positionSavedState.setLastSelectedPosition(c33204aM121036d.m134876f());
        return positionSavedState;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f113367a.m121036d().m134895y()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            m121031v();
        } else if (action == 1) {
            m121030u();
        }
        return false;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f113367a.m121035c().m132889f(motionEvent);
        return true;
    }

    /* renamed from: p */
    public final void m121025p(int i11) {
        C33204a c33204aM121036d = this.f113367a.m121036d();
        boolean zM121023n = m121023n();
        int iM134873c = c33204aM121036d.m134873c();
        if (zM121023n) {
            if (m121012m()) {
                i11 = (iM134873c - 1) - i11;
            }
            setSelection(i11);
        }
    }

    /* renamed from: q */
    public final void m121026q() {
        ViewPager viewPager;
        if (this.f113368b != null || (viewPager = this.f113369c) == null || viewPager.getAdapter() == null) {
            return;
        }
        this.f113368b = new C29909a();
        try {
            this.f113369c.getAdapter().registerDataSetObserver(this.f113368b);
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: r */
    public void m121027r() {
        ViewPager viewPager = this.f113369c;
        if (viewPager != null) {
            viewPager.removeOnPageChangeListener(this);
            this.f113369c.removeOnAdapterChangeListener(this);
            this.f113369c = null;
        }
    }

    /* renamed from: s */
    public void m121028s(int i11, float f11) {
        C33204a c33204aM121036d = this.f113367a.m121036d();
        if (c33204aM121036d.m134843A()) {
            int iM134873c = c33204aM121036d.m134873c();
            if (iM134873c <= 0 || i11 < 0) {
                i11 = 0;
            } else {
                int i12 = iM134873c - 1;
                if (i11 > i12) {
                    i11 = i12;
                }
            }
            if (f11 < 0.0f) {
                f11 = 0.0f;
            } else if (f11 > 1.0f) {
                f11 = 1.0f;
            }
            if (f11 == 1.0f) {
                c33204aM121036d.m134854L(c33204aM121036d.m134887q());
                c33204aM121036d.m134865W(i11);
            }
            c33204aM121036d.m134866X(i11);
            this.f113367a.m121034b().m86c(f11);
        }
    }

    public void setAnimationDuration(long j11) {
        this.f113367a.m121036d().m134844B(j11);
    }

    public void setAnimationType(@Nullable AnimationType animationType) {
        this.f113367a.mo3084a(null);
        if (animationType != null) {
            this.f113367a.m121036d().m134845C(animationType);
        } else {
            this.f113367a.m121036d().m134845C(AnimationType.NONE);
        }
        invalidate();
    }

    public void setAutoVisibility(boolean z11) {
        if (!z11) {
            setVisibility(0);
        }
        this.f113367a.m121036d().m134846D(z11);
        m121033y();
    }

    public void setClickListener(@Nullable C32938b.b bVar) {
        this.f113367a.m121035c().m132888e(bVar);
    }

    public void setCount(int i11) {
        if (i11 < 0 || this.f113367a.m121036d().m134873c() == i11) {
            return;
        }
        this.f113367a.m121036d().m134847E(i11);
        m121033y();
        requestLayout();
    }

    public void setDynamicCount(boolean z11) {
        this.f113367a.m121036d().m134848F(z11);
        if (z11) {
            m121026q();
        } else {
            m121032w();
        }
    }

    public void setFadeOnIdle(boolean z11) {
        this.f113367a.m121036d().m134849G(z11);
        if (z11) {
            m121030u();
        } else {
            m121031v();
        }
    }

    public void setIdleDuration(long j11) {
        this.f113367a.m121036d().m134852J(j11);
        if (this.f113367a.m121036d().m134895y()) {
            m121030u();
        } else {
            m121031v();
        }
    }

    public void setInteractiveAnimation(boolean z11) {
        this.f113367a.m121036d().m134853K(z11);
        this.f113370d = z11;
    }

    public void setOrientation(@Nullable Orientation orientation) {
        if (orientation != null) {
            this.f113367a.m121036d().m134855M(orientation);
            requestLayout();
        }
    }

    public void setRtlMode(@Nullable RtlMode rtlMode) {
        C33204a c33204aM121036d = this.f113367a.m121036d();
        if (rtlMode == null) {
            c33204aM121036d.m134862T(RtlMode.Off);
        } else {
            c33204aM121036d.m134862T(rtlMode);
        }
        if (this.f113369c == null) {
            return;
        }
        int iM134887q = c33204aM121036d.m134887q();
        if (m121012m()) {
            iM134887q = (c33204aM121036d.m134873c() - 1) - iM134887q;
        } else {
            ViewPager viewPager = this.f113369c;
            if (viewPager != null) {
                iM134887q = viewPager.getCurrentItem();
            }
        }
        c33204aM121036d.m134854L(iM134887q);
        c33204aM121036d.m134866X(iM134887q);
        c33204aM121036d.m134865W(iM134887q);
        invalidate();
    }

    public void setScaleFactor(float f11) {
        if (f11 > 1.0f) {
            f11 = 1.0f;
        } else if (f11 < 0.3f) {
            f11 = 0.3f;
        }
        this.f113367a.m121036d().m134863U(f11);
    }

    public void setSelected(int i11) {
        C33204a c33204aM121036d = this.f113367a.m121036d();
        AnimationType animationTypeM134871b = c33204aM121036d.m134871b();
        c33204aM121036d.m134845C(AnimationType.NONE);
        setSelection(i11);
        c33204aM121036d.m134845C(animationTypeM134871b);
    }

    public void setSelectedColor(int i11) {
        this.f113367a.m121036d().m134864V(i11);
        invalidate();
    }

    public void setSelection(int i11) {
        C33204a c33204aM121036d = this.f113367a.m121036d();
        int iM121015e = m121015e(i11);
        if (iM121015e == c33204aM121036d.m134887q() || iM121015e == c33204aM121036d.m134888r()) {
            return;
        }
        c33204aM121036d.m134853K(false);
        c33204aM121036d.m134854L(c33204aM121036d.m134887q());
        c33204aM121036d.m134866X(iM121015e);
        c33204aM121036d.m134865W(iM121015e);
        this.f113367a.m121034b().m84a();
    }

    public void setUnselectedColor(int i11) {
        this.f113367a.m121036d().m134868Z(i11);
        invalidate();
    }

    /* renamed from: u */
    public final void m121030u() {
        Handler handler = f113366f;
        handler.removeCallbacks(this.f113371e);
        handler.postDelayed(this.f113371e, this.f113367a.m121036d().m134875e());
    }

    /* renamed from: v */
    public final void m121031v() {
        f113366f.removeCallbacks(this.f113371e);
        m121017g();
    }

    /* renamed from: w */
    public final void m121032w() {
        ViewPager viewPager;
        if (this.f113368b == null || (viewPager = this.f113369c) == null || viewPager.getAdapter() == null) {
            return;
        }
        try {
            this.f113369c.getAdapter().unregisterDataSetObserver(this.f113368b);
            this.f113368b = null;
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y */
    public final void m121033y() {
        if (this.f113367a.m121036d().m134893w()) {
            int iM134873c = this.f113367a.m121036d().m134873c();
            int visibility = getVisibility();
            if (visibility != 0 && iM134873c > 1) {
                setVisibility(0);
            } else {
                if (visibility == 4 || iM134873c > 1) {
                    return;
                }
                setVisibility(4);
            }
        }
    }

    @Override // com.p434rd.C29912a.a
    /* renamed from: a */
    public void mo121014a() {
        invalidate();
    }

    /* renamed from: g */
    public final void m121017g() {
        animate().cancel();
        animate().alpha(1.0f).setDuration(250L);
    }

    @Nullable
    /* renamed from: h */
    public final ViewPager m121018h(@NonNull ViewGroup viewGroup, int i11) {
        View viewFindViewById;
        if (viewGroup.getChildCount() <= 0 || (viewFindViewById = viewGroup.findViewById(i11)) == null || !(viewFindViewById instanceof ViewPager)) {
            return null;
        }
        return (ViewPager) viewFindViewById;
    }

    /* renamed from: j */
    public final void m121020j() {
        animate().cancel();
        animate().alpha(0.0f).setDuration(250L);
    }

    /* renamed from: k */
    public final void m121021k(@Nullable AttributeSet attributeSet) {
        m121029t();
        m121022l(attributeSet);
        if (this.f113367a.m121036d().m134895y()) {
            m121030u();
        }
    }

    /* renamed from: n */
    public final boolean m121023n() {
        if (getMeasuredHeight() == 0 && getMeasuredWidth() == 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m121019i(getParent());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        m121032w();
        super.onDetachedFromWindow();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
        m121024o(i11, f11);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        m121025p(i11);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setViewPager(@Nullable ViewPager viewPager) {
        m121027r();
        if (viewPager == null) {
            return;
        }
        this.f113369c = viewPager;
        viewPager.addOnPageChangeListener(this);
        this.f113369c.addOnAdapterChangeListener(this);
        this.f113369c.setOnTouchListener(this);
        this.f113367a.m121036d().m134870a0(this.f113369c.getId());
        setDynamicCount(this.f113367a.m121036d().m134894x());
        m121013x();
    }

    /* renamed from: t */
    public final void m121029t() {
        if (getId() == -1) {
            setId(C35239c.m140245b());
        }
    }

    public PageIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f113371e = new RunnableC29910b();
        m121021k(attributeSet);
    }

    public void setPadding(float f11) {
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        this.f113367a.m121036d().m134856N((int) f11);
        invalidate();
    }

    public void setRadius(float f11) {
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        this.f113367a.m121036d().m134861S((int) f11);
        invalidate();
    }

    public void setStrokeWidth(int i11) {
        int iM140242a = C35238b.m140242a(i11);
        int iM134883m = this.f113367a.m121036d().m134883m();
        if (iM140242a < 0) {
            iM140242a = 0;
        } else if (iM140242a > iM134883m) {
            iM140242a = iM134883m;
        }
        this.f113367a.m121036d().m134867Y(iM140242a);
        invalidate();
    }

    public PageIndicatorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f113371e = new RunnableC29910b();
        m121021k(attributeSet);
    }

    @TargetApi(21)
    public PageIndicatorView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f113371e = new RunnableC29910b();
        m121021k(attributeSet);
    }
}
