package p522dr;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dr.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32648e {

    /* renamed from: a */
    public int f126075a = 0;

    /* renamed from: b */
    public int f126076b = 0;

    /* renamed from: c */
    public int f126077c = 0;

    /* renamed from: d */
    public int f126078d = 0;

    /* renamed from: e */
    public int f126079e = 0;

    /* renamed from: f */
    public int f126080f = 0;

    /* renamed from: g */
    public C32650g[] f126081g;

    /* renamed from: h */
    public C32650g f126082h;

    /* renamed from: g */
    public C32650g m132721g(int offset) {
        int i11 = 0;
        while (true) {
            C32650g[] c32650gArr = this.f126081g;
            if (i11 >= c32650gArr.length) {
                break;
            }
            C32650g c32650g = c32650gArr[i11];
            if (c32650g.f126090f == offset) {
                this.f126082h = c32650g;
                break;
            }
            i11++;
        }
        return this.f126082h;
    }

    /* renamed from: h */
    public C32650g m132722h(int offset, long contentID) {
        int i11 = 0;
        while (true) {
            C32650g[] c32650gArr = this.f126081g;
            if (i11 >= c32650gArr.length) {
                break;
            }
            C32650g c32650g = c32650gArr[i11];
            if (c32650g.f126090f == offset) {
                this.f126082h = c32650g;
                break;
            }
            i11++;
        }
        return this.f126082h;
    }

    /* renamed from: l */
    public final void m132726l(String tag, String[] array) {
        for (int i11 = 0; i11 < array.length; i11++) {
            if (tag == null || tag == "") {
                Log.d("PageWordInfo", array[i11]);
            } else {
                Log.d(tag, array[i11]);
            }
        }
    }

    /* renamed from: a */
    public int m132715a() {
        C32650g[] c32650gArr = this.f126081g;
        if (c32650gArr == null) {
            return this.f126078d;
        }
        int i11 = c32650gArr[0].f126091g;
        C32650g c32650g = c32650gArr[c32650gArr.length - 1];
        return (c32650g.f126091g + c32650g.f126093i) - i11;
    }

    /* renamed from: b */
    public String m132716b() {
        String str = "";
        if (this.f126081g == null) {
            return "";
        }
        for (int i11 = 0; i11 < this.f126081g.length && i11 != 1; i11++) {
            str = str + String.valueOf((char) this.f126081g[i11].f126088d);
        }
        return str;
    }

    /* renamed from: c */
    public C32650g m132717c() {
        C32650g c32650g = null;
        if (this.f126081g == null) {
            return null;
        }
        int i11 = 0;
        while (true) {
            C32650g[] c32650gArr = this.f126081g;
            if (i11 >= c32650gArr.length || i11 == 1) {
                break;
            }
            c32650g = c32650gArr[i11];
            i11++;
        }
        return c32650g;
    }

    /* renamed from: e */
    public C32650g m132719e() {
        C32650g[] c32650gArr = this.f126081g;
        if (c32650gArr == null) {
            return null;
        }
        return c32650gArr[c32650gArr.length - 1];
    }

    /* renamed from: f */
    public String m132720f(int sOffset, int eOffset) {
        String str = "";
        if (this.f126081g == null) {
            return "";
        }
        int i11 = 0;
        while (true) {
            C32650g[] c32650gArr = this.f126081g;
            if (i11 >= c32650gArr.length) {
                return str;
            }
            int i12 = c32650gArr[i11].f126090f;
            if (i12 >= sOffset && i12 <= eOffset) {
                str = str + String.valueOf((char) this.f126081g[i11].f126088d);
            }
            i11++;
        }
    }

    /* renamed from: i */
    public String m132723i() {
        C32650g[] c32650gArr = this.f126081g;
        String str = "";
        if (c32650gArr == null) {
            return "";
        }
        for (int length = c32650gArr.length - 1; length >= 0 && length != this.f126081g.length - 2; length--) {
            str = str + String.valueOf((char) this.f126081g[length].f126088d);
        }
        return str;
    }

    /* renamed from: j */
    public C32650g m132724j() {
        C32650g[] c32650gArr = this.f126081g;
        C32650g c32650g = null;
        if (c32650gArr == null) {
            return null;
        }
        for (int length = c32650gArr.length - 1; length >= 0; length--) {
            C32650g[] c32650gArr2 = this.f126081g;
            if (length == c32650gArr2.length - 2) {
                break;
            }
            c32650g = c32650gArr2[length];
        }
        return c32650g;
    }

    /* renamed from: n */
    public String m132728n() {
        String str = "";
        if (this.f126081g == null) {
            return "";
        }
        for (int i11 = 0; i11 < this.f126081g.length; i11++) {
            str = str + String.valueOf((char) this.f126081g[i11].f126088d);
        }
        return str;
    }

    /* renamed from: o */
    public String m132729o() {
        String str = "";
        if (this.f126081g != null) {
            for (int i11 = 0; i11 < this.f126081g.length; i11++) {
                str = str + this.f126081g[i11].m132746q();
            }
        }
        return str;
    }

    public String toString() {
        String str = "index:" + this.f126075a + ", x:" + this.f126076b + ", y:" + this.f126077c + ", Width:" + this.f126078d + ", Height:" + this.f126079e + ", RealwordNum:" + this.f126080f + ", ";
        if (this.f126081g == null) {
            return str;
        }
        String str2 = "";
        int i11 = 0;
        while (true) {
            if (i11 >= this.f126081g.length) {
                return str2;
            }
            if (i11 == r3.length - 1) {
                str2 = str2 + "[" + str + this.f126081g[i11].toString() + "]";
            } else {
                str2 = str2 + "[" + str + this.f126081g[i11].toString() + "],";
            }
            i11++;
        }
    }

    /* renamed from: d */
    public String m132718d() {
        return m132717c().m132745p();
    }

    /* renamed from: k */
    public String m132725k() {
        return m132724j().m132745p();
    }

    /* renamed from: m */
    public void m132727m(String tag) {
        m132726l(tag, toString().split("],"));
    }
}
