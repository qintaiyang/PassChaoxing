package p1140z;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.C3684a;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import p001a0.AbstractC0000a;
import p001a0.C0016q;
import p531e0.C32673d;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41804i extends AbstractC41796a {

    /* renamed from: C */
    public static final int f151663C = 32;

    /* renamed from: A */
    public final AbstractC0000a<PointF, PointF> f151664A;

    /* renamed from: B */
    @Nullable
    public C0016q f151665B;

    /* renamed from: r */
    public final String f151666r;

    /* renamed from: s */
    public final boolean f151667s;

    /* renamed from: t */
    public final LongSparseArray<LinearGradient> f151668t;

    /* renamed from: u */
    public final LongSparseArray<RadialGradient> f151669u;

    /* renamed from: v */
    public final RectF f151670v;

    /* renamed from: w */
    public final GradientType f151671w;

    /* renamed from: x */
    public final int f151672x;

    /* renamed from: y */
    public final AbstractC0000a<C32673d, C32673d> f151673y;

    /* renamed from: z */
    public final AbstractC0000a<PointF, PointF> f151674z;

    @Override // p1140z.AbstractC41796a, p1140z.InterfaceC41800e
    /* renamed from: c */
    public void mo9496c(Canvas canvas, Matrix matrix, int i11) {
        if (this.f151667s) {
            return;
        }
        mo9495a(this.f151670v, matrix, false);
        Shader shaderM169084l = this.f151671w == GradientType.LINEAR ? m169084l() : m169085m();
        shaderM169084l.setLocalMatrix(matrix);
        this.f151596i.setShader(shaderM169084l);
        super.mo9496c(canvas, matrix, i11);
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151666r;
    }

    /* renamed from: j */
    public final int[] m169082j(int[] iArr) {
        C0016q c0016q = this.f151665B;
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

    /* renamed from: k */
    public final int m169083k() {
        int iRound = Math.round(this.f151674z.m22f() * this.f151672x);
        int iRound2 = Math.round(this.f151664A.m22f() * this.f151672x);
        int iRound3 = Math.round(this.f151673y.m22f() * this.f151672x);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }

    public C41804i(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, C3684a c3684a) {
        super(lottieDrawable, abstractC3685a, c3684a.m9442b().toPaintCap(), c3684a.m9447g().toPaintJoin(), c3684a.m9449i(), c3684a.m9451k(), c3684a.m9453m(), c3684a.m9448h(), c3684a.m9443c());
        this.f151668t = new LongSparseArray<>();
        this.f151669u = new LongSparseArray<>();
        this.f151670v = new RectF();
        this.f151666r = c3684a.m9450j();
        this.f151671w = c3684a.m9446f();
        this.f151667s = c3684a.m9454n();
        this.f151672x = (int) (lottieDrawable.m9289N().m9371d() / 32.0f);
        AbstractC0000a<C32673d, C32673d> abstractC0000aMo131785a = c3684a.m9445e().mo131785a();
        this.f151673y = abstractC0000aMo131785a;
        abstractC0000aMo131785a.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a);
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a2 = c3684a.m9452l().mo131785a();
        this.f151674z = abstractC0000aMo131785a2;
        abstractC0000aMo131785a2.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a2);
        AbstractC0000a<PointF, PointF> abstractC0000aMo131785a3 = c3684a.m9444d().mo131785a();
        this.f151664A = abstractC0000aMo131785a3;
        abstractC0000aMo131785a3.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p1140z.AbstractC41796a, p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        super.mo4852d(t11, c35007j);
        if (t11 == InterfaceC3708s0.f7279L) {
            C0016q c0016q = this.f151665B;
            if (c0016q != null) {
                this.f151593f.m9487F(c0016q);
            }
            if (c35007j == null) {
                this.f151665B = null;
                return;
            }
            C0016q c0016q2 = new C0016q(c35007j);
            this.f151665B = c0016q2;
            c0016q2.m17a(this);
            this.f151593f.m9498i(this.f151665B);
        }
    }

    /* renamed from: l */
    public final LinearGradient m169084l() {
        long jM169083k = m169083k();
        LinearGradient linearGradient = this.f151668t.get(jM169083k);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFMo24h = this.f151674z.mo24h();
        PointF pointFMo24h2 = this.f151664A.mo24h();
        C32673d c32673dMo24h = this.f151673y.mo24h();
        LinearGradient linearGradient2 = new LinearGradient(pointFMo24h.x, pointFMo24h.y, pointFMo24h2.x, pointFMo24h2.y, m169082j(c32673dMo24h.m132843a()), c32673dMo24h.m132844b(), Shader.TileMode.CLAMP);
        this.f151668t.put(jM169083k, linearGradient2);
        return linearGradient2;
    }

    /* renamed from: m */
    public final RadialGradient m169085m() {
        long jM169083k = m169083k();
        RadialGradient radialGradient = this.f151669u.get(jM169083k);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFMo24h = this.f151674z.mo24h();
        PointF pointFMo24h2 = this.f151664A.mo24h();
        C32673d c32673dMo24h = this.f151673y.mo24h();
        int[] iArrM169082j = m169082j(c32673dMo24h.m132843a());
        float[] fArrM132844b = c32673dMo24h.m132844b();
        RadialGradient radialGradient2 = new RadialGradient(pointFMo24h.x, pointFMo24h.y, (float) Math.hypot(pointFMo24h2.x - r7, pointFMo24h2.y - r8), iArrM169082j, fArrM132844b, Shader.TileMode.CLAMP);
        this.f151669u.put(jM169083k, radialGradient2);
        return radialGradient2;
    }
}
