package com.scwang.smart.refresh.header.fungame;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import e20.InterfaceC32698b;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"RestrictedApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class FunGameBase extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: d */
    public int f114325d;

    /* renamed from: e */
    public int f114326e;

    /* renamed from: f */
    public int f114327f;

    /* renamed from: g */
    public float f114328g;

    /* renamed from: h */
    public boolean f114329h;

    /* renamed from: i */
    public boolean f114330i;

    /* renamed from: j */
    public boolean f114331j;

    /* renamed from: k */
    public RefreshState f114332k;

    /* renamed from: l */
    public InterfaceC32702f f114333l;

    /* renamed from: m */
    public InterfaceC32698b f114334m;

    /* renamed from: b */
    public abstract void mo121788b(float f11, int i11, int i12, int i13);

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: k */
    public void mo121652k(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        this.f114329h = false;
        setTranslationY(0.0f);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        this.f114333l = interfaceC32702f;
        this.f114326e = i11;
        if (isInEditMode()) {
            return;
        }
        setTranslationY(this.f114325d - this.f114326e);
        interfaceC32702f.mo121903d(this, true);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        this.f114332k = refreshState2;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        this.f114330i = z11;
        if (!this.f114329h) {
            this.f114329h = true;
            if (this.f114331j) {
                if (this.f114328g != -1.0f) {
                    return Integer.MAX_VALUE;
                }
                m121789l();
                mo121651i(interfaceC32703g, z11);
                return 0;
            }
        }
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        if (this.f114331j) {
            mo121788b(f11, i11, i12, i13);
        } else {
            this.f114325d = i11;
            setTranslationY(i11 - this.f114326e);
        }
    }

    /* renamed from: l */
    public void m121789l() {
        if (!this.f114329h) {
            this.f114333l.mo121910k(0, true);
            return;
        }
        this.f114331j = false;
        if (this.f114328g != -1.0f) {
            mo121651i(this.f114333l.mo121902c(), this.f114330i);
            this.f114333l.mo121914o(RefreshState.RefreshFinish);
            this.f114333l.mo121900a(0);
        } else {
            this.f114333l.mo121910k(this.f114326e, true);
        }
        View view = this.f114334m.getView();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin -= this.f114326e;
        view.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: m */
    public void m121790m() {
        if (this.f114331j) {
            return;
        }
        this.f114331j = true;
        InterfaceC32698b interfaceC32698bMo121911l = this.f114333l.mo121911l();
        this.f114334m = interfaceC32698bMo121911l;
        View view = interfaceC32698bMo121911l.getView();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin += this.f114326e;
        view.setLayoutParams(marginLayoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f114332k == RefreshState.Refreshing || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        RefreshState refreshState = this.f114332k;
        if (refreshState != RefreshState.Refreshing && refreshState != RefreshState.RefreshFinish) {
            return super.onTouchEvent(motionEvent);
        }
        if (!this.f114331j) {
            m121790m();
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f114328g = motionEvent.getRawY();
            this.f114333l.mo121910k(0, true);
        } else if (action == 1) {
            m121789l();
            this.f114328g = -1.0f;
            if (this.f114329h) {
                this.f114333l.mo121910k(this.f114326e, true);
            }
        } else if (action == 2) {
            float rawY = motionEvent.getRawY() - this.f114328g;
            if (rawY >= 0.0f) {
                double dMax = Math.max(0.0d, rawY * 0.5d);
                this.f114333l.mo121910k(Math.max(1, (int) Math.min(this.f114326e * 2 * (1.0d - Math.pow(100.0d, (-dMax) / ((this.f114327f * 2) / 3.0f))), dMax)), false);
            } else {
                this.f114333l.mo121910k(1, false);
            }
        } else if (action == 3) {
        }
        return true;
    }

    public FunGameBase(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setMinimumHeight(InterpolatorC35245b.m140257c(100.0f));
        this.f114327f = getResources().getDisplayMetrics().heightPixels;
        this.f114531b = C32953b.f126976h;
    }
}
