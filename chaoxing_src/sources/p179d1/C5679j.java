package p179d1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.C3745s0;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5679j {

    /* renamed from: a */
    public Function<String, Class> f17343a;

    /* renamed from: b */
    public int f17344b;

    /* renamed from: c */
    public final C5689t f17345c = new C5689t(this);

    /* renamed from: d */
    public int f17346d;

    /* renamed from: e */
    public int f17347e;

    /* renamed from: f */
    public int f17348f;

    /* renamed from: g */
    public int f17349g;

    /* renamed from: h */
    public int[] f17350h;

    /* renamed from: i */
    public C5682m f17351i;

    /* renamed from: j */
    public C5682m f17352j;

    /* renamed from: k */
    public C5686q f17353k;

    /* renamed from: l */
    public C5686q f17354l;

    /* renamed from: c */
    public byte[] m19107c() {
        int iM19136b = (this.f17349g * 2) + 24;
        int i9 = 0;
        for (C5682m c5682m = this.f17351i; c5682m != null; c5682m = c5682m.f17370a) {
            i9++;
            iM19136b += 8;
        }
        int i10 = 0;
        for (C5686q c5686q = this.f17353k; c5686q != null; c5686q = c5686q.f17456a) {
            i10++;
            iM19136b += c5686q.m19136b();
        }
        C5689t c5689t = this.f17345c;
        int i11 = iM19136b + c5689t.f17613g.f17336b;
        int i12 = c5689t.f17612f;
        if (i12 > 65535) {
            throw new JSONException("Class too large: " + this.f17345c.f17609c + ", constantPoolCount " + i12);
        }
        C5677h c5677h = new C5677h(i11);
        c5677h.m19094h(-889275714).m19094h(this.f17344b);
        C5677h c5677hM19096j = c5677h.m19096j(i12);
        C5677h c5677h2 = this.f17345c.f17613g;
        c5677hM19096j.m19093g(c5677h2.f17335a, 0, c5677h2.f17336b);
        c5677h.m19096j(this.f17346d).m19096j(this.f17347e).m19096j(this.f17348f);
        c5677h.m19096j(this.f17349g);
        for (int i13 = 0; i13 < this.f17349g; i13++) {
            c5677h.m19096j(this.f17350h[i13]);
        }
        c5677h.m19096j(i9);
        for (C5682m c5682m2 = this.f17351i; c5682m2 != null; c5682m2 = c5682m2.f17370a) {
            c5682m2.m19111a(c5677h);
        }
        c5677h.m19096j(i10);
        boolean z9 = false;
        for (C5686q c5686q2 = this.f17353k; c5686q2 != null; c5686q2 = c5686q2.f17456a) {
            z9 |= c5686q2.f17473r;
            c5686q2.m19140f(c5677h);
        }
        c5677h.m19096j(0);
        if (z9) {
            throw new UnsupportedOperationException();
        }
        return c5677h.f17335a;
    }

    /* renamed from: d */
    public final void m19108d(int i9, int i10, String str, String str2, String[] strArr) {
        this.f17344b = i9;
        this.f17346d = i10;
        this.f17347e = this.f17345c.m19172l(i9 & 65535, str);
        this.f17348f = str2 == null ? 0 : this.f17345c.m19166f(7, str2).f17600a;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.f17349g = length;
        this.f17350h = new int[length];
        for (int i11 = 0; i11 < this.f17349g; i11++) {
            this.f17350h[i11] = this.f17345c.m19166f(7, strArr[i11]).f17600a;
        }
    }

    /* renamed from: e */
    public final C5682m m19109e(int i9, String str, String str2) {
        C5682m c5682m = new C5682m(this.f17345c, i9, str, str2);
        if (this.f17351i == null) {
            this.f17351i = c5682m;
        } else {
            this.f17352j.f17370a = c5682m;
        }
        this.f17352j = c5682m;
        return c5682m;
    }

    /* renamed from: f */
    public final C5686q m19110f(int i9, String str, String str2, int i10) {
        C5686q c5686q = new C5686q(this.f17345c, i9, str, str2, i10);
        if (this.f17353k == null) {
            this.f17353k = c5686q;
        } else {
            this.f17354l.f17456a = c5686q;
        }
        this.f17354l = c5686q;
        return c5686q;
    }

    public C5679j(Function<String, Class> function) {
        this.f17343a = function;
    }

    /* renamed from: a */
    public String m19105a(String str, String str2) {
        Class<? super Object> clsM19106b = m19106b(str);
        if (clsM19106b != null) {
            Class<?> clsM19106b2 = m19106b(str2);
            if (clsM19106b2 == null) {
                return "java/lang/Object";
            }
            if (clsM19106b.isAssignableFrom(clsM19106b2)) {
                return str;
            }
            if (clsM19106b2.isAssignableFrom(clsM19106b)) {
                return str2;
            }
            if (clsM19106b.isInterface() || clsM19106b2.isInterface()) {
                return "java/lang/Object";
            }
            do {
                clsM19106b = clsM19106b.getSuperclass();
            } while (!clsM19106b.isAssignableFrom(clsM19106b2));
            return clsM19106b.getName().replace('.', '/');
        }
        throw new JSONException("class not found " + str);
    }

    /* renamed from: b */
    public Class m19106b(String str) {
        Class cls;
        str.getClass();
        switch (str) {
            case "java/util/List":
                return List.class;
            case "java/util/ArrayList":
                return ArrayList.class;
            case "java/lang/Object":
                return Object.class;
            default:
                String strReplace = str.replace('/', '.');
                Function<String, Class> function = this.f17343a;
                if (function != null) {
                    cls = (Class) function.apply(strReplace);
                } else {
                    cls = null;
                }
                if (cls == null) {
                    return C3745s0.m7916n(strReplace);
                }
                return cls;
        }
    }
}
