package p665ix;

import com.google.zxing.C26985l;
import com.google.zxing.NotFoundException;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ix.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C34987b {

    /* renamed from: b */
    public static final int f132394b = 32;

    /* renamed from: a */
    public final C33702b f132395a;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0031 A[EDGE_INSN: B:70:0x0031->B:22:0x0031 BREAK  A[LOOP:1: B:13:0x001c->B:73:0x001c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0067 A[EDGE_INSN: B:86:0x0067->B:47:0x0067 BREAK  A[LOOP:3: B:38:0x0053->B:91:0x0053], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] m138946a(int i11, int i12, int i13, int i14, boolean z11) {
        int i15;
        int i16;
        int i17 = (i13 + i14) / 2;
        int i18 = i17;
        while (i18 >= i13) {
            C33702b c33702b = this.f132395a;
            if (!z11) {
                if (!c33702b.m136467f(i11, i18)) {
                    i16 = i18;
                    while (true) {
                        i16--;
                        if (i16 >= i13) {
                        }
                    }
                    int i19 = i18 - i16;
                    if (i16 < i13) {
                        break;
                    }
                    break;
                    break;
                }
                i18--;
            } else if (c33702b.m136467f(i18, i11)) {
                i18--;
            } else {
                i16 = i18;
                while (true) {
                    i16--;
                    if (i16 >= i13) {
                        break;
                    }
                    C33702b c33702b2 = this.f132395a;
                    if (z11) {
                        if (c33702b2.m136467f(i16, i11)) {
                            break;
                        }
                    } else if (c33702b2.m136467f(i11, i16)) {
                        break;
                    }
                }
                int i192 = i18 - i16;
                if (i16 < i13 || i192 > i12) {
                    break;
                }
                i18 = i16;
            }
        }
        int i21 = i18 + 1;
        while (i17 < i14) {
            C33702b c33702b3 = this.f132395a;
            if (!z11) {
                if (!c33702b3.m136467f(i11, i17)) {
                    i15 = i17;
                    while (true) {
                        i15++;
                        if (i15 < i14) {
                        }
                    }
                    int i22 = i15 - i17;
                    if (i15 >= i14) {
                        break;
                    }
                    break;
                    break;
                }
                i17++;
            } else if (c33702b3.m136467f(i17, i11)) {
                i17++;
            } else {
                i15 = i17;
                while (true) {
                    i15++;
                    if (i15 < i14) {
                        break;
                    }
                    C33702b c33702b4 = this.f132395a;
                    if (z11) {
                        if (c33702b4.m136467f(i15, i11)) {
                            break;
                        }
                    } else if (c33702b4.m136467f(i11, i15)) {
                        break;
                    }
                }
                int i222 = i15 - i17;
                if (i15 >= i14 || i222 > i12) {
                    break;
                }
                i17 = i15;
            }
        }
        int i23 = i17 - 1;
        if (i23 > i21) {
            return new int[]{i21, i23};
        }
        return null;
    }

    /* renamed from: b */
    public C26985l[] m138947b() throws NotFoundException {
        int iM136470k = this.f132395a.m136470k();
        int iM136474o = this.f132395a.m136474o();
        int i11 = iM136470k / 2;
        int i12 = iM136474o / 2;
        int iMax = Math.max(1, iM136470k / 256);
        int iMax2 = Math.max(1, iM136474o / 256);
        int i13 = -iMax;
        int i14 = i12 / 2;
        int iM108621d = ((int) m138948c(i12, 0, 0, iM136474o, i11, i13, 0, iM136470k, i14).m108621d()) - 1;
        int i15 = i11 / 2;
        C26985l c26985lM138948c = m138948c(i12, -iMax2, 0, iM136474o, i11, 0, iM108621d, iM136470k, i15);
        int iM108620c = ((int) c26985lM138948c.m108620c()) - 1;
        C26985l c26985lM138948c2 = m138948c(i12, iMax2, iM108620c, iM136474o, i11, 0, iM108621d, iM136470k, i15);
        int iM108620c2 = ((int) c26985lM138948c2.m108620c()) + 1;
        C26985l c26985lM138948c3 = m138948c(i12, 0, iM108620c, iM108620c2, i11, iMax, iM108621d, iM136470k, i14);
        return new C26985l[]{m138948c(i12, 0, iM108620c, iM108620c2, i11, i13, iM108621d, ((int) c26985lM138948c3.m108621d()) + 1, i12 / 4), c26985lM138948c, c26985lM138948c2, c26985lM138948c3};
    }

    /* renamed from: c */
    public final C26985l m138948c(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) throws NotFoundException {
        int[] iArr = null;
        int i21 = i11;
        int i22 = i15;
        while (i22 < i18 && i22 >= i17 && i21 < i14 && i21 >= i13) {
            int[] iArrM138946a = i12 == 0 ? m138946a(i22, i19, i13, i14, true) : m138946a(i21, i19, i17, i18, false);
            if (iArrM138946a == null) {
                if (iArr == null) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (i12 == 0) {
                    int i23 = i22 - i16;
                    int i24 = iArr[0];
                    if (i24 >= i11) {
                        return new C26985l(iArr[1], i23);
                    }
                    if (iArr[1] > i11) {
                        return new C26985l(iArr[i16 <= 0 ? (char) 1 : (char) 0], i23);
                    }
                    return new C26985l(i24, i23);
                }
                int i25 = i21 - i12;
                int i26 = iArr[0];
                if (i26 >= i15) {
                    return new C26985l(i25, iArr[1]);
                }
                if (iArr[1] > i15) {
                    return new C26985l(i25, iArr[i12 >= 0 ? (char) 1 : (char) 0]);
                }
                return new C26985l(i25, i26);
            }
            i22 += i16;
            i21 += i12;
            iArr = iArrM138946a;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public C34987b(C33702b c33702b) {
        this.f132395a = c33702b;
    }
}
