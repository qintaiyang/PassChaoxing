package com.google.zxing.qrcode.decoder;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p637hx.C33703c;
import p637hx.C33704d;
import p637hx.C33715o;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.decoder.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27057c {

    /* renamed from: a */
    public static final char[] f101877a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: b */
    public static final int f101878b = 1;

    /* renamed from: f */
    public static void m108875f(C33703c c33703c, StringBuilder sb2, int i11) throws FormatException {
        while (i11 >= 3) {
            if (c33703c.m136484a() < 10) {
                throw FormatException.getFormatInstance();
            }
            int iM136487d = c33703c.m136487d(10);
            if (iM136487d >= 1000) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(m108877h(iM136487d / 100));
            sb2.append(m108877h((iM136487d / 10) % 10));
            sb2.append(m108877h(iM136487d % 10));
            i11 -= 3;
        }
        if (i11 == 2) {
            if (c33703c.m136484a() < 7) {
                throw FormatException.getFormatInstance();
            }
            int iM136487d2 = c33703c.m136487d(7);
            if (iM136487d2 >= 100) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(m108877h(iM136487d2 / 10));
            sb2.append(m108877h(iM136487d2 % 10));
            return;
        }
        if (i11 == 1) {
            if (c33703c.m136484a() < 4) {
                throw FormatException.getFormatInstance();
            }
            int iM136487d3 = c33703c.m136487d(4);
            if (iM136487d3 >= 10) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(m108877h(iM136487d3));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.qrcode.decoder.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101879a;

        static {
            int[] iArr = new int[Mode.values().length];
            f101879a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101879a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101879a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101879a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101879a[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f101879a[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f101879a[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f101879a[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f101879a[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f101879a[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103 A[LOOP:0: B:64:0x001e->B:61:0x0103, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C33704d m108870a(byte[] bArr, C27061g c27061g, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) throws FormatException {
        Mode mode;
        StringBuilder sb2;
        int i11;
        byte[] bArr2 = bArr;
        C33703c c33703c = new C33703c(bArr2);
        StringBuilder sb3 = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        CharacterSetECI characterSetECIByValue = null;
        int iM136487d = -1;
        int iM136487d2 = -1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (true) {
            try {
                Mode modeForBits = c33703c.m136484a() < 4 ? Mode.TERMINATOR : Mode.forBits(c33703c.m136487d(4));
                int[] iArr = a.f101879a;
                switch (iArr[modeForBits.ordinal()]) {
                    case 5:
                        mode = modeForBits;
                        if (mode == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z12) {
                                    sb2 = sb3;
                                    i11 = 4;
                                } else if (z13) {
                                    sb2 = sb3;
                                    i11 = 6;
                                } else {
                                    sb2 = sb3;
                                    i11 = 2;
                                }
                            } else if (z12) {
                                sb2 = sb3;
                                i11 = 3;
                            } else if (z13) {
                                sb2 = sb3;
                                i11 = 5;
                            } else {
                                sb2 = sb3;
                                i11 = 1;
                            }
                            String string = sb2.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            return new C33704d(bArr2, string, arrayList, errorCorrectionLevel == null ? null : errorCorrectionLevel.toString(), iM136487d, iM136487d2, i11);
                        }
                        bArr2 = bArr;
                    case 6:
                        mode = modeForBits;
                        z11 = true;
                        z12 = true;
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    case 7:
                        mode = modeForBits;
                        z11 = true;
                        z13 = true;
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    case 8:
                        mode = modeForBits;
                        if (c33703c.m136484a() < 16) {
                            throw FormatException.getFormatInstance();
                        }
                        iM136487d = c33703c.m136487d(8);
                        iM136487d2 = c33703c.m136487d(8);
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    case 9:
                        mode = modeForBits;
                        characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(m108876g(c33703c));
                        if (characterSetECIByValue == null) {
                            throw FormatException.getFormatInstance();
                        }
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    case 10:
                        mode = modeForBits;
                        int iM136487d3 = c33703c.m136487d(4);
                        int iM136487d4 = c33703c.m136487d(mode.getCharacterCountBits(c27061g));
                        if (iM136487d3 == 1) {
                            m108873d(c33703c, sb3, iM136487d4);
                        }
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    default:
                        int iM136487d5 = c33703c.m136487d(modeForBits.getCharacterCountBits(c27061g));
                        int i12 = iArr[modeForBits.ordinal()];
                        if (i12 == 1) {
                            mode = modeForBits;
                            m108875f(c33703c, sb3, iM136487d5);
                        } else if (i12 == 2) {
                            mode = modeForBits;
                            m108871b(c33703c, sb3, iM136487d5, z11);
                        } else if (i12 == 3) {
                            mode = modeForBits;
                            m108872c(c33703c, sb3, iM136487d5, characterSetECIByValue, arrayList, map);
                        } else {
                            if (i12 != 4) {
                                throw FormatException.getFormatInstance();
                            }
                            m108874e(c33703c, sb3, iM136487d5);
                            mode = modeForBits;
                        }
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* renamed from: c */
    public static void m108872c(C33703c c33703c, StringBuilder sb2, int i11, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) throws FormatException {
        if (i11 * 8 > c33703c.m136484a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) c33703c.m136487d(8);
        }
        sb2.append(new String(bArr, characterSetECI == null ? C33715o.m136554a(bArr, map) : characterSetECI.getCharset()));
        collection.add(bArr);
    }

    /* renamed from: d */
    public static void m108873d(C33703c c33703c, StringBuilder sb2, int i11) throws FormatException {
        if (C33715o.f129067c == null) {
            throw FormatException.getFormatInstance();
        }
        if (i11 * 13 > c33703c.m136484a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i11 * 2];
        int i12 = 0;
        while (i11 > 0) {
            int iM136487d = c33703c.m136487d(13);
            int i13 = (iM136487d % 96) | ((iM136487d / 96) << 8);
            int i14 = i13 + (i13 < 2560 ? 41377 : 42657);
            bArr[i12] = (byte) ((i14 >> 8) & 255);
            bArr[i12 + 1] = (byte) (i14 & 255);
            i12 += 2;
            i11--;
        }
        sb2.append(new String(bArr, C33715o.f129067c));
    }

    /* renamed from: e */
    public static void m108874e(C33703c c33703c, StringBuilder sb2, int i11) throws FormatException {
        if (i11 * 13 > c33703c.m136484a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i11 * 2];
        int i12 = 0;
        while (i11 > 0) {
            int iM136487d = c33703c.m136487d(13);
            int i13 = (iM136487d % 192) | ((iM136487d / 192) << 8);
            int i14 = i13 + (i13 < 7936 ? 33088 : 49472);
            bArr[i12] = (byte) (i14 >> 8);
            bArr[i12 + 1] = (byte) i14;
            i12 += 2;
            i11--;
        }
        sb2.append(new String(bArr, C33715o.f129066b));
    }

    /* renamed from: g */
    public static int m108876g(C33703c c33703c) throws FormatException {
        int iM136487d = c33703c.m136487d(8);
        if ((iM136487d & 128) == 0) {
            return iM136487d & 127;
        }
        if ((iM136487d & 192) == 128) {
            return c33703c.m136487d(8) | ((iM136487d & 63) << 8);
        }
        if ((iM136487d & 224) == 192) {
            return c33703c.m136487d(16) | ((iM136487d & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: h */
    public static char m108877h(int i11) throws FormatException {
        char[] cArr = f101877a;
        if (i11 < cArr.length) {
            return cArr[i11];
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m108871b(C33703c c33703c, StringBuilder sb2, int i11, boolean z11) throws FormatException {
        while (i11 > 1) {
            if (c33703c.m136484a() >= 11) {
                int iM136487d = c33703c.m136487d(11);
                sb2.append(m108877h(iM136487d / 45));
                sb2.append(m108877h(iM136487d % 45));
                i11 -= 2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i11 == 1) {
            if (c33703c.m136484a() >= 6) {
                sb2.append(m108877h(c33703c.m136487d(6)));
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (z11) {
            for (int length = sb2.length(); length < sb2.length(); length++) {
                if (sb2.charAt(length) == '%') {
                    if (length < sb2.length() - 1) {
                        int i12 = length + 1;
                        if (sb2.charAt(i12) == '%') {
                            sb2.deleteCharAt(i12);
                        } else {
                            sb2.setCharAt(length, C38027b.f140453o);
                        }
                    }
                }
            }
        }
    }
}
