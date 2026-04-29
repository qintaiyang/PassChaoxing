package p637hx;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33713m implements InterfaceC33708h {

    /* renamed from: c */
    public static final int f129049c = 3;

    /* renamed from: a */
    public final int[] f129050a;

    /* renamed from: b */
    public final int f129051b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hx.m$b */
    public static final class b {

        /* renamed from: a */
        public final char f129052a;

        /* renamed from: b */
        public final int f129053b;

        /* renamed from: c */
        public final b f129054c;

        /* renamed from: d */
        public final int f129055d;

        public b(char c11, C33707g c33707g, int i11, b bVar, int i12) {
            char c12 = c11 == i12 ? (char) 1000 : c11;
            this.f129052a = c12;
            this.f129053b = i11;
            this.f129054c = bVar;
            int length = c12 == 1000 ? 1 : c33707g.m136509b(c11, i11).length;
            length = (bVar == null ? 0 : bVar.f129053b) != i11 ? length + 3 : length;
            this.f129055d = bVar != null ? length + bVar.f129055d : length;
        }

        /* renamed from: e */
        public boolean m136546e() {
            return this.f129052a == 1000;
        }
    }

    /* renamed from: d */
    public static void m136537d(b[][] bVarArr, int i11, b bVar) {
        if (bVarArr[i11][bVar.f129053b] == null || bVarArr[i11][bVar.f129053b].f129055d > bVar.f129055d) {
            bVarArr[i11][bVar.f129053b] = bVar;
        }
    }

    @Override // p637hx.InterfaceC33708h
    /* renamed from: a */
    public int mo136516a(int i11) {
        if (i11 < 0 || i11 >= length()) {
            throw new IndexOutOfBoundsException("" + i11);
        }
        if (mo136518c(i11)) {
            return this.f129050a[i11] - 256;
        }
        throw new IllegalArgumentException("value at " + i11 + " is not an ECI but a character");
    }

    @Override // p637hx.InterfaceC33708h
    /* renamed from: b */
    public boolean mo136517b(int i11, int i12) {
        if ((i11 + i12) - 1 >= this.f129050a.length) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (mo136518c(i11 + i13)) {
                return false;
            }
        }
        return true;
    }

    @Override // p637hx.InterfaceC33708h
    /* renamed from: c */
    public boolean mo136518c(int i11) {
        if (i11 >= 0 && i11 < length()) {
            int i12 = this.f129050a[i11];
            return i12 > 255 && i12 <= 999;
        }
        throw new IndexOutOfBoundsException("" + i11);
    }

    @Override // p637hx.InterfaceC33708h
    public char charAt(int i11) {
        if (i11 < 0 || i11 >= length()) {
            throw new IndexOutOfBoundsException("" + i11);
        }
        if (!mo136518c(i11)) {
            return (char) (m136541h(i11) ? this.f129051b : this.f129050a[i11]);
        }
        throw new IllegalArgumentException("value at " + i11 + " is not a character but an ECI");
    }

    /* renamed from: g */
    public int m136540g() {
        return this.f129051b;
    }

    /* renamed from: h */
    public boolean m136541h(int i11) {
        if (i11 >= 0 && i11 < length()) {
            return this.f129050a[i11] == 1000;
        }
        throw new IndexOutOfBoundsException("" + i11);
    }

    @Override // p637hx.InterfaceC33708h
    public int length() {
        return this.f129050a.length;
    }

    @Override // p637hx.InterfaceC33708h
    public CharSequence subSequence(int i11, int i12) {
        if (i11 < 0 || i11 > i12 || i12 > length()) {
            throw new IndexOutOfBoundsException("" + i11);
        }
        StringBuilder sb2 = new StringBuilder();
        while (i11 < i12) {
            if (mo136518c(i11)) {
                throw new IllegalArgumentException("value at " + i11 + " is not a character but an ECI");
            }
            sb2.append(charAt(i11));
            i11++;
        }
        return sb2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < length(); i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            if (mo136518c(i11)) {
                sb2.append("ECI(");
                sb2.append(mo136516a(i11));
                sb2.append(')');
            } else if (charAt(i11) < 128) {
                sb2.append('\'');
                sb2.append(charAt(i11));
                sb2.append('\'');
            } else {
                sb2.append((int) charAt(i11));
            }
        }
        return sb2.toString();
    }

    public C33713m(String str, Charset charset, int i11) {
        this.f129051b = i11;
        C33707g c33707g = new C33707g(str, charset, i11);
        if (c33707g.m136515h() == 1) {
            this.f129050a = new int[str.length()];
            for (int i12 = 0; i12 < this.f129050a.length; i12++) {
                char cCharAt = str.charAt(i12);
                int[] iArr = this.f129050a;
                if (cCharAt == i11) {
                    cCharAt = 1000;
                }
                iArr[i12] = cCharAt;
            }
            return;
        }
        this.f129050a = m136539f(str, c33707g, i11);
    }

    /* renamed from: e */
    public static void m136538e(String str, C33707g c33707g, b[][] bVarArr, int i11, b bVar, int i12) {
        int i13;
        int iM136514g;
        C33707g c33707g2;
        b bVar2;
        int i14;
        char cCharAt = str.charAt(i11);
        int iM136515h = c33707g.m136515h();
        if (c33707g.m136514g() >= 0 && (cCharAt == i12 || c33707g.m136508a(cCharAt, c33707g.m136514g()))) {
            iM136514g = c33707g.m136514g();
            i13 = iM136514g + 1;
        } else {
            i13 = iM136515h;
            iM136514g = 0;
        }
        int i15 = iM136514g;
        while (i15 < i13) {
            if (cCharAt != i12 && !c33707g.m136508a(cCharAt, i15)) {
                c33707g2 = c33707g;
                bVar2 = bVar;
                i14 = i12;
            } else {
                c33707g2 = c33707g;
                bVar2 = bVar;
                i14 = i12;
                m136537d(bVarArr, i11 + 1, new b(cCharAt, c33707g2, i15, bVar2, i14));
            }
            i15++;
            c33707g = c33707g2;
            bVar = bVar2;
            i12 = i14;
        }
    }

    /* renamed from: f */
    public static int[] m136539f(String str, C33707g c33707g, int i11) {
        int i12;
        int length = str.length();
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, length + 1, c33707g.m136515h());
        m136538e(str, c33707g, bVarArr, 0, null, i11);
        for (int i13 = 1; i13 <= length; i13++) {
            for (int i14 = 0; i14 < c33707g.m136515h(); i14++) {
                b bVar = bVarArr[i13][i14];
                if (bVar != null && i13 < length) {
                    m136538e(str, c33707g, bVarArr, i13, bVar, i11);
                }
            }
            for (int i15 = 0; i15 < c33707g.m136515h(); i15++) {
                bVarArr[i13 - 1][i15] = null;
            }
        }
        int i16 = -1;
        int i17 = Integer.MAX_VALUE;
        for (int i18 = 0; i18 < c33707g.m136515h(); i18++) {
            b bVar2 = bVarArr[length][i18];
            if (bVar2 != null && bVar2.f129055d < i17) {
                i17 = bVar2.f129055d;
                i16 = i18;
            }
        }
        if (i16 >= 0) {
            ArrayList arrayList = new ArrayList();
            for (b bVar3 = bVarArr[length][i16]; bVar3 != null; bVar3 = bVar3.f129054c) {
                if (bVar3.m136546e()) {
                    arrayList.add(0, 1000);
                } else {
                    byte[] bArrM136509b = c33707g.m136509b(bVar3.f129052a, bVar3.f129053b);
                    for (int length2 = bArrM136509b.length - 1; length2 >= 0; length2--) {
                        arrayList.add(0, Integer.valueOf(bArrM136509b[length2] & 255));
                    }
                }
                if (bVar3.f129054c != null) {
                    i12 = bVar3.f129054c.f129053b;
                } else {
                    i12 = 0;
                }
                if (i12 != bVar3.f129053b) {
                    arrayList.add(0, Integer.valueOf(c33707g.m136513f(bVar3.f129053b) + 256));
                }
            }
            int size = arrayList.size();
            int[] iArr = new int[size];
            for (int i19 = 0; i19 < size; i19++) {
                iArr[i19] = ((Integer) arrayList.get(i19)).intValue();
            }
            return iArr;
        }
        throw new IllegalStateException("Failed to encode \"" + str + "\"");
    }
}
