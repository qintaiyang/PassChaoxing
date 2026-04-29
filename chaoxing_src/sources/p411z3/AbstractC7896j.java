package p411z3;

import a4.f;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7896j<Z> extends AbstractC7904r<ImageView, Z> implements f.a {

    /* renamed from: j */
    @Nullable
    public Animatable f24654j;

    public AbstractC7896j(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: u */
    public abstract void mo26054u(@Nullable Z z9);

    @Deprecated
    public AbstractC7896j(ImageView imageView, boolean z9) {
        super(imageView, z9);
    }

    @Nullable
    /* renamed from: a */
    public Drawable m26083a() {
        return ((ImageView) this.f24670b).getDrawable();
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: b */
    public void mo2181b(@NonNull Z z9, @Nullable f<? super Z> fVar) {
        if (fVar == null || !fVar.a(z9, this)) {
            m26086v(z9);
        } else {
            m26085t(z9);
        }
    }

    /* renamed from: c */
    public void m26084c(Drawable drawable) {
        ((ImageView) this.f24670b).setImageDrawable(drawable);
    }

    @Override // p411z3.AbstractC7888b, com.bumptech.glide.manager.InterfaceC5033m
    public void onStart() {
        Animatable animatable = this.f24654j;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // p411z3.AbstractC7888b, com.bumptech.glide.manager.InterfaceC5033m
    public void onStop() {
        Animatable animatable = this.f24654j;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* renamed from: t */
    public final void m26085t(@Nullable Z z9) {
        if (!(z9 instanceof Animatable)) {
            this.f24654j = null;
            return;
        }
        Animatable animatable = (Animatable) z9;
        this.f24654j = animatable;
        animatable.start();
    }

    @Override // p411z3.AbstractC7904r, p411z3.AbstractC7888b, p411z3.InterfaceC7902p
    /* renamed from: f */
    public void mo14229f(@Nullable Drawable drawable) {
        super.mo14229f(drawable);
        Animatable animatable = this.f24654j;
        if (animatable != null) {
            animatable.stop();
        }
        m26086v(null);
        m26084c(drawable);
    }

    @Override // p411z3.AbstractC7904r, p411z3.AbstractC7888b, p411z3.InterfaceC7902p
    /* renamed from: i */
    public void mo14232i(@Nullable Drawable drawable) {
        super.mo14232i(drawable);
        m26086v(null);
        m26084c(drawable);
    }

    @Override // p411z3.AbstractC7888b, p411z3.InterfaceC7902p
    /* renamed from: o */
    public void mo2183o(@Nullable Drawable drawable) {
        super.mo2183o(drawable);
        m26086v(null);
        m26084c(drawable);
    }

    /* renamed from: v */
    public final void m26086v(@Nullable Z z9) {
        mo26054u(z9);
        m26085t(z9);
    }
}
