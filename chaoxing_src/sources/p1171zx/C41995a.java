package p1171zx;

import android.R;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.CompoundButton;
import androidx.core.widget.CompoundButtonCompat;
import com.hjq.shape.C27200R;
import p034ay.InterfaceC2817a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C41995a {

    /* renamed from: a */
    public final CompoundButton f152576a;

    /* renamed from: b */
    public Drawable f152577b;

    /* renamed from: c */
    public Drawable f152578c;

    /* renamed from: d */
    public Drawable f152579d;

    /* renamed from: e */
    public Drawable f152580e;

    /* renamed from: f */
    public Drawable f152581f;

    /* renamed from: g */
    public Drawable f152582g;

    /* renamed from: a */
    public Drawable m170062a() {
        return this.f152579d;
    }

    /* renamed from: b */
    public Drawable m170063b() {
        return this.f152580e;
    }

    /* renamed from: c */
    public Drawable m170064c() {
        return this.f152577b;
    }

    /* renamed from: d */
    public Drawable m170065d() {
        return this.f152581f;
    }

    /* renamed from: e */
    public Drawable m170066e() {
        return this.f152578c;
    }

    /* renamed from: f */
    public Drawable m170067f() {
        return this.f152582g;
    }

    /* renamed from: g */
    public void m170068g() {
        Drawable drawable = this.f152577b;
        if (drawable == null) {
            return;
        }
        if (this.f152578c == null && this.f152579d == null && this.f152580e == null && this.f152581f == null && this.f152582g == null) {
            this.f152576a.setButtonDrawable(drawable);
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable2 = this.f152578c;
        if (drawable2 != null) {
            stateListDrawable.addState(new int[]{16842919}, drawable2);
        }
        Drawable drawable3 = this.f152579d;
        if (drawable3 != null) {
            stateListDrawable.addState(new int[]{16842912}, drawable3);
        }
        Drawable drawable4 = this.f152580e;
        if (drawable4 != null) {
            stateListDrawable.addState(new int[]{-16842910}, drawable4);
        }
        Drawable drawable5 = this.f152581f;
        if (drawable5 != null) {
            stateListDrawable.addState(new int[]{R.attr.state_focused}, drawable5);
        }
        Drawable drawable6 = this.f152582g;
        if (drawable6 != null) {
            stateListDrawable.addState(new int[]{R.attr.state_selected}, drawable6);
        }
        stateListDrawable.addState(new int[0], this.f152577b);
        this.f152576a.setButtonDrawable(stateListDrawable);
    }

    /* renamed from: h */
    public C41995a m170069h(Drawable drawable) {
        this.f152579d = drawable;
        return this;
    }

    /* renamed from: i */
    public C41995a m170070i(Drawable drawable) {
        this.f152580e = drawable;
        return this;
    }

    /* renamed from: j */
    public C41995a m170071j(Drawable drawable) {
        Drawable drawable2 = this.f152578c;
        Drawable drawable3 = this.f152577b;
        if (drawable2 == drawable3) {
            this.f152578c = drawable;
        }
        if (this.f152579d == drawable3) {
            this.f152579d = drawable;
        }
        if (this.f152580e == drawable3) {
            this.f152580e = drawable;
        }
        if (this.f152581f == drawable3) {
            this.f152581f = drawable;
        }
        if (this.f152582g == drawable3) {
            this.f152582g = drawable;
        }
        this.f152577b = drawable;
        return this;
    }

    /* renamed from: k */
    public C41995a m170072k(Drawable drawable) {
        this.f152581f = drawable;
        return this;
    }

    /* renamed from: l */
    public C41995a m170073l(Drawable drawable) {
        this.f152578c = drawable;
        return this;
    }

    /* renamed from: m */
    public C41995a m170074m(Drawable drawable) {
        this.f152582g = drawable;
        return this;
    }

    public C41995a(CompoundButton compoundButton, TypedArray typedArray, InterfaceC2817a interfaceC2817a) {
        this.f152576a = compoundButton;
        if (typedArray.hasValue(interfaceC2817a.mo2977m())) {
            if (typedArray.getResourceId(interfaceC2817a.mo2977m(), 0) != C27200R.drawable.shape_view_placeholder) {
                this.f152577b = typedArray.getDrawable(interfaceC2817a.mo2977m());
            } else {
                this.f152577b = CompoundButtonCompat.getButtonDrawable(compoundButton);
            }
        } else {
            this.f152577b = null;
            compoundButton.setButtonDrawable((Drawable) null);
        }
        if (typedArray.hasValue(interfaceC2817a.mo2974O())) {
            this.f152578c = typedArray.getDrawable(interfaceC2817a.mo2974O());
        }
        if (typedArray.hasValue(interfaceC2817a.mo2978s())) {
            this.f152579d = typedArray.getDrawable(interfaceC2817a.mo2978s());
        }
        if (typedArray.hasValue(interfaceC2817a.mo2975Q())) {
            this.f152580e = typedArray.getDrawable(interfaceC2817a.mo2975Q());
        }
        if (typedArray.hasValue(interfaceC2817a.mo2976j0())) {
            this.f152581f = typedArray.getDrawable(interfaceC2817a.mo2976j0());
        }
        if (typedArray.hasValue(interfaceC2817a.mo2979z())) {
            this.f152582g = typedArray.getDrawable(interfaceC2817a.mo2979z());
        }
    }
}
