package p407z;

import a0.a;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;
import java.util.List;
import p024c0.C2638d;
import p190e0.C5779b;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7845f implements InterfaceC7853n, a.b, InterfaceC7850k {

    /* renamed from: i */
    public static final float f24359i = 0.55228f;

    /* renamed from: b */
    public final String f24361b;

    /* renamed from: c */
    public final LottieDrawable f24362c;

    /* renamed from: d */
    public final a<?, PointF> f24363d;

    /* renamed from: e */
    public final a<?, PointF> f24364e;

    /* renamed from: f */
    public final C5779b f24365f;

    /* renamed from: h */
    public boolean f24367h;

    /* renamed from: a */
    public final Path f24360a = new Path();

    /* renamed from: g */
    public final C7841b f24366g = new C7841b();

    /* renamed from: b */
    public final void m25897b() {
        this.f24367h = false;
        this.f24362c.invalidateSelf();
    }

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            InterfaceC7842c interfaceC7842c = list.get(i9);
            if (interfaceC7842c instanceof C7861v) {
                C7861v c7861v = (C7861v) interfaceC7842c;
                if (c7861v.m25932j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f24366g.m25889a(c7861v);
                    c7861v.m25927b(this);
                }
            }
        }
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        if (t9 == InterfaceC3183s0.f5566k) {
            this.f24363d.n(jVar);
        } else if (t9 == InterfaceC3183s0.f5569n) {
            this.f24364e.n(jVar);
        }
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24361b;
    }

    @Override // p407z.InterfaceC7853n
    public Path getPath() {
        if (this.f24367h) {
            return this.f24360a;
        }
        this.f24360a.reset();
        if (this.f24365f.m19359e()) {
            this.f24367h = true;
            return this.f24360a;
        }
        PointF pointF = (PointF) this.f24363d.h();
        float f10 = pointF.x / 2.0f;
        float f11 = pointF.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.f24360a.reset();
        if (this.f24365f.m19360f()) {
            float f14 = -f11;
            this.f24360a.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.f24360a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            this.f24360a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            this.f24360a.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            this.f24360a.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            this.f24360a.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            this.f24360a.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            this.f24360a.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            this.f24360a.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            this.f24360a.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointF2 = (PointF) this.f24364e.h();
        this.f24360a.offset(pointF2.x, pointF2.y);
        this.f24360a.close();
        this.f24366g.m25890b(this.f24360a);
        this.f24367h = true;
        return this.f24360a;
    }

    public C7845f(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, C5779b c5779b) {
        this.f24361b = c5779b.m19356b();
        this.f24362c = lottieDrawable;
        a<PointF, PointF> aVarMo19064a = c5779b.m19358d().mo19064a();
        this.f24363d = aVarMo19064a;
        a<PointF, PointF> aVarMo19064a2 = c5779b.m19357c().mo19064a();
        this.f24364e = aVarMo19064a2;
        this.f24365f = c5779b;
        abstractC3160a.m6210i(aVarMo19064a);
        abstractC3160a.m6210i(aVarMo19064a2);
        aVarMo19064a.a(this);
        aVarMo19064a2.a(this);
    }

    /* renamed from: e */
    public void m25898e() {
        m25897b();
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: g */
    public void mo2049g(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        C6005i.m20238m(c2638d, i9, list, c2638d2, this);
    }
}
