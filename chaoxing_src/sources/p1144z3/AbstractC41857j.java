package p1144z3;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p005a4.InterfaceC0070f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41857j<Z> extends AbstractC41865r<ImageView, Z> implements InterfaceC0070f.a {

    /* renamed from: j */
    @Nullable
    public Animatable f151928j;

    public AbstractC41857j(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: u */
    public abstract void mo53587u(@Nullable Z z11);

    @Deprecated
    public AbstractC41857j(ImageView imageView, boolean z11) {
        super(imageView, z11);
    }

    @Override // p005a4.InterfaceC0070f.a
    @Nullable
    /* renamed from: a */
    public Drawable mo265a() {
        return ((ImageView) this.f151944b).getDrawable();
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: b */
    public void mo5112b(@NonNull Z z11, @Nullable InterfaceC0070f<? super Z> interfaceC0070f) {
        if (interfaceC0070f == null || !interfaceC0070f.mo257a(z11, this)) {
            m169270v(z11);
        } else {
            m169269t(z11);
        }
    }

    @Override // p005a4.InterfaceC0070f.a
    /* renamed from: c */
    public void mo266c(Drawable drawable) {
        ((ImageView) this.f151944b).setImageDrawable(drawable);
    }

    @Override // p1144z3.AbstractC41849b, com.bumptech.glide.manager.InterfaceC5559m
    public void onStart() {
        Animatable animatable = this.f151928j;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // p1144z3.AbstractC41849b, com.bumptech.glide.manager.InterfaceC5559m
    public void onStop() {
        Animatable animatable = this.f151928j;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* renamed from: t */
    public final void m169269t(@Nullable Z z11) {
        if (!(z11 instanceof Animatable)) {
            this.f151928j = null;
            return;
        }
        Animatable animatable = (Animatable) z11;
        this.f151928j = animatable;
        animatable.start();
    }

    @Override // p1144z3.AbstractC41865r, p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
    /* renamed from: f */
    public void mo17499f(@Nullable Drawable drawable) {
        super.mo17499f(drawable);
        Animatable animatable = this.f151928j;
        if (animatable != null) {
            animatable.stop();
        }
        m169270v(null);
        mo266c(drawable);
    }

    @Override // p1144z3.AbstractC41865r, p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
    /* renamed from: i */
    public void mo17502i(@Nullable Drawable drawable) {
        super.mo17502i(drawable);
        m169270v(null);
        mo266c(drawable);
    }

    @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
    /* renamed from: o */
    public void mo5114o(@Nullable Drawable drawable) {
        super.mo5114o(drawable);
        m169270v(null);
        mo266c(drawable);
    }

    /* renamed from: v */
    public final void m169270v(@Nullable Z z11) {
        mo53587u(z11);
        m169269t(z11);
    }
}
