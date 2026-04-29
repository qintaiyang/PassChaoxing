package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingParent2;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32697a;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import z10.InterfaceC41827a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TwoLevelHeader extends SimpleComponent implements InterfaceC32700d, NestedScrollingParent2 {

    /* renamed from: d */
    public int f114256d;

    /* renamed from: e */
    public float f114257e;

    /* renamed from: f */
    public float f114258f;

    /* renamed from: g */
    public float f114259g;

    /* renamed from: h */
    public float f114260h;

    /* renamed from: i */
    public float f114261i;

    /* renamed from: j */
    public int f114262j;

    /* renamed from: k */
    public int f114263k;

    /* renamed from: l */
    public boolean f114264l;

    /* renamed from: m */
    public boolean f114265m;

    /* renamed from: n */
    public boolean f114266n;

    /* renamed from: o */
    public InterfaceC32702f f114267o;

    /* renamed from: p */
    public InterfaceC32697a f114268p;

    /* renamed from: q */
    public InterfaceC41827a f114269q;

    /* renamed from: r */
    public int f114270r;

    public TwoLevelHeader(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f11, float f12, boolean z11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f11, float f12) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i11, int i12, @NonNull int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i11, int i12, int i13, int i14) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i11) {
        this.f114270r = i11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i11) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
    }

    /* renamed from: v */
    public TwoLevelHeader m121780v(InterfaceC32700d interfaceC32700d) {
        return m121781w(interfaceC32700d, 0, 0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.TwoLevelHeader$a */
    public static /* synthetic */ class C30105a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114271a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f114271a = iArr;
            try {
                iArr[RefreshState.TwoLevelReleased.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114271a[RefreshState.TwoLevel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114271a[RefreshState.TwoLevelFinish.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114271a[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TwoLevelHeader(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f114257e = 0.0f;
        this.f114258f = 2.5f;
        this.f114259g = 1.9f;
        this.f114260h = 1.0f;
        this.f114261i = 0.16666667f;
        this.f114263k = 1000;
        this.f114264l = true;
        this.f114265m = true;
        this.f114266n = true;
        this.f114270r = 0;
        this.f114531b = C32953b.f126974f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.TwoLevelHeader);
        this.f114258f = typedArrayObtainStyledAttributes.getFloat(C30134R.styleable.TwoLevelHeader_srlMaxRate, this.f114258f);
        this.f114259g = typedArrayObtainStyledAttributes.getFloat(C30134R.styleable.TwoLevelHeader_srlFloorRate, this.f114259g);
        this.f114260h = typedArrayObtainStyledAttributes.getFloat(C30134R.styleable.TwoLevelHeader_srlRefreshRate, this.f114260h);
        this.f114263k = typedArrayObtainStyledAttributes.getInt(C30134R.styleable.TwoLevelHeader_srlFloorDuration, this.f114263k);
        this.f114264l = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.TwoLevelHeader_srlEnableRefresh, this.f114264l);
        this.f114265m = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.TwoLevelHeader_srlEnableTwoLevel, this.f114265m);
        this.f114261i = typedArrayObtainStyledAttributes.getFloat(C30134R.styleable.TwoLevelHeader_srlBottomPullUpToCloseRate, this.f114261i);
        this.f114266n = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.TwoLevelHeader_srlEnablePullToCloseTwoLevel, this.f114266n);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public TwoLevelHeader m121769b() {
        InterfaceC32702f interfaceC32702f = this.f114267o;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121906g();
        }
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        InterfaceC32697a interfaceC32697a = this.f114268p;
        if (interfaceC32697a == null) {
            return;
        }
        if (((i12 + i11) * 1.0f) / i11 != this.f114258f && this.f114262j == 0) {
            this.f114262j = i11;
            this.f114268p = null;
            interfaceC32702f.mo121902c().mo121839L(this.f114258f);
            this.f114268p = interfaceC32697a;
        }
        if (this.f114267o == null && interfaceC32697a.getSpinnerStyle() == C32953b.f126972d && !isInEditMode()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) interfaceC32697a.getView().getLayoutParams();
            marginLayoutParams.topMargin -= i11;
            interfaceC32697a.getView().setLayoutParams(marginLayoutParams);
        }
        this.f114262j = i11;
        this.f114267o = interfaceC32702f;
        interfaceC32702f.mo121908i(this.f114263k);
        interfaceC32702f.mo121905f(this.f114261i);
        interfaceC32702f.mo121903d(this, !this.f114266n);
        interfaceC32697a.mo121650d(interfaceC32702f, i11, i12);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent
    public boolean equals(Object obj) {
        InterfaceC32697a interfaceC32697a = this.f114268p;
        return (interfaceC32697a != null && interfaceC32697a.equals(obj)) || super.equals(obj);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f114270r;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        InterfaceC32697a interfaceC32697a = this.f114268p;
        if (interfaceC32697a != null) {
            if (refreshState2 == RefreshState.ReleaseToRefresh && !this.f114264l) {
                refreshState2 = RefreshState.PullDownToRefresh;
            }
            interfaceC32697a.mo121672h(interfaceC32703g, refreshState, refreshState2);
            int i11 = C30105a.f114271a[refreshState2.ordinal()];
            boolean z11 = true;
            if (i11 != 1) {
                if (i11 == 3) {
                    if (interfaceC32697a.getView() != this) {
                        interfaceC32697a.getView().animate().alpha(1.0f).setDuration(this.f114263k / 2);
                        return;
                    }
                    return;
                } else {
                    if (i11 == 4 && interfaceC32697a.getView().getAlpha() == 0.0f && interfaceC32697a.getView() != this) {
                        interfaceC32697a.getView().setAlpha(1.0f);
                        return;
                    }
                    return;
                }
            }
            if (interfaceC32697a.getView() != this) {
                interfaceC32697a.getView().animate().alpha(0.0f).setDuration(this.f114263k / 2);
            }
            InterfaceC32702f interfaceC32702f = this.f114267o;
            if (interfaceC32702f != null) {
                InterfaceC41827a interfaceC41827a = this.f114269q;
                if (interfaceC41827a != null && !interfaceC41827a.m169136a(interfaceC32703g)) {
                    z11 = false;
                }
                interfaceC32702f.mo121909j(z11);
            }
        }
    }

    /* renamed from: l */
    public void m121770l(int i11) {
        InterfaceC32697a interfaceC32697a = this.f114268p;
        if (this.f114256d == i11 || interfaceC32697a == null) {
            return;
        }
        this.f114256d = i11;
        C32953b spinnerStyle = interfaceC32697a.getSpinnerStyle();
        if (spinnerStyle == C32953b.f126972d) {
            interfaceC32697a.getView().setTranslationY(i11);
        } else if (spinnerStyle.f126980c) {
            View view = interfaceC32697a.getView();
            view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + Math.max(0, i11));
        }
    }

    /* renamed from: m */
    public TwoLevelHeader m121771m(boolean z11) {
        InterfaceC32702f interfaceC32702f = this.f114267o;
        if (interfaceC32702f != null) {
            InterfaceC41827a interfaceC41827a = this.f114269q;
            interfaceC32702f.mo121909j(!z11 || interfaceC41827a == null || interfaceC41827a.m169136a(interfaceC32702f.mo121902c()));
        }
        return this;
    }

    /* renamed from: n */
    public TwoLevelHeader m121772n(float f11) {
        this.f114261i = f11;
        return this;
    }

    /* renamed from: o */
    public TwoLevelHeader m121773o(boolean z11) {
        InterfaceC32702f interfaceC32702f = this.f114267o;
        this.f114266n = z11;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121903d(this, !z11);
        }
        return this;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        InterfaceC32697a interfaceC32697a = this.f114268p;
        if (interfaceC32697a == null) {
            super.onMeasure(i11, i12);
        } else {
            if (View.MeasureSpec.getMode(i12) != Integer.MIN_VALUE) {
                super.onMeasure(i11, i12);
                return;
            }
            interfaceC32697a.getView().measure(i11, i12);
            super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i11), interfaceC32697a.getView().getMeasuredHeight());
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NonNull View view, int i11, int i12, @NonNull int[] iArr, int i13) {
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NonNull View view, int i11, int i12, int i13, int i14, int i15) {
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i11, int i12) {
        this.f114270r = i11;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i11, int i12) {
        return true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(@NonNull View view, int i11) {
    }

    /* renamed from: p */
    public TwoLevelHeader m121774p(boolean z11) {
        this.f114264l = z11;
        return this;
    }

    /* renamed from: q */
    public TwoLevelHeader m121775q(boolean z11) {
        this.f114265m = z11;
        return this;
    }

    /* renamed from: r */
    public TwoLevelHeader m121776r(int i11) {
        this.f114263k = i11;
        return this;
    }

    /* renamed from: s */
    public TwoLevelHeader m121777s(float f11) {
        this.f114259g = f11;
        return this;
    }

    /* renamed from: t */
    public TwoLevelHeader m121778t(float f11) {
        if (this.f114258f != f11) {
            this.f114258f = f11;
            InterfaceC32702f interfaceC32702f = this.f114267o;
            if (interfaceC32702f != null) {
                this.f114262j = 0;
                interfaceC32702f.mo121902c().mo121839L(this.f114258f);
            }
        }
        return this;
    }

    /* renamed from: u */
    public TwoLevelHeader m121779u(InterfaceC41827a interfaceC41827a) {
        this.f114269q = interfaceC41827a;
        return this;
    }

    /* renamed from: w */
    public TwoLevelHeader m121781w(InterfaceC32700d interfaceC32700d, int i11, int i12) {
        if (interfaceC32700d != null) {
            if (i11 == 0) {
                i11 = -1;
            }
            if (i12 == 0) {
                i12 = -2;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i11, i12);
            ViewGroup.LayoutParams layoutParams2 = interfaceC32700d.getView().getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            }
            InterfaceC32697a interfaceC32697a = this.f114268p;
            if (interfaceC32697a != null) {
                removeView(interfaceC32697a.getView());
            }
            if (interfaceC32700d.getSpinnerStyle() == C32953b.f126974f) {
                addView(interfaceC32700d.getView(), 0, layoutParams);
            } else {
                addView(interfaceC32700d.getView(), getChildCount(), layoutParams);
            }
            this.f114268p = interfaceC32700d;
            this.f114532c = interfaceC32700d;
        }
        return this;
    }

    /* renamed from: x */
    public TwoLevelHeader m121782x(float f11) {
        this.f114260h = f11;
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        m121770l(i11);
        InterfaceC32697a interfaceC32697a = this.f114268p;
        InterfaceC32702f interfaceC32702f = this.f114267o;
        if (interfaceC32697a != null) {
            interfaceC32697a.mo121674j(z11, f11, i11, i12, i13);
        }
        if (z11) {
            if (interfaceC32702f != null) {
                float f12 = this.f114257e;
                float f13 = this.f114259g;
                if (f12 < f13 && f11 >= f13 && this.f114265m) {
                    interfaceC32702f.mo121914o(RefreshState.ReleaseToTwoLevel);
                } else if (f12 >= f13 && f11 < this.f114260h) {
                    interfaceC32702f.mo121914o(RefreshState.PullDownToRefresh);
                } else if (f12 >= f13 && f11 < f13 && this.f114264l) {
                    interfaceC32702f.mo121914o(RefreshState.ReleaseToRefresh);
                } else if (!this.f114264l && interfaceC32702f.mo121902c().getState() != RefreshState.ReleaseToTwoLevel) {
                    interfaceC32702f.mo121914o(RefreshState.PullDownToRefresh);
                }
            }
            this.f114257e = f11;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f114531b = C32953b.f126976h;
        if (this.f114268p == null) {
            m121780v(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f114531b = C32953b.f126974f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt instanceof InterfaceC32700d) {
                this.f114268p = (InterfaceC32700d) childAt;
                this.f114532c = (InterfaceC32697a) childAt;
                bringChildToFront(childAt);
                break;
            }
            i11++;
        }
        if (this.f114268p == null) {
            m121780v(new ClassicsHeader(getContext()));
        }
    }
}
