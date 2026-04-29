package p1140z;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0003d;
import p054c0.C3043d;
import p531e0.C32675f;
import p641i0.C33738i;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41811p implements AbstractC0000a.b, InterfaceC41806k, InterfaceC41809n {

    /* renamed from: c */
    public final String f151702c;

    /* renamed from: d */
    public final boolean f151703d;

    /* renamed from: e */
    public final LottieDrawable f151704e;

    /* renamed from: f */
    public final AbstractC0000a<?, PointF> f151705f;

    /* renamed from: g */
    public final AbstractC0000a<?, PointF> f151706g;

    /* renamed from: h */
    public final AbstractC0000a<?, Float> f151707h;

    /* renamed from: k */
    public boolean f151710k;

    /* renamed from: a */
    public final Path f151700a = new Path();

    /* renamed from: b */
    public final RectF f151701b = new RectF();

    /* renamed from: i */
    public final C41797b f151708i = new C41797b();

    /* renamed from: j */
    @Nullable
    public AbstractC0000a<Float, Float> f151709j = null;

    /* renamed from: b */
    private void m169092b() {
        this.f151710k = false;
        this.f151704e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC41798c interfaceC41798c = list.get(i11);
            if (interfaceC41798c instanceof C41817v) {
                C41817v c41817v = (C41817v) interfaceC41798c;
                if (c41817v.m169103j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f151708i.m169070a(c41817v);
                    c41817v.m169099b(this);
                } else if (interfaceC41798c instanceof C41813r) {
                    this.f151709j = ((C41813r) interfaceC41798c).m169095g();
                }
            }
        }
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        if (t11 == InterfaceC3708s0.f7294l) {
            this.f151706g.m30n(c35007j);
        } else if (t11 == InterfaceC3708s0.f7296n) {
            this.f151705f.m30n(c35007j);
        } else if (t11 == InterfaceC3708s0.f7295m) {
            this.f151707h.m30n(c35007j);
        }
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151702c;
    }

    @Override // p1140z.InterfaceC41809n
    public Path getPath() {
        AbstractC0000a<Float, Float> abstractC0000a;
        if (this.f151710k) {
            return this.f151700a;
        }
        this.f151700a.reset();
        if (this.f151703d) {
            this.f151710k = true;
            return this.f151700a;
        }
        PointF pointFMo24h = this.f151706g.mo24h();
        float f11 = pointFMo24h.x / 2.0f;
        float f12 = pointFMo24h.y / 2.0f;
        AbstractC0000a<?, Float> abstractC0000a2 = this.f151707h;
        float fM49p = abstractC0000a2 == null ? 0.0f : ((C0003d) abstractC0000a2).m49p();
        if (fM49p == 0.0f && (abstractC0000a = this.f151709j) != null) {
            fM49p = Math.min(abstractC0000a.mo24h().floatValue(), Math.min(f11, f12));
        }
        float fMin = Math.min(f11, f12);
        if (fM49p > fMin) {
            fM49p = fMin;
        }
        PointF pointFMo24h2 = this.f151705f.mo24h();
        this.f151700a.moveTo(pointFMo24h2.x + f11, (pointFMo24h2.y - f12) + fM49p);
        this.f151700a.lineTo(pointFMo24h2.x + f11, (pointFMo24h2.y + f12) - fM49p);
        if (fM49p > 0.0f) {
            RectF rectF = this.f151701b;
            float f13 = pointFMo24h2.x;
            float f14 = fM49p * 2.0f;
            float f15 = pointFMo24h2.y;
            rectF.set((f13 + f11) - f14, (f15 + f12) - f14, f13 + f11, f15 + f12);
            this.f151700a.arcTo(this.f151701b, 0.0f, 90.0f, false);
        }
        this.f151700a.lineTo((pointFMo24h2.x - f11) + fM49p, pointFMo24h2.y + f12);
        if (fM49p > 0.0f) {
            RectF rectF2 = this.f151701b;
            float f16 = pointFMo24h2.x;
            float f17 = pointFMo24h2.y;
            float f18 = fM49p * 2.0f;
            rectF2.set(f16 - f11, (f17 + f12) - f18, (f16 - f11) + f18, f17 + f12);
            this.f151700a.arcTo(this.f151701b, 90.0f, 90.0f, false);
        }
        this.f151700a.lineTo(pointFMo24h2.x - f11, (pointFMo24h2.y - f12) + fM49p);
        if (fM49p > 0.0f) {
            RectF rectF3 = this.f151701b;
            float f19 = pointFMo24h2.x;
            float f21 = pointFMo24h2.y;
            float f22 = fM49p * 2.0f;
            rectF3.set(f19 - f11, f21 - f12, (f19 - f11) + f22, (f21 - f12) + f22);
            this.f151700a.arcTo(this.f151701b, 180.0f, 90.0f, false);
        }
        this.f151700a.lineTo((pointFMo24h2.x + f11) - fM49p, pointFMo24h2.y - f12);
        if (fM49p > 0.0f) {
            RectF rectF4 = this.f151701b;
            float f23 = pointFMo24h2.x;
            float f24 = fM49p * 2.0f;
            float f25 = pointFMo24h2.y;
            rectF4.set((f23 + f11) - f24, f25 - f12, f23 + f11, (f25 - f12) + f24);
            this.f151700a.arcTo(this.f151701b, 270.0f, 90.0f, false);
        }
        this.f151700a.close();
        this.f151708i.m169071b(this.f151700a);
        this.f151710k = true;
        return this.f151700a;
    }

    public C41811p(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, C32675f c32675f) {
        this.f151702c = c32675f.m132856c();
        this.f151703d = c32675f.m132859f();
        this.f151704e = lottieDrawable;
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a = c32675f.m132857d().mo131785a();
        this.f151705f = abstractC0000aMo131785a;
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a2 = c32675f.m132858e().mo131785a();
        this.f151706g = abstractC0000aMo131785a2;
        AbstractC0000a<Float, Float> abstractC0000aMo131785a3 = c32675f.m132855b().mo131785a();
        this.f151707h = abstractC0000aMo131785a3;
        abstractC3685a.m9498i(abstractC0000aMo131785a);
        abstractC3685a.m9498i(abstractC0000aMo131785a2);
        abstractC3685a.m9498i(abstractC0000aMo131785a3);
        abstractC0000aMo131785a.m17a(this);
        abstractC0000aMo131785a2.m17a(this);
        abstractC0000aMo131785a3.m17a(this);
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        m169092b();
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: g */
    public void mo4853g(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        C33738i.m136667m(c3043d, i11, list, c3043d2, this);
    }
}
