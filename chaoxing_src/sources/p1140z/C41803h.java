package p1140z;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C3665e;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.ArrayList;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0002c;
import p001a0.C0016q;
import p054c0.C3043d;
import p1105y.C41500a;
import p531e0.C32673d;
import p531e0.C32674e;
import p641i0.C33738i;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41803h implements InterfaceC41800e, AbstractC0000a.b, InterfaceC41806k {

    /* renamed from: v */
    public static final int f151641v = 32;

    /* renamed from: a */
    @NonNull
    public final String f151642a;

    /* renamed from: b */
    public final boolean f151643b;

    /* renamed from: c */
    public final AbstractC3685a f151644c;

    /* renamed from: d */
    public final LongSparseArray<LinearGradient> f151645d = new LongSparseArray<>();

    /* renamed from: e */
    public final LongSparseArray<RadialGradient> f151646e = new LongSparseArray<>();

    /* renamed from: f */
    public final Path f151647f;

    /* renamed from: g */
    public final Paint f151648g;

    /* renamed from: h */
    public final RectF f151649h;

    /* renamed from: i */
    public final List<InterfaceC41809n> f151650i;

    /* renamed from: j */
    public final GradientType f151651j;

    /* renamed from: k */
    public final AbstractC0000a<C32673d, C32673d> f151652k;

    /* renamed from: l */
    public final AbstractC0000a<Integer, Integer> f151653l;

    /* renamed from: m */
    public final AbstractC0000a<PointF, PointF> f151654m;

    /* renamed from: n */
    public final AbstractC0000a<PointF, PointF> f151655n;

    /* renamed from: o */
    @Nullable
    public AbstractC0000a<ColorFilter, ColorFilter> f151656o;

    /* renamed from: p */
    @Nullable
    public C0016q f151657p;

    /* renamed from: q */
    public final LottieDrawable f151658q;

    /* renamed from: r */
    public final int f151659r;

    /* renamed from: s */
    @Nullable
    public AbstractC0000a<Float, Float> f151660s;

    /* renamed from: t */
    public float f151661t;

    /* renamed from: u */
    @Nullable
    public C0002c f151662u;

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            InterfaceC41798c interfaceC41798c = list2.get(i11);
            if (interfaceC41798c instanceof InterfaceC41809n) {
                this.f151650i.add((InterfaceC41809n) interfaceC41798c);
            }
        }
    }

    /* renamed from: b */
    private int[] m169078b(int[] iArr) {
        C0016q c0016q = this.f151657p;
        if (c0016q != null) {
            Integer[] numArr = (Integer[]) c0016q.mo24h();
            int i11 = 0;
            if (iArr.length == numArr.length) {
                while (i11 < iArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i11 < numArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            }
        }
        return iArr;
    }

    /* renamed from: i */
    private int m169079i() {
        int iRound = Math.round(this.f151654m.m22f() * this.f151659r);
        int iRound2 = Math.round(this.f151655n.m22f() * this.f151659r);
        int iRound3 = Math.round(this.f151652k.m22f() * this.f151659r);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        this.f151647f.reset();
        for (int i11 = 0; i11 < this.f151650i.size(); i11++) {
            this.f151647f.addPath(this.f151650i.get(i11).getPath(), matrix);
        }
        this.f151647f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: c */
    public void mo9496c(Canvas canvas, Matrix matrix, int i11) {
        if (this.f151643b) {
            return;
        }
        C3665e.m9360a("GradientFillContent#draw");
        this.f151647f.reset();
        for (int i12 = 0; i12 < this.f151650i.size(); i12++) {
            this.f151647f.addPath(this.f151650i.get(i12).getPath(), matrix);
        }
        this.f151647f.computeBounds(this.f151649h, false);
        Shader shaderM169080j = this.f151651j == GradientType.LINEAR ? m169080j() : m169081k();
        shaderM169080j.setLocalMatrix(matrix);
        this.f151648g.setShader(shaderM169080j);
        AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f151656o;
        if (abstractC0000a != null) {
            this.f151648g.setColorFilter(abstractC0000a.mo24h());
        }
        AbstractC0000a<Float, Float> abstractC0000a2 = this.f151660s;
        if (abstractC0000a2 != null) {
            float fFloatValue = abstractC0000a2.mo24h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f151648g.setMaskFilter(null);
            } else if (fFloatValue != this.f151661t) {
                this.f151648g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f151661t = fFloatValue;
        }
        C0002c c0002c = this.f151662u;
        if (c0002c != null) {
            c0002c.m41a(this.f151648g);
        }
        this.f151648g.setAlpha(C33738i.m136658d((int) ((((i11 / 255.0f) * this.f151653l.mo24h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f151647f, this.f151648g);
        C3665e.m9361b("GradientFillContent#draw");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        C0002c c0002c;
        C0002c c0002c2;
        C0002c c0002c3;
        C0002c c0002c4;
        C0002c c0002c5;
        if (t11 == InterfaceC3708s0.f7286d) {
            this.f151653l.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7278K) {
            AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f151656o;
            if (abstractC0000a != null) {
                this.f151644c.m9487F(abstractC0000a);
            }
            if (c35007j == null) {
                this.f151656o = null;
                return;
            }
            C0016q c0016q = new C0016q(c35007j);
            this.f151656o = c0016q;
            c0016q.m17a(this);
            this.f151644c.m9498i(this.f151656o);
            return;
        }
        if (t11 == InterfaceC3708s0.f7279L) {
            C0016q c0016q2 = this.f151657p;
            if (c0016q2 != null) {
                this.f151644c.m9487F(c0016q2);
            }
            if (c35007j == null) {
                this.f151657p = null;
                return;
            }
            this.f151645d.clear();
            this.f151646e.clear();
            C0016q c0016q3 = new C0016q(c35007j);
            this.f151657p = c0016q3;
            c0016q3.m17a(this);
            this.f151644c.m9498i(this.f151657p);
            return;
        }
        if (t11 == InterfaceC3708s0.f7292j) {
            AbstractC0000a<Float, Float> abstractC0000a2 = this.f151660s;
            if (abstractC0000a2 != null) {
                abstractC0000a2.m30n(c35007j);
                return;
            }
            C0016q c0016q4 = new C0016q(c35007j);
            this.f151660s = c0016q4;
            c0016q4.m17a(this);
            this.f151644c.m9498i(this.f151660s);
            return;
        }
        if (t11 == InterfaceC3708s0.f7287e && (c0002c5 = this.f151662u) != null) {
            c0002c5.m42b(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7274G && (c0002c4 = this.f151662u) != null) {
            c0002c4.m45f(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7275H && (c0002c3 = this.f151662u) != null) {
            c0002c3.m43c(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7276I && (c0002c2 = this.f151662u) != null) {
            c0002c2.m44d(c35007j);
        } else {
            if (t11 != InterfaceC3708s0.f7277J || (c0002c = this.f151662u) == null) {
                return;
            }
            c0002c.m46g(c35007j);
        }
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        this.f151658q.invalidateSelf();
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151642a;
    }

    public C41803h(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, C32674e c32674e) {
        Path path = new Path();
        this.f151647f = path;
        this.f151648g = new C41500a(1);
        this.f151649h = new RectF();
        this.f151650i = new ArrayList();
        this.f151661t = 0.0f;
        this.f151644c = abstractC3685a;
        this.f151642a = c32674e.m132851f();
        this.f151643b = c32674e.m132854i();
        this.f151658q = lottieDrawable;
        this.f151651j = c32674e.m132850e();
        path.setFillType(c32674e.m132848c());
        this.f151659r = (int) (lottieDrawable.m9289N().m9371d() / 32.0f);
        AbstractC0000a<C32673d, C32673d> abstractC0000aMo131785a = c32674e.m132849d().mo131785a();
        this.f151652k = abstractC0000aMo131785a;
        abstractC0000aMo131785a.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a);
        AbstractC0000a<Integer, Integer> abstractC0000aMo131785a2 = c32674e.m132852g().mo131785a();
        this.f151653l = abstractC0000aMo131785a2;
        abstractC0000aMo131785a2.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a2);
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a3 = c32674e.m132853h().mo131785a();
        this.f151654m = abstractC0000aMo131785a3;
        abstractC0000aMo131785a3.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a3);
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a4 = c32674e.m132847b().mo131785a();
        this.f151655n = abstractC0000aMo131785a4;
        abstractC0000aMo131785a4.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a4);
        if (abstractC3685a.mo9510v() != null) {
            AbstractC0000a<Float, Float> abstractC0000aMo131785a5 = abstractC3685a.mo9510v().m132837a().mo131785a();
            this.f151660s = abstractC0000aMo131785a5;
            abstractC0000aMo131785a5.m17a(this);
            abstractC3685a.m9498i(this.f151660s);
        }
        if (abstractC3685a.mo9512x() != null) {
            this.f151662u = new C0002c(this, abstractC3685a, abstractC3685a.mo9512x());
        }
    }

    /* renamed from: j */
    private LinearGradient m169080j() {
        long jM169079i = m169079i();
        LinearGradient linearGradient = this.f151645d.get(jM169079i);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFMo24h = this.f151654m.mo24h();
        PointF pointFMo24h2 = this.f151655n.mo24h();
        C32673d c32673dMo24h = this.f151652k.mo24h();
        LinearGradient linearGradient2 = new LinearGradient(pointFMo24h.x, pointFMo24h.y, pointFMo24h2.x, pointFMo24h2.y, m169078b(c32673dMo24h.m132843a()), c32673dMo24h.m132844b(), Shader.TileMode.CLAMP);
        this.f151645d.put(jM169079i, linearGradient2);
        return linearGradient2;
    }

    /* renamed from: k */
    private RadialGradient m169081k() {
        float f11;
        long jM169079i = m169079i();
        RadialGradient radialGradient = this.f151646e.get(jM169079i);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFMo24h = this.f151654m.mo24h();
        PointF pointFMo24h2 = this.f151655n.mo24h();
        C32673d c32673dMo24h = this.f151652k.mo24h();
        int[] iArrM169078b = m169078b(c32673dMo24h.m132843a());
        float[] fArrM132844b = c32673dMo24h.m132844b();
        float f12 = pointFMo24h.x;
        float f13 = pointFMo24h.y;
        float fHypot = (float) Math.hypot(pointFMo24h2.x - f12, pointFMo24h2.y - f13);
        if (fHypot <= 0.0f) {
            f11 = 0.001f;
        } else {
            f11 = fHypot;
        }
        RadialGradient radialGradient2 = new RadialGradient(f12, f13, f11, iArrM169078b, fArrM132844b, Shader.TileMode.CLAMP);
        this.f151646e.put(jM169079i, radialGradient2);
        return radialGradient2;
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: g */
    public void mo4853g(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        C33738i.m136667m(c3043d, i11, list, c3043d2, this);
    }
}
