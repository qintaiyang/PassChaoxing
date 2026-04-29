package com.huawei.hms.scankit.p319p;

import com.google.zxing.datamatrix.encoder.C26974j;
import io.noties.markwon.ext.latex.C34207e;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.text.C36700v0;
import p501d1.InterfaceC32369r;
import p563f2.C32947a;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27715o1 {

    /* renamed from: a */
    private static final char[] f104527a = {'*', '*', '*', C34207e.f129636e, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* renamed from: b */
    private static final char[] f104528b;

    /* renamed from: c */
    private static final char[] f104529c;

    /* renamed from: d */
    private static final char[] f104530d;

    /* renamed from: e */
    private static final char[] f104531e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.o1$b */
    public enum b {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE,
        UPPER_ENCODE
    }

    /* renamed from: a */
    public static C27789w1 m111765a(byte[] bArr, Map<EnumC27685l1, ?> map) throws C27573a {
        C27787w c27787w = new C27787w(bArr);
        StringBuilder sb2 = new StringBuilder(100);
        StringBuilder sb3 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        b bVarM111764a = b.ASCII_ENCODE;
        do {
            b bVar = b.ASCII_ENCODE;
            if (bVarM111764a == bVar) {
                bVarM111764a = m111764a(c27787w, sb2, sb3);
            } else {
                int i11 = a.f104532a[bVarM111764a.ordinal()];
                if (i11 == 1) {
                    m111770b(c27787w, sb2);
                } else if (i11 == 2) {
                    m111773d(c27787w, sb2);
                } else if (i11 == 3) {
                    m111767a(c27787w, sb2);
                } else if (i11 == 4) {
                    m111772c(c27787w, sb2);
                } else {
                    if (i11 != 5) {
                        throw C27573a.m110994a("AIScanException");
                    }
                    m111768a(c27787w, sb2, arrayList);
                }
                bVarM111764a = bVar;
            }
            if (bVarM111764a == b.PAD_ENCODE) {
                break;
            }
        } while (c27787w.m112190a() > 0);
        if (sb3.length() > 0) {
            sb2.append((CharSequence) sb3);
        }
        int length = sb2.length();
        byte[] bArr2 = new byte[length];
        for (int i12 = 0; i12 < length; i12++) {
            bArr2[i12] = (byte) sb2.charAt(i12);
        }
        try {
            String str = new String(bArr2, C27601c7.m111186a(bArr2, map));
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            return new C27789w1(bArr, str, arrayList, null);
        } catch (UnsupportedEncodingException unused) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: b */
    private static void m111770b(C27787w c27787w, StringBuilder sb2) throws C27573a {
        int iM112191a;
        int[] iArr = new int[3];
        boolean z11 = false;
        int i11 = 0;
        while (c27787w.m112190a() != 8 && (iM112191a = c27787w.m112191a(8)) != 254) {
            m111766a(iM112191a, c27787w.m112191a(8), iArr);
            for (int i12 = 0; i12 < 3; i12++) {
                int[] iArrM111771b = m111771b(sb2, i11, iArr[i12], z11);
                i11 = iArrM111771b[0];
                z11 = iArrM111771b[1] == 1;
            }
            if (c27787w.m112190a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: d */
    private static void m111773d(C27787w c27787w, StringBuilder sb2) throws C27573a {
        int iM112191a;
        int[] iArr = new int[3];
        boolean z11 = false;
        int i11 = 0;
        while (c27787w.m112190a() != 8 && (iM112191a = c27787w.m112191a(8)) != 254) {
            m111766a(iM112191a, c27787w.m112191a(8), iArr);
            for (int i12 = 0; i12 < 3; i12++) {
                int[] iArrM111769a = m111769a(sb2, i11, iArr[i12], z11);
                i11 = iArrM111769a[0];
                z11 = iArrM111769a[1] == 1;
            }
            if (c27787w.m112190a() <= 0) {
                return;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.o1$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f104532a;

        static {
            int[] iArr = new int[b.values().length];
            f104532a = iArr;
            try {
                iArr[b.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104532a[b.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f104532a[b.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f104532a[b.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f104532a[b.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        char[] cArr = {'!', C36700v0.f136558b, '#', '$', '%', C36700v0.f136560d, '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', C36700v0.f136561e, C32947a.f126952h, C36700v0.f136562f, '?', '@', '[', '\\', ']', '^', '_'};
        f104528b = cArr;
        f104529c = new char[]{'*', '*', '*', C34207e.f129636e, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        f104530d = cArr;
        f104531e = new char[]{'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};
    }

    /* renamed from: c */
    private static void m111772c(C27787w c27787w, StringBuilder sb2) {
        while (c27787w.m112190a() > 16) {
            for (int i11 = 0; i11 < 4; i11++) {
                int iM112191a = c27787w.m112191a(6);
                if (iM112191a == 31) {
                    int iM112192b = 8 - c27787w.m112192b();
                    if (iM112192b != 8) {
                        c27787w.m112191a(iM112192b);
                        return;
                    }
                    return;
                }
                if ((iM112191a & 32) == 0) {
                    iM112191a |= 64;
                }
                sb2.append((char) iM112191a);
            }
            if (c27787w.m112190a() <= 0) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private static int[] m111771b(StringBuilder sb2, int i11, int i12, boolean z11) throws C27573a {
        int i13;
        boolean z12;
        if (i11 != 0) {
            if (i11 == 1) {
                if (z11) {
                    i12 += 128;
                }
                sb2.append((char) i12);
            } else if (i11 == 2) {
                char[] cArr = f104528b;
                if (i12 < cArr.length) {
                    char c11 = cArr[i12];
                    if (z11) {
                        c11 = (char) (c11 + 128);
                    }
                    sb2.append(c11);
                    z12 = false;
                } else if (i12 == 27) {
                    sb2.append(C38027b.f140453o);
                    z12 = z11;
                } else {
                    if (i12 != 30) {
                        throw C27573a.m110994a("AIScanException");
                    }
                    z12 = true;
                }
                i11 = 0;
                i13 = z12;
            } else if (i11 == 3) {
                sb2.append((char) (z11 ? i12 + 224 : i12 + 96));
            } else {
                throw C27573a.m110994a("AIScanException");
            }
            i11 = 0;
            i13 = 0;
        } else if (i12 < 3) {
            i11 = i12 + 1;
            i13 = z11;
        } else {
            char[] cArr2 = f104527a;
            if (i12 < cArr2.length) {
                char c12 = cArr2[i12];
                if (z11) {
                    c12 = (char) (c12 + 128);
                }
                sb2.append(c12);
                i13 = 0;
            } else {
                throw C27573a.m110994a("AIScanException");
            }
        }
        return new int[]{i11, i13};
    }

    /* renamed from: a */
    private static b m111764a(C27787w c27787w, StringBuilder sb2, StringBuilder sb3) throws C27573a {
        boolean z11 = false;
        do {
            int iM112191a = c27787w.m112191a(8);
            if (iM112191a == 0) {
                throw C27573a.m110994a("AIScanException");
            }
            if (iM112191a <= 128) {
                if (z11) {
                    iM112191a += 128;
                }
                sb2.append((char) (iM112191a - 1));
                return b.ASCII_ENCODE;
            }
            if (iM112191a == 129) {
                return b.PAD_ENCODE;
            }
            if (iM112191a <= 229) {
                int i11 = iM112191a - 130;
                if (i11 < 10) {
                    sb2.append('0');
                }
                sb2.append(i11);
            } else {
                b bVarM111763a = m111763a(iM112191a, sb2, sb3, c27787w);
                if (bVarM111763a != null) {
                    if (bVarM111763a != b.UPPER_ENCODE) {
                        return bVarM111763a;
                    }
                    z11 = true;
                }
            }
        } while (c27787w.m112190a() > 0);
        return b.ASCII_ENCODE;
    }

    /* renamed from: a */
    private static b m111763a(int i11, StringBuilder sb2, StringBuilder sb3, C27787w c27787w) throws C27573a {
        switch (i11) {
            case 230:
                return b.C40_ENCODE;
            case 231:
                return b.BASE256_ENCODE;
            case 232:
                sb2.append(C38027b.f140453o);
                return null;
            case 233:
            case 234:
            case 241:
                return null;
            case 235:
                return b.UPPER_ENCODE;
            case 236:
                sb2.append(C26974j.f101583l);
                sb3.insert(0, C26974j.f101585n);
                return null;
            case 237:
                sb2.append(C26974j.f101584m);
                sb3.insert(0, C26974j.f101585n);
                return null;
            case 238:
                return b.ANSIX12_ENCODE;
            case 239:
                return b.TEXT_ENCODE;
            case 240:
                return b.EDIFACT_ENCODE;
            default:
                if (i11 == 254 && c27787w.m112190a() == 0) {
                    return null;
                }
                throw C27573a.m110994a("AIScanException");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static int[] m111769a(StringBuilder sb2, int i11, int i12, boolean z11) throws C27573a {
        int i13;
        boolean z12;
        if (i11 != 0) {
            if (i11 == 1) {
                if (z11) {
                    i12 = (char) (i12 + 128);
                }
                sb2.append(i12);
            } else if (i11 == 2) {
                char[] cArr = f104530d;
                if (i12 < cArr.length) {
                    char c11 = cArr[i12];
                    if (z11) {
                        c11 = (char) (c11 + 128);
                    }
                    sb2.append(c11);
                    z12 = false;
                } else if (i12 == 27) {
                    sb2.append(C38027b.f140453o);
                    z12 = z11;
                } else {
                    if (i12 != 30) {
                        throw C27573a.m110994a("AIScanException");
                    }
                    z12 = true;
                }
                i11 = 0;
                i13 = z12;
            } else if (i11 == 3) {
                char[] cArr2 = f104531e;
                if (i12 < cArr2.length) {
                    char c12 = cArr2[i12];
                    if (z11) {
                        c12 = (char) (c12 + 128);
                    }
                    sb2.append(c12);
                } else {
                    throw C27573a.m110994a("AIScanException");
                }
            } else {
                throw C27573a.m110994a("AIScanException");
            }
            i11 = 0;
            i13 = 0;
        } else if (i12 < 3) {
            i11 = i12 + 1;
            i13 = z11;
        } else {
            char[] cArr3 = f104529c;
            if (i12 < cArr3.length) {
                char c13 = cArr3[i12];
                if (z11) {
                    c13 = (char) (c13 + 128);
                }
                sb2.append(c13);
                i13 = 0;
            } else {
                throw C27573a.m110994a("AIScanException");
            }
        }
        return new int[]{i11, i13};
    }

    /* renamed from: a */
    private static void m111767a(C27787w c27787w, StringBuilder sb2) throws C27573a {
        int iM112191a;
        int[] iArr = new int[3];
        while (c27787w.m112190a() != 8 && (iM112191a = c27787w.m112191a(8)) != 254) {
            m111766a(iM112191a, c27787w.m112191a(8), iArr);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (i12 == 0) {
                    sb2.append('\r');
                } else if (i12 == 1) {
                    sb2.append('*');
                } else if (i12 == 2) {
                    sb2.append(C36700v0.f136562f);
                } else if (i12 == 3) {
                    sb2.append(C34207e.f129636e);
                } else if (i12 < 14) {
                    sb2.append((char) (i12 + 44));
                } else if (i12 < 40) {
                    sb2.append((char) (i12 + 51));
                } else {
                    throw C27573a.m110994a("AIScanException");
                }
            }
            if (c27787w.m112190a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: a */
    private static void m111766a(int i11, int i12, int[] iArr) {
        int i13 = ((i11 << 8) + i12) - 1;
        int i14 = i13 / 1600;
        iArr[0] = i14;
        int i15 = i13 - (i14 * 1600);
        int i16 = i15 / 40;
        iArr[1] = i16;
        iArr[2] = i15 - (i16 * 40);
    }

    /* renamed from: a */
    private static void m111768a(C27787w c27787w, StringBuilder sb2, Collection<byte[]> collection) throws C27573a {
        int iM112193c = c27787w.m112193c();
        int i11 = iM112193c + 2;
        int iM111762a = m111762a(c27787w.m112191a(8), iM112193c + 1);
        if (iM111762a == 0) {
            iM111762a = c27787w.m112190a() / 8;
        } else if (iM111762a >= 250) {
            iM111762a = ((iM111762a - 249) * 250) + m111762a(c27787w.m112191a(8), i11);
            i11 = iM112193c + 3;
        }
        if (iM111762a >= 0) {
            byte[] bArr = new byte[iM111762a];
            int i12 = 0;
            while (i12 < iM111762a) {
                if (c27787w.m112190a() >= 8) {
                    bArr[i12] = (byte) m111762a(c27787w.m112191a(8), i11);
                    i12++;
                    i11++;
                } else {
                    throw C27573a.m110994a("AIScanException");
                }
            }
            collection.add(bArr);
            try {
                sb2.append(new String(bArr, "ISO8859_1"));
                return;
            } catch (UnsupportedEncodingException e11) {
                throw new IllegalStateException("Platform does not support required encoding: " + e11);
            }
        }
        throw C27573a.m110994a("AIScanException");
    }

    /* renamed from: a */
    private static int m111762a(int i11, int i12) {
        int i13 = i11 - (((i12 * InterfaceC32369r.f125137C0) % 255) + 1);
        return i13 >= 0 ? i13 : i13 + 256;
    }
}
