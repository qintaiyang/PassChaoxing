package p929rq;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.util.List;
import p1095xq.AbstractC41454a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rq.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39597e {

    /* renamed from: a */
    public int f143709a;

    /* renamed from: b */
    public int f143710b;

    /* renamed from: c */
    public String f143711c;

    /* renamed from: d */
    public Bitmap f143712d;

    /* renamed from: e */
    public Point f143713e = new Point();

    /* renamed from: f */
    public boolean f143714f;

    /* renamed from: g */
    public List<AbstractC41454a> f143715g;

    /* renamed from: h */
    public int f143716h;

    /* renamed from: i */
    public boolean f143717i;

    /* renamed from: j */
    public int f143718j;

    /* renamed from: k */
    public int f143719k;

    /* renamed from: a */
    public void m160668a() {
        List<AbstractC41454a> list = this.f143715g;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: b */
    public Bitmap m160669b() {
        return this.f143712d;
    }

    /* renamed from: c */
    public String m160670c() {
        return this.f143711c;
    }

    /* renamed from: d */
    public Point m160671d() {
        return this.f143713e;
    }

    /* renamed from: e */
    public int m160672e() {
        return this.f143718j;
    }

    /* renamed from: f */
    public int m160673f() {
        return this.f143710b;
    }

    /* renamed from: g */
    public int m160674g() {
        return this.f143709a;
    }

    /* renamed from: h */
    public int m160675h() {
        return this.f143716h;
    }

    /* renamed from: i */
    public boolean m160676i() {
        return this.f143714f;
    }

    /* renamed from: j */
    public boolean m160677j() {
        return this.f143717i;
    }

    /* renamed from: k */
    public boolean m160678k() {
        Bitmap bitmap = this.f143712d;
        return (bitmap == null || bitmap.isRecycled()) ? false : true;
    }

    /* renamed from: l */
    public boolean m160679l() {
        int i11 = this.f143718j;
        if (i11 != 0) {
            return i11 == 3 && this.f143719k < 3;
        }
        return true;
    }

    /* renamed from: m */
    public void m160680m() {
        Bitmap bitmap = this.f143712d;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f143712d.recycle();
            this.f143712d = null;
        }
        this.f143716h = 0;
    }

    /* renamed from: n */
    public void m160681n() {
        List<AbstractC41454a> list = this.f143715g;
        if (list != null) {
            list.clear();
            this.f143715g = null;
        }
        this.f143717i = false;
        this.f143718j = 0;
        this.f143719k = 0;
    }

    /* renamed from: o */
    public void m160682o(Bitmap bitmap) {
        this.f143712d = bitmap;
    }

    /* renamed from: p */
    public void m160683p(String filePath) {
        this.f143711c = filePath;
    }

    /* renamed from: q */
    public void m160684q(boolean hasInitSize) {
        this.f143714f = hasInitSize;
    }

    /* renamed from: r */
    public void m160685r(boolean hasShowNotes) {
        this.f143717i = hasShowNotes;
    }

    /* renamed from: s */
    public void m160686s(int noteLoadState) {
        this.f143718j = noteLoadState;
        if (noteLoadState >= 2) {
            this.f143719k++;
        }
    }

    /* renamed from: t */
    public void m160687t(int pageNo) {
        this.f143710b = pageNo;
    }

    /* renamed from: u */
    public void m160688u(int pageType) {
        this.f143709a = pageType;
    }

    /* renamed from: v */
    public void m160689v(int reLoadCount) {
        this.f143716h = reLoadCount;
    }
}
