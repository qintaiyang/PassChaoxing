package p407z;

import a0.a;
import a0.p;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;
import java.util.ArrayList;
import java.util.List;
import p024c0.C2638d;
import p024c0.InterfaceC2639e;
import p178d0.C5666l;
import p190e0.C5788k;
import p190e0.InterfaceC5780c;
import p232i0.C6006j;
import p397y.C7793a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7843d implements InterfaceC7844e, InterfaceC7853n, a.b, InterfaceC2639e {

    /* renamed from: a */
    public final Paint f24348a;

    /* renamed from: b */
    public final RectF f24349b;

    /* renamed from: c */
    public final Matrix f24350c;

    /* renamed from: d */
    public final Path f24351d;

    /* renamed from: e */
    public final RectF f24352e;

    /* renamed from: f */
    public final String f24353f;

    /* renamed from: g */
    public final boolean f24354g;

    /* renamed from: h */
    public final List<InterfaceC7842c> f24355h;

    /* renamed from: i */
    public final LottieDrawable f24356i;

    /* renamed from: j */
    @Nullable
    public List<InterfaceC7853n> f24357j;

    /* renamed from: k */
    @Nullable
    public p f24358k;

    public C7843d(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, C5788k c5788k) {
        this(lottieDrawable, abstractC3160a, c5788k.m19397c(), c5788k.m19398d(), m25891b(lottieDrawable, abstractC3160a, c5788k.m19396b()), m25892i(c5788k.m19396b()));
    }

    @Nullable
    /* renamed from: i */
    public static C5666l m25892i(List<InterfaceC5780c> list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            InterfaceC5780c interfaceC5780c = list.get(i9);
            if (interfaceC5780c instanceof C5666l) {
                return (C5666l) interfaceC5780c;
            }
        }
        return null;
    }

    /* renamed from: l */
    public final boolean m25896l() {
        int i9 = 0;
        for (int i10 = 0; i10 < this.f24355h.size(); i10++) {
            if ((this.f24355h.get(i10) instanceof InterfaceC7844e) && (i9 = i9 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static List<InterfaceC7842c> m25891b(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, List<InterfaceC5780c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            InterfaceC7842c interfaceC7842cMo6122a = list.get(i9).mo6122a(lottieDrawable, abstractC3160a);
            if (interfaceC7842cMo6122a != null) {
                arrayList.add(interfaceC7842cMo6122a);
            }
        }
        return arrayList;
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        this.f24350c.set(matrix);
        p pVar = this.f24358k;
        if (pVar != null) {
            this.f24350c.preConcat(pVar.f());
        }
        this.f24352e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f24355h.size() - 1; size >= 0; size--) {
            InterfaceC7842c interfaceC7842c = this.f24355h.get(size);
            if (interfaceC7842c instanceof InterfaceC7844e) {
                ((InterfaceC7844e) interfaceC7842c).mo6206a(this.f24352e, this.f24350c, z9);
                rectF.union(this.f24352e);
            }
        }
    }

    @Override // p407z.InterfaceC7844e
    /* renamed from: c */
    public void mo6207c(Canvas canvas, Matrix matrix, int i9) {
        if (this.f24354g) {
            return;
        }
        this.f24350c.set(matrix);
        p pVar = this.f24358k;
        if (pVar != null) {
            this.f24350c.preConcat(pVar.f());
            i9 = (int) (((((this.f24358k.h() == null ? 100 : ((Integer) this.f24358k.h().h()).intValue()) / 100.0f) * i9) / 255.0f) * 255.0f);
        }
        boolean z9 = this.f24356i.m6042l0() && m25896l() && i9 != 255;
        if (z9) {
            this.f24349b.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo6206a(this.f24349b, this.f24350c, true);
            this.f24348a.setAlpha(i9);
            C6006j.m20252n(canvas, this.f24349b, this.f24348a);
        }
        if (z9) {
            i9 = 255;
        }
        for (int size = this.f24355h.size() - 1; size >= 0; size--) {
            InterfaceC7842c interfaceC7842c = this.f24355h.get(size);
            if (interfaceC7842c instanceof InterfaceC7844e) {
                ((InterfaceC7844e) interfaceC7842c).mo6207c(canvas, this.f24350c, i9);
            }
        }
        if (z9) {
            canvas.restore();
        }
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        p pVar = this.f24358k;
        if (pVar != null) {
            pVar.c(t9, jVar);
        }
    }

    /* renamed from: e */
    public void m25893e() {
        this.f24356i.invalidateSelf();
    }

    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f24355h.size());
        arrayList.addAll(list);
        for (int size = this.f24355h.size() - 1; size >= 0; size--) {
            InterfaceC7842c interfaceC7842c = this.f24355h.get(size);
            interfaceC7842c.mo6209f(arrayList, this.f24355h.subList(0, size));
            arrayList.add(interfaceC7842c);
        }
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24353f;
    }

    @Override // p407z.InterfaceC7853n
    public Path getPath() {
        this.f24350c.reset();
        p pVar = this.f24358k;
        if (pVar != null) {
            this.f24350c.set(pVar.f());
        }
        this.f24351d.reset();
        if (this.f24354g) {
            return this.f24351d;
        }
        for (int size = this.f24355h.size() - 1; size >= 0; size--) {
            InterfaceC7842c interfaceC7842c = this.f24355h.get(size);
            if (interfaceC7842c instanceof InterfaceC7853n) {
                this.f24351d.addPath(((InterfaceC7853n) interfaceC7842c).getPath(), this.f24350c);
            }
        }
        return this.f24351d;
    }

    /* renamed from: j */
    public List<InterfaceC7853n> m25894j() {
        if (this.f24357j == null) {
            this.f24357j = new ArrayList();
            for (int i9 = 0; i9 < this.f24355h.size(); i9++) {
                InterfaceC7842c interfaceC7842c = this.f24355h.get(i9);
                if (interfaceC7842c instanceof InterfaceC7853n) {
                    this.f24357j.add((InterfaceC7853n) interfaceC7842c);
                }
            }
        }
        return this.f24357j;
    }

    /* renamed from: k */
    public Matrix m25895k() {
        p pVar = this.f24358k;
        if (pVar != null) {
            return pVar.f();
        }
        this.f24350c.reset();
        return this.f24350c;
    }

    @Override // p024c0.InterfaceC2639e
    /* renamed from: g */
    public void mo2049g(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        if (c2638d.m2045h(getName(), i9) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                c2638d2 = c2638d2.m2038a(getName());
                if (c2638d.m2040c(getName(), i9)) {
                    list.add(c2638d2.m2047j(this));
                }
            }
            if (c2638d.m2046i(getName(), i9)) {
                int iM2042e = i9 + c2638d.m2042e(getName(), i9);
                for (int i10 = 0; i10 < this.f24355h.size(); i10++) {
                    InterfaceC7842c interfaceC7842c = this.f24355h.get(i10);
                    if (interfaceC7842c instanceof InterfaceC2639e) {
                        ((InterfaceC2639e) interfaceC7842c).mo2049g(c2638d, iM2042e, list, c2638d2);
                    }
                }
            }
        }
    }

    public C7843d(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, String str, boolean z9, List<InterfaceC7842c> list, @Nullable C5666l c5666l) {
        this.f24348a = new C7793a();
        this.f24349b = new RectF();
        this.f24350c = new Matrix();
        this.f24351d = new Path();
        this.f24352e = new RectF();
        this.f24353f = str;
        this.f24356i = lottieDrawable;
        this.f24354g = z9;
        this.f24355h = list;
        if (c5666l != null) {
            p pVarM19068b = c5666l.m19068b();
            this.f24358k = pVarM19068b;
            pVarM19068b.a(abstractC3160a);
            this.f24358k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC7842c interfaceC7842c = list.get(size);
            if (interfaceC7842c instanceof InterfaceC7849j) {
                arrayList.add((InterfaceC7849j) interfaceC7842c);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC7849j) arrayList.get(size2)).mo25909b(list.listIterator(list.size()));
        }
    }
}
