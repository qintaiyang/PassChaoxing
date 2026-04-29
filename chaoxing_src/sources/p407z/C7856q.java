package p407z;

import a0.a;
import a0.p;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p024c0.C2638d;
import p190e0.C5784g;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7856q implements InterfaceC7844e, InterfaceC7853n, InterfaceC7849j, a.b, InterfaceC7850k {

    /* renamed from: a */
    public final Matrix f24451a = new Matrix();

    /* renamed from: b */
    public final Path f24452b = new Path();

    /* renamed from: c */
    public final LottieDrawable f24453c;

    /* renamed from: d */
    public final AbstractC3160a f24454d;

    /* renamed from: e */
    public final String f24455e;

    /* renamed from: f */
    public final boolean f24456f;

    /* renamed from: g */
    public final a<Float, Float> f24457g;

    /* renamed from: h */
    public final a<Float, Float> f24458h;

    /* renamed from: i */
    public final p f24459i;

    /* renamed from: j */
    public C7843d f24460j;

    @Override // p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        this.f24460j.mo6206a(rectF, matrix, z9);
    }

    @Override // p407z.InterfaceC7849j
    /* renamed from: b */
    public void mo25909b(ListIterator<InterfaceC7842c> listIterator) {
        if (this.f24460j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f24460j = new C7843d(this.f24453c, this.f24454d, "Repeater", this.f24456f, arrayList, null);
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: c */
    public void mo6207c(Canvas canvas, Matrix matrix, int i9) {
        float fFloatValue = ((Float) this.f24457g.h()).floatValue();
        float fFloatValue2 = ((Float) this.f24458h.h()).floatValue();
        float fFloatValue3 = ((Float) this.f24459i.i().h()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) this.f24459i.e().h()).floatValue() / 100.0f;
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.f24451a.set(matrix);
            float f10 = i10;
            this.f24451a.preConcat(this.f24459i.g(f10 + fFloatValue2));
            this.f24460j.mo6207c(canvas, this.f24451a, (int) (i9 * C6005i.m20236k(fFloatValue3, fFloatValue4, f10 / fFloatValue)));
        }
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        if (this.f24459i.c(t9, jVar)) {
            return;
        }
        if (t9 == InterfaceC3183s0.f5576u) {
            this.f24457g.n(jVar);
        } else if (t9 == InterfaceC3183s0.f5577v) {
            this.f24458h.n(jVar);
        }
    }

    /* renamed from: e */
    public void m25918e() {
        this.f24453c.invalidateSelf();
    }

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        this.f24460j.mo6209f(list, list2);
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24455e;
    }

    @Override // p407z.InterfaceC7853n
    public Path getPath() {
        Path path = this.f24460j.getPath();
        this.f24452b.reset();
        float fFloatValue = ((Float) this.f24457g.h()).floatValue();
        float fFloatValue2 = ((Float) this.f24458h.h()).floatValue();
        for (int i9 = ((int) fFloatValue) - 1; i9 >= 0; i9--) {
            this.f24451a.set(this.f24459i.g(i9 + fFloatValue2));
            this.f24452b.addPath(path, this.f24451a);
        }
        return this.f24452b;
    }

    public C7856q(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, C5784g c5784g) {
        this.f24453c = lottieDrawable;
        this.f24454d = abstractC3160a;
        this.f24455e = c5784g.m19379c();
        this.f24456f = c5784g.m19382f();
        a<Float, Float> aVarMo19064a = c5784g.m19378b().mo19064a();
        this.f24457g = aVarMo19064a;
        abstractC3160a.m6210i(aVarMo19064a);
        aVarMo19064a.a(this);
        a<Float, Float> aVarMo19064a2 = c5784g.m19380d().mo19064a();
        this.f24458h = aVarMo19064a2;
        abstractC3160a.m6210i(aVarMo19064a2);
        aVarMo19064a2.a(this);
        p pVarM19068b = c5784g.m19381e().m19068b();
        this.f24459i = pVarM19068b;
        pVarM19068b.a(abstractC3160a);
        pVarM19068b.b(this);
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: g */
    public void mo2049g(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        C6005i.m20238m(c2638d, i9, list, c2638d2, this);
    }
}
