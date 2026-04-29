package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27734q0 extends AbstractC27649h5 {

    /* renamed from: a */
    private static final char[] f104589a;

    /* renamed from: b */
    private static final char[] f104590b = {'T', 'N', '*', 'E'};

    /* renamed from: c */
    private static final char[] f104591c = {'/', ':', '+', '.'};

    /* renamed from: d */
    private static final char f104592d;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f104589a = cArr;
        f104592d = cArr[0];
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5
    /* renamed from: a */
    public boolean[] mo111411a(String str) {
        int i11;
        if (str.length() < 2) {
            StringBuilder sb2 = new StringBuilder();
            char c11 = f104592d;
            sb2.append(c11);
            sb2.append(str);
            sb2.append(c11);
            str = sb2.toString();
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f104589a;
            boolean zM111817a = C27724p0.m111817a(cArr, upperCase);
            boolean zM111817a2 = C27724p0.m111817a(cArr, upperCase2);
            char[] cArr2 = f104590b;
            boolean zM111817a3 = C27724p0.m111817a(cArr2, upperCase);
            boolean zM111817a4 = C27724p0.m111817a(cArr2, upperCase2);
            if (zM111817a) {
                if (!zM111817a2) {
                    throw new IllegalArgumentException("Invalid start/end guards: error contents");
                }
            } else if (zM111817a3) {
                if (!zM111817a4) {
                    throw new IllegalArgumentException("Invalid start/end guards: error contents");
                }
            } else if (!zM111817a2 && !zM111817a4) {
                StringBuilder sb3 = new StringBuilder();
                char c12 = f104592d;
                sb3.append(c12);
                sb3.append(str);
                sb3.append(c12);
                str = sb3.toString();
            } else {
                throw new IllegalArgumentException("Invalid start/end guards: error contents");
            }
        }
        int i12 = 20;
        for (int i13 = 1; i13 < str.length() - 1; i13++) {
            if (!Character.isDigit(str.charAt(i13)) && str.charAt(i13) != '-' && str.charAt(i13) != '$') {
                if (C27724p0.m111817a(f104591c, str.charAt(i13))) {
                    i12 += 10;
                } else {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i13) + '\'');
                }
            } else {
                i12 += 9;
            }
        }
        boolean[] zArr = new boolean[i12 + (str.length() - 1)];
        int i14 = 0;
        for (int i15 = 0; i15 < str.length(); i15++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i15));
            if (i15 == 0 || i15 == str.length() - 1) {
                if (upperCase3 != '*') {
                    if (upperCase3 != 'E') {
                        if (upperCase3 != 'N') {
                            if (upperCase3 == 'T') {
                                upperCase3 = 'A';
                            }
                        } else {
                            upperCase3 = 'B';
                        }
                    } else {
                        upperCase3 = 'D';
                    }
                } else {
                    upperCase3 = 'C';
                }
            }
            int i16 = 0;
            while (true) {
                char[] cArr3 = C27724p0.f104568e;
                if (i16 < cArr3.length) {
                    if (upperCase3 == cArr3[i16]) {
                        i11 = C27724p0.f104569f[i16];
                        break;
                    }
                    i16++;
                } else {
                    i11 = 0;
                    break;
                }
            }
            int i17 = 0;
            boolean z11 = true;
            while (true) {
                int i18 = 0;
                while (i17 < 7) {
                    zArr[i14] = z11;
                    i14++;
                    if (((i11 >> (6 - i17)) & 1) == 0 || i18 == 1) {
                        break;
                    }
                    i18++;
                }
                z11 = !z11;
                i17++;
            }
            if (i15 < str.length() - 1) {
                zArr[i14] = false;
                i14++;
            }
        }
        return zArr;
    }
}
