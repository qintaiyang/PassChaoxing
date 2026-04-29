package master.flame.danmaku.danmaku.model.android;

import android.annotation.SuppressLint;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.util.HashMap;
import java.util.Map;
import l70.AbstractC37392b;
import l70.AbstractC37394d;
import l70.C37393c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.danmaku.model.android.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37714a extends AbstractC37392b<Canvas, Typeface> {

    /* renamed from: j */
    public Canvas f139018j;

    /* renamed from: k */
    public int f139019k;

    /* renamed from: l */
    public int f139020l;

    /* renamed from: m */
    public float f139021m;

    /* renamed from: f */
    public Camera f139014f = new Camera();

    /* renamed from: g */
    public Matrix f139015g = new Matrix();

    /* renamed from: h */
    public final a f139016h = new a();

    /* renamed from: i */
    public AbstractC37715b f139017i = new C37716c();

    /* renamed from: n */
    public float f139022n = 1.0f;

    /* renamed from: o */
    public int f139023o = 160;

    /* renamed from: p */
    public float f139024p = 1.0f;

    /* renamed from: q */
    public int f139025q = 0;

    /* renamed from: r */
    public boolean f139026r = true;

    /* renamed from: s */
    public int f139027s = 2048;

    /* renamed from: t */
    public int f139028t = 2048;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.danmaku.model.android.a$a */
    public static class a {

        /* renamed from: B */
        public static final int f139029B = 4;

        /* renamed from: a */
        public float f139031a;

        /* renamed from: c */
        public final TextPaint f139033c;

        /* renamed from: d */
        public final TextPaint f139034d;

        /* renamed from: e */
        public Paint f139035e;

        /* renamed from: f */
        public Paint f139036f;

        /* renamed from: g */
        public Paint f139037g;

        /* renamed from: v */
        public boolean f139052v;

        /* renamed from: b */
        public final Map<Float, Float> f139032b = new HashMap(10);

        /* renamed from: h */
        public int f139038h = 4;

        /* renamed from: i */
        public float f139039i = 4.0f;

        /* renamed from: j */
        public float f139040j = 3.5f;

        /* renamed from: k */
        public float f139041k = 1.0f;

        /* renamed from: l */
        public float f139042l = 1.0f;

        /* renamed from: m */
        public int f139043m = 204;

        /* renamed from: n */
        public boolean f139044n = false;

        /* renamed from: o */
        public boolean f139045o = false;

        /* renamed from: p */
        public boolean f139046p = true;

        /* renamed from: q */
        public boolean f139047q = true;

        /* renamed from: r */
        public boolean f139048r = false;

        /* renamed from: s */
        public boolean f139049s = false;

        /* renamed from: t */
        public boolean f139050t = true;

        /* renamed from: u */
        public boolean f139051u = true;

        /* renamed from: w */
        public int f139053w = C37393c.f137971a;

        /* renamed from: x */
        public float f139054x = 1.0f;

        /* renamed from: y */
        public boolean f139055y = false;

        /* renamed from: z */
        public int f139056z = 0;

        /* renamed from: A */
        public int f139030A = 0;

        /* renamed from: g */
        public void m155103g(AbstractC37394d abstractC37394d, Paint paint, boolean z11) {
            if (this.f139052v) {
                if (z11) {
                    paint.setStyle(this.f139049s ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                    paint.setColor(abstractC37394d.f138005j & 16777215);
                    paint.setAlpha(this.f139049s ? (int) (this.f139043m * (this.f139053w / C37393c.f137971a)) : this.f139053w);
                } else {
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(abstractC37394d.f138002g & 16777215);
                    paint.setAlpha(this.f139053w);
                }
            } else if (z11) {
                paint.setStyle(this.f139049s ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                paint.setColor(abstractC37394d.f138005j & 16777215);
                paint.setAlpha(this.f139049s ? this.f139043m : C37393c.f137971a);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(abstractC37394d.f138002g & 16777215);
                paint.setAlpha(C37393c.f137971a);
            }
            if (abstractC37394d.mo153642n() == 7) {
                paint.setAlpha(abstractC37394d.m153631c());
            }
        }

        /* renamed from: h */
        public final void m155104h(AbstractC37394d abstractC37394d, Paint paint) {
            if (this.f139055y) {
                Float fValueOf = this.f139032b.get(Float.valueOf(abstractC37394d.f138007l));
                if (fValueOf == null || this.f139031a != this.f139054x) {
                    float f11 = this.f139054x;
                    this.f139031a = f11;
                    fValueOf = Float.valueOf(abstractC37394d.f138007l * f11);
                    this.f139032b.put(Float.valueOf(abstractC37394d.f138007l), fValueOf);
                }
                paint.setTextSize(fValueOf.floatValue());
            }
        }

        /* renamed from: i */
        public void m155105i() {
            this.f139032b.clear();
        }

        /* renamed from: j */
        public void m155106j(boolean z11) {
            this.f139047q = this.f139046p;
            this.f139045o = this.f139044n;
            this.f139049s = this.f139048r;
            this.f139051u = this.f139050t;
        }

        /* renamed from: k */
        public Paint m155107k(AbstractC37394d abstractC37394d) {
            this.f139037g.setColor(abstractC37394d.f138008m);
            return this.f139037g;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public TextPaint m155108l(AbstractC37394d abstractC37394d, boolean z11) {
            TextPaint textPaint;
            int i11;
            if (z11) {
                textPaint = this.f139033c;
            } else {
                textPaint = this.f139034d;
                textPaint.set(this.f139033c);
            }
            textPaint.setTextSize(abstractC37394d.f138007l);
            m155104h(abstractC37394d, textPaint);
            if (this.f139045o) {
                float f11 = this.f139039i;
                if (f11 <= 0.0f || (i11 = abstractC37394d.f138005j) == 0) {
                    textPaint.clearShadowLayer();
                } else {
                    textPaint.setShadowLayer(f11, 0.0f, 0.0f, i11);
                }
            }
            textPaint.setAntiAlias(this.f139051u);
            return textPaint;
        }

        /* renamed from: m */
        public float m155109m() {
            boolean z11 = this.f139045o;
            if (z11 && this.f139047q) {
                return Math.max(this.f139039i, this.f139040j);
            }
            if (z11) {
                return this.f139039i;
            }
            if (this.f139047q) {
                return this.f139040j;
            }
            return 0.0f;
        }

        /* renamed from: n */
        public Paint m155110n(AbstractC37394d abstractC37394d) {
            this.f139036f.setColor(abstractC37394d.f138006k);
            return this.f139036f;
        }

        /* renamed from: o */
        public boolean m155111o(AbstractC37394d abstractC37394d) {
            return (this.f139047q || this.f139049s) && this.f139040j > 0.0f && abstractC37394d.f138005j != 0;
        }

        /* renamed from: p */
        public void m155112p(boolean z11) {
            this.f139033c.setFakeBoldText(z11);
        }

        /* renamed from: q */
        public void m155113q(float f11, float f12, int i11) {
            if (this.f139041k == f11 && this.f139042l == f12 && this.f139043m == i11) {
                return;
            }
            if (f11 <= 1.0f) {
                f11 = 1.0f;
            }
            this.f139041k = f11;
            if (f12 <= 1.0f) {
                f12 = 1.0f;
            }
            this.f139042l = f12;
            if (i11 < 0) {
                i11 = 0;
            } else if (i11 > 255) {
                i11 = 255;
            }
            this.f139043m = i11;
        }

        /* renamed from: r */
        public void m155114r(float f11) {
            this.f139055y = f11 != 1.0f;
            this.f139054x = f11;
        }

        /* renamed from: s */
        public void m155115s(float f11) {
            this.f139039i = f11;
        }

        /* renamed from: t */
        public void m155116t(float f11) {
            this.f139033c.setStrokeWidth(f11);
            this.f139040j = f11;
        }

        /* renamed from: u */
        public void m155117u(int i11) {
            this.f139052v = i11 != C37393c.f137971a;
            this.f139053w = i11;
        }

        /* renamed from: v */
        public void m155118v(Typeface typeface) {
            this.f139033c.setTypeface(typeface);
        }

        public a() {
            TextPaint textPaint = new TextPaint();
            this.f139033c = textPaint;
            textPaint.setStrokeWidth(this.f139040j);
            this.f139034d = new TextPaint(textPaint);
            this.f139035e = new Paint();
            Paint paint = new Paint();
            this.f139036f = paint;
            paint.setStrokeWidth(this.f139038h);
            Paint paint2 = this.f139036f;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f139037g = paint3;
            paint3.setStyle(style);
            this.f139037g.setStrokeWidth(4.0f);
        }
    }

    @Override // l70.AbstractC37392b
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public synchronized void mo153614v(AbstractC37394d abstractC37394d, Canvas canvas, float f11, float f12, boolean z11) {
        AbstractC37715b abstractC37715b = this.f139017i;
        if (abstractC37715b != null) {
            abstractC37715b.mo155120d(abstractC37394d, canvas, f11, f12, z11, this.f139016h);
        }
    }

    /* renamed from: J */
    public final synchronized TextPaint m155086J(AbstractC37394d abstractC37394d, boolean z11) {
        return this.f139016h.m155108l(abstractC37394d, z11);
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: b */
    public void mo153686b(int i11, float[] fArr) {
        if (i11 != -1) {
            if (i11 == 0) {
                a aVar = this.f139016h;
                aVar.f139044n = false;
                aVar.f139046p = false;
                aVar.f139048r = false;
                return;
            }
            if (i11 == 1) {
                a aVar2 = this.f139016h;
                aVar2.f139044n = true;
                aVar2.f139046p = false;
                aVar2.f139048r = false;
                m155094R(fArr[0]);
                return;
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                a aVar3 = this.f139016h;
                aVar3.f139044n = false;
                aVar3.f139046p = false;
                aVar3.f139048r = true;
                m155093Q(fArr[0], fArr[1], (int) fArr[2]);
                return;
            }
        }
        a aVar4 = this.f139016h;
        aVar4.f139044n = false;
        aVar4.f139046p = true;
        aVar4.f139048r = false;
        m155092P(fArr[0]);
    }

    @Override // l70.AbstractC37392b
    /* renamed from: A */
    public void mo153609A(boolean z11) {
        this.f139016h.m155112p(z11);
    }

    @Override // l70.AbstractC37392b
    /* renamed from: B */
    public void mo153610B(float f11) {
        this.f139016h.m155114r(f11);
    }

    @Override // l70.AbstractC37392b
    /* renamed from: C */
    public void mo153611C(int i11) {
        this.f139016h.m155117u(i11);
    }

    /* renamed from: E */
    public final void m155083E(AbstractC37394d abstractC37394d, TextPaint textPaint, boolean z11) {
        this.f139017i.mo102398e(abstractC37394d, textPaint, z11);
        m155090N(abstractC37394d, abstractC37394d.f138011p, abstractC37394d.f138012q);
    }

    @Override // l70.AbstractC37392b
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public Canvas mo153616x() {
        return this.f139018j;
    }

    /* renamed from: M */
    public final int m155089M(AbstractC37394d abstractC37394d, Canvas canvas, float f11, float f12) {
        this.f139014f.save();
        float f13 = this.f139021m;
        if (f13 != 0.0f) {
            this.f139014f.setLocation(0.0f, 0.0f, f13);
        }
        this.f139014f.rotateY(-abstractC37394d.f138004i);
        this.f139014f.rotateZ(-abstractC37394d.f138003h);
        this.f139014f.getMatrix(this.f139015g);
        this.f139015g.preTranslate(-f11, -f12);
        this.f139015g.postTranslate(f11, f12);
        this.f139014f.restore();
        int iSave = canvas.save();
        canvas.concat(this.f139015g);
        return iSave;
    }

    /* renamed from: N */
    public final void m155090N(AbstractC37394d abstractC37394d, float f11, float f12) {
        int i11 = abstractC37394d.f138009n;
        float f13 = f11 + (i11 * 2);
        float f14 = f12 + (i11 * 2);
        if (abstractC37394d.f138008m != 0) {
            float f15 = 8;
            f13 += f15;
            f14 += f15;
        }
        abstractC37394d.f138011p = f13 + mo153698n();
        abstractC37394d.f138012q = f14;
    }

    /* renamed from: P */
    public void m155092P(float f11) {
        this.f139016h.m155116t(f11);
    }

    /* renamed from: Q */
    public void m155093Q(float f11, float f12, int i11) {
        this.f139016h.m155113q(f11, f12, i11);
    }

    /* renamed from: R */
    public void m155094R(float f11) {
        this.f139016h.m155115s(f11);
    }

    @Override // l70.AbstractC37392b
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void mo153612D(Typeface typeface) {
        this.f139016h.m155118v(typeface);
    }

    /* renamed from: T */
    public final void m155096T(Canvas canvas) {
        this.f139018j = canvas;
        if (canvas != null) {
            this.f139019k = canvas.getWidth();
            this.f139020l = canvas.getHeight();
            if (this.f139026r) {
                this.f139027s = m155082I(canvas);
                this.f139028t = m155081H(canvas);
            }
        }
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: c */
    public void mo153687c(AbstractC37394d abstractC37394d) {
        AbstractC37715b abstractC37715b = this.f139017i;
        if (abstractC37715b != null) {
            abstractC37715b.mo102399g(abstractC37394d);
        }
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: d */
    public void mo153688d(float f11, int i11, float f12) {
        this.f139022n = f11;
        this.f139023o = i11;
        this.f139024p = f12;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: e */
    public void mo153689e(AbstractC37394d abstractC37394d, boolean z11) {
        AbstractC37715b abstractC37715b = this.f139017i;
        if (abstractC37715b != null) {
            abstractC37715b.m155121f(abstractC37394d, z11);
        }
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: f */
    public int mo153690f() {
        return this.f139023o;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: g */
    public float mo153691g() {
        return this.f139024p;
    }

    @Override // l70.InterfaceC37404n
    public int getHeight() {
        return this.f139020l;
    }

    @Override // l70.InterfaceC37404n
    public int getWidth() {
        return this.f139019k;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: h */
    public float mo153692h() {
        return this.f139022n;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: i */
    public void mo153693i(int i11) {
        this.f139016h.f139056z = i11;
    }

    @Override // l70.AbstractC37392b, l70.InterfaceC37404n
    public boolean isHardwareAccelerated() {
        return this.f139026r;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: j */
    public int mo153694j() {
        return this.f139016h.f139056z;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: k */
    public int mo153695k() {
        return this.f139028t;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: l */
    public void mo153696l(boolean z11) {
        this.f139026r = z11;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: m */
    public int mo153697m() {
        return this.f139016h.f139030A;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: n */
    public float mo153698n() {
        return this.f139016h.m155109m();
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: o */
    public int mo153699o() {
        return this.f139025q;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: p */
    public int mo153700p() {
        return this.f139027s;
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: r */
    public void mo153702r(int i11, int i12) {
        this.f139019k = i11;
        this.f139020l = i12;
        this.f139021m = (float) ((i11 / 2.0f) / Math.tan(0.4799655442984406d));
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: s */
    public void mo153703s(int i11) {
        this.f139016h.f139030A = i11;
    }

    @Override // l70.AbstractC37392b
    /* renamed from: u */
    public void mo153613u() {
        this.f139017i.mo154832b();
        this.f139016h.m155105i();
    }

    @Override // l70.AbstractC37392b
    /* renamed from: w */
    public AbstractC37715b mo153615w() {
        return this.f139017i;
    }

    @Override // l70.AbstractC37392b
    /* renamed from: y */
    public void mo153617y(AbstractC37715b abstractC37715b) {
        if (abstractC37715b != this.f139017i) {
            this.f139017i = abstractC37715b;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: H */
    public static final int m155081H(Canvas canvas) {
        return canvas.getMaximumBitmapHeight();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: I */
    public static final int m155082I(Canvas canvas) {
        return canvas.getMaximumBitmapWidth();
    }

    /* renamed from: K */
    public final void m155087K(Paint paint) {
        int alpha = paint.getAlpha();
        int i11 = C37393c.f137971a;
        if (alpha != i11) {
            paint.setAlpha(i11);
        }
    }

    /* renamed from: L */
    public final void m155088L(Canvas canvas) {
        canvas.restore();
    }

    @Override // l70.AbstractC37392b
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public void mo153618z(Canvas canvas) {
        m155096T(canvas);
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: a */
    public void mo153685a(float f11) {
        float fMax = Math.max(f11, getWidth() / 682.0f) * 25.0f;
        this.f139025q = (int) fMax;
        if (f11 > 1.0f) {
            this.f139025q = (int) (fMax * f11);
        }
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: q */
    public void mo153701q(AbstractC37394d abstractC37394d, boolean z11) {
        TextPaint textPaintM155086J = m155086J(abstractC37394d, z11);
        if (this.f139016h.f139047q) {
            this.f139016h.m155103g(abstractC37394d, textPaintM155086J, true);
        }
        m155083E(abstractC37394d, textPaintM155086J, z11);
        if (this.f139016h.f139047q) {
            this.f139016h.m155103g(abstractC37394d, textPaintM155086J, false);
        }
    }

    @Override // l70.InterfaceC37404n
    /* renamed from: t */
    public int mo153704t(AbstractC37394d abstractC37394d) {
        boolean z11;
        C37714a c37714a;
        boolean z12;
        float fMo153641m = abstractC37394d.mo153641m();
        float fMo153635g = abstractC37394d.mo153635g();
        if (this.f139018j == null) {
            return 0;
        }
        int i11 = 1;
        Paint paint = null;
        if (abstractC37394d.mo153642n() == 7) {
            if (abstractC37394d.m153631c() == C37393c.f137972b) {
                return 0;
            }
            if (abstractC37394d.f138003h == 0.0f && abstractC37394d.f138004i == 0.0f) {
                z12 = false;
            } else {
                m155089M(abstractC37394d, this.f139018j, fMo153635g, fMo153641m);
                z12 = true;
            }
            if (abstractC37394d.m153631c() != C37393c.f137971a) {
                paint = this.f139016h.f139035e;
                paint.setAlpha(abstractC37394d.m153631c());
            }
            z11 = z12;
        } else {
            z11 = false;
        }
        if (paint != null && paint.getAlpha() == C37393c.f137972b) {
            return 0;
        }
        if (!this.f139017i.m155119c(abstractC37394d, this.f139018j, fMo153635g, fMo153641m, paint, this.f139016h.f139033c)) {
            if (paint != null) {
                this.f139016h.f139033c.setAlpha(paint.getAlpha());
                this.f139016h.f139034d.setAlpha(paint.getAlpha());
            } else {
                m155087K(this.f139016h.f139033c);
            }
            c37714a = this;
            c37714a.mo153614v(abstractC37394d, this.f139018j, fMo153635g, fMo153641m, false);
            i11 = 2;
        } else {
            c37714a = this;
        }
        if (z11) {
            m155088L(c37714a.f139018j);
        }
        return i11;
    }
}
