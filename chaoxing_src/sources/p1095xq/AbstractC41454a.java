package p1095xq;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.chaoxing.reader.pdz.booknote.widget.NoteSubView;
import com.chaoxing.reader.pdz.booknote.widget.NoteView;
import java.util.ArrayList;
import java.util.List;
import p1131yq.C41757d;
import p1165zq.InterfaceC41968a;
import p1165zq.InterfaceC41969b;
import p1165zq.InterfaceC41970c;
import p1165zq.InterfaceC41971d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC41454a implements InterfaceC41968a, InterfaceC41971d {

    /* renamed from: a */
    public InterfaceC41970c f150746a;

    /* renamed from: b */
    public InterfaceC41969b f150747b;

    /* renamed from: c */
    public float f150748c;

    /* renamed from: j */
    public boolean f150755j;

    /* renamed from: m */
    public NoteSubView f150758m;

    /* renamed from: d */
    public Bitmap f150749d = null;

    /* renamed from: e */
    public PointF f150750e = new PointF();

    /* renamed from: f */
    public PointF f150751f = new PointF();

    /* renamed from: g */
    public String f150752g = "";

    /* renamed from: h */
    public Path f150753h = new Path();

    /* renamed from: i */
    public RectF f150754i = new RectF();

    /* renamed from: k */
    public String f150756k = "";

    /* renamed from: l */
    public List<PointF> f150757l = new ArrayList();

    /* renamed from: w */
    public abstract void mo167815w(float sx2, float sy2);

    /* renamed from: x */
    public abstract Path mo167816x();

    /* renamed from: y */
    public abstract void mo167817y(float x11, float y11);

    /* renamed from: z */
    public abstract void mo167818z(float sx2, float sy2, float ex2, float ey2);

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: a */
    public InterfaceC41969b mo167794a() {
        if (this.f150747b == null) {
            this.f150747b = this.f150746a.mo168860a();
        }
        return this.f150747b;
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: b */
    public void mo167795b() {
        NoteSubView noteSubView = this.f150758m;
        if (noteSubView == null || noteSubView.getParent() == null) {
            return;
        }
        ((NoteView) this.f150758m.getParent()).mo96557a(this);
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: c */
    public void mo167796c() {
        NoteSubView noteSubView = this.f150758m;
        if (noteSubView == null || noteSubView.getParent() == null) {
            return;
        }
        ((NoteView) this.f150758m.getParent()).mo96558b(this);
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: d */
    public void mo167797d(NoteSubView view) {
        this.f150758m = view;
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: e */
    public C41757d mo167798e() {
        C41757d c41757d = new C41757d();
        c41757d.f151404c = String.valueOf((int) (r1.f89230b * this.f150758m.getNoteParams().f151401d));
        c41757d.f151405d = String.valueOf((int) (r1.f89231c * this.f150758m.getNoteParams().f151401d));
        c41757d.f151406e = mo167812t().mo168862c();
        c41757d.f151408g = mo167812t().getSize();
        c41757d.f151409h = mo167812t().mo168860a().mo168850a();
        if (this instanceof C41459f) {
            this.f150754i = getBounds();
        } else {
            this.f150753h.computeBounds(this.f150754i, true);
        }
        PointF pointF = c41757d.f151410i;
        RectF rectF = this.f150754i;
        pointF.x = rectF.left;
        pointF.y = rectF.top;
        PointF pointF2 = c41757d.f151411j;
        pointF2.x = rectF.right;
        pointF2.y = rectF.bottom;
        c41757d.f151417p = this.f150756k;
        return c41757d;
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: f */
    public List<PointF> mo167799f() {
        return this.f150757l;
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: g */
    public void mo167800g(float size) {
        this.f150748c = size;
        this.f150746a.mo168861b(size);
    }

    @Override // p1165zq.InterfaceC41968a
    public Bitmap getBitmap() {
        return this.f150749d;
    }

    @Override // p1165zq.InterfaceC41971d
    public RectF getBounds() {
        return this.f150754i;
    }

    @Override // p1165zq.InterfaceC41968a
    public String getContent() {
        return this.f150752g;
    }

    @Override // p1165zq.InterfaceC41968a
    public Path getPath() {
        return this.f150753h;
    }

    @Override // p1165zq.InterfaceC41968a
    public float getSize() {
        return this.f150748c;
    }

    @Override // p1165zq.InterfaceC41971d
    /* renamed from: h */
    public boolean mo167801h(float x11, float y11) {
        this.f150753h.computeBounds(this.f150754i, true);
        return this.f150754i.contains(x11, y11);
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: i */
    public void mo167802i(InterfaceC41969b color) {
        this.f150747b = color.mo168851b(this.f150746a);
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: j */
    public void mo167803j() {
        this.f150758m.m96526d();
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: k */
    public void mo167804k(String time) {
        this.f150756k = time;
    }

    @Override // p1165zq.InterfaceC41971d
    /* renamed from: m */
    public boolean mo167806m() {
        return this.f150755j;
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: o */
    public void mo167807o(Path path) {
        this.f150753h.reset();
        this.f150753h.addPath(path);
        this.f150753h.computeBounds(this.f150754i, true);
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: p */
    public Rect mo167808p() {
        Rect rect = new Rect();
        rect.left = (int) mo167811s(this.f150754i.left - 10.0f);
        rect.top = (int) mo167809q(this.f150754i.top - 10.0f);
        rect.right = (int) mo167811s(this.f150754i.right + 10.0f);
        rect.bottom = (int) mo167809q(this.f150754i.bottom + 10.0f);
        return rect;
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: q */
    public float mo167809q(float y11) {
        return (y11 * this.f150758m.getNoteParams().m168857a()) + this.f150758m.getNoteParams().f151399b;
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: r */
    public String mo167810r() {
        return this.f150756k;
    }

    @Override // p1165zq.InterfaceC41968a
    public void refresh() {
        this.f150758m.m96523a();
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: s */
    public float mo167811s(float x11) {
        return (x11 * this.f150758m.getNoteParams().m168857a()) + this.f150758m.getNoteParams().f151398a;
    }

    @Override // p1165zq.InterfaceC41968a
    public void setContent(String str) {
        this.f150752g = str;
    }

    @Override // p1165zq.InterfaceC41971d
    public void setSelected(boolean isSelected) {
        this.f150755j = isSelected;
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: t */
    public InterfaceC41970c mo167812t() {
        return this.f150746a;
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: u */
    public void mo167813u(float dx2, float dy2) {
        this.f150753h.offset(dx2, dy2);
        this.f150753h.computeBounds(this.f150754i, true);
    }

    @Override // p1165zq.InterfaceC41968a
    public void draw(Canvas canvas) {
        canvas.save();
        this.f150746a.mo168865f(mo167806m());
        this.f150746a.mo168866g().setStrokeWidth(this.f150746a.getSize());
        canvas.drawPath(this.f150753h, this.f150746a.mo168866g());
        canvas.restore();
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: l */
    public void mo167805l(InterfaceC41970c pen) {
        this.f150746a = pen.mo168864e(this);
    }

    /* renamed from: A */
    public void m167793A(boolean localConvert) {
    }

    @Override // p1165zq.InterfaceC41968a
    /* renamed from: v */
    public void mo167814v(Bitmap bitmap) {
    }
}
