package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Map;
import p637hx.C33701a;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26995c extends AbstractC27009q {

    /* renamed from: a */
    public static final int[][] f101683a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* renamed from: b */
    public static final float f101684b = 0.25f;

    /* renamed from: c */
    public static final float f101685c = 0.7f;

    /* renamed from: d */
    public static final int f101686d = 98;

    /* renamed from: e */
    public static final int f101687e = 99;

    /* renamed from: f */
    public static final int f101688f = 100;

    /* renamed from: g */
    public static final int f101689g = 101;

    /* renamed from: h */
    public static final int f101690h = 102;

    /* renamed from: i */
    public static final int f101691i = 97;

    /* renamed from: j */
    public static final int f101692j = 96;

    /* renamed from: k */
    public static final int f101693k = 101;

    /* renamed from: l */
    public static final int f101694l = 100;

    /* renamed from: m */
    public static final int f101695m = 103;

    /* renamed from: n */
    public static final int f101696n = 104;

    /* renamed from: o */
    public static final int f101697o = 105;

    /* renamed from: p */
    public static final int f101698p = 106;

    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3 A[FALL_THROUGH, PHI: r20 r21
  0x00c3: PHI (r20v14 boolean) = 
  (r20v5 boolean)
  (r20v5 boolean)
  (r20v5 boolean)
  (r20v5 boolean)
  (r20v15 boolean)
  (r20v15 boolean)
  (r20v15 boolean)
  (r20v15 boolean)
 binds: [B:77:0x012b, B:85:0x0141, B:89:0x014d, B:88:0x0149, B:43:0x00c0, B:51:0x00d7, B:55:0x00e3, B:54:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r21v10 int) = (r21v1 int), (r21v6 int), (r21v6 int), (r21v6 int), (r21v1 int), (r21v12 int), (r21v12 int), (r21v12 int) binds: [B:77:0x012b, B:85:0x0141, B:89:0x014d, B:88:0x0149, B:43:0x00c0, B:51:0x00d7, B:55:0x00e3, B:54:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f5 A[PHI: r20
  0x00f5: PHI (r20v11 boolean) = (r20v5 boolean), (r20v15 boolean) binds: [B:96:0x015e, B:60:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f9 A[PHI: r20
  0x00f9: PHI (r20v10 boolean) = (r20v5 boolean), (r20v5 boolean), (r20v15 boolean), (r20v15 boolean) binds: [B:95:0x015c, B:96:0x015e, B:59:0x00f1, B:60:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0100 A[PHI: r20
  0x0100: PHI (r20v9 boolean) = (r20v5 boolean), (r20v15 boolean) binds: [B:77:0x012b, B:43:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0106 A[PHI: r20
  0x0106: PHI (r20v8 boolean) = (r20v5 boolean), (r20v15 boolean) binds: [B:77:0x012b, B:43:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010a A[PHI: r20
  0x010a: PHI (r20v7 boolean) = (r20v5 boolean), (r20v15 boolean) binds: [B:76:0x0129, B:42:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        char c11;
        boolean z11;
        boolean z12;
        boolean z13 = false;
        boolean z14 = map != null && map.containsKey(DecodeHintType.ASSUME_GS1);
        int[] iArrM108651i = m108651i(c33701a);
        int i12 = iArrM108651i[2];
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(Byte.valueOf((byte) i12));
        switch (i12) {
            case 103:
                c11 = 'e';
                break;
            case 104:
                c11 = 'd';
                break;
            case 105:
                c11 = 'c';
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        StringBuilder sb2 = new StringBuilder(20);
        int i13 = 6;
        int[] iArr = new int[6];
        char c12 = c11;
        int i14 = iArrM108651i[0];
        int i15 = iArrM108651i[1];
        char c13 = c12;
        int i16 = 0;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        int i17 = 0;
        int i18 = 0;
        boolean z18 = true;
        int i19 = 0;
        while (!z16) {
            int iM108650h = m108650h(c33701a, iArr, i15);
            arrayList.add(Byte.valueOf((byte) iM108650h));
            if (iM108650h != 106) {
                z18 = true;
            }
            if (iM108650h != 106) {
                i18++;
                i12 += i18 * iM108650h;
            }
            int i21 = i15;
            for (int i22 = 0; i22 < i13; i22++) {
                i21 += iArr[i22];
            }
            switch (iM108650h) {
                case 103:
                case 104:
                case 105:
                    throw FormatException.getFormatInstance();
                default:
                    switch (c13) {
                        case 'c':
                            if (iM108650h >= 100) {
                                if (iM108650h != 106) {
                                    z18 = false;
                                }
                                if (iM108650h != 106) {
                                    switch (iM108650h) {
                                        case 100:
                                            z11 = false;
                                            c13 = 'd';
                                            break;
                                        case 101:
                                            z11 = false;
                                            c13 = 'e';
                                            break;
                                        case 102:
                                            if (sb2.length() == 0) {
                                                i19 = 1;
                                            } else if (sb2.length() == 1) {
                                                i19 = 2;
                                            }
                                            if (z14) {
                                                if (sb2.length() == 0) {
                                                    sb2.append("]C1");
                                                } else {
                                                    sb2.append(C38027b.f140453o);
                                                }
                                            }
                                        default:
                                            z11 = false;
                                            break;
                                    }
                                } else {
                                    z11 = false;
                                    z16 = true;
                                    break;
                                }
                            } else {
                                if (iM108650h < 10) {
                                    sb2.append('0');
                                }
                                sb2.append(iM108650h);
                            }
                            z11 = false;
                        case 'd':
                            if (iM108650h < 96) {
                                if (z13 == z15) {
                                    sb2.append((char) (iM108650h + 32));
                                } else {
                                    sb2.append((char) (iM108650h + 160));
                                }
                                z13 = false;
                                z11 = false;
                                break;
                            } else {
                                if (iM108650h != 106) {
                                    z18 = false;
                                }
                                if (iM108650h != 106) {
                                    switch (iM108650h) {
                                        case 97:
                                            z12 = false;
                                            i19 = 4;
                                            break;
                                        case 98:
                                            z12 = true;
                                            c13 = 'e';
                                            break;
                                        case 99:
                                            z12 = false;
                                            c13 = 'c';
                                            break;
                                        case 100:
                                            if (z15 || !z13) {
                                                if (!z15 || !z13) {
                                                    z12 = false;
                                                    z13 = true;
                                                    break;
                                                } else {
                                                    z12 = false;
                                                    z13 = false;
                                                    z15 = false;
                                                    break;
                                                }
                                            }
                                            z12 = false;
                                            z13 = false;
                                            z15 = true;
                                            break;
                                        case 101:
                                            z12 = false;
                                            c13 = 'e';
                                            break;
                                        case 102:
                                            if (sb2.length() == 0) {
                                                i19 = 1;
                                            } else if (sb2.length() == 1) {
                                                i19 = 2;
                                            }
                                            if (z14) {
                                                if (sb2.length() == 0) {
                                                    sb2.append("]C1");
                                                } else {
                                                    sb2.append(C38027b.f140453o);
                                                }
                                            }
                                        default:
                                            z12 = false;
                                            break;
                                    }
                                } else {
                                    z12 = false;
                                    z16 = true;
                                }
                                z11 = z12;
                                break;
                            }
                        case 'e':
                            if (iM108650h >= 64) {
                                if (iM108650h >= 96) {
                                    if (iM108650h != 106) {
                                        z18 = false;
                                    }
                                    if (iM108650h != 106) {
                                        switch (iM108650h) {
                                            case 98:
                                                z12 = true;
                                                c13 = 'd';
                                                break;
                                            case 100:
                                                z12 = false;
                                                c13 = 'd';
                                                break;
                                            case 101:
                                                if (z15 || !z13) {
                                                    if (!z15 || !z13) {
                                                    }
                                                }
                                                z12 = false;
                                                z13 = false;
                                                z15 = true;
                                                break;
                                            case 102:
                                                if (sb2.length() == 0) {
                                                    i19 = 1;
                                                } else if (sb2.length() == 1) {
                                                    i19 = 2;
                                                }
                                                if (z14) {
                                                    if (sb2.length() == 0) {
                                                        sb2.append("]C1");
                                                    } else {
                                                        sb2.append(C38027b.f140453o);
                                                    }
                                                }
                                        }
                                    }
                                    z11 = z12;
                                    break;
                                } else if (z13 == z15) {
                                    sb2.append((char) (iM108650h - 64));
                                } else {
                                    sb2.append((char) (iM108650h + 64));
                                }
                            } else if (z13 == z15) {
                                sb2.append((char) (iM108650h + 32));
                            } else {
                                sb2.append((char) (iM108650h + 160));
                            }
                            z13 = false;
                            z11 = false;
                            break;
                        default:
                            z11 = false;
                            break;
                    }
                    if (z17) {
                        c13 = c13 == 'e' ? 'd' : 'e';
                    }
                    int i23 = i17;
                    i17 = iM108650h;
                    i16 = i23;
                    i14 = i15;
                    z17 = z11;
                    i15 = i21;
                    i13 = 6;
            }
            while (!z16) {
            }
        }
        int i24 = i15 - i14;
        int iM136449m = c33701a.m136449m(i15);
        if (!c33701a.m136452p(iM136449m, Math.min(c33701a.m136450n(), ((iM136449m - i14) / 2) + iM136449m), false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        if ((i12 - (i18 * i16)) % 103 != i16) {
            throw ChecksumException.getChecksumInstance();
        }
        int length = sb2.length();
        if (length == 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (length > 0 && z18) {
            if (c13 == 'c') {
                sb2.delete(length - 2, length);
            } else {
                sb2.delete(length - 1, length);
            }
        }
        float f11 = (iArrM108651i[1] + iArrM108651i[0]) / 2.0f;
        float f12 = i14 + (i24 / 2.0f);
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i25 = 0; i25 < size; i25++) {
            bArr[i25] = ((Byte) arrayList.get(i25)).byteValue();
        }
        float f13 = i11;
        C26984k c26984k = new C26984k(sb2.toString(), bArr, new C26985l[]{new C26985l(f11, f13), new C26985l(f12, f13)}, BarcodeFormat.CODE_128);
        c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]C" + i19);
        return c26984k;
    }

    /* renamed from: h */
    public static int m108650h(C33701a c33701a, int[] iArr, int i11) throws NotFoundException {
        AbstractC27009q.m108682f(c33701a, i11, iArr);
        float f11 = 0.25f;
        int i12 = -1;
        int i13 = 0;
        while (true) {
            int[][] iArr2 = f101683a;
            if (i13 >= iArr2.length) {
                break;
            }
            float fM108681e = AbstractC27009q.m108681e(iArr, iArr2[i13], 0.7f);
            if (fM108681e < f11) {
                i12 = i13;
                f11 = fM108681e;
            }
            i13++;
        }
        if (i12 >= 0) {
            return i12;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: i */
    public static int[] m108651i(C33701a c33701a) throws NotFoundException {
        int iM136450n = c33701a.m136450n();
        int iM136448l = c33701a.m136448l(0);
        int[] iArr = new int[6];
        int i11 = iM136448l;
        boolean z11 = false;
        int i12 = 0;
        while (iM136448l < iM136450n) {
            if (c33701a.m136446j(iM136448l) != z11) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 == 5) {
                    int i13 = -1;
                    float f11 = 0.25f;
                    for (int i14 = 103; i14 <= 105; i14++) {
                        float fM108681e = AbstractC27009q.m108681e(iArr, f101683a[i14], 0.7f);
                        if (fM108681e < f11) {
                            i13 = i14;
                            f11 = fM108681e;
                        }
                    }
                    if (i13 >= 0 && c33701a.m136452p(Math.max(0, i11 - ((iM136448l - i11) / 2)), i11, false)) {
                        return new int[]{i11, iM136448l, i13};
                    }
                    i11 += iArr[0] + iArr[1];
                    int i15 = i12 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i15);
                    iArr[i15] = 0;
                    iArr[i12] = 0;
                    i12--;
                } else {
                    i12++;
                }
                iArr[i12] = 1;
                z11 = !z11;
            }
            iM136448l++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
