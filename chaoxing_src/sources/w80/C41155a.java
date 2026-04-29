package w80;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import w80.C41165k;
import x80.C41328a;
import y80.AbstractC41615d;
import y80.C41612a;
import y80.C41613b;
import y80.C41616e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41155a implements InterfaceC41160f {

    /* renamed from: a */
    public final RectF f149441a = new RectF();

    /* renamed from: b */
    public final Paint f149442b;

    /* renamed from: c */
    public Canvas f149443c;

    /* renamed from: d */
    public C41157c f149444d;

    /* renamed from: e */
    public InterfaceC41166l f149445e;

    /* renamed from: f */
    public C41159e f149446f;

    /* renamed from: g */
    public C41612a f149447g;

    @Override // w80.InterfaceC41160f
    /* renamed from: b */
    public C41328a mo166509b() {
        return null;
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: u */
    public C41165k mo166528u() {
        return null;
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: a */
    public C41157c mo166508a() {
        if (this.f149444d == null) {
            this.f149444d = new C41157c(this.f149442b.getColor());
        }
        return this.f149444d;
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: d */
    public void mo166511d(int i11, int i12, int i13, int i14) {
        this.f149442b.setStyle(Paint.Style.FILL);
        this.f149443c.drawRect(i11, i12, i11 + i13, i12 + i14, this.f149442b);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: e */
    public void mo166512e(AbstractC41615d.a aVar) {
        this.f149442b.setStyle(Paint.Style.FILL);
        Canvas canvas = this.f149443c;
        float f11 = aVar.f151074a;
        float f12 = aVar.f151075b;
        canvas.drawRect(f11, f12, f11 + aVar.f151076c, f12 + aVar.f151077d, this.f149442b);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: f */
    public void mo166513f(double d11, double d12) {
        this.f149447g.m168511m((float) d11, (float) d12);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: g */
    public void mo166514g(C41613b.a aVar) {
        this.f149442b.setStyle(Paint.Style.STROKE);
        this.f149443c.drawLine((float) aVar.f151068a, (float) aVar.f151069b, (float) aVar.f151070c, (float) aVar.f151071d, this.f149442b);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: h */
    public void mo166515h(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f149442b.setStyle(Paint.Style.STROKE);
        this.f149441a.set(i11, i12, i11 + i13, i12 + i14);
        this.f149443c.drawArc(this.f149441a, i15, i16, false, this.f149442b);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: i */
    public void mo166516i(InterfaceC41166l interfaceC41166l) {
        this.f149445e = interfaceC41166l;
        this.f149442b.setStrokeWidth(interfaceC41166l.mo166533a());
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: j */
    public C41159e mo166517j() {
        return this.f149446f;
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: k */
    public void mo166518k(char[] cArr, int i11, int i12, int i13, int i14) {
        C41159e c41159e = this.f149446f;
        if (c41159e != null) {
            this.f149442b.setTypeface(c41159e.m166552k());
            this.f149442b.setTextSize(this.f149446f.m166550h());
        }
        this.f149443c.drawText(cArr, i11, i12, i13, i14, this.f149442b);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: l */
    public C41612a mo166519l() {
        C41612a c41612aM168507g = this.f149447g.m168507g();
        this.f149447g = c41612aM168507g;
        return c41612aM168507g;
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: m */
    public void mo166520m(C41616e.a aVar) {
        this.f149442b.setStyle(Paint.Style.STROKE);
        RectF rectF = this.f149441a;
        float f11 = aVar.f151078a;
        float f12 = aVar.f151079b;
        rectF.set(f11, f12, aVar.f151080c + f11, aVar.f151081d + f12);
        this.f149443c.drawRoundRect(this.f149441a, aVar.f151082e, aVar.f151083f, this.f149442b);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: n */
    public void mo166521n(double d11, double d12) {
        this.f149447g.m168508j(d11, d12);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: p */
    public void mo166523p(AbstractC41615d.a aVar) {
        this.f149442b.setStyle(Paint.Style.STROKE);
        Canvas canvas = this.f149443c;
        float f11 = aVar.f151074a;
        float f12 = aVar.f151075b;
        canvas.drawRect(f11, f12, f11 + aVar.f151076c, f12 + aVar.f151077d, this.f149442b);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: q */
    public InterfaceC41166l mo166524q() {
        if (this.f149445e == null) {
            this.f149445e = new C41156b(this.f149442b.getStrokeWidth(), 0, 0, this.f149442b.getStrokeMiter());
        }
        return this.f149445e;
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: r */
    public void mo166525r(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f149442b.setStyle(Paint.Style.FILL);
        this.f149441a.set(i11, i12, i11 + i13, i12 + i14);
        this.f149443c.drawArc(this.f149441a, i15, i16, false, this.f149442b);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: s */
    public void mo166526s(double d11) {
        this.f149443c.rotate((float) Math.toDegrees(d11));
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: t */
    public void mo166527t(double d11, double d12, double d13) {
        this.f149443c.rotate((float) Math.toDegrees(d11), (float) d12, (float) d13);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: v */
    public void mo166529v(C41612a c41612a) {
        if (this.f149443c != c41612a.m168503c()) {
            throw new IllegalStateException("Supplied transform has different Canvas attached");
        }
        this.f149447g = c41612a.m168506f();
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: w */
    public void mo166530w(C41159e c41159e) {
        this.f149446f = c41159e;
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: x */
    public void mo166531x(C41157c c41157c) {
        this.f149444d = c41157c;
        this.f149442b.setColor(c41157c.m166538d());
    }

    /* renamed from: y */
    public void m166532y(Canvas canvas) {
        this.f149443c = canvas;
        this.f149447g = C41612a.m168501b(canvas);
    }

    public C41155a() {
        Paint paint = new Paint(1);
        this.f149442b = paint;
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStrokeJoin(Paint.Join.MITER);
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: o */
    public void mo166522o(C41165k c41165k) {
    }

    @Override // w80.InterfaceC41160f
    /* renamed from: c */
    public void mo166510c(C41165k.a aVar, Object obj) {
    }
}
