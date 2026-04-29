package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.datamatrix.encoder.C26974j;
import io.noties.markwon.ext.latex.C34207e;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import kotlin.text.C36700v0;
import p501d1.InterfaceC32369r;
import p563f2.C32947a;
import p637hx.C33703c;
import p637hx.C33704d;
import p637hx.C33709i;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class DecodedBitStreamParser {

    /* renamed from: a */
    public static final char[] f101514a = {'*', '*', '*', C34207e.f129636e, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* renamed from: b */
    public static final char[] f101515b;

    /* renamed from: c */
    public static final char[] f101516c;

    /* renamed from: d */
    public static final char[] f101517d;

    /* renamed from: e */
    public static final char[] f101518e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Mode {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE,
        ECI_ENCODE
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C33704d m108420a(byte[] bArr) throws FormatException {
        C33709i c33709i;
        int i11 = 5;
        C33703c c33703c = new C33703c(bArr);
        C33709i c33709i2 = new C33709i(100);
        boolean z11 = false;
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        Mode modeM108422c = Mode.ASCII_ENCODE;
        HashSet hashSet = new HashSet();
        do {
            Mode mode = Mode.ASCII_ENCODE;
            if (modeM108422c == mode) {
                modeM108422c = m108422c(c33703c, c33709i2, sb2, hashSet);
            } else {
                switch (C26956a.f101519a[modeM108422c.ordinal()]) {
                    case 1:
                        m108424e(c33703c, c33709i2, hashSet);
                        break;
                    case 2:
                        m108427h(c33703c, c33709i2, hashSet);
                        break;
                    case 3:
                        m108421b(c33703c, c33709i2);
                        break;
                    case 4:
                        m108426g(c33703c, c33709i2);
                        break;
                    case 5:
                        m108423d(c33703c, c33709i2, arrayList);
                        break;
                    case 6:
                        m108425f(c33703c, c33709i2);
                        z11 = true;
                        break;
                    default:
                        throw FormatException.getFormatInstance();
                }
                modeM108422c = mode;
            }
            if (modeM108422c != Mode.PAD_ENCODE) {
            }
            if (sb2.length() > 0) {
                c33709i2.m136523e(sb2);
            }
            if (z11) {
                if (hashSet.contains(0) || hashSet.contains(4)) {
                    i11 = 2;
                } else if (hashSet.contains(1) || hashSet.contains(5)) {
                    i11 = 3;
                } else {
                    c33709i = c33709i2;
                    i11 = 1;
                }
                c33709i = c33709i2;
            } else if (hashSet.contains(0) || hashSet.contains(4)) {
                c33709i = c33709i2;
            } else if (hashSet.contains(1) || hashSet.contains(5)) {
                i11 = 6;
                c33709i = c33709i2;
            } else {
                c33709i = c33709i2;
                i11 = 4;
            }
            String string = c33709i.toString();
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            return new C33704d(bArr, string, arrayList, null, i11);
        } while (c33703c.m136484a() > 0);
        if (sb2.length() > 0) {
        }
        if (z11) {
        }
        String string2 = c33709i.toString();
        if (arrayList.isEmpty()) {
        }
        return new C33704d(bArr, string2, arrayList, null, i11);
    }

    /* renamed from: b */
    public static void m108421b(C33703c c33703c, C33709i c33709i) throws FormatException {
        int iM136487d;
        int[] iArr = new int[3];
        while (c33703c.m136484a() != 8 && (iM136487d = c33703c.m136487d(8)) != 254) {
            m108428i(iM136487d, c33703c.m136487d(8), iArr);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (i12 == 0) {
                    c33709i.m136520b('\r');
                } else if (i12 == 1) {
                    c33709i.m136520b('*');
                } else if (i12 == 2) {
                    c33709i.m136520b(C36700v0.f136562f);
                } else if (i12 == 3) {
                    c33709i.m136520b(C34207e.f129636e);
                } else if (i12 < 14) {
                    c33709i.m136520b((char) (i12 + 44));
                } else {
                    if (i12 >= 40) {
                        throw FormatException.getFormatInstance();
                    }
                    c33709i.m136520b((char) (i12 + 51));
                }
            }
            if (c33703c.m136484a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: c */
    public static Mode m108422c(C33703c c33703c, C33709i c33709i, StringBuilder sb2, Set<Integer> set) throws FormatException {
        boolean z11 = false;
        do {
            int iM136487d = c33703c.m136487d(8);
            if (iM136487d == 0) {
                throw FormatException.getFormatInstance();
            }
            if (iM136487d > 128) {
                if (iM136487d != 129) {
                    if (iM136487d > 229) {
                        switch (iM136487d) {
                            case 230:
                                return Mode.C40_ENCODE;
                            case 231:
                                return Mode.BASE256_ENCODE;
                            case 232:
                                set.add(Integer.valueOf(c33709i.m136527i()));
                                c33709i.m136520b(C38027b.f140453o);
                                break;
                            case 233:
                            case 234:
                                break;
                            case 235:
                                z11 = true;
                                break;
                            case 236:
                                c33709i.m136522d(C26974j.f101583l);
                                sb2.insert(0, C26974j.f101585n);
                                break;
                            case 237:
                                c33709i.m136522d(C26974j.f101584m);
                                sb2.insert(0, C26974j.f101585n);
                                break;
                            case 238:
                                return Mode.ANSIX12_ENCODE;
                            case 239:
                                return Mode.TEXT_ENCODE;
                            case 240:
                                return Mode.EDIFACT_ENCODE;
                            case 241:
                                return Mode.ECI_ENCODE;
                            default:
                                if (iM136487d != 254 || c33703c.m136484a() != 0) {
                                    throw FormatException.getFormatInstance();
                                }
                                break;
                        }
                    } else {
                        int i11 = iM136487d - 130;
                        if (i11 < 10) {
                            c33709i.m136520b('0');
                        }
                        c33709i.m136521c(i11);
                    }
                } else {
                    return Mode.PAD_ENCODE;
                }
            } else {
                if (z11) {
                    iM136487d += 128;
                }
                c33709i.m136520b((char) (iM136487d - 1));
                return Mode.ASCII_ENCODE;
            }
        } while (c33703c.m136484a() > 0);
        return Mode.ASCII_ENCODE;
    }

    /* renamed from: e */
    public static void m108424e(C33703c c33703c, C33709i c33709i, Set<Integer> set) throws FormatException {
        int iM136487d;
        int[] iArr = new int[3];
        boolean z11 = false;
        int i11 = 0;
        while (c33703c.m136484a() != 8 && (iM136487d = c33703c.m136487d(8)) != 254) {
            m108428i(iM136487d, c33703c.m136487d(8), iArr);
            for (int i12 = 0; i12 < 3; i12++) {
                int i13 = iArr[i12];
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            char[] cArr = f101515b;
                            if (i13 < cArr.length) {
                                char c11 = cArr[i13];
                                if (z11) {
                                    c33709i.m136520b((char) (c11 + 128));
                                    z11 = false;
                                } else {
                                    c33709i.m136520b(c11);
                                }
                            } else if (i13 == 27) {
                                set.add(Integer.valueOf(c33709i.m136527i()));
                                c33709i.m136520b(C38027b.f140453o);
                            } else {
                                if (i13 != 30) {
                                    throw FormatException.getFormatInstance();
                                }
                                z11 = true;
                            }
                            i11 = 0;
                        } else {
                            if (i11 != 3) {
                                throw FormatException.getFormatInstance();
                            }
                            if (z11) {
                                c33709i.m136520b((char) (i13 + 224));
                                z11 = false;
                                i11 = 0;
                            } else {
                                c33709i.m136520b((char) (i13 + 96));
                                i11 = 0;
                            }
                        }
                    } else if (z11) {
                        c33709i.m136520b((char) (i13 + 128));
                        z11 = false;
                        i11 = 0;
                    } else {
                        c33709i.m136520b((char) i13);
                        i11 = 0;
                    }
                } else if (i13 < 3) {
                    i11 = i13 + 1;
                } else {
                    char[] cArr2 = f101514a;
                    if (i13 >= cArr2.length) {
                        throw FormatException.getFormatInstance();
                    }
                    char c12 = cArr2[i13];
                    if (z11) {
                        c33709i.m136520b((char) (c12 + 128));
                        z11 = false;
                    } else {
                        c33709i.m136520b(c12);
                    }
                }
            }
            if (c33703c.m136484a() <= 0) {
                return;
            }
        }
    }

    /* renamed from: h */
    public static void m108427h(C33703c c33703c, C33709i c33709i, Set<Integer> set) throws FormatException {
        int iM136487d;
        int[] iArr = new int[3];
        boolean z11 = false;
        int i11 = 0;
        while (c33703c.m136484a() != 8 && (iM136487d = c33703c.m136487d(8)) != 254) {
            m108428i(iM136487d, c33703c.m136487d(8), iArr);
            for (int i12 = 0; i12 < 3; i12++) {
                int i13 = iArr[i12];
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            char[] cArr = f101517d;
                            if (i13 < cArr.length) {
                                char c11 = cArr[i13];
                                if (z11) {
                                    c33709i.m136520b((char) (c11 + 128));
                                    z11 = false;
                                } else {
                                    c33709i.m136520b(c11);
                                }
                            } else if (i13 == 27) {
                                set.add(Integer.valueOf(c33709i.m136527i()));
                                c33709i.m136520b(C38027b.f140453o);
                            } else {
                                if (i13 != 30) {
                                    throw FormatException.getFormatInstance();
                                }
                                z11 = true;
                            }
                            i11 = 0;
                        } else {
                            if (i11 != 3) {
                                throw FormatException.getFormatInstance();
                            }
                            char[] cArr2 = f101518e;
                            if (i13 >= cArr2.length) {
                                throw FormatException.getFormatInstance();
                            }
                            char c12 = cArr2[i13];
                            if (z11) {
                                c33709i.m136520b((char) (c12 + 128));
                                z11 = false;
                                i11 = 0;
                            } else {
                                c33709i.m136520b(c12);
                                i11 = 0;
                            }
                        }
                    } else if (z11) {
                        c33709i.m136520b((char) (i13 + 128));
                        z11 = false;
                        i11 = 0;
                    } else {
                        c33709i.m136520b((char) i13);
                        i11 = 0;
                    }
                } else if (i13 < 3) {
                    i11 = i13 + 1;
                } else {
                    char[] cArr3 = f101516c;
                    if (i13 >= cArr3.length) {
                        throw FormatException.getFormatInstance();
                    }
                    char c13 = cArr3[i13];
                    if (z11) {
                        c33709i.m136520b((char) (c13 + 128));
                        z11 = false;
                    } else {
                        c33709i.m136520b(c13);
                    }
                }
            }
            if (c33703c.m136484a() <= 0) {
                return;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.datamatrix.decoder.DecodedBitStreamParser$a */
    public static /* synthetic */ class C26956a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101519a;

        static {
            int[] iArr = new int[Mode.values().length];
            f101519a = iArr;
            try {
                iArr[Mode.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101519a[Mode.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101519a[Mode.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101519a[Mode.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101519a[Mode.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f101519a[Mode.ECI_ENCODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        char[] cArr = {'!', C36700v0.f136558b, '#', '$', '%', C36700v0.f136560d, '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', C36700v0.f136561e, C32947a.f126952h, C36700v0.f136562f, '?', '@', '[', '\\', ']', '^', '_'};
        f101515b = cArr;
        f101516c = new char[]{'*', '*', '*', C34207e.f129636e, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        f101517d = cArr;
        f101518e = new char[]{'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};
    }

    /* renamed from: i */
    public static void m108428i(int i11, int i12, int[] iArr) {
        int i13 = ((i11 << 8) + i12) - 1;
        int i14 = i13 / 1600;
        iArr[0] = i14;
        int i15 = i13 - (i14 * 1600);
        int i16 = i15 / 40;
        iArr[1] = i16;
        iArr[2] = i15 - (i16 * 40);
    }

    /* renamed from: j */
    public static int m108429j(int i11, int i12) {
        int i13 = i11 - (((i12 * InterfaceC32369r.f125137C0) % 255) + 1);
        return i13 >= 0 ? i13 : i13 + 256;
    }

    /* renamed from: d */
    public static void m108423d(C33703c c33703c, C33709i c33709i, Collection<byte[]> collection) throws FormatException {
        int iM136486c = c33703c.m136486c();
        int i11 = iM136486c + 2;
        int iM108429j = m108429j(c33703c.m136487d(8), iM136486c + 1);
        if (iM108429j == 0) {
            iM108429j = c33703c.m136484a() / 8;
        } else if (iM108429j >= 250) {
            iM108429j = ((iM108429j - 249) * 250) + m108429j(c33703c.m136487d(8), i11);
            i11 = iM136486c + 3;
        }
        if (iM108429j >= 0) {
            byte[] bArr = new byte[iM108429j];
            int i12 = 0;
            while (i12 < iM108429j) {
                if (c33703c.m136484a() >= 8) {
                    bArr[i12] = (byte) m108429j(c33703c.m136487d(8), i11);
                    i12++;
                    i11++;
                } else {
                    throw FormatException.getFormatInstance();
                }
            }
            collection.add(bArr);
            c33709i.m136522d(new String(bArr, StandardCharsets.ISO_8859_1));
            return;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: f */
    public static void m108425f(C33703c c33703c, C33709i c33709i) throws FormatException {
        if (c33703c.m136484a() >= 8) {
            int iM136487d = c33703c.m136487d(8);
            if (iM136487d <= 127) {
                c33709i.m136524f(iM136487d - 1);
                return;
            }
            return;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: g */
    public static void m108426g(C33703c c33703c, C33709i c33709i) {
        while (c33703c.m136484a() > 16) {
            for (int i11 = 0; i11 < 4; i11++) {
                int iM136487d = c33703c.m136487d(6);
                if (iM136487d == 31) {
                    int iM136485b = 8 - c33703c.m136485b();
                    if (iM136485b != 8) {
                        c33703c.m136487d(iM136485b);
                        return;
                    }
                    return;
                }
                if ((iM136487d & 32) == 0) {
                    iM136487d |= 64;
                }
                c33709i.m136520b((char) iM136487d);
            }
            if (c33703c.m136484a() <= 0) {
                return;
            }
        }
    }
}
