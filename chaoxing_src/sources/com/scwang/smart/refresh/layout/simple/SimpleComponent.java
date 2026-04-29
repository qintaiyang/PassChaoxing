package com.scwang.smart.refresh.layout.simple;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import e20.InterfaceC32697a;
import e20.InterfaceC32699c;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class SimpleComponent extends RelativeLayout implements InterfaceC32697a {

    /* renamed from: a */
    public View f114530a;

    /* renamed from: b */
    public C32953b f114531b;

    /* renamed from: c */
    public InterfaceC32697a f114532c;

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleComponent(@NonNull View view) {
        this(view, view instanceof InterfaceC32697a ? (InterfaceC32697a) view : null);
    }

    /* renamed from: f */
    public boolean mo121741f(int i11, float f11, boolean z11) {
        return false;
    }

    public SimpleComponent(@NonNull View view, @Nullable InterfaceC32697a interfaceC32697a) {
        super(view.getContext(), null, 0);
        this.f114530a = view;
        this.f114532c = interfaceC32697a;
        if ((this instanceof InterfaceC32699c) && (interfaceC32697a instanceof InterfaceC32700d) && interfaceC32697a.getSpinnerStyle() == C32953b.f126976h) {
            interfaceC32697a.getView().setScaleY(-1.0f);
            return;
        }
        if (this instanceof InterfaceC32700d) {
            InterfaceC32697a interfaceC32697a2 = this.f114532c;
            if ((interfaceC32697a2 instanceof InterfaceC32699c) && interfaceC32697a2.getSpinnerStyle() == C32953b.f126976h) {
                interfaceC32697a.getView().setScaleY(-1.0f);
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: a */
    public boolean mo121671a(boolean z11) {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        return (interfaceC32697a instanceof InterfaceC32699c) && ((InterfaceC32699c) interfaceC32697a).mo121671a(z11);
    }

    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        if (interfaceC32697a == null || interfaceC32697a == this) {
            return;
        }
        interfaceC32697a.mo121649c(interfaceC32703g, i11, i12);
    }

    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        if (interfaceC32697a != null && interfaceC32697a != this) {
            interfaceC32697a.mo121650d(interfaceC32702f, i11, i12);
            return;
        }
        View view = this.f114530a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.C30132m) {
                interfaceC32702f.mo121913n(this, ((SmartRefreshLayout.C30132m) layoutParams).f114526a);
            }
        }
    }

    /* renamed from: e */
    public void mo121681e(float f11, int i11, int i12) {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        if (interfaceC32697a == null || interfaceC32697a == this) {
            return;
        }
        interfaceC32697a.mo121681e(f11, i11, i12);
    }

    /* renamed from: g */
    public boolean mo121682g() {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        return (interfaceC32697a == null || interfaceC32697a == this || !interfaceC32697a.mo121682g()) ? false : true;
    }

    @Override // e20.InterfaceC32697a
    @NonNull
    public C32953b getSpinnerStyle() {
        int i11;
        C32953b c32953b = this.f114531b;
        if (c32953b != null) {
            return c32953b;
        }
        InterfaceC32697a interfaceC32697a = this.f114532c;
        if (interfaceC32697a != null && interfaceC32697a != this) {
            return interfaceC32697a.getSpinnerStyle();
        }
        View view = this.f114530a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.C30132m) {
                C32953b c32953b2 = ((SmartRefreshLayout.C30132m) layoutParams).f114527b;
                this.f114531b = c32953b2;
                if (c32953b2 != null) {
                    return c32953b2;
                }
            }
            if (layoutParams != null && ((i11 = layoutParams.height) == 0 || i11 == -1)) {
                for (C32953b c32953b3 : C32953b.f126977i) {
                    if (c32953b3.f126980c) {
                        this.f114531b = c32953b3;
                        return c32953b3;
                    }
                }
            }
        }
        C32953b c32953b4 = C32953b.f126972d;
        this.f114531b = c32953b4;
        return c32953b4;
    }

    @Override // e20.InterfaceC32697a
    @NonNull
    public View getView() {
        View view = this.f114530a;
        return view == null ? this : view;
    }

    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        if (interfaceC32697a == null || interfaceC32697a == this) {
            return;
        }
        if ((this instanceof InterfaceC32699c) && (interfaceC32697a instanceof InterfaceC32700d)) {
            if (refreshState.isFooter) {
                refreshState = refreshState.toHeader();
            }
            if (refreshState2.isFooter) {
                refreshState2 = refreshState2.toHeader();
            }
        } else if ((this instanceof InterfaceC32700d) && (interfaceC32697a instanceof InterfaceC32699c)) {
            if (refreshState.isHeader) {
                refreshState = refreshState.toFooter();
            }
            if (refreshState2.isHeader) {
                refreshState2 = refreshState2.toFooter();
            }
        }
        InterfaceC32697a interfaceC32697a2 = this.f114532c;
        if (interfaceC32697a2 != null) {
            interfaceC32697a2.mo121672h(interfaceC32703g, refreshState, refreshState2);
        }
    }

    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        if (interfaceC32697a == null || interfaceC32697a == this) {
            return 0;
        }
        return interfaceC32697a.mo121651i(interfaceC32703g, z11);
    }

    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        if (interfaceC32697a == null || interfaceC32697a == this) {
            return;
        }
        interfaceC32697a.mo121674j(z11, f11, i11, i12, i13);
    }

    /* renamed from: k */
    public void mo121652k(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        if (interfaceC32697a == null || interfaceC32697a == this) {
            return;
        }
        interfaceC32697a.mo121652k(interfaceC32703g, i11, i12);
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        InterfaceC32697a interfaceC32697a = this.f114532c;
        if (interfaceC32697a == null || interfaceC32697a == this) {
            return;
        }
        interfaceC32697a.setPrimaryColors(iArr);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if ((obj instanceof InterfaceC32697a) && getView() == ((InterfaceC32697a) obj).getView()) {
            return true;
        }
        return false;
    }

    public SimpleComponent(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
