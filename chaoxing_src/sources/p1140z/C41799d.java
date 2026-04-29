package p1140z;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.ArrayList;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0015p;
import p054c0.C3043d;
import p054c0.InterfaceC3044e;
import p1105y.C41500a;
import p500d0.C32340l;
import p531e0.C32680k;
import p531e0.InterfaceC32672c;
import p641i0.C33739j;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41799d implements InterfaceC41800e, InterfaceC41809n, AbstractC0000a.b, InterfaceC3044e {

    /* renamed from: a */
    public final Paint f151608a;

    /* renamed from: b */
    public final RectF f151609b;

    /* renamed from: c */
    public final Matrix f151610c;

    /* renamed from: d */
    public final Path f151611d;

    /* renamed from: e */
    public final RectF f151612e;

    /* renamed from: f */
    public final String f151613f;

    /* renamed from: g */
    public final boolean f151614g;

    /* renamed from: h */
    public final List<InterfaceC41798c> f151615h;

    /* renamed from: i */
    public final LottieDrawable f151616i;

    /* renamed from: j */
    @Nullable
    public List<InterfaceC41809n> f151617j;

    /* renamed from: k */
    @Nullable
    public C0015p f151618k;

    public C41799d(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, C32680k c32680k) {
        this(lottieDrawable, abstractC3685a, c32680k.m132879c(), c32680k.m132880d(), m169072b(lottieDrawable, abstractC3685a, c32680k.m132878b()), m169073i(c32680k.m132878b()));
    }

    @Nullable
    /* renamed from: i */
    public static C32340l m169073i(List<InterfaceC32672c> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC32672c interfaceC32672c = list.get(i11);
            if (interfaceC32672c instanceof C32340l) {
                return (C32340l) interfaceC32672c;
            }
        }
        return null;
    }

    /* renamed from: l */
    public final boolean m169076l() {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f151615h.size(); i12++) {
            if ((this.f151615h.get(i12) instanceof InterfaceC41800e) && (i11 = i11 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static List<InterfaceC41798c> m169072b(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, List<InterfaceC32672c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC41798c interfaceC41798cMo9411a = list.get(i11).mo9411a(lottieDrawable, abstractC3685a);
            if (interfaceC41798cMo9411a != null) {
                arrayList.add(interfaceC41798cMo9411a);
            }
        }
        return arrayList;
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        this.f151610c.set(matrix);
        C0015p c0015p = this.f151618k;
        if (c0015p != null) {
            this.f151610c.preConcat(c0015p.m79f());
        }
        this.f151612e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f151615h.size() - 1; size >= 0; size--) {
            InterfaceC41798c interfaceC41798c = this.f151615h.get(size);
            if (interfaceC41798c instanceof InterfaceC41800e) {
                ((InterfaceC41800e) interfaceC41798c).mo9495a(this.f151612e, this.f151610c, z11);
                rectF.union(this.f151612e);
            }
        }
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: c */
    public void mo9496c(Canvas canvas, Matrix matrix, int i11) {
        if (this.f151614g) {
            return;
        }
        this.f151610c.set(matrix);
        C0015p c0015p = this.f151618k;
        if (c0015p != null) {
            this.f151610c.preConcat(c0015p.m79f());
            i11 = (int) (((((this.f151618k.m81h() == null ? 100 : this.f151618k.m81h().mo24h().intValue()) / 100.0f) * i11) / 255.0f) * 255.0f);
        }
        boolean z11 = this.f151616i.m9332l0() && m169076l() && i11 != 255;
        if (z11) {
            this.f151609b.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo9495a(this.f151609b, this.f151610c, true);
            this.f151608a.setAlpha(i11);
            C33739j.m136681n(canvas, this.f151609b, this.f151608a);
        }
        if (z11) {
            i11 = 255;
        }
        for (int size = this.f151615h.size() - 1; size >= 0; size--) {
            InterfaceC41798c interfaceC41798c = this.f151615h.get(size);
            if (interfaceC41798c instanceof InterfaceC41800e) {
                ((InterfaceC41800e) interfaceC41798c).mo9496c(canvas, this.f151610c, i11);
            }
        }
        if (z11) {
            canvas.restore();
        }
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        C0015p c0015p = this.f151618k;
        if (c0015p != null) {
            c0015p.m76c(t11, c35007j);
        }
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        this.f151616i.invalidateSelf();
    }

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f151615h.size());
        arrayList.addAll(list);
        for (int size = this.f151615h.size() - 1; size >= 0; size--) {
            InterfaceC41798c interfaceC41798c = this.f151615h.get(size);
            interfaceC41798c.mo9497f(arrayList, this.f151615h.subList(0, size));
            arrayList.add(interfaceC41798c);
        }
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151613f;
    }

    @Override // p1140z.InterfaceC41809n
    public Path getPath() {
        this.f151610c.reset();
        C0015p c0015p = this.f151618k;
        if (c0015p != null) {
            this.f151610c.set(c0015p.m79f());
        }
        this.f151611d.reset();
        if (this.f151614g) {
            return this.f151611d;
        }
        for (int size = this.f151615h.size() - 1; size >= 0; size--) {
            InterfaceC41798c interfaceC41798c = this.f151615h.get(size);
            if (interfaceC41798c instanceof InterfaceC41809n) {
                this.f151611d.addPath(((InterfaceC41809n) interfaceC41798c).getPath(), this.f151610c);
            }
        }
        return this.f151611d;
    }

    /* renamed from: j */
    public List<InterfaceC41809n> m169074j() {
        if (this.f151617j == null) {
            this.f151617j = new ArrayList();
            for (int i11 = 0; i11 < this.f151615h.size(); i11++) {
                InterfaceC41798c interfaceC41798c = this.f151615h.get(i11);
                if (interfaceC41798c instanceof InterfaceC41809n) {
                    this.f151617j.add((InterfaceC41809n) interfaceC41798c);
                }
            }
        }
        return this.f151617j;
    }

    /* renamed from: k */
    public Matrix m169075k() {
        C0015p c0015p = this.f151618k;
        if (c0015p != null) {
            return c0015p.m79f();
        }
        this.f151610c.reset();
        return this.f151610c;
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: g */
    public void mo4853g(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        if (c3043d.m4849h(getName(), i11) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                c3043d2 = c3043d2.m4842a(getName());
                if (c3043d.m4844c(getName(), i11)) {
                    list.add(c3043d2.m4851j(this));
                }
            }
            if (c3043d.m4850i(getName(), i11)) {
                int iM4846e = i11 + c3043d.m4846e(getName(), i11);
                for (int i12 = 0; i12 < this.f151615h.size(); i12++) {
                    InterfaceC41798c interfaceC41798c = this.f151615h.get(i12);
                    if (interfaceC41798c instanceof InterfaceC3044e) {
                        ((InterfaceC3044e) interfaceC41798c).mo4853g(c3043d, iM4846e, list, c3043d2);
                    }
                }
            }
        }
    }

    public C41799d(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, String str, boolean z11, List<InterfaceC41798c> list, @Nullable C32340l c32340l) {
        this.f151608a = new C41500a();
        this.f151609b = new RectF();
        this.f151610c = new Matrix();
        this.f151611d = new Path();
        this.f151612e = new RectF();
        this.f151613f = str;
        this.f151616i = lottieDrawable;
        this.f151614g = z11;
        this.f151615h = list;
        if (c32340l != null) {
            C0015p c0015pM131789b = c32340l.m131789b();
            this.f151618k = c0015pM131789b;
            c0015pM131789b.m74a(abstractC3685a);
            this.f151618k.m75b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC41798c interfaceC41798c = list.get(size);
            if (interfaceC41798c instanceof InterfaceC41805j) {
                arrayList.add((InterfaceC41805j) interfaceC41798c);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC41805j) arrayList.get(size2)).mo169086b(list.listIterator(list.size()));
        }
    }
}
