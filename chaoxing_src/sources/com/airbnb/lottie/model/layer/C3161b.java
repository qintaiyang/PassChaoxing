package com.airbnb.lottie.model.layer;

import a0.q;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C3140e;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;
import com.baidu.mapapi.map.WeightedLatLng;
import j0.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p024c0.C2638d;
import p178d0.C5656b;
import p201f0.C5828d;
import p232i0.C6006j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.model.layer.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3161b extends AbstractC3160a {

    /* renamed from: H */
    @Nullable
    public a0.a<Float, Float> f5435H;

    /* renamed from: I */
    public final List<AbstractC3160a> f5436I;

    /* renamed from: J */
    public final RectF f5437J;

    /* renamed from: K */
    public final RectF f5438K;

    /* renamed from: L */
    public final Paint f5439L;

    /* renamed from: M */
    @Nullable
    public Boolean f5440M;

    /* renamed from: N */
    @Nullable
    public Boolean f5441N;

    /* renamed from: O */
    public boolean f5442O;

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    /* renamed from: G */
    public void mo6199G(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2) {
        for (int i10 = 0; i10 < this.f5436I.size(); i10++) {
            this.f5436I.get(i10).mo2049g(c2638d, i9, list, c2638d2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.model.layer.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5443a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f5443a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5443a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: N */
    public boolean m6227N() {
        if (this.f5441N == null) {
            for (int size = this.f5436I.size() - 1; size >= 0; size--) {
                AbstractC3160a abstractC3160a = this.f5436I.get(size);
                if (abstractC3160a instanceof C5828d) {
                    if (abstractC3160a.m6226z()) {
                        this.f5441N = Boolean.TRUE;
                        return true;
                    }
                } else if ((abstractC3160a instanceof C3161b) && ((C3161b) abstractC3160a).m6227N()) {
                    this.f5441N = Boolean.TRUE;
                    return true;
                }
            }
            this.f5441N = Boolean.FALSE;
        }
        return this.f5441N.booleanValue();
    }

    /* renamed from: O */
    public boolean m6228O() {
        if (this.f5440M == null) {
            if (m6193A()) {
                this.f5440M = Boolean.TRUE;
                return true;
            }
            for (int size = this.f5436I.size() - 1; size >= 0; size--) {
                if (this.f5436I.get(size).m6193A()) {
                    this.f5440M = Boolean.TRUE;
                    return true;
                }
            }
            this.f5440M = Boolean.FALSE;
        }
        return this.f5440M.booleanValue();
    }

    /* renamed from: P */
    public void m6229P(boolean z9) {
        this.f5442O = z9;
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    /* renamed from: t */
    public void mo6221t(Canvas canvas, Matrix matrix, int i9) {
        C3140e.m6071a("CompositionLayer#draw");
        this.f5438K.set(0.0f, 0.0f, this.f5423q.m6177l(), this.f5423q.m6176k());
        matrix.mapRect(this.f5438K);
        boolean z9 = this.f5422p.m6042l0() && this.f5436I.size() > 1 && i9 != 255;
        if (z9) {
            this.f5439L.setAlpha(i9);
            C6006j.m20252n(canvas, this.f5438K, this.f5439L);
        } else {
            canvas.save();
        }
        if (z9) {
            i9 = 255;
        }
        for (int size = this.f5436I.size() - 1; size >= 0; size--) {
            if (((this.f5442O || !"__container".equals(this.f5423q.m6174i())) && !this.f5438K.isEmpty()) ? canvas.clipRect(this.f5438K) : true) {
                this.f5436I.get(size).mo6207c(canvas, matrix, i9);
            }
        }
        canvas.restore();
        C3140e.m6072b("CompositionLayer#draw");
    }

    public C3161b(LottieDrawable lottieDrawable, Layer layer, List<Layer> list, C3152k c3152k) {
        int i9;
        AbstractC3160a abstractC3160a;
        super(lottieDrawable, layer);
        this.f5436I = new ArrayList();
        this.f5437J = new RectF();
        this.f5438K = new RectF();
        this.f5439L = new Paint();
        this.f5442O = true;
        C5656b c5656bM6186u = layer.m6186u();
        if (c5656bM6186u != null) {
            a0.a<Float, Float> aVarMo19064a = c5656bM6186u.mo19064a();
            this.f5435H = aVarMo19064a;
            m6210i(aVarMo19064a);
            this.f5435H.a(this);
        } else {
            this.f5435H = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(c3152k.m6089k().size());
        int size = list.size() - 1;
        AbstractC3160a abstractC3160a2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = list.get(size);
            AbstractC3160a abstractC3160aM6192u = AbstractC3160a.m6192u(this, layer2, lottieDrawable, c3152k);
            if (abstractC3160aM6192u != null) {
                longSparseArray.put(abstractC3160aM6192u.m6225y().m6169d(), abstractC3160aM6192u);
                if (abstractC3160a2 != null) {
                    abstractC3160a2.m6200H(abstractC3160aM6192u);
                    abstractC3160a2 = null;
                } else {
                    this.f5436I.add(0, abstractC3160aM6192u);
                    int i10 = a.f5443a[layer2.m6173h().ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        abstractC3160a2 = abstractC3160aM6192u;
                    }
                }
            }
            size--;
        }
        for (i9 = 0; i9 < longSparseArray.size(); i9++) {
            AbstractC3160a abstractC3160a3 = (AbstractC3160a) longSparseArray.get(longSparseArray.keyAt(i9));
            if (abstractC3160a3 != null && (abstractC3160a = (AbstractC3160a) longSparseArray.get(abstractC3160a3.m6225y().m6175j())) != null) {
                abstractC3160a3.m6202J(abstractC3160a);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    /* renamed from: I */
    public void mo6201I(boolean z9) {
        super.mo6201I(z9);
        Iterator<AbstractC3160a> it = this.f5436I.iterator();
        while (it.hasNext()) {
            it.next().mo6201I(z9);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    /* renamed from: K */
    public void mo6203K(@FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY) float f10) {
        super.mo6203K(f10);
        if (this.f5435H != null) {
            f10 = ((((Float) this.f5435H.h()).floatValue() * this.f5423q.m6167b().m6087i()) - this.f5423q.m6167b().m6096r()) / (this.f5422p.m5999N().m6083e() + 0.01f);
        }
        if (this.f5435H == null) {
            f10 -= this.f5423q.m6183r();
        }
        if (this.f5423q.m6187v() != 0.0f && !"__container".equals(this.f5423q.m6174i())) {
            f10 /= this.f5423q.m6187v();
        }
        for (int size = this.f5436I.size() - 1; size >= 0; size--) {
            this.f5436I.get(size).mo6203K(f10);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a, p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        super.mo6206a(rectF, matrix, z9);
        for (int size = this.f5436I.size() - 1; size >= 0; size--) {
            this.f5437J.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f5436I.get(size).mo6206a(this.f5437J, this.f5421o, true);
            rectF.union(this.f5437J);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a, p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        super.mo2048d(t9, jVar);
        if (t9 == InterfaceC3183s0.f5545E) {
            if (jVar == null) {
                a0.a<Float, Float> aVar = this.f5435H;
                if (aVar != null) {
                    aVar.n((j) null);
                    return;
                }
                return;
            }
            q qVar = new q(jVar);
            this.f5435H = qVar;
            qVar.a(this);
            m6210i(this.f5435H);
        }
    }
}
