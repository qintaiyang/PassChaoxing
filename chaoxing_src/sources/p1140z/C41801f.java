package p1140z;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.List;
import p001a0.AbstractC0000a;
import p054c0.C3043d;
import p531e0.C32671b;
import p641i0.C33738i;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41801f implements InterfaceC41809n, AbstractC0000a.b, InterfaceC41806k {

    /* renamed from: i */
    public static final float f151619i = 0.55228f;

    /* renamed from: b */
    public final String f151621b;

    /* renamed from: c */
    public final LottieDrawable f151622c;

    /* renamed from: d */
    public final AbstractC0000a<?, PointF> f151623d;

    /* renamed from: e */
    public final AbstractC0000a<?, PointF> f151624e;

    /* renamed from: f */
    public final C32671b f151625f;

    /* renamed from: h */
    public boolean f151627h;

    /* renamed from: a */
    public final Path f151620a = new Path();

    /* renamed from: g */
    public final C41797b f151626g = new C41797b();

    /* renamed from: b */
    public final void m169077b() {
        this.f151627h = false;
        this.f151622c.invalidateSelf();
    }

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC41798c interfaceC41798c = list.get(i11);
            if (interfaceC41798c instanceof C41817v) {
                C41817v c41817v = (C41817v) interfaceC41798c;
                if (c41817v.m169103j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f151626g.m169070a(c41817v);
                    c41817v.m169099b(this);
                }
            }
        }
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        if (t11 == InterfaceC3708s0.f7293k) {
            this.f151623d.m30n(c35007j);
        } else if (t11 == InterfaceC3708s0.f7296n) {
            this.f151624e.m30n(c35007j);
        }
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151621b;
    }

    @Override // p1140z.InterfaceC41809n
    public Path getPath() {
        if (this.f151627h) {
            return this.f151620a;
        }
        this.f151620a.reset();
        if (this.f151625f.m132841e()) {
            this.f151627h = true;
            return this.f151620a;
        }
        PointF pointFMo24h = this.f151623d.mo24h();
        float f11 = pointFMo24h.x / 2.0f;
        float f12 = pointFMo24h.y / 2.0f;
        float f13 = f11 * 0.55228f;
        float f14 = 0.55228f * f12;
        this.f151620a.reset();
        if (this.f151625f.m132842f()) {
            float f15 = -f12;
            this.f151620a.moveTo(0.0f, f15);
            float f16 = 0.0f - f13;
            float f17 = -f11;
            float f18 = 0.0f - f14;
            this.f151620a.cubicTo(f16, f15, f17, f18, f17, 0.0f);
            float f19 = f14 + 0.0f;
            this.f151620a.cubicTo(f17, f19, f16, f12, 0.0f, f12);
            float f21 = f13 + 0.0f;
            this.f151620a.cubicTo(f21, f12, f11, f19, f11, 0.0f);
            this.f151620a.cubicTo(f11, f18, f21, f15, 0.0f, f15);
        } else {
            float f22 = -f12;
            this.f151620a.moveTo(0.0f, f22);
            float f23 = f13 + 0.0f;
            float f24 = 0.0f - f14;
            this.f151620a.cubicTo(f23, f22, f11, f24, f11, 0.0f);
            float f25 = f14 + 0.0f;
            this.f151620a.cubicTo(f11, f25, f23, f12, 0.0f, f12);
            float f26 = 0.0f - f13;
            float f27 = -f11;
            this.f151620a.cubicTo(f26, f12, f27, f25, f27, 0.0f);
            this.f151620a.cubicTo(f27, f24, f26, f22, 0.0f, f22);
        }
        PointF pointFMo24h2 = this.f151624e.mo24h();
        this.f151620a.offset(pointFMo24h2.x, pointFMo24h2.y);
        this.f151620a.close();
        this.f151626g.m169071b(this.f151620a);
        this.f151627h = true;
        return this.f151620a;
    }

    public C41801f(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, C32671b c32671b) {
        this.f151621b = c32671b.m132838b();
        this.f151622c = lottieDrawable;
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a = c32671b.m132840d().mo131785a();
        this.f151623d = abstractC0000aMo131785a;
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a2 = c32671b.m132839c().mo131785a();
        this.f151624e = abstractC0000aMo131785a2;
        this.f151625f = c32671b;
        abstractC3685a.m9498i(abstractC0000aMo131785a);
        abstractC3685a.m9498i(abstractC0000aMo131785a2);
        abstractC0000aMo131785a.m17a(this);
        abstractC0000aMo131785a2.m17a(this);
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        m169077b();
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: g */
    public void mo4853g(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        C33738i.m136667m(c3043d, i11, list, c3043d2, this);
    }
}
