package p407z;

import a0.a;
import a0.d;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;
import java.util.List;
import p024c0.C2638d;
import p190e0.C5783f;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7855p implements a.b, InterfaceC7850k, InterfaceC7853n {

    /* renamed from: c */
    public final String f24442c;

    /* renamed from: d */
    public final boolean f24443d;

    /* renamed from: e */
    public final LottieDrawable f24444e;

    /* renamed from: f */
    public final a<?, PointF> f24445f;

    /* renamed from: g */
    public final a<?, PointF> f24446g;

    /* renamed from: h */
    public final a<?, Float> f24447h;

    /* renamed from: k */
    public boolean f24450k;

    /* renamed from: a */
    public final Path f24440a = new Path();

    /* renamed from: b */
    public final RectF f24441b = new RectF();

    /* renamed from: i */
    public final C7841b f24448i = new C7841b();

    /* renamed from: j */
    @Nullable
    public a<Float, Float> f24449j = null;

    /* renamed from: b */
    private void m25916b() {
        this.f24450k = false;
        this.f24444e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            InterfaceC7842c interfaceC7842c = list.get(i9);
            if (interfaceC7842c instanceof C7861v) {
                C7861v c7861v = (C7861v) interfaceC7842c;
                if (c7861v.m25932j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f24448i.m25889a(c7861v);
                    c7861v.m25927b(this);
                } else if (interfaceC7842c instanceof C7857r) {
                    this.f24449j = ((C7857r) interfaceC7842c).m25922g();
                }
            }
        }
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        if (t9 == InterfaceC3183s0.f5567l) {
            this.f24446g.n(jVar);
        } else if (t9 == InterfaceC3183s0.f5569n) {
            this.f24445f.n(jVar);
        } else if (t9 == InterfaceC3183s0.f5568m) {
            this.f24447h.n(jVar);
        }
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24442c;
    }

    @Override // p407z.InterfaceC7853n
    public Path getPath() {
        a<Float, Float> aVar;
        if (this.f24450k) {
            return this.f24440a;
        }
        this.f24440a.reset();
        if (this.f24443d) {
            this.f24450k = true;
            return this.f24440a;
        }
        PointF pointF = (PointF) this.f24446g.h();
        float f10 = pointF.x / 2.0f;
        float f11 = pointF.y / 2.0f;
        d dVar = this.f24447h;
        float fP = dVar == null ? 0.0f : dVar.p();
        if (fP == 0.0f && (aVar = this.f24449j) != null) {
            fP = Math.min(((Float) aVar.h()).floatValue(), Math.min(f10, f11));
        }
        float fMin = Math.min(f10, f11);
        if (fP > fMin) {
            fP = fMin;
        }
        PointF pointF2 = (PointF) this.f24445f.h();
        this.f24440a.moveTo(pointF2.x + f10, (pointF2.y - f11) + fP);
        this.f24440a.lineTo(pointF2.x + f10, (pointF2.y + f11) - fP);
        if (fP > 0.0f) {
            RectF rectF = this.f24441b;
            float f12 = pointF2.x;
            float f13 = fP * 2.0f;
            float f14 = pointF2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.f24440a.arcTo(this.f24441b, 0.0f, 90.0f, false);
        }
        this.f24440a.lineTo((pointF2.x - f10) + fP, pointF2.y + f11);
        if (fP > 0.0f) {
            RectF rectF2 = this.f24441b;
            float f15 = pointF2.x;
            float f16 = pointF2.y;
            float f17 = fP * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.f24440a.arcTo(this.f24441b, 90.0f, 90.0f, false);
        }
        this.f24440a.lineTo(pointF2.x - f10, (pointF2.y - f11) + fP);
        if (fP > 0.0f) {
            RectF rectF3 = this.f24441b;
            float f18 = pointF2.x;
            float f19 = pointF2.y;
            float f20 = fP * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.f24440a.arcTo(this.f24441b, 180.0f, 90.0f, false);
        }
        this.f24440a.lineTo((pointF2.x + f10) - fP, pointF2.y - f11);
        if (fP > 0.0f) {
            RectF rectF4 = this.f24441b;
            float f21 = pointF2.x;
            float f22 = fP * 2.0f;
            float f23 = pointF2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.f24440a.arcTo(this.f24441b, 270.0f, 90.0f, false);
        }
        this.f24440a.close();
        this.f24448i.m25890b(this.f24440a);
        this.f24450k = true;
        return this.f24440a;
    }

    public C7855p(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, C5783f c5783f) {
        this.f24442c = c5783f.m19374c();
        this.f24443d = c5783f.m19377f();
        this.f24444e = lottieDrawable;
        a<PointF, PointF> aVarMo19064a = c5783f.m19375d().mo19064a();
        this.f24445f = aVarMo19064a;
        a<PointF, PointF> aVarMo19064a2 = c5783f.m19376e().mo19064a();
        this.f24446g = aVarMo19064a2;
        a<Float, Float> aVarMo19064a3 = c5783f.m19373b().mo19064a();
        this.f24447h = aVarMo19064a3;
        abstractC3160a.m6210i(aVarMo19064a);
        abstractC3160a.m6210i(aVarMo19064a2);
        abstractC3160a.m6210i(aVarMo19064a3);
        aVarMo19064a.a(this);
        aVarMo19064a2.a(this);
        aVarMo19064a3.a(this);
    }

    /* renamed from: e */
    public void m25917e() {
        m25916b();
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: g */
    public void mo2049g(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        C6005i.m20238m(c2638d, i9, list, c2638d2, this);
    }
}
