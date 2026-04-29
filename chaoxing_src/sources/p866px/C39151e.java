package p866px;

import com.chaoxing.mobile.office.calendarview.CalendarPunchView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.InterfaceC26986m;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.oned.AbstractC27009q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p637hx.C33701a;
import p665ix.C34986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: px.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C39151e extends AbstractC39147a {

    /* renamed from: m */
    public static final int[] f142357m = {1, 10, 34, 70, 126};

    /* renamed from: n */
    public static final int[] f142358n = {4, 20, 48, 81};

    /* renamed from: o */
    public static final int[] f142359o = {0, 161, 961, CalendarPunchView.f73522u, 2715};

    /* renamed from: p */
    public static final int[] f142360p = {0, 336, 1036, 1516};

    /* renamed from: q */
    public static final int[] f142361q = {8, 6, 4, 3, 1};

    /* renamed from: r */
    public static final int[] f142362r = {2, 4, 6, 8};

    /* renamed from: s */
    public static final int[][] f142363s = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: k */
    public final List<C39150d> f142364k = new ArrayList();

    /* renamed from: l */
    public final List<C39150d> f142365l = new ArrayList();

    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException {
        m159447s(this.f142364k, m159452x(c33701a, false, i11, map));
        c33701a.m136453r();
        m159447s(this.f142365l, m159452x(c33701a, true, i11, map));
        c33701a.m136453r();
        for (C39150d c39150d : this.f142364k) {
            if (c39150d.m159444c() > 1) {
                for (C39150d c39150d2 : this.f142365l) {
                    if (c39150d2.m159444c() > 1 && m159448u(c39150d, c39150d2)) {
                        return m159449v(c39150d, c39150d2);
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: x */
    public final C39150d m159452x(C33701a c33701a, boolean z11, int i11, Map<DecodeHintType, ?> map) {
        try {
            C39149c c39149cM159454z = m159454z(c33701a, i11, z11, m159453y(c33701a, z11));
            InterfaceC26986m interfaceC26986m = map == null ? null : (InterfaceC26986m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            if (interfaceC26986m != null) {
                int[] iArrM159442b = c39149cM159454z.m159442b();
                float fM136450n = ((iArrM159442b[0] + iArrM159442b[1]) - 1) / 2.0f;
                if (z11) {
                    fM136450n = (c33701a.m136450n() - 1) - fM136450n;
                }
                interfaceC26986m.m108622a(new C26985l(fM136450n, i11));
            }
            C39148b c39148bM159451w = m159451w(c33701a, c39149cM159454z, true);
            C39148b c39148bM159451w2 = m159451w(c33701a, c39149cM159454z, false);
            return new C39150d((c39148bM159451w.m159440b() * 1597) + c39148bM159451w2.m159440b(), c39148bM159451w.m159439a() + (c39148bM159451w2.m159439a() * 4), c39149cM159454z);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: z */
    public final C39149c m159454z(C33701a c33701a, int i11, boolean z11, int[] iArr) throws NotFoundException {
        int i12;
        boolean zM136446j = c33701a.m136446j(iArr[0]);
        int i13 = iArr[0] - 1;
        while (i13 >= 0 && zM136446j != c33701a.m136446j(i13)) {
            i13--;
        }
        int i14 = i13 + 1;
        int i15 = iArr[0] - i14;
        int[] iArrM159434k = m159434k();
        System.arraycopy(iArrM159434k, 0, iArrM159434k, 1, iArrM159434k.length - 1);
        iArrM159434k[0] = i15;
        int iM159432r = AbstractC39147a.m159432r(iArrM159434k, f142363s);
        int iM136450n = iArr[1];
        if (z11) {
            int iM136450n2 = (c33701a.m136450n() - 1) - i14;
            iM136450n = (c33701a.m136450n() - 1) - iM136450n;
            i12 = iM136450n2;
        } else {
            i12 = i14;
        }
        return new C39149c(iM159432r, new int[]{i14, iArr[1]}, i12, iM136450n, i11);
    }

    /* renamed from: s */
    public static void m159447s(Collection<C39150d> collection, C39150d c39150d) {
        if (c39150d == null) {
            return;
        }
        for (C39150d c39150d2 : collection) {
            if (c39150d2.m159440b() == c39150d.m159440b()) {
                c39150d2.m159446e();
                return;
            }
        }
        collection.add(c39150d);
    }

    @Override // com.google.zxing.oned.AbstractC27009q, com.google.zxing.InterfaceC26983j
    public void reset() {
        this.f142364k.clear();
        this.f142365l.clear();
    }

    /* renamed from: u */
    public static boolean m159448u(C39150d c39150d, C39150d c39150d2) {
        int iM159439a = (c39150d.m159439a() + (c39150d2.m159439a() * 16)) % 79;
        int iM159443c = (c39150d.m159445d().m159443c() * 9) + c39150d2.m159445d().m159443c();
        if (iM159443c > 72) {
            iM159443c--;
        }
        if (iM159443c > 8) {
            iM159443c--;
        }
        if (iM159439a == iM159443c) {
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public static C26984k m159449v(C39150d c39150d, C39150d c39150d2) {
        String strValueOf = String.valueOf((c39150d.m159440b() * 4537077) + c39150d2.m159440b());
        StringBuilder sb2 = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(strValueOf);
        int i11 = 0;
        for (int i12 = 0; i12 < 13; i12++) {
            int iCharAt = sb2.charAt(i12) - '0';
            if ((i12 & 1) == 0) {
                iCharAt *= 3;
            }
            i11 += iCharAt;
        }
        int i13 = 10 - (i11 % 10);
        if (i13 == 10) {
            i13 = 0;
        }
        sb2.append(i13);
        C26985l[] c26985lArrM159441a = c39150d.m159445d().m159441a();
        C26985l[] c26985lArrM159441a2 = c39150d2.m159445d().m159441a();
        C26984k c26984k = new C26984k(sb2.toString(), null, new C26985l[]{c26985lArrM159441a[0], c26985lArrM159441a[1], c26985lArrM159441a2[0], c26985lArrM159441a2[1]}, BarcodeFormat.RSS_14);
        c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]e0");
        return c26984k;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a A[PHI: r6 r7
  0x002a: PHI (r6v7 boolean) = (r6v3 boolean), (r6v13 boolean) binds: [B:28:0x0043, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002a: PHI (r7v5 boolean) = (r7v1 boolean), (r7v11 boolean) binds: [B:28:0x0043, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d A[PHI: r6 r7
  0x002d: PHI (r6v5 boolean) = (r6v3 boolean), (r6v13 boolean) binds: [B:28:0x0043, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002d: PHI (r7v3 boolean) = (r7v1 boolean), (r7v11 boolean) binds: [B:28:0x0043, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m159450t(boolean z11, int i11) throws NotFoundException {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int iM138945d = C34986a.m138945d(m159437n());
        int iM138945d2 = C34986a.m138945d(m159435l());
        boolean z17 = true;
        boolean z18 = false;
        if (z11) {
            if (iM138945d > 12) {
                z12 = false;
                z13 = true;
            } else {
                if (iM138945d < 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = false;
            }
            if (iM138945d2 <= 12) {
                if (iM138945d2 < 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = false;
            }
            z14 = false;
            z15 = true;
        } else {
            if (iM138945d > 11) {
                z12 = false;
                z13 = true;
            } else {
                if (iM138945d < 5) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = false;
            }
            if (iM138945d2 <= 10) {
                if (iM138945d2 < 4) {
                }
                z15 = false;
            }
            z14 = false;
            z15 = true;
        }
        int i12 = (iM138945d + iM138945d2) - i11;
        if ((iM138945d & 1) == z11) {
            z16 = true;
        } else {
            z16 = false;
        }
        if ((iM138945d2 & 1) == 1) {
            z18 = true;
        }
        if (i12 != -1) {
            if (i12 != 0) {
                if (i12 == 1) {
                    if (z16) {
                        if (!z18) {
                            z17 = z12;
                            z13 = true;
                        } else {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    } else if (z18) {
                        z17 = z12;
                        z15 = true;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z16) {
                if (z18) {
                    if (iM138945d >= iM138945d2) {
                        z17 = z12;
                        z14 = true;
                        z13 = true;
                    }
                    z15 = true;
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (!z18) {
                z17 = z12;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (z16) {
            if (z18) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (z18) {
            z17 = z12;
            z14 = true;
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z17) {
            if (!z13) {
                AbstractC39147a.m159430p(m159437n(), m159438o());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z13) {
            AbstractC39147a.m159429i(m159437n(), m159438o());
        }
        if (z14) {
            if (!z15) {
                AbstractC39147a.m159430p(m159435l(), m159438o());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z15) {
            AbstractC39147a.m159429i(m159435l(), m159436m());
        }
    }

    /* renamed from: w */
    public final C39148b m159451w(C33701a c33701a, C39149c c39149c, boolean z11) throws NotFoundException {
        int i11;
        int[] iArrM159433j = m159433j();
        Arrays.fill(iArrM159433j, 0);
        if (z11) {
            AbstractC27009q.m108683g(c33701a, c39149c.m159442b()[0], iArrM159433j);
        } else {
            AbstractC27009q.m108682f(c33701a, c39149c.m159442b()[1], iArrM159433j);
            int i12 = 0;
            for (int length = iArrM159433j.length - 1; i12 < length; length--) {
                int i13 = iArrM159433j[i12];
                iArrM159433j[i12] = iArrM159433j[length];
                iArrM159433j[length] = i13;
                i12++;
            }
        }
        if (z11) {
            i11 = 16;
        } else {
            i11 = 15;
        }
        float fM138945d = C34986a.m138945d(iArrM159433j) / i11;
        int[] iArrM159437n = m159437n();
        int[] iArrM159435l = m159435l();
        float[] fArrM159438o = m159438o();
        float[] fArrM159436m = m159436m();
        for (int i14 = 0; i14 < iArrM159433j.length; i14++) {
            float f11 = iArrM159433j[i14] / fM138945d;
            int i15 = (int) (0.5f + f11);
            if (i15 < 1) {
                i15 = 1;
            } else if (i15 > 8) {
                i15 = 8;
            }
            int i16 = i14 / 2;
            if ((i14 & 1) == 0) {
                iArrM159437n[i16] = i15;
                fArrM159438o[i16] = f11 - i15;
            } else {
                iArrM159435l[i16] = i15;
                fArrM159436m[i16] = f11 - i15;
            }
        }
        m159450t(z11, i11);
        int i17 = 0;
        int i18 = 0;
        for (int length2 = iArrM159437n.length - 1; length2 >= 0; length2--) {
            int i19 = iArrM159437n[length2];
            i17 = (i17 * 9) + i19;
            i18 += i19;
        }
        int i21 = 0;
        int i22 = 0;
        for (int length3 = iArrM159435l.length - 1; length3 >= 0; length3--) {
            int i23 = iArrM159435l[length3];
            i21 = (i21 * 9) + i23;
            i22 += i23;
        }
        int i24 = i17 + (i21 * 3);
        if (z11) {
            if ((i18 & 1) == 0 && i18 <= 12 && i18 >= 4) {
                int i25 = (12 - i18) / 2;
                int i26 = f142361q[i25];
                int i27 = 9 - i26;
                return new C39148b((C39152f.m159456b(iArrM159437n, i26, false) * f142357m[i25]) + C39152f.m159456b(iArrM159435l, i27, true) + f142359o[i25], i24);
            }
            throw NotFoundException.getNotFoundInstance();
        }
        if ((i22 & 1) == 0 && i22 <= 10 && i22 >= 4) {
            int i28 = (10 - i22) / 2;
            int i29 = f142362r[i28];
            return new C39148b((C39152f.m159456b(iArrM159435l, 9 - i29, false) * f142358n[i28]) + C39152f.m159456b(iArrM159437n, i29, true) + f142360p[i28], i24);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: y */
    public final int[] m159453y(C33701a c33701a, boolean z11) throws NotFoundException {
        int[] iArrM159434k = m159434k();
        iArrM159434k[0] = 0;
        iArrM159434k[1] = 0;
        iArrM159434k[2] = 0;
        iArrM159434k[3] = 0;
        int iM136450n = c33701a.m136450n();
        int i11 = 0;
        boolean z12 = false;
        while (i11 < iM136450n) {
            z12 = !c33701a.m136446j(i11);
            if (z11 == z12) {
                break;
            }
            i11++;
        }
        int i12 = i11;
        int i13 = 0;
        while (i11 < iM136450n) {
            if (c33701a.m136446j(i11) != z12) {
                iArrM159434k[i13] = iArrM159434k[i13] + 1;
            } else {
                if (i13 == 3) {
                    if (AbstractC39147a.m159431q(iArrM159434k)) {
                        return new int[]{i12, i11};
                    }
                    i12 += iArrM159434k[0] + iArrM159434k[1];
                    iArrM159434k[0] = iArrM159434k[2];
                    iArrM159434k[1] = iArrM159434k[3];
                    iArrM159434k[2] = 0;
                    iArrM159434k[3] = 0;
                    i13--;
                } else {
                    i13++;
                }
                iArrM159434k[i13] = 1;
                z12 = !z12;
            }
            i11++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
