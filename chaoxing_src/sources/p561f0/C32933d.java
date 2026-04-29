package p561f0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import com.airbnb.lottie.model.layer.C3686b;
import com.airbnb.lottie.model.layer.Layer;
import java.util.Collections;
import java.util.List;
import p054c0.C3043d;
import p1140z.C41799d;
import p1140z.InterfaceC41798c;
import p531e0.C32670a;
import p531e0.C32680k;
import p610h0.C33478j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32933d extends AbstractC3685a {

    /* renamed from: H */
    public final C41799d f126894H;

    /* renamed from: I */
    public final C3686b f126895I;

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    /* renamed from: G */
    public void mo9488G(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        this.f126894H.mo4853g(c3043d, i11, list, c3043d2);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    /* renamed from: t */
    public void mo9509t(@NonNull Canvas canvas, Matrix matrix, int i11) {
        this.f126894H.mo9496c(canvas, matrix, i11);
    }

    public C32933d(LottieDrawable lottieDrawable, Layer layer, C3686b c3686b) {
        super(lottieDrawable, layer);
        this.f126895I = c3686b;
        C41799d c41799d = new C41799d(lottieDrawable, this, new C32680k("__container", layer.m9468n(), false));
        this.f126894H = c41799d;
        List<InterfaceC41798c> list = Collections.EMPTY_LIST;
        c41799d.mo9497f(list, list);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a, p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        super.mo9495a(rectF, matrix, z11);
        this.f126894H.mo9495a(rectF, this.f7148o, z11);
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    @Nullable
    /* renamed from: v */
    public C32670a mo9510v() {
        C32670a c32670aMo9510v = super.mo9510v();
        if (c32670aMo9510v != null) {
            return c32670aMo9510v;
        }
        return this.f126895I.mo9510v();
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    @Nullable
    /* renamed from: x */
    public C33478j mo9512x() {
        C33478j c33478jMo9512x = super.mo9512x();
        if (c33478jMo9512x != null) {
            return c33478jMo9512x;
        }
        return this.f126895I.mo9512x();
    }
}
