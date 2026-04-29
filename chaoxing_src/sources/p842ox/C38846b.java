package p842ox;

import com.google.zxing.C26953b;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.InterfaceC26983j;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ox.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C38846b implements InterfaceC38847c {

    /* renamed from: b */
    public static final int f141663b = 100;

    /* renamed from: c */
    public static final int f141664c = 4;

    /* renamed from: d */
    public static final C26984k[] f141665d = new C26984k[0];

    /* renamed from: a */
    public final InterfaceC26983j f141666a;

    @Override // p842ox.InterfaceC38847c
    /* renamed from: b */
    public C26984k[] mo108624b(C26953b c26953b) throws NotFoundException {
        return mo108625d(c26953b, null);
    }

    /* renamed from: a */
    public final void m158640a(C26953b c26953b, Map<DecodeHintType, ?> map, List<C26984k> list, int i11, int i12, int i13) {
        int i14;
        if (i13 > 4) {
            return;
        }
        try {
            C26984k c26984kMo108596a = this.f141666a.mo108596a(c26953b, map);
            Iterator<C26984k> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().m108613g().equals(c26984kMo108596a.m108613g())) {
                        break;
                    }
                } else {
                    list.add(m158639c(c26984kMo108596a, i11, i12));
                    break;
                }
            }
            C26985l[] c26985lArrM108612f = c26984kMo108596a.m108612f();
            if (c26985lArrM108612f == null || c26985lArrM108612f.length == 0) {
                return;
            }
            int iM108405e = c26953b.m108405e();
            int iM108404d = c26953b.m108404d();
            float f11 = iM108405e;
            float f12 = iM108404d;
            float f13 = 0.0f;
            float f14 = 0.0f;
            for (C26985l c26985l : c26985lArrM108612f) {
                if (c26985l != null) {
                    float fM108620c = c26985l.m108620c();
                    float fM108621d = c26985l.m108621d();
                    if (fM108620c < f11) {
                        f11 = fM108620c;
                    }
                    if (fM108621d < f12) {
                        f12 = fM108621d;
                    }
                    if (fM108620c > f13) {
                        f13 = fM108620c;
                    }
                    if (fM108621d > f14) {
                        f14 = fM108621d;
                    }
                }
            }
            if (f11 > 100.0f) {
                i14 = 0;
                m158640a(c26953b.m108401a(0, 0, (int) f11, iM108404d), map, list, i11, i12, i13 + 1);
            } else {
                i14 = 0;
            }
            if (f12 > 100.0f) {
                m158640a(c26953b.m108401a(i14, i14, iM108405e, (int) f12), map, list, i11, i12, i13 + 1);
            }
            if (f13 < iM108405e - 100) {
                int i15 = (int) f13;
                m158640a(c26953b.m108401a(i15, 0, iM108405e - i15, iM108404d), map, list, i11 + i15, i12, i13 + 1);
            }
            if (f14 < iM108404d - 100) {
                int i16 = (int) f14;
                m158640a(c26953b.m108401a(0, i16, iM108405e, iM108404d - i16), map, list, i11, i12 + i16, i13 + 1);
            }
        } catch (ReaderException unused) {
        }
    }

    @Override // p842ox.InterfaceC38847c
    /* renamed from: d */
    public C26984k[] mo108625d(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        m158640a(c26953b, map, arrayList, 0, 0, 0);
        if (arrayList.isEmpty()) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (C26984k[]) arrayList.toArray(f141665d);
    }

    public C38846b(InterfaceC26983j interfaceC26983j) {
        this.f141666a = interfaceC26983j;
    }

    /* renamed from: c */
    public static C26984k m158639c(C26984k c26984k, int i11, int i12) {
        C26985l[] c26985lArrM108612f = c26984k.m108612f();
        if (c26985lArrM108612f == null) {
            return c26984k;
        }
        C26985l[] c26985lArr = new C26985l[c26985lArrM108612f.length];
        for (int i13 = 0; i13 < c26985lArrM108612f.length; i13++) {
            C26985l c26985l = c26985lArrM108612f[i13];
            if (c26985l != null) {
                c26985lArr[i13] = new C26985l(c26985l.m108620c() + i11, c26985l.m108621d() + i12);
            }
        }
        C26984k c26984k2 = new C26984k(c26984k.m108613g(), c26984k.m108610d(), c26984k.m108609c(), c26985lArr, c26984k.m108608b(), c26984k.m108614h());
        c26984k2.m108615i(c26984k.m108611e());
        return c26984k2;
    }
}
