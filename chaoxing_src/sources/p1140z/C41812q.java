package p1140z;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p001a0.AbstractC0000a;
import p001a0.C0015p;
import p054c0.C3043d;
import p531e0.C32676g;
import p641i0.C33738i;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41812q implements InterfaceC41800e, InterfaceC41809n, InterfaceC41805j, AbstractC0000a.b, InterfaceC41806k {

    /* renamed from: a */
    public final Matrix f151711a = new Matrix();

    /* renamed from: b */
    public final Path f151712b = new Path();

    /* renamed from: c */
    public final LottieDrawable f151713c;

    /* renamed from: d */
    public final AbstractC3685a f151714d;

    /* renamed from: e */
    public final String f151715e;

    /* renamed from: f */
    public final boolean f151716f;

    /* renamed from: g */
    public final AbstractC0000a<Float, Float> f151717g;

    /* renamed from: h */
    public final AbstractC0000a<Float, Float> f151718h;

    /* renamed from: i */
    public final C0015p f151719i;

    /* renamed from: j */
    public C41799d f151720j;

    @Override // p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        this.f151720j.mo9495a(rectF, matrix, z11);
    }

    @Override // p1140z.InterfaceC41805j
    /* renamed from: b */
    public void mo169086b(ListIterator<InterfaceC41798c> listIterator) {
        if (this.f151720j != null) {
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
        this.f151720j = new C41799d(this.f151713c, this.f151714d, "Repeater", this.f151716f, arrayList, null);
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: c */
    public void mo9496c(Canvas canvas, Matrix matrix, int i11) {
        float fFloatValue = this.f151717g.mo24h().floatValue();
        float fFloatValue2 = this.f151718h.mo24h().floatValue();
        float fFloatValue3 = this.f151719i.m82i().mo24h().floatValue() / 100.0f;
        float fFloatValue4 = this.f151719i.m78e().mo24h().floatValue() / 100.0f;
        for (int i12 = ((int) fFloatValue) - 1; i12 >= 0; i12--) {
            this.f151711a.set(matrix);
            float f11 = i12;
            this.f151711a.preConcat(this.f151719i.m80g(f11 + fFloatValue2));
            this.f151720j.mo9496c(canvas, this.f151711a, (int) (i11 * C33738i.m136665k(fFloatValue3, fFloatValue4, f11 / fFloatValue)));
        }
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        if (this.f151719i.m76c(t11, c35007j)) {
            return;
        }
        if (t11 == InterfaceC3708s0.f7303u) {
            this.f151717g.m30n(c35007j);
        } else if (t11 == InterfaceC3708s0.f7304v) {
            this.f151718h.m30n(c35007j);
        }
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        this.f151713c.invalidateSelf();
    }

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        this.f151720j.mo9497f(list, list2);
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151715e;
    }

    @Override // p1140z.InterfaceC41809n
    public Path getPath() {
        Path path = this.f151720j.getPath();
        this.f151712b.reset();
        float fFloatValue = this.f151717g.mo24h().floatValue();
        float fFloatValue2 = this.f151718h.mo24h().floatValue();
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f151711a.set(this.f151719i.m80g(i11 + fFloatValue2));
            this.f151712b.addPath(path, this.f151711a);
        }
        return this.f151712b;
    }

    public C41812q(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, C32676g c32676g) {
        this.f151713c = lottieDrawable;
        this.f151714d = abstractC3685a;
        this.f151715e = c32676g.m132861c();
        this.f151716f = c32676g.m132864f();
        AbstractC0000a<Float, Float> abstractC0000aMo131785a = c32676g.m132860b().mo131785a();
        this.f151717g = abstractC0000aMo131785a;
        abstractC3685a.m9498i(abstractC0000aMo131785a);
        abstractC0000aMo131785a.m17a(this);
        AbstractC0000a<Float, Float> abstractC0000aMo131785a2 = c32676g.m132862d().mo131785a();
        this.f151718h = abstractC0000aMo131785a2;
        abstractC3685a.m9498i(abstractC0000aMo131785a2);
        abstractC0000aMo131785a2.m17a(this);
        C0015p c0015pM131789b = c32676g.m132863e().m131789b();
        this.f151719i = c0015pM131789b;
        c0015pM131789b.m74a(abstractC3685a);
        c0015pM131789b.m75b(this);
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: g */
    public void mo4853g(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        C33738i.m136667m(c3043d, i11, list, c3043d2, this);
    }
}
