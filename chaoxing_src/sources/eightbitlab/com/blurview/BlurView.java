package eightbitlab.com.blurview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.eightbitlab.blurview.C25724R;
import r30.C39408j;
import r30.C39410l;
import r30.C39423y;
import r30.C39424z;
import r30.InterfaceC39398a;
import r30.InterfaceC39400b;
import r30.InterfaceC39407i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BlurView extends FrameLayout {

    /* renamed from: d */
    public static final String f126491d = "BlurView";

    /* renamed from: a */
    public InterfaceC39400b f126492a;

    /* renamed from: b */
    @ColorInt
    public int f126493b;

    /* renamed from: c */
    public boolean f126494c;

    public BlurView(Context context) {
        super(context);
        this.f126492a = new C39408j();
        this.f126494c = true;
        m133493a(null, 0);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        if (this.f126492a.draw(canvas)) {
            super.draw(canvas);
        }
    }

    /* renamed from: h */
    public InterfaceC39407i m133500h(boolean z11) {
        this.f126494c = z11;
        return this.f126492a.mo160202e(z11);
    }

    /* renamed from: i */
    public InterfaceC39407i m133501i(boolean z11) {
        return this.f126492a.mo160199a(z11);
    }

    /* renamed from: j */
    public InterfaceC39407i m133502j(float f11) {
        return this.f126492a.mo160200c(f11);
    }

    /* renamed from: k */
    public InterfaceC39407i m133503k(@ColorInt int i11) {
        this.f126493b = i11;
        return this.f126492a.mo160201d(i11);
    }

    /* renamed from: l */
    public InterfaceC39407i m133504l(@NonNull BlurTarget blurTarget) {
        return m133505m(blurTarget, 4.0f, true);
    }

    /* renamed from: m */
    public InterfaceC39407i m133505m(@NonNull BlurTarget blurTarget, float f11, boolean z11) {
        return m133506n(blurTarget, BlurTarget.f126489b ? null : new C39424z(getContext()), f11, z11);
    }

    /* renamed from: n */
    public InterfaceC39407i m133506n(@NonNull BlurTarget blurTarget, InterfaceC39398a interfaceC39398a, float f11, boolean z11) {
        this.f126492a.destroy();
        if (BlurTarget.f126489b) {
            this.f126492a = new C39423y(this, blurTarget, this.f126493b, f11, z11);
        } else {
            this.f126492a = new C39410l(this, blurTarget, this.f126493b, interfaceC39398a, f11, z11);
        }
        return this.f126492a;
    }

    /* renamed from: o */
    public final boolean m133507o() {
        return this.f126492a instanceof C39423y;
    }

    /* renamed from: a */
    public final void m133493a(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C25724R.styleable.BlurView, i11, 0);
        this.f126493b = typedArrayObtainStyledAttributes.getColor(C25724R.styleable.BlurView_blurOverlayColor, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public void m133494b(float f11) {
        if (m133507o()) {
            ((C39423y) this.f126492a).m160230n(f11);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public void m133495c(float f11) {
        if (m133507o()) {
            ((C39423y) this.f126492a).m160231o(f11);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public void m133496d(float f11) {
        if (m133507o()) {
            ((C39423y) this.f126492a).m160232p(f11);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: e */
    public void m133497e(float f11) {
        if (m133507o()) {
            ((C39423y) this.f126492a).m160233q(f11);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: f */
    public void m133498f(float f11) {
        if (m133507o()) {
            ((C39423y) this.f126492a).m160234r(f11);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: g */
    public final void m133499g(float f11) {
        if (m133507o()) {
            ((C39423y) this.f126492a).m160235s(f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isHardwareAccelerated()) {
            Log.e(f126491d, "BlurView can't be used in not hardware-accelerated window!");
        } else {
            this.f126492a.mo160202e(this.f126494c);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f126492a.mo160202e(false);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f126492a.mo160193b();
    }

    @Override // android.view.View
    public void setRotation(float f11) {
        super.setRotation(f11);
        m133494b(f11);
    }

    @Override // android.view.View
    public void setTranslationX(float f11) {
        super.setTranslationX(f11);
        m133497e(f11);
    }

    @Override // android.view.View
    public void setTranslationY(float f11) {
        super.setTranslationY(f11);
        m133498f(f11);
    }

    @Override // android.view.View
    public void setTranslationZ(float f11) {
        super.setTranslationZ(f11);
        m133499g(f11);
    }

    public BlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126492a = new C39408j();
        this.f126494c = true;
        m133493a(attributeSet, 0);
    }

    public BlurView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f126492a = new C39408j();
        this.f126494c = true;
        m133493a(attributeSet, i11);
    }
}
