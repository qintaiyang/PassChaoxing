package com.huawei.hms.scankit.p319p;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.b7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27591b7 {

    /* renamed from: e */
    static final C27591b7 f103935e = new C27591b7(AbstractC27661i7.f104305b, 0, 0, 0);

    /* renamed from: a */
    private final int f103936a;

    /* renamed from: b */
    private final AbstractC27661i7 f103937b;

    /* renamed from: c */
    private final int f103938c;

    /* renamed from: d */
    private final int f103939d;

    /* renamed from: a */
    public int m111108a() {
        return this.f103938c;
    }

    /* renamed from: b */
    public int m111113b() {
        return this.f103939d;
    }

    /* renamed from: a */
    public C27591b7 m111110a(int i11, int i12) {
        int i13 = this.f103939d;
        AbstractC27661i7 abstractC27661i7M111500a = this.f103937b;
        int i14 = this.f103936a;
        if (i11 != i14) {
            int i15 = C27598c4.f103976c[i14][i11];
            int i16 = 65535 & i15;
            int i17 = i15 >> 16;
            abstractC27661i7M111500a = abstractC27661i7M111500a.m111500a(i16, i17);
            i13 += i17;
        }
        int i18 = i11 == 2 ? 4 : 5;
        return new C27591b7(abstractC27661i7M111500a.m111500a(i12, i18), i11, 0, i13 + i18);
    }

    /* renamed from: b */
    public C27591b7 m111115b(int i11, int i12) {
        AbstractC27661i7 abstractC27661i7M111500a = this.f103937b;
        int i13 = this.f103936a;
        int i14 = i13 == 2 ? 4 : 5;
        if (i13 >= 0) {
            int[][] iArr = C27598c4.f103978e;
            if (i13 < iArr.length && i11 > 0) {
                int[] iArr2 = iArr[i13];
                if (i11 < iArr2.length) {
                    abstractC27661i7M111500a = abstractC27661i7M111500a.m111500a(iArr2[i11], i14);
                }
            }
        }
        return new C27591b7(abstractC27661i7M111500a.m111500a(i12, 5), this.f103936a, 0, this.f103939d + i14 + 5);
    }

    /* renamed from: c */
    public int m111116c() {
        return this.f103936a;
    }

    public String toString() {
        String[] strArr = C27598c4.f103975b;
        if (C27795w7.m112306a(strArr, this.f103936a)) {
            return String.format(Locale.ENGLISH, "%s bits=%d bytes=%d", strArr[this.f103936a], Integer.valueOf(this.f103939d), Integer.valueOf(this.f103938c));
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    private C27591b7(AbstractC27661i7 abstractC27661i7, int i11, int i12, int i13) {
        this.f103937b = abstractC27661i7;
        this.f103936a = i11;
        this.f103938c = i12;
        this.f103939d = i13;
    }

    /* renamed from: a */
    public C27591b7 m111109a(int i11) {
        AbstractC27661i7 abstractC27661i7M111500a = this.f103937b;
        int i12 = this.f103936a;
        int i13 = this.f103939d;
        if (i12 == 4 || i12 == 2) {
            int i14 = C27598c4.f103976c[i12][0];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            abstractC27661i7M111500a = abstractC27661i7M111500a.m111500a(i15, i16);
            i13 += i16;
            i12 = 0;
        }
        int i17 = this.f103938c;
        C27591b7 c27591b7 = new C27591b7(abstractC27661i7M111500a, i12, i17 + 1, i13 + ((i17 == 0 || i17 == 31) ? 18 : i17 == 62 ? 9 : 8));
        return c27591b7.f103938c == 2078 ? c27591b7.m111114b(i11 + 1) : c27591b7;
    }

    /* renamed from: b */
    public C27591b7 m111114b(int i11) {
        int i12 = this.f103938c;
        return i12 == 0 ? this : new C27591b7(this.f103937b.m111501b(i11 - i12, i12), this.f103936a, 0, this.f103939d);
    }

    /* renamed from: a */
    public boolean m111112a(C27591b7 c27591b7) {
        int i11;
        int i12 = this.f103939d + (C27598c4.f103976c[this.f103936a][c27591b7.f103936a] >> 16);
        int i13 = c27591b7.f103938c;
        if (i13 > 0 && ((i11 = this.f103938c) == 0 || i11 > i13)) {
            i12 += 10;
        }
        return i12 <= c27591b7.f103939d;
    }

    /* renamed from: a */
    public C27742r m111111a(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (AbstractC27661i7 abstractC27661i7M111499a = m111114b(bArr.length).f103937b; abstractC27661i7M111499a != null; abstractC27661i7M111499a = abstractC27661i7M111499a.m111499a()) {
            linkedList.addFirst(abstractC27661i7M111499a);
        }
        C27742r c27742r = new C27742r();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((AbstractC27661i7) it.next()).mo111046a(c27742r, bArr);
        }
        return c27742r;
    }
}
