package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C3665e;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0016q;
import p054c0.C3043d;
import p500d0.C32330b;
import p561f0.C32933d;
import p641i0.C33739j;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.model.layer.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3686b extends AbstractC3685a {

    /* renamed from: H */
    @Nullable
    public AbstractC0000a<Float, Float> f7162H;

    /* renamed from: I */
    public final List<AbstractC3685a> f7163I;

    /* renamed from: J */
    public final RectF f7164J;

    /* renamed from: K */
    public final RectF f7165K;

    /* renamed from: L */
    public final Paint f7166L;

    /* renamed from: M */
    @Nullable
    public Boolean f7167M;

    /* renamed from: N */
    @Nullable
    public Boolean f7168N;

    /* renamed from: O */
    public boolean f7169O;

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    /* renamed from: G */
    public void mo9488G(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        for (int i12 = 0; i12 < this.f7163I.size(); i12++) {
            this.f7163I.get(i12).mo4853g(c3043d, i11, list, c3043d2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.model.layer.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7170a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f7170a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7170a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: N */
    public boolean m9515N() {
        if (this.f7168N == null) {
            for (int size = this.f7163I.size() - 1; size >= 0; size--) {
                AbstractC3685a abstractC3685a = this.f7163I.get(size);
                if (abstractC3685a instanceof C32933d) {
                    if (abstractC3685a.m9514z()) {
                        this.f7168N = Boolean.TRUE;
                        return true;
                    }
                } else if ((abstractC3685a instanceof C3686b) && ((C3686b) abstractC3685a).m9515N()) {
                    this.f7168N = Boolean.TRUE;
                    return true;
                }
            }
            this.f7168N = Boolean.FALSE;
        }
        return this.f7168N.booleanValue();
    }

    /* renamed from: O */
    public boolean m9516O() {
        if (this.f7167M == null) {
            if (m9482A()) {
                this.f7167M = Boolean.TRUE;
                return true;
            }
            for (int size = this.f7163I.size() - 1; size >= 0; size--) {
                if (this.f7163I.get(size).m9482A()) {
                    this.f7167M = Boolean.TRUE;
                    return true;
                }
            }
            this.f7167M = Boolean.FALSE;
        }
        return this.f7167M.booleanValue();
    }

    /* renamed from: P */
    public void m9517P(boolean z11) {
        this.f7169O = z11;
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    /* renamed from: t */
    public void mo9509t(Canvas canvas, Matrix matrix, int i11) {
        C3665e.m9360a("CompositionLayer#draw");
        this.f7165K.set(0.0f, 0.0f, this.f7150q.m9466l(), this.f7150q.m9465k());
        matrix.mapRect(this.f7165K);
        boolean z11 = this.f7149p.m9332l0() && this.f7163I.size() > 1 && i11 != 255;
        if (z11) {
            this.f7166L.setAlpha(i11);
            C33739j.m136681n(canvas, this.f7165K, this.f7166L);
        } else {
            canvas.save();
        }
        if (z11) {
            i11 = 255;
        }
        for (int size = this.f7163I.size() - 1; size >= 0; size--) {
            if (((this.f7169O || !"__container".equals(this.f7150q.m9463i())) && !this.f7165K.isEmpty()) ? canvas.clipRect(this.f7165K) : true) {
                this.f7163I.get(size).mo9496c(canvas, matrix, i11);
            }
        }
        canvas.restore();
        C3665e.m9361b("CompositionLayer#draw");
    }

    public C3686b(LottieDrawable lottieDrawable, Layer layer, List<Layer> list, C3677k c3677k) {
        int i11;
        AbstractC3685a abstractC3685a;
        super(lottieDrawable, layer);
        this.f7163I = new ArrayList();
        this.f7164J = new RectF();
        this.f7165K = new RectF();
        this.f7166L = new Paint();
        this.f7169O = true;
        C32330b c32330bM9475u = layer.m9475u();
        if (c32330bM9475u != null) {
            AbstractC0000a<Float, Float> abstractC0000aMo131785a = c32330bM9475u.mo131785a();
            this.f7162H = abstractC0000aMo131785a;
            m9498i(abstractC0000aMo131785a);
            this.f7162H.m17a(this);
        } else {
            this.f7162H = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(c3677k.m9378k().size());
        int size = list.size() - 1;
        AbstractC3685a abstractC3685a2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = list.get(size);
            AbstractC3685a abstractC3685aM9481u = AbstractC3685a.m9481u(this, layer2, lottieDrawable, c3677k);
            if (abstractC3685aM9481u != null) {
                longSparseArray.put(abstractC3685aM9481u.m9513y().m9458d(), abstractC3685aM9481u);
                if (abstractC3685a2 != null) {
                    abstractC3685a2.m9489H(abstractC3685aM9481u);
                    abstractC3685a2 = null;
                } else {
                    this.f7163I.add(0, abstractC3685aM9481u);
                    int i12 = a.f7170a[layer2.m9462h().ordinal()];
                    if (i12 == 1 || i12 == 2) {
                        abstractC3685a2 = abstractC3685aM9481u;
                    }
                }
            }
            size--;
        }
        for (i11 = 0; i11 < longSparseArray.size(); i11++) {
            AbstractC3685a abstractC3685a3 = (AbstractC3685a) longSparseArray.get(longSparseArray.keyAt(i11));
            if (abstractC3685a3 != null && (abstractC3685a = (AbstractC3685a) longSparseArray.get(abstractC3685a3.m9513y().m9464j())) != null) {
                abstractC3685a3.m9491J(abstractC3685a);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    /* renamed from: I */
    public void mo9490I(boolean z11) {
        super.mo9490I(z11);
        Iterator<AbstractC3685a> it = this.f7163I.iterator();
        while (it.hasNext()) {
            it.next().mo9490I(z11);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    /* renamed from: K */
    public void mo9492K(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        super.mo9492K(f11);
        if (this.f7162H != null) {
            f11 = ((this.f7162H.mo24h().floatValue() * this.f7150q.m9456b().m9376i()) - this.f7150q.m9456b().m9385r()) / (this.f7149p.m9289N().m9372e() + 0.01f);
        }
        if (this.f7162H == null) {
            f11 -= this.f7150q.m9472r();
        }
        if (this.f7150q.m9476v() != 0.0f && !"__container".equals(this.f7150q.m9463i())) {
            f11 /= this.f7150q.m9476v();
        }
        for (int size = this.f7163I.size() - 1; size >= 0; size--) {
            this.f7163I.get(size).mo9492K(f11);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a, p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        super.mo9495a(rectF, matrix, z11);
        for (int size = this.f7163I.size() - 1; size >= 0; size--) {
            this.f7164J.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f7163I.get(size).mo9495a(this.f7164J, this.f7148o, true);
            rectF.union(this.f7164J);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a, p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        super.mo4852d(t11, c35007j);
        if (t11 == InterfaceC3708s0.f7272E) {
            if (c35007j == null) {
                AbstractC0000a<Float, Float> abstractC0000a = this.f7162H;
                if (abstractC0000a != null) {
                    abstractC0000a.m30n(null);
                    return;
                }
                return;
            }
            C0016q c0016q = new C0016q(c35007j);
            this.f7162H = c0016q;
            c0016q.m17a(this);
            m9498i(this.f7162H);
        }
    }
}
