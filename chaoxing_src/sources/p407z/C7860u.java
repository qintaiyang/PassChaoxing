package p407z;

import a0.a;
import a0.q;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7860u extends AbstractC7840a {

    /* renamed from: r */
    public final AbstractC3160a f24474r;

    /* renamed from: s */
    public final String f24475s;

    /* renamed from: t */
    public final boolean f24476t;

    /* renamed from: u */
    public final a<Integer, Integer> f24477u;

    /* renamed from: v */
    @Nullable
    public a<ColorFilter, ColorFilter> f24478v;

    @Override // p407z.AbstractC7840a, p407z.InterfaceC7844e
    /* renamed from: c */
    public void mo6207c(Canvas canvas, Matrix matrix, int i9) {
        if (this.f24476t) {
            return;
        }
        this.f24336i.setColor(this.f24477u.p());
        a<ColorFilter, ColorFilter> aVar = this.f24478v;
        if (aVar != null) {
            this.f24336i.setColorFilter((ColorFilter) aVar.h());
        }
        super.mo6207c(canvas, matrix, i9);
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24475s;
    }

    public C7860u(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, ShapeStroke shapeStroke) {
        super(lottieDrawable, abstractC3160a, shapeStroke.m6137b().toPaintCap(), shapeStroke.m6140e().toPaintJoin(), shapeStroke.m6142g(), shapeStroke.m6144i(), shapeStroke.m6145j(), shapeStroke.m6141f(), shapeStroke.m6139d());
        this.f24474r = abstractC3160a;
        this.f24475s = shapeStroke.m6143h();
        this.f24476t = shapeStroke.m6146k();
        a<Integer, Integer> aVarMo19064a = shapeStroke.m6138c().mo19064a();
        this.f24477u = aVarMo19064a;
        aVarMo19064a.a(this);
        abstractC3160a.m6210i(aVarMo19064a);
    }

    @Override // p407z.AbstractC7840a, p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        super.mo2048d(t9, jVar);
        if (t9 == InterfaceC3183s0.f5557b) {
            this.f24477u.n(jVar);
            return;
        }
        if (t9 == InterfaceC3183s0.f5551K) {
            a<ColorFilter, ColorFilter> aVar = this.f24478v;
            if (aVar != null) {
                this.f24474r.m6198F(aVar);
            }
            if (jVar == null) {
                this.f24478v = null;
                return;
            }
            q qVar = new q(jVar);
            this.f24478v = qVar;
            qVar.a(this);
            this.f24474r.m6210i(this.f24477u);
        }
    }
}
