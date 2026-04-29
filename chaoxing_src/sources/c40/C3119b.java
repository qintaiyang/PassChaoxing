package c40;

import b40.C2868a;
import b40.C2869b;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3119b implements Iterable<C3118a>, Cloneable {

    /* renamed from: d */
    public static final int f3706d = 4;

    /* renamed from: e */
    public static final int f3707e = 2;

    /* renamed from: f */
    public static final String[] f3708f = new String[0];

    /* renamed from: g */
    public static final int f3709g = -1;

    /* renamed from: h */
    public static final String f3710h = "";

    /* renamed from: a */
    public int f3711a = 0;

    /* renamed from: b */
    public String[] f3712b;

    /* renamed from: c */
    public String[] f3713c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c40.b$a */
    public class a implements Iterator<C3118a> {

        /* renamed from: a */
        public int f3714a = 0;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3118a next() {
            C3119b c3119b = C3119b.this;
            String[] strArr = c3119b.f3713c;
            int i11 = this.f3714a;
            String str = strArr[i11];
            String str2 = c3119b.f3712b[i11];
            if (str == null) {
                str = "";
            }
            C3118a c3118a = new C3118a(str2, str, c3119b);
            this.f3714a++;
            return c3118a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3714a < C3119b.this.f3711a;
        }

        @Override // java.util.Iterator
        public void remove() {
            C3119b c3119b = C3119b.this;
            int i11 = this.f3714a - 1;
            this.f3714a = i11;
            c3119b.m5125B(i11);
        }
    }

    /* renamed from: w */
    public void m5138w() {
        for (int i11 = 0; i11 < this.f3711a; i11++) {
            String[] strArr = this.f3712b;
            strArr[i11] = C2868a.m3191a(strArr[i11]);
        }
    }

    /* renamed from: k */
    public static String m5122k(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: m */
    public static String[] m5123m(String[] strArr, int i11) {
        String[] strArr2 = new String[i11];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i11));
        return strArr2;
    }

    /* renamed from: B */
    public final void m5125B(int i11) {
        C2869b.m3194b(i11 >= this.f3711a);
        int i12 = (this.f3711a - i11) - 1;
        if (i12 > 0) {
            String[] strArr = this.f3712b;
            int i13 = i11 + 1;
            System.arraycopy(strArr, i13, strArr, i11, i12);
            String[] strArr2 = this.f3713c;
            System.arraycopy(strArr2, i13, strArr2, i11, i12);
        }
        int i14 = this.f3711a - 1;
        this.f3711a = i14;
        this.f3712b[i14] = null;
        this.f3713c[i14] = null;
    }

    /* renamed from: d */
    public final void m5128d(String str, String str2) {
        m5130f(this.f3711a + 1);
        String[] strArr = this.f3712b;
        int i11 = this.f3711a;
        strArr[i11] = str;
        this.f3713c[i11] = str2;
        this.f3711a = i11 + 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3119b c3119b = (C3119b) obj;
        if (this.f3711a == c3119b.f3711a && Arrays.equals(this.f3712b, c3119b.f3712b)) {
            return Arrays.equals(this.f3713c, c3119b.f3713c);
        }
        return false;
    }

    /* renamed from: f */
    public final void m5130f(int i11) {
        C2869b.m3196d(i11 >= this.f3711a);
        String[] strArr = this.f3712b;
        int length = strArr.length;
        if (length >= i11) {
            return;
        }
        int i12 = length >= 4 ? this.f3711a * 2 : 4;
        if (i11 <= i12) {
            i11 = i12;
        }
        this.f3712b = m5123m(strArr, i11);
        this.f3713c = m5123m(this.f3713c, i11);
    }

    public int hashCode() {
        return (((this.f3711a * 31) + Arrays.hashCode(this.f3712b)) * 31) + Arrays.hashCode(this.f3713c);
    }

    @Override // java.lang.Iterable
    public Iterator<C3118a> iterator() {
        return new a();
    }

    public int size() {
        return this.f3711a;
    }

    /* renamed from: z */
    public C3119b m5141z(String str, boolean z11) {
        if (z11) {
            m5124A(str, null);
            return this;
        }
        m5126C(str);
        return this;
    }

    public C3119b() {
        String[] strArr = f3708f;
        this.f3712b = strArr;
        this.f3713c = strArr;
    }

    /* renamed from: A */
    public void m5124A(String str, String str2) {
        int iM5137u = m5137u(str);
        if (iM5137u != -1) {
            this.f3713c[iM5137u] = str2;
            if (!this.f3712b[iM5137u].equals(str)) {
                this.f3712b[iM5137u] = str;
                return;
            }
            return;
        }
        m5128d(str, str2);
    }

    /* renamed from: C */
    public void m5126C(String str) {
        int iM5136t = m5136t(str);
        if (iM5136t != -1) {
            m5125B(iM5136t);
        }
    }

    /* renamed from: E */
    public void m5127E(String str) {
        int iM5137u = m5137u(str);
        if (iM5137u != -1) {
            m5125B(iM5137u);
        }
    }

    /* renamed from: e */
    public void m5129e(C3119b c3119b) {
        if (c3119b.size() != 0) {
            m5130f(this.f3711a + c3119b.f3711a);
            Iterator<C3118a> it = c3119b.iterator();
            while (it.hasNext()) {
                m5139x(it.next());
            }
        }
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C3119b clone() {
        try {
            C3119b c3119b = (C3119b) super.clone();
            c3119b.f3711a = this.f3711a;
            this.f3712b = m5123m(this.f3712b, this.f3711a);
            this.f3713c = m5123m(this.f3713c, this.f3711a);
            return c3119b;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: n */
    public String m5132n(String str) {
        int iM5136t = m5136t(str);
        if (iM5136t == -1) {
            return "";
        }
        return m5122k(this.f3713c[iM5136t]);
    }

    /* renamed from: o */
    public String m5133o(String str) {
        int iM5137u = m5137u(str);
        if (iM5137u == -1) {
            return "";
        }
        return m5122k(this.f3713c[iM5137u]);
    }

    /* renamed from: r */
    public boolean m5134r(String str) {
        if (m5136t(str) != -1) {
            return true;
        }
        return false;
    }

    /* renamed from: s */
    public boolean m5135s(String str) {
        if (m5137u(str) != -1) {
            return true;
        }
        return false;
    }

    /* renamed from: t */
    public int m5136t(String str) {
        C2869b.m3202j(str);
        for (int i11 = 0; i11 < this.f3711a; i11++) {
            if (str.equals(this.f3712b[i11])) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: u */
    public final int m5137u(String str) {
        C2869b.m3202j(str);
        for (int i11 = 0; i11 < this.f3711a; i11++) {
            if (str.equalsIgnoreCase(this.f3712b[i11])) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: x */
    public C3119b m5139x(C3118a c3118a) {
        C2869b.m3202j(c3118a);
        m5140y(c3118a.getKey(), c3118a.getValue());
        c3118a.f3705c = this;
        return this;
    }

    /* renamed from: y */
    public C3119b m5140y(String str, String str2) {
        int iM5136t = m5136t(str);
        if (iM5136t != -1) {
            this.f3713c[iM5136t] = str2;
            return this;
        }
        m5128d(str, str2);
        return this;
    }
}
