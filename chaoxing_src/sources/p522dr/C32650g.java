package p522dr;

import android.graphics.Point;
import android.graphics.Rect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dr.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32650g {

    /* renamed from: a */
    public int f126085a;

    /* renamed from: b */
    public int f126086b;

    /* renamed from: c */
    public int f126087c;

    /* renamed from: d */
    public int f126088d = 0;

    /* renamed from: e */
    public int f126089e = 0;

    /* renamed from: f */
    public int f126090f = 0;

    /* renamed from: g */
    public int f126091g = 0;

    /* renamed from: h */
    public int f126092h = 0;

    /* renamed from: i */
    public int f126093i = 10;

    /* renamed from: j */
    public int f126094j = 10;

    /* renamed from: k */
    public int f126095k = 10;

    /* renamed from: l */
    public int f126096l;

    /* renamed from: m */
    public short f126097m;

    /* renamed from: n */
    public boolean f126098n;

    /* renamed from: o */
    public int f126099o;

    /* renamed from: a */
    public Point m132730a() {
        return m132731b(0, 0);
    }

    /* renamed from: e */
    public Rect m132734e() {
        return m132735f(0, 0);
    }

    /* renamed from: g */
    public int m132736g() {
        return m132737h(0);
    }

    /* renamed from: j */
    public Point m132739j() {
        return m132740k(0, 0);
    }

    /* renamed from: r */
    public String m132747r(int unicode) {
        return String.valueOf((char) unicode);
    }

    /* renamed from: b */
    public Point m132731b(int xoff, int yoff) {
        return new Point(this.f126091g + (this.f126093i / 2) + xoff, this.f126092h + (this.f126095k / 2) + yoff);
    }

    /* renamed from: c */
    public int m132732c() {
        return this.f126095k;
    }

    /* renamed from: d */
    public int m132733d() {
        return this.f126086b;
    }

    /* renamed from: f */
    public Rect m132735f(int xoff, int yoff) {
        int i11 = this.f126091g + xoff;
        int i12 = this.f126092h + yoff;
        return new Rect(i11, i12, this.f126093i + i11, this.f126095k + i12);
    }

    /* renamed from: h */
    public int m132737h(int xoff) {
        return this.f126091g + xoff + this.f126093i;
    }

    /* renamed from: i */
    public Point m132738i() {
        return new Point(this.f126093i, this.f126095k);
    }

    /* renamed from: k */
    public Point m132740k(int xoff, int yoff) {
        return new Point(this.f126091g + xoff, this.f126092h + yoff);
    }

    /* renamed from: l */
    public boolean m132741l() {
        return this.f126085a == 0;
    }

    /* renamed from: m */
    public boolean m132742m() {
        return this.f126085a == this.f126087c - 1;
    }

    /* renamed from: n */
    public void m132743n(int idx) {
        this.f126086b = idx;
    }

    /* renamed from: o */
    public void m132744o(C32650g wi2) {
        this.f126085a = wi2.f126085a;
        this.f126086b = wi2.f126086b;
        this.f126087c = wi2.f126087c;
        this.f126088d = wi2.f126088d;
        this.f126089e = wi2.f126089e;
        this.f126090f = wi2.f126090f;
        this.f126091g = wi2.f126091g;
        this.f126092h = wi2.f126092h;
        this.f126093i = wi2.f126093i;
        this.f126094j = wi2.f126094j;
        this.f126095k = wi2.f126095k;
    }

    /* renamed from: p */
    public String m132745p() {
        return this.f126089e + "|" + this.f126090f;
    }

    /* renamed from: q */
    public String m132746q() {
        return String.valueOf((char) this.f126088d);
    }

    public String toString() {
        return ((("index:" + this.f126085a + ", lineIndex:" + this.f126086b + ", lineHeight:" + this.f126095k) + ", WordUnicod:" + this.f126088d + "=" + String.valueOf((char) this.f126088d)) + ", contentID:" + this.f126089e + ", offset:" + this.f126090f + ", x:" + this.f126091g + ", y:" + this.f126092h) + ", width:" + this.f126093i + ", height:" + this.f126094j;
    }
}
