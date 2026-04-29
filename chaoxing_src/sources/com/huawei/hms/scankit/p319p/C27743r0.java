package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27743r0 extends AbstractC27639g5 {

    /* renamed from: a */
    public static final int[][] f104627a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* renamed from: a */
    private static boolean m111934a(C27742r c27742r, int i11, int i12) {
        return c27742r.m111914a(i11, i12, false, false);
    }

    /* renamed from: b */
    private static float m111937b(C27742r c27742r, int[] iArr, int i11) {
        int[] iArr2 = new int[7];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        for (int i12 : iArr) {
            i11 += i12;
        }
        boolean z11 = true;
        int i13 = 0;
        while (z11 && i11 < c27742r.m111924e()) {
            if (c27742r.m111918b(i11)) {
                i13++;
                i11++;
            } else {
                iArr2[6] = i13;
                z11 = false;
            }
        }
        int[][] iArr3 = f104627a;
        return AbstractC27639g5.m111368a(iArr2, iArr3[iArr3.length - 1], 0.7f);
    }

    /* renamed from: c */
    private int[] m111939c(StringBuilder sb2, int[] iArr) throws C27573a {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = iArr[0];
        int i17 = iArr[1] != 1 ? 0 : 1;
        int i18 = iArr[2] != 1 ? 0 : 1;
        int i19 = iArr[3] == 1 ? 1 : 0;
        int i21 = iArr[4];
        if (iArr[5] == 1) {
            i11 = i21;
            i12 = 1;
        } else {
            i11 = i21;
            i12 = 0;
        }
        int i22 = iArr[6] == 1 ? 1 : 0;
        if (i16 >= 100) {
            int i23 = i16 == 106 ? i19 : 0;
            if (i16 != 106) {
                switch (i16) {
                    case 100:
                        i15 = i22;
                        i13 = i23;
                        i14 = 100;
                        break;
                    case 101:
                        i15 = i22;
                        i13 = i23;
                        i14 = 101;
                        break;
                    case 102:
                        i13 = i23;
                        break;
                    default:
                        throw C27573a.m110993a();
                }
            } else {
                i13 = i23;
                i14 = i11;
                i15 = 1;
            }
            return new int[]{i16, i17, i18, i13, i14, i12, i15};
        }
        if (i16 < 10) {
            sb2.append('0');
        }
        sb2.append(i16);
        i13 = i19;
        i14 = i11;
        i15 = i22;
        return new int[]{i16, i17, i18, i13, i14, i12, i15};
    }

    /* renamed from: a */
    private static int[] m111935a(C27742r c27742r) throws C27573a {
        int iM111924e = c27742r.m111924e();
        int iM111919c = c27742r.m111919c(0);
        int[] iArr = new int[6];
        int i11 = iM111919c;
        boolean z11 = false;
        int i12 = 0;
        while (iM111919c < iM111924e) {
            if (c27742r.m111918b(iM111919c) != z11) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 == 5) {
                    int i13 = -1;
                    float f11 = 0.25f;
                    for (int i14 = 103; i14 <= 105; i14++) {
                        float fM111368a = AbstractC27639g5.m111368a(iArr, f104627a[i14], 0.7f);
                        if (fM111368a < f11) {
                            i13 = i14;
                            f11 = fM111368a;
                        }
                    }
                    if (i13 >= 0) {
                        return new int[]{i11, iM111919c, i13};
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
            iM111919c++;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: b */
    private int[] m111938b(StringBuilder sb2, int[] iArr) throws C27573a {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = iArr[0];
        int i17 = 1;
        int i18 = iArr[1] == 1 ? 1 : 0;
        int i19 = iArr[2] == 1 ? 1 : 0;
        int i21 = iArr[3] == 1 ? 1 : 0;
        int i22 = iArr[4];
        int i23 = iArr[5] == 1 ? 1 : 0;
        int i24 = iArr[6] == 1 ? 1 : 0;
        if (i16 >= 96) {
            if (i16 != 106) {
                i21 = 0;
            }
            if (i16 != 106) {
                switch (i16) {
                    case 96:
                    case 97:
                    case 102:
                        i17 = i18;
                        i11 = i19;
                        i12 = i21;
                        i13 = i22;
                        i14 = i23;
                        break;
                    case 98:
                        i15 = i24;
                        i17 = i18;
                        i11 = i19;
                        i12 = i21;
                        i13 = 101;
                        i14 = 1;
                        break;
                    case 99:
                        i17 = i18;
                        i11 = i19;
                        i12 = i21;
                        i14 = i23;
                        i13 = 99;
                        break;
                    case 100:
                        if (i19 == 0 && i18 != 0) {
                            i12 = i21;
                            i13 = i22;
                            i14 = i23;
                            i17 = 0;
                            i11 = 1;
                            break;
                        } else if (i19 != 0 && i18 != 0) {
                            i12 = i21;
                            i13 = i22;
                            i14 = i23;
                            i17 = 0;
                            i11 = 0;
                            break;
                        } else {
                            i11 = i19;
                            i12 = i21;
                            i13 = i22;
                            i14 = i23;
                            break;
                        }
                    case 101:
                        i17 = i18;
                        i11 = i19;
                        i12 = i21;
                        i14 = i23;
                        i13 = 101;
                        break;
                    default:
                        throw C27573a.m110993a();
                }
            } else {
                i17 = i18;
                i11 = i19;
                i12 = i21;
                i13 = i22;
                i14 = i23;
                i15 = 1;
            }
            return new int[]{i16, i17, i11, i12, i13, i14, i15};
        }
        if (i18 == i19) {
            sb2.append((char) (i16 + 32));
        } else {
            sb2.append((char) (i16 + 160));
        }
        i11 = i19;
        i12 = i21;
        i13 = i22;
        i14 = i23;
        i17 = 0;
        i15 = i24;
        return new int[]{i16, i17, i11, i12, i13, i14, i15};
    }

    /* renamed from: a */
    private static int m111932a(C27742r c27742r, int[] iArr, int i11) throws C27573a {
        float fM111368a;
        AbstractC27639g5.m111371a(c27742r, i11, iArr);
        float f11 = 0.25f;
        int i12 = -1;
        int i13 = 0;
        while (true) {
            int[][] iArr2 = f104627a;
            if (i13 >= iArr2.length) {
                break;
            }
            int[] iArr3 = iArr2[i13];
            if (i13 == iArr2.length - 1) {
                fM111368a = m111937b(c27742r, iArr, i11);
            } else {
                fM111368a = AbstractC27639g5.m111368a(iArr, iArr3, 0.7f);
            }
            if (fM111368a < f11) {
                i12 = i13;
                f11 = fM111368a;
            }
            i13++;
        }
        if (i12 >= 0) {
            return i12;
        }
        throw C27573a.m110993a();
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27639g5
    /* renamed from: a */
    public C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        C27742r c27742r2;
        int[] iArrM111935a = m111935a(c27742r);
        int i12 = iArrM111935a[0];
        int i13 = i12 - (((iArrM111935a[1] - i12) / 11) * 10);
        if (i13 <= 0 || i13 >= i12) {
            c27742r2 = c27742r;
        } else {
            c27742r2 = c27742r;
            if (!m111934a(c27742r2, i13, i12)) {
                throw C27573a.m110993a();
            }
        }
        int i14 = iArrM111935a[2];
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(Byte.valueOf((byte) i14));
        int i15 = i14 == 103 ? 101 : i14 == 104 ? 100 : i14 == 105 ? 99 : 0;
        if (i15 != 0) {
            int i16 = i15;
            StringBuilder sb2 = new StringBuilder(20);
            int[] iArr = new int[7];
            iArr[6] = i16;
            m111933a(sb2, iArrM111935a, iArr, i14, c27742r2, arrayList);
            int i17 = iArr[0];
            int i18 = iArr[1];
            int i19 = iArr[2];
            int i21 = iArr[3];
            int i22 = iArr[4];
            boolean z11 = iArr[5] == 1;
            int i23 = iArr[6];
            int i24 = i18 - i17;
            if ((i21 - (i22 * i19)) % 103 == i19) {
                int length = sb2.length();
                if (length != 0) {
                    if (length > 0 && z11) {
                        if (i23 == 99) {
                            sb2.delete(length - 2, length);
                        } else {
                            sb2.delete(length - 1, length);
                        }
                    }
                    float f11 = iArrM111935a[0];
                    float f12 = i17 + ((i24 * 13) / 11);
                    int size = arrayList.size();
                    byte[] bArr = new byte[size];
                    for (int i25 = 0; i25 < size; i25++) {
                        bArr[i25] = arrayList.get(i25).byteValue();
                    }
                    float f13 = i11;
                    return new C27758s6(sb2.toString(), bArr, new C27776u6[]{new C27776u6(f11, f13), new C27776u6(f12, f13)}, BarcodeFormat.CODE_128);
                }
                throw C27573a.m110993a();
            }
            throw C27573a.m110993a();
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private void m111933a(StringBuilder sb2, int[] iArr, int[] iArr2, int i11, C27742r c27742r, List<Byte> list) throws C27573a {
        int i12;
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = 6;
        int[] iArr3 = new int[6];
        int i16 = iArr2[6];
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i21 = 1;
        int i22 = 0;
        int i23 = 0;
        boolean z11 = false;
        int i24 = 0;
        int i25 = i14;
        int i26 = i13;
        int i27 = i11;
        while (i17 == 0) {
            int iM111932a = m111932a(c27742r, iArr3, i25);
            list.add(Byte.valueOf((byte) iM111932a));
            if (iM111932a != 106) {
                i19++;
                i27 += i19 * iM111932a;
                i21 = 1;
            }
            int i28 = i25;
            for (int i29 = 0; i29 < i15; i29++) {
                i28 += iArr3[i29];
            }
            if (iM111932a != 105) {
                int[] iArrM111939c = new int[7];
                iArrM111939c[0] = iM111932a;
                iArrM111939c[1] = i22;
                iArrM111939c[2] = i23;
                iArrM111939c[3] = i21;
                iArrM111939c[4] = i16;
                iArrM111939c[5] = 0;
                iArrM111939c[i15] = i17;
                if (i16 == 101) {
                    iArrM111939c = m111936a(sb2, iArrM111939c);
                } else if (i16 == 100) {
                    iArrM111939c = m111938b(sb2, iArrM111939c);
                } else if (i16 == 99) {
                    iArrM111939c = m111939c(sb2, iArrM111939c);
                }
                int i31 = iArrM111939c[0];
                int i32 = iArrM111939c[1] == 1 ? 1 : 0;
                i23 = iArrM111939c[2] == 1 ? 1 : 0;
                int i33 = iArrM111939c[3] == 1 ? 1 : 0;
                boolean z12 = iArrM111939c[5] == 1;
                i17 = iArrM111939c[6] == 1 ? 1 : 0;
                if (z11) {
                    i12 = iArrM111939c[4] == 101 ? 100 : 101;
                } else {
                    i12 = iArrM111939c[4];
                }
                int i34 = i24;
                i24 = i31;
                i16 = i12;
                i18 = i34;
                z11 = z12;
                i22 = i32;
                i15 = 6;
                i21 = i33;
                i26 = i25;
                i25 = i28;
            } else {
                throw C27573a.m110993a();
            }
        }
        iArr2[0] = i26;
        iArr2[1] = i25;
        iArr2[2] = i18;
        iArr2[3] = i27;
        iArr2[4] = i19;
        iArr2[5] = i21;
        iArr2[6] = i16;
    }

    /* renamed from: a */
    private int[] m111936a(StringBuilder sb2, int[] iArr) throws C27573a {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = iArr[0];
        int i17 = 1;
        int i18 = iArr[1] == 1 ? 1 : 0;
        int i19 = iArr[2] == 1 ? 1 : 0;
        int i21 = iArr[3] == 1 ? 1 : 0;
        int i22 = iArr[4];
        int i23 = iArr[5] == 1 ? 1 : 0;
        int i24 = iArr[6] == 1 ? 1 : 0;
        if (i16 < 64) {
            if (i18 == i19) {
                sb2.append((char) (i16 + 32));
            } else {
                sb2.append((char) (i16 + 160));
            }
        } else {
            if (i16 >= 96) {
                if (i16 != 106) {
                    i21 = 0;
                }
                if (i16 != 106) {
                    switch (i16) {
                        case 96:
                        case 97:
                        case 102:
                            i17 = i18;
                            i11 = i19;
                            i12 = i21;
                            i13 = i22;
                            i14 = i23;
                            i15 = i24;
                            break;
                        case 98:
                            i15 = i24;
                            i17 = i18;
                            i11 = i19;
                            i12 = i21;
                            i13 = 100;
                            i14 = 1;
                            break;
                        case 99:
                            i17 = i18;
                            i11 = i19;
                            i12 = i21;
                            i14 = i23;
                            i13 = 99;
                            i15 = i24;
                            break;
                        case 100:
                            i17 = i18;
                            i11 = i19;
                            i12 = i21;
                            i14 = i23;
                            i13 = 100;
                            i15 = i24;
                            break;
                        case 101:
                            if (i19 == 0 && i18 != 0) {
                                i12 = i21;
                                i13 = i22;
                                i14 = i23;
                                i17 = 0;
                                i11 = 1;
                            } else if (i19 == 0 || i18 == 0) {
                                i11 = i19;
                                i12 = i21;
                                i13 = i22;
                                i14 = i23;
                            } else {
                                i12 = i21;
                                i13 = i22;
                                i14 = i23;
                                i17 = 0;
                                i11 = 0;
                            }
                            i15 = i24;
                            break;
                        default:
                            throw C27573a.m110993a();
                    }
                } else {
                    i17 = i18;
                    i11 = i19;
                    i12 = i21;
                    i13 = i22;
                    i14 = i23;
                    i15 = 1;
                }
                return new int[]{i16, i17, i11, i12, i13, i14, i15};
            }
            if (i18 == i19) {
                sb2.append((char) (i16 - 64));
            } else {
                sb2.append((char) (i16 + 64));
            }
        }
        i11 = i19;
        i12 = i21;
        i13 = i22;
        i14 = i23;
        i17 = 0;
        i15 = i24;
        return new int[]{i16, i17, i11, i12, i13, i14, i15};
    }
}
