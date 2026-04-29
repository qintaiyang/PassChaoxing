package p201f0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import com.airbnb.lottie.model.layer.C3161b;
import com.airbnb.lottie.model.layer.Layer;
import java.util.Collections;
import java.util.List;
import p024c0.C2638d;
import p190e0.C5778a;
import p190e0.C5788k;
import p222h0.C5954j;
import p407z.C7843d;
import p407z.InterfaceC7842c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5828d extends AbstractC3160a {

    /* renamed from: H */
    public final C7843d f18288H;

    /* renamed from: I */
    public final C3161b f18289I;

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    /* renamed from: G */
    public void mo6199G(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        this.f18288H.mo2049g(c2638d, i9, list, c2638d2);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    /* renamed from: t */
    public void mo6221t(@NonNull Canvas canvas, Matrix matrix, int i9) {
        this.f18288H.mo6207c(canvas, matrix, i9);
    }

    public C5828d(LottieDrawable lottieDrawable, Layer layer, C3161b c3161b) {
        super(lottieDrawable, layer);
        this.f18289I = c3161b;
        C7843d c7843d = new C7843d(lottieDrawable, this, new C5788k("__container", layer.m6179n(), false));
        this.f18288H = c7843d;
        List<InterfaceC7842c> list = Collections.EMPTY_LIST;
        c7843d.mo6209f(list, list);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a, p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        super.mo6206a(rectF, matrix, z9);
        this.f18288H.mo6206a(rectF, this.f5421o, z9);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    @Nullable
    /* renamed from: v */
    public C5778a mo6222v() {
        C5778a c5778aMo6222v = super.mo6222v();
        if (c5778aMo6222v != null) {
            return c5778aMo6222v;
        }
        return this.f18289I.mo6222v();
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    @Nullable
    /* renamed from: x */
    public C5954j mo6224x() {
        C5954j c5954jMo6224x = super.mo6224x();
        if (c5954jMo6224x != null) {
            return c5954jMo6224x;
        }
        return this.f18289I.mo6224x();
    }
}
