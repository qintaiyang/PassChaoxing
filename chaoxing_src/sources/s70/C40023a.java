package s70;

import android.text.TextUtils;
import l70.AbstractC37392b;
import l70.AbstractC37394d;
import l70.InterfaceC37404n;
import m70.C37692d;
import m70.C37693e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C40023a {
    /* renamed from: b */
    public static boolean m162704b(int i11, int i12, float[] fArr, float[] fArr2) {
        if (i11 != i12) {
            return false;
        }
        return i11 == 1 ? fArr2[0] < fArr[2] : i11 == 6 && fArr2[2] > fArr[0];
    }

    /* renamed from: g */
    public static final boolean m162709g(AbstractC37394d abstractC37394d, AbstractC37394d abstractC37394d2) {
        if (abstractC37394d == abstractC37394d2) {
            return false;
        }
        CharSequence charSequence = abstractC37394d.f137998c;
        CharSequence charSequence2 = abstractC37394d2.f137998c;
        if (charSequence == charSequence2) {
            return true;
        }
        return charSequence != null && charSequence.equals(charSequence2);
    }

    /* renamed from: a */
    public static C37692d m162703a(AbstractC37394d abstractC37394d, InterfaceC37404n interfaceC37404n, C37692d c37692d, int i11) {
        if (c37692d == null) {
            c37692d = new C37692d();
        }
        C37692d c37692d2 = c37692d;
        c37692d2.mo153708e((int) Math.ceil(abstractC37394d.f138011p), (int) Math.ceil(abstractC37394d.f138012q), interfaceC37404n.mo153690f(), false, i11);
        C37693e c37693e = c37692d2.get();
        if (c37693e != null) {
            ((AbstractC37392b) interfaceC37404n).mo153614v(abstractC37394d, c37693e.f138832a, 0.0f, 0.0f, true);
            if (interfaceC37404n.isHardwareAccelerated()) {
                c37693e.m154824h(interfaceC37404n.getWidth(), interfaceC37404n.getHeight(), interfaceC37404n.mo153700p(), interfaceC37404n.mo153695k());
            }
        }
        return c37692d2;
    }

    /* renamed from: d */
    public static final int m162706d(AbstractC37394d abstractC37394d, AbstractC37394d abstractC37394d2) {
        if (abstractC37394d == abstractC37394d2) {
            return 0;
        }
        if (abstractC37394d == null) {
            return -1;
        }
        if (abstractC37394d2 == null) {
            return 1;
        }
        long jM153639k = abstractC37394d.m153639k() - abstractC37394d2.m153639k();
        if (jM153639k > 0) {
            return 1;
        }
        if (jM153639k < 0) {
            return -1;
        }
        int i11 = abstractC37394d.f138014s - abstractC37394d2.f138014s;
        return i11 != 0 ? i11 < 0 ? -1 : 1 : abstractC37394d.hashCode() - abstractC37394d.hashCode();
    }

    /* renamed from: e */
    public static void m162707e(AbstractC37394d abstractC37394d, CharSequence charSequence) {
        abstractC37394d.f137998c = charSequence;
        if (TextUtils.isEmpty(charSequence) || !charSequence.toString().contains(AbstractC37394d.f137973M)) {
            return;
        }
        String[] strArrSplit = String.valueOf(abstractC37394d.f137998c).split(AbstractC37394d.f137973M, -1);
        if (strArrSplit.length > 1) {
            abstractC37394d.f137999d = strArrSplit;
        }
    }

    /* renamed from: f */
    public static int m162708f(int i11, int i12, int i13) {
        return i11 * i12 * i13;
    }

    /* renamed from: c */
    public static boolean m162705c(InterfaceC37404n interfaceC37404n, AbstractC37394d abstractC37394d, AbstractC37394d abstractC37394d2, long j11) {
        float[] fArrMo153636h = abstractC37394d.mo153636h(interfaceC37404n, j11);
        float[] fArrMo153636h2 = abstractC37394d2.mo153636h(interfaceC37404n, j11);
        if (fArrMo153636h != null && fArrMo153636h2 != null) {
            return m162704b(abstractC37394d.mo153642n(), abstractC37394d2.mo153642n(), fArrMo153636h, fArrMo153636h2);
        }
        return false;
    }

    /* renamed from: h */
    public static final boolean m162710h(InterfaceC37404n interfaceC37404n, AbstractC37394d abstractC37394d) {
        if (interfaceC37404n.isHardwareAccelerated()) {
            if (abstractC37394d.f138011p > interfaceC37404n.mo153700p() || abstractC37394d.f138012q > interfaceC37404n.mo153695k()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: i */
    public static boolean m162711i(InterfaceC37404n interfaceC37404n, AbstractC37394d abstractC37394d, AbstractC37394d abstractC37394d2, long j11, long j12) {
        int iMo153642n = abstractC37394d.mo153642n();
        if (iMo153642n != abstractC37394d2.mo153642n() || abstractC37394d.m153649u()) {
            return false;
        }
        long jM153630b = abstractC37394d2.m153630b() - abstractC37394d.m153630b();
        if (jM153630b <= 0) {
            return true;
        }
        if (Math.abs(jM153630b) >= j11 || abstractC37394d.m153653y() || abstractC37394d2.m153653y()) {
            return false;
        }
        if (iMo153642n != 5 && iMo153642n != 4 && !m162705c(interfaceC37404n, abstractC37394d, abstractC37394d2, j12) && !m162705c(interfaceC37404n, abstractC37394d, abstractC37394d2, abstractC37394d.m153630b() + abstractC37394d.m153634f())) {
            return false;
        }
        return true;
    }
}
