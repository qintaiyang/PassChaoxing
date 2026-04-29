package p407z;

import a0.a;
import a0.q;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.C3159a;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import j0.j;
import p190e0.C5781d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7848i extends AbstractC7840a {

    /* renamed from: C */
    public static final int f24403C = 32;

    /* renamed from: A */
    public final a<PointF, PointF> f24404A;

    /* renamed from: B */
    @Nullable
    public q f24405B;

    /* renamed from: r */
    public final String f24406r;

    /* renamed from: s */
    public final boolean f24407s;

    /* renamed from: t */
    public final LongSparseArray<LinearGradient> f24408t;

    /* renamed from: u */
    public final LongSparseArray<RadialGradient> f24409u;

    /* renamed from: v */
    public final RectF f24410v;

    /* renamed from: w */
    public final GradientType f24411w;

    /* renamed from: x */
    public final int f24412x;

    /* renamed from: y */
    public final a<C5781d, C5781d> f24413y;

    /* renamed from: z */
    public final a<PointF, PointF> f24414z;

    @Override // p407z.AbstractC7840a, p407z.InterfaceC7844e
    /* renamed from: c */
    public void mo6207c(Canvas canvas, Matrix matrix, int i9) {
        if (this.f24407s) {
            return;
        }
        mo6206a(this.f24410v, matrix, false);
        Shader shaderM25907l = this.f24411w == GradientType.LINEAR ? m25907l() : m25908m();
        shaderM25907l.setLocalMatrix(matrix);
        this.f24336i.setShader(shaderM25907l);
        super.mo6207c(canvas, matrix, i9);
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24406r;
    }

    /* renamed from: j */
    public final int[] m25905j(int[] iArr) {
        q qVar = this.f24405B;
        if (qVar != null) {
            Integer[] numArr = (Integer[]) qVar.h();
            int i9 = 0;
            if (iArr.length == numArr.length) {
                while (i9 < iArr.length) {
                    iArr[i9] = numArr[i9].intValue();
                    i9++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i9 < numArr.length) {
                    iArr[i9] = numArr[i9].intValue();
                    i9++;
                }
            }
        }
        return iArr;
    }

    /* renamed from: k */
    public final int m25906k() {
        int iRound = Math.round(this.f24414z.f() * this.f24412x);
        int iRound2 = Math.round(this.f24404A.f() * this.f24412x);
        int iRound3 = Math.round(this.f24413y.f() * this.f24412x);
        int i9 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i9 = i9 * 31 * iRound2;
        }
        return iRound3 != 0 ? i9 * 31 * iRound3 : i9;
    }

    public C7848i(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, C3159a c3159a) {
        super(lottieDrawable, abstractC3160a, c3159a.m6153b().toPaintCap(), c3159a.m6158g().toPaintJoin(), c3159a.m6160i(), c3159a.m6162k(), c3159a.m6164m(), c3159a.m6159h(), c3159a.m6154c());
        this.f24408t = new LongSparseArray<>();
        this.f24409u = new LongSparseArray<>();
        this.f24410v = new RectF();
        this.f24406r = c3159a.m6161j();
        this.f24411w = c3159a.m6157f();
        this.f24407s = c3159a.m6165n();
        this.f24412x = (int) (lottieDrawable.m5999N().m6082d() / 32.0f);
        a<C5781d, C5781d> aVarMo19064a = c3159a.m6156e().mo19064a();
        this.f24413y = aVarMo19064a;
        aVarMo19064a.a(this);
        abstractC3160a.m6210i(aVarMo19064a);
        a<PointF, PointF> aVarMo19064a2 = c3159a.m6163l().mo19064a();
        this.f24414z = aVarMo19064a2;
        aVarMo19064a2.a(this);
        abstractC3160a.m6210i(aVarMo19064a2);
        a<PointF, PointF> aVarMo19064a3 = c3159a.m6155d().mo19064a();
        this.f24404A = aVarMo19064a3;
        aVarMo19064a3.a(this);
        abstractC3160a.m6210i(aVarMo19064a3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p407z.AbstractC7840a, p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        super.mo2048d(t9, jVar);
        if (t9 == InterfaceC3183s0.f5552L) {
            a<?, ?> aVar = this.f24405B;
            if (aVar != null) {
                this.f24333f.m6198F(aVar);
            }
            if (jVar == null) {
                this.f24405B = null;
                return;
            }
            q qVar = new q(jVar);
            this.f24405B = qVar;
            qVar.a(this);
            this.f24333f.m6210i(this.f24405B);
        }
    }

    /* renamed from: l */
    public final LinearGradient m25907l() {
        long jM25906k = m25906k();
        LinearGradient linearGradient = this.f24408t.get(jM25906k);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f24414z.h();
        PointF pointF2 = (PointF) this.f24404A.h();
        C5781d c5781d = (C5781d) this.f24413y.h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m25905j(c5781d.m19361a()), c5781d.m19362b(), Shader.TileMode.CLAMP);
        this.f24408t.put(jM25906k, linearGradient2);
        return linearGradient2;
    }

    /* renamed from: m */
    public final RadialGradient m25908m() {
        long jM25906k = m25906k();
        RadialGradient radialGradient = this.f24409u.get(jM25906k);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f24414z.h();
        PointF pointF2 = (PointF) this.f24404A.h();
        C5781d c5781d = (C5781d) this.f24413y.h();
        int[] iArrM25905j = m25905j(c5781d.m19361a());
        float[] fArrM19362b = c5781d.m19362b();
        RadialGradient radialGradient2 = new RadialGradient(pointF.x, pointF.y, (float) Math.hypot(pointF2.x - r7, pointF2.y - r8), iArrM25905j, fArrM19362b, Shader.TileMode.CLAMP);
        this.f24409u.put(jM25906k, radialGradient2);
        return radialGradient2;
    }
}
