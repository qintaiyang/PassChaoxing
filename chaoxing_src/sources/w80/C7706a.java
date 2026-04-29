package w80;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import w80.C7716k;
import x80.C7766a;
import y80.AbstractC7838d;
import y80.C7835a;
import y80.C7836b;
import y80.C7839e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7706a implements InterfaceC7711f {

    /* renamed from: a */
    public final RectF f23657a = new RectF();

    /* renamed from: b */
    public final Paint f23658b;

    /* renamed from: c */
    public Canvas f23659c;

    /* renamed from: d */
    public C7708c f23660d;

    /* renamed from: e */
    public InterfaceC7717l f23661e;

    /* renamed from: f */
    public C7710e f23662f;

    /* renamed from: g */
    public C7835a f23663g;

    @Override // w80.InterfaceC7711f
    /* renamed from: b */
    public C7766a mo25211b() {
        return null;
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: u */
    public C7716k mo25230u() {
        return null;
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: a */
    public C7708c mo25210a() {
        if (this.f23660d == null) {
            this.f23660d = new C7708c(this.f23658b.getColor());
        }
        return this.f23660d;
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: d */
    public void mo25213d(int i9, int i10, int i11, int i12) {
        this.f23658b.setStyle(Paint.Style.FILL);
        this.f23659c.drawRect(i9, i10, i9 + i11, i10 + i12, this.f23658b);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: e */
    public void mo25214e(AbstractC7838d.a aVar) {
        this.f23658b.setStyle(Paint.Style.FILL);
        Canvas canvas = this.f23659c;
        float f10 = aVar.f24318a;
        float f11 = aVar.f24319b;
        canvas.drawRect(f10, f11, f10 + aVar.f24320c, f11 + aVar.f24321d, this.f23658b);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: f */
    public void mo25215f(double d10, double d11) {
        this.f23663g.m25876m((float) d10, (float) d11);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: g */
    public void mo25216g(C7836b.a aVar) {
        this.f23658b.setStyle(Paint.Style.STROKE);
        this.f23659c.drawLine((float) aVar.f24312a, (float) aVar.f24313b, (float) aVar.f24314c, (float) aVar.f24315d, this.f23658b);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: h */
    public void mo25217h(int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f23658b.setStyle(Paint.Style.STROKE);
        this.f23657a.set(i9, i10, i9 + i11, i10 + i12);
        this.f23659c.drawArc(this.f23657a, i13, i14, false, this.f23658b);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: i */
    public void mo25218i(InterfaceC7717l interfaceC7717l) {
        this.f23661e = interfaceC7717l;
        this.f23658b.setStrokeWidth(interfaceC7717l.mo25235a());
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: j */
    public C7710e mo25219j() {
        return this.f23662f;
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: k */
    public void mo25220k(char[] cArr, int i9, int i10, int i11, int i12) {
        C7710e c7710e = this.f23662f;
        if (c7710e != null) {
            this.f23658b.setTypeface(c7710e.m25254k());
            this.f23658b.setTextSize(this.f23662f.m25252h());
        }
        this.f23659c.drawText(cArr, i9, i10, i11, i12, this.f23658b);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: l */
    public C7835a mo25221l() {
        C7835a c7835aM25872g = this.f23663g.m25872g();
        this.f23663g = c7835aM25872g;
        return c7835aM25872g;
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: m */
    public void mo25222m(C7839e.a aVar) {
        this.f23658b.setStyle(Paint.Style.STROKE);
        RectF rectF = this.f23657a;
        float f10 = aVar.f24322a;
        float f11 = aVar.f24323b;
        rectF.set(f10, f11, aVar.f24324c + f10, aVar.f24325d + f11);
        this.f23659c.drawRoundRect(this.f23657a, aVar.f24326e, aVar.f24327f, this.f23658b);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: n */
    public void mo25223n(double d10, double d11) {
        this.f23663g.m25873j(d10, d11);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: p */
    public void mo25225p(AbstractC7838d.a aVar) {
        this.f23658b.setStyle(Paint.Style.STROKE);
        Canvas canvas = this.f23659c;
        float f10 = aVar.f24318a;
        float f11 = aVar.f24319b;
        canvas.drawRect(f10, f11, f10 + aVar.f24320c, f11 + aVar.f24321d, this.f23658b);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: q */
    public InterfaceC7717l mo25226q() {
        if (this.f23661e == null) {
            this.f23661e = new C7707b(this.f23658b.getStrokeWidth(), 0, 0, this.f23658b.getStrokeMiter());
        }
        return this.f23661e;
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: r */
    public void mo25227r(int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f23658b.setStyle(Paint.Style.FILL);
        this.f23657a.set(i9, i10, i9 + i11, i10 + i12);
        this.f23659c.drawArc(this.f23657a, i13, i14, false, this.f23658b);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: s */
    public void mo25228s(double d10) {
        this.f23659c.rotate((float) Math.toDegrees(d10));
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: t */
    public void mo25229t(double d10, double d11, double d12) {
        this.f23659c.rotate((float) Math.toDegrees(d10), (float) d11, (float) d12);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: v */
    public void mo25231v(C7835a c7835a) {
        if (this.f23659c != c7835a.m25868c()) {
            throw new IllegalStateException("Supplied transform has different Canvas attached");
        }
        this.f23663g = c7835a.m25871f();
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: w */
    public void mo25232w(C7710e c7710e) {
        this.f23662f = c7710e;
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: x */
    public void mo25233x(C7708c c7708c) {
        this.f23660d = c7708c;
        this.f23658b.setColor(c7708c.m25240d());
    }

    /* renamed from: y */
    public void m25234y(Canvas canvas) {
        this.f23659c = canvas;
        this.f23663g = C7835a.m25866b(canvas);
    }

    public C7706a() {
        Paint paint = new Paint(1);
        this.f23658b = paint;
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStrokeJoin(Paint.Join.MITER);
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: o */
    public void mo25224o(C7716k c7716k) {
    }

    @Override // w80.InterfaceC7711f
    /* renamed from: c */
    public void mo25212c(C7716k.a aVar, Object obj) {
    }
}
