package p1140z;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import p001a0.AbstractC0000a;
import p001a0.C0001b;
import p001a0.C0016q;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41816u extends AbstractC41796a {

    /* renamed from: r */
    public final AbstractC3685a f151734r;

    /* renamed from: s */
    public final String f151735s;

    /* renamed from: t */
    public final boolean f151736t;

    /* renamed from: u */
    public final AbstractC0000a<Integer, Integer> f151737u;

    /* renamed from: v */
    @Nullable
    public AbstractC0000a<ColorFilter, ColorFilter> f151738v;

    @Override // p1140z.AbstractC41796a, p1140z.InterfaceC41800e
    /* renamed from: c */
    public void mo9496c(Canvas canvas, Matrix matrix, int i11) {
        if (this.f151736t) {
            return;
        }
        this.f151596i.setColor(((C0001b) this.f151737u).m38p());
        AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f151738v;
        if (abstractC0000a != null) {
            this.f151596i.setColorFilter(abstractC0000a.mo24h());
        }
        super.mo9496c(canvas, matrix, i11);
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151735s;
    }

    public C41816u(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, ShapeStroke shapeStroke) {
        super(lottieDrawable, abstractC3685a, shapeStroke.m9426b().toPaintCap(), shapeStroke.m9429e().toPaintJoin(), shapeStroke.m9431g(), shapeStroke.m9433i(), shapeStroke.m9434j(), shapeStroke.m9430f(), shapeStroke.m9428d());
        this.f151734r = abstractC3685a;
        this.f151735s = shapeStroke.m9432h();
        this.f151736t = shapeStroke.m9435k();
        AbstractC0000a<Integer, Integer> abstractC0000aMo131785a = shapeStroke.m9427c().mo131785a();
        this.f151737u = abstractC0000aMo131785a;
        abstractC0000aMo131785a.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a);
    }

    @Override // p1140z.AbstractC41796a, p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        super.mo4852d(t11, c35007j);
        if (t11 == InterfaceC3708s0.f7284b) {
            this.f151737u.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7278K) {
            AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f151738v;
            if (abstractC0000a != null) {
                this.f151734r.m9487F(abstractC0000a);
            }
            if (c35007j == null) {
                this.f151738v = null;
                return;
            }
            C0016q c0016q = new C0016q(c35007j);
            this.f151738v = c0016q;
            c0016q.m17a(this);
            this.f151734r.m9498i(this.f151737u);
        }
    }
}
