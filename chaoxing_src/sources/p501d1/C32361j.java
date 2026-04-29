package p501d1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.C4271s0;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32361j {

    /* renamed from: a */
    public Function<String, Class> f125000a;

    /* renamed from: b */
    public int f125001b;

    /* renamed from: c */
    public final C32371t f125002c = new C32371t(this);

    /* renamed from: d */
    public int f125003d;

    /* renamed from: e */
    public int f125004e;

    /* renamed from: f */
    public int f125005f;

    /* renamed from: g */
    public int f125006g;

    /* renamed from: h */
    public int[] f125007h;

    /* renamed from: i */
    public C32364m f125008i;

    /* renamed from: j */
    public C32364m f125009j;

    /* renamed from: k */
    public C32368q f125010k;

    /* renamed from: l */
    public C32368q f125011l;

    /* renamed from: c */
    public byte[] m131862c() {
        int iM131891b = (this.f125006g * 2) + 24;
        int i11 = 0;
        for (C32364m c32364m = this.f125008i; c32364m != null; c32364m = c32364m.f125027a) {
            i11++;
            iM131891b += 8;
        }
        int i12 = 0;
        for (C32368q c32368q = this.f125010k; c32368q != null; c32368q = c32368q.f125113a) {
            i12++;
            iM131891b += c32368q.m131891b();
        }
        C32371t c32371t = this.f125002c;
        int i13 = iM131891b + c32371t.f125270g.f124993b;
        int i14 = c32371t.f125269f;
        if (i14 > 65535) {
            throw new JSONException("Class too large: " + this.f125002c.f125266c + ", constantPoolCount " + i14);
        }
        C32359h c32359h = new C32359h(i13);
        c32359h.m131849h(-889275714).m131849h(this.f125001b);
        C32359h c32359hM131851j = c32359h.m131851j(i14);
        C32359h c32359h2 = this.f125002c.f125270g;
        c32359hM131851j.m131848g(c32359h2.f124992a, 0, c32359h2.f124993b);
        c32359h.m131851j(this.f125003d).m131851j(this.f125004e).m131851j(this.f125005f);
        c32359h.m131851j(this.f125006g);
        for (int i15 = 0; i15 < this.f125006g; i15++) {
            c32359h.m131851j(this.f125007h[i15]);
        }
        c32359h.m131851j(i11);
        for (C32364m c32364m2 = this.f125008i; c32364m2 != null; c32364m2 = c32364m2.f125027a) {
            c32364m2.m131866a(c32359h);
        }
        c32359h.m131851j(i12);
        boolean z11 = false;
        for (C32368q c32368q2 = this.f125010k; c32368q2 != null; c32368q2 = c32368q2.f125113a) {
            z11 |= c32368q2.f125130r;
            c32368q2.m131895f(c32359h);
        }
        c32359h.m131851j(0);
        if (z11) {
            throw new UnsupportedOperationException();
        }
        return c32359h.f124992a;
    }

    /* renamed from: d */
    public final void m131863d(int i11, int i12, String str, String str2, String[] strArr) {
        this.f125001b = i11;
        this.f125003d = i12;
        this.f125004e = this.f125002c.m131927l(i11 & 65535, str);
        this.f125005f = str2 == null ? 0 : this.f125002c.m131921f(7, str2).f125257a;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.f125006g = length;
        this.f125007h = new int[length];
        for (int i13 = 0; i13 < this.f125006g; i13++) {
            this.f125007h[i13] = this.f125002c.m131921f(7, strArr[i13]).f125257a;
        }
    }

    /* renamed from: e */
    public final C32364m m131864e(int i11, String str, String str2) {
        C32364m c32364m = new C32364m(this.f125002c, i11, str, str2);
        if (this.f125008i == null) {
            this.f125008i = c32364m;
        } else {
            this.f125009j.f125027a = c32364m;
        }
        this.f125009j = c32364m;
        return c32364m;
    }

    /* renamed from: f */
    public final C32368q m131865f(int i11, String str, String str2, int i12) {
        C32368q c32368q = new C32368q(this.f125002c, i11, str, str2, i12);
        if (this.f125010k == null) {
            this.f125010k = c32368q;
        } else {
            this.f125011l.f125113a = c32368q;
        }
        this.f125011l = c32368q;
        return c32368q;
    }

    public C32361j(Function<String, Class> function) {
        this.f125000a = function;
    }

    /* renamed from: a */
    public String m131860a(String str, String str2) {
        Class<? super Object> clsM131861b = m131861b(str);
        if (clsM131861b != null) {
            Class<?> clsM131861b2 = m131861b(str2);
            if (clsM131861b2 == null) {
                return "java/lang/Object";
            }
            if (clsM131861b.isAssignableFrom(clsM131861b2)) {
                return str;
            }
            if (clsM131861b2.isAssignableFrom(clsM131861b)) {
                return str2;
            }
            if (clsM131861b.isInterface() || clsM131861b2.isInterface()) {
                return "java/lang/Object";
            }
            do {
                clsM131861b = clsM131861b.getSuperclass();
            } while (!clsM131861b.isAssignableFrom(clsM131861b2));
            return clsM131861b.getName().replace('.', '/');
        }
        throw new JSONException("class not found " + str);
    }

    /* renamed from: b */
    public Class m131861b(String str) {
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
                Function<String, Class> function = this.f125000a;
                if (function != null) {
                    cls = (Class) function.apply(strReplace);
                } else {
                    cls = null;
                }
                if (cls == null) {
                    return C4271s0.m11198n(strReplace);
                }
                return cls;
        }
    }
}
