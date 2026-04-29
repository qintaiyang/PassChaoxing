package okio.internal;

import java.util.Arrays;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import okio.C38219j1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n-Utf8.kt\nKotlin\n*S Kotlin\n*F\n+ 1 -Utf8.kt\nokio/internal/_Utf8Kt\n+ 2 Utf8.kt\nokio/Utf8\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,60:1\n260#2,16:61\n277#2:78\n397#2,9:79\n127#2:88\n406#2,20:90\n279#2,3:110\n440#2,4:113\n127#2:117\n446#2,10:118\n127#2:128\n456#2,5:129\n127#2:134\n461#2,24:135\n283#2,3:159\n500#2,3:162\n286#2,12:165\n503#2:177\n127#2:178\n506#2,2:179\n127#2:181\n510#2,10:182\n127#2:192\n520#2,5:193\n127#2:198\n525#2,5:199\n127#2:204\n530#2,28:205\n302#2,6:233\n138#2,67:239\n68#3:77\n74#3:89\n*S KotlinDebug\n*F\n+ 1 -Utf8.kt\nokio/internal/_Utf8Kt\n*L\n34#1:61,16\n34#1:78\n34#1:79,9\n34#1:88\n34#1:90,20\n34#1:110,3\n34#1:113,4\n34#1:117\n34#1:118,10\n34#1:128\n34#1:129,5\n34#1:134\n34#1:135,24\n34#1:159,3\n34#1:162,3\n34#1:165,12\n34#1:177\n34#1:178\n34#1:179,2\n34#1:181\n34#1:182,10\n34#1:192\n34#1:193,5\n34#1:198\n34#1:199,5\n34#1:204\n34#1:205,28\n34#1:233,6\n50#1:239,67\n34#1:77\n34#1:89\n*E\n"})
/* renamed from: okio.internal.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38216j {
    @NotNull
    /* renamed from: a */
    public static final byte[] m157603a(@NotNull String str) {
        int i11;
        char cCharAt;
        C35645f0.m144276p(str, "<this>");
        byte[] bArr = new byte[str.length() * 4];
        int length = str.length();
        int i12 = 0;
        while (i12 < length) {
            char cCharAt2 = str.charAt(i12);
            if (C35645f0.m144280t(cCharAt2, 128) >= 0) {
                int length2 = str.length();
                int i13 = i12;
                while (i12 < length2) {
                    char cCharAt3 = str.charAt(i12);
                    if (C35645f0.m144280t(cCharAt3, 128) < 0) {
                        int i14 = i13 + 1;
                        bArr[i13] = (byte) cCharAt3;
                        i12++;
                        while (true) {
                            i13 = i14;
                            if (i12 >= length2 || C35645f0.m144280t(str.charAt(i12), 128) >= 0) {
                                break;
                            }
                            i14 = i13 + 1;
                            bArr[i13] = (byte) str.charAt(i12);
                            i12++;
                        }
                    } else {
                        if (C35645f0.m144280t(cCharAt3, 2048) < 0) {
                            bArr[i13] = (byte) ((cCharAt3 >> 6) | 192);
                            i13 += 2;
                            bArr[i13 + 1] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (55296 > cCharAt3 || cCharAt3 >= 57344) {
                            bArr[i13] = (byte) ((cCharAt3 >> '\f') | 224);
                            bArr[i13 + 1] = (byte) (((cCharAt3 >> 6) & 63) | 128);
                            i13 += 3;
                            bArr[i13 + 2] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (C35645f0.m144280t(cCharAt3, 56319) > 0 || length2 <= (i11 = i12 + 1) || 56320 > (cCharAt = str.charAt(i11)) || cCharAt >= 57344) {
                            bArr[i13] = 63;
                            i12++;
                            i13++;
                        } else {
                            int iCharAt = ((cCharAt3 << '\n') + str.charAt(i11)) - 56613888;
                            bArr[i13] = (byte) ((iCharAt >> 18) | 240);
                            bArr[i13 + 1] = (byte) (((iCharAt >> 12) & 63) | 128);
                            bArr[i13 + 2] = (byte) (((iCharAt >> 6) & 63) | 128);
                            i13 += 4;
                            bArr[i13 + 3] = (byte) ((iCharAt & 63) | 128);
                            i12 += 2;
                        }
                        i12++;
                    }
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i13);
                C35645f0.m144275o(bArrCopyOf, "copyOf(this, newSize)");
                return bArrCopyOf;
            }
            bArr[i12] = (byte) cCharAt2;
            i12++;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr, str.length());
        C35645f0.m144275o(bArrCopyOf2, "copyOf(this, newSize)");
        return bArrCopyOf2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0092, code lost:
    
        if ((r16[r5] & 192) == 128) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fd, code lost:
    
        if ((r16[r5] & 192) == 128) goto L73;
     */
    @NotNull
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m157604b(@NotNull byte[] bArr, int i11, int i12) {
        byte b11;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = i11;
        C35645f0.m144276p(bArr, "<this>");
        if (i18 < 0 || i12 > bArr.length || i18 > i12) {
            throw new ArrayIndexOutOfBoundsException("size=" + bArr.length + " beginIndex=" + i18 + " endIndex=" + i12);
        }
        char[] cArr = new char[i12 - i18];
        int i19 = 0;
        while (i18 < i12) {
            byte b12 = bArr[i18];
            if (b12 >= 0) {
                int i21 = i19 + 1;
                cArr[i19] = (char) b12;
                i18++;
                while (true) {
                    i19 = i21;
                    if (i18 >= i12 || (b11 = bArr[i18]) < 0) {
                        break;
                    }
                    i18++;
                    i21 = i19 + 1;
                    cArr[i19] = (char) b11;
                }
            } else {
                if ((b12 >> 5) == -2) {
                    int i22 = i18 + 1;
                    if (i12 <= i22) {
                        i13 = i19 + 1;
                        cArr[i19] = (char) 65533;
                    } else {
                        byte b13 = bArr[i22];
                        if ((b13 & 192) == 128) {
                            int i23 = (b12 << 6) ^ (b13 ^ 3968);
                            if (i23 < 128) {
                                i13 = i19 + 1;
                                cArr[i19] = (char) 65533;
                            } else {
                                i13 = i19 + 1;
                                cArr[i19] = (char) i23;
                            }
                            C35487h2 c35487h2 = C35487h2.f133515a;
                            i19 = i13;
                            i14 = 2;
                        } else {
                            i13 = i19 + 1;
                            cArr[i19] = (char) 65533;
                        }
                    }
                    C35487h2 c35487h22 = C35487h2.f133515a;
                    i19 = i13;
                    i14 = 1;
                } else {
                    if ((b12 >> 4) == -2) {
                        int i24 = i18 + 2;
                        if (i12 <= i24) {
                            i13 = i19 + 1;
                            cArr[i19] = (char) 65533;
                            C35487h2 c35487h23 = C35487h2.f133515a;
                            int i25 = i18 + 1;
                            if (i12 > i25) {
                            }
                            i19 = i13;
                            i14 = 1;
                        } else {
                            byte b14 = bArr[i18 + 1];
                            if ((b14 & 192) == 128) {
                                byte b15 = bArr[i24];
                                if ((b15 & 192) == 128) {
                                    int i26 = (b12 << 12) ^ ((b15 ^ (-123008)) ^ (b14 << 6));
                                    if (i26 < 2048) {
                                        i15 = i19 + 1;
                                        cArr[i19] = (char) 65533;
                                    } else if (55296 > i26 || i26 >= 57344) {
                                        i15 = i19 + 1;
                                        cArr[i19] = (char) i26;
                                    } else {
                                        i15 = i19 + 1;
                                        cArr[i19] = (char) 65533;
                                    }
                                    C35487h2 c35487h24 = C35487h2.f133515a;
                                    i19 = i15;
                                } else {
                                    i13 = i19 + 1;
                                    cArr[i19] = (char) 65533;
                                    C35487h2 c35487h25 = C35487h2.f133515a;
                                    i19 = i13;
                                    i14 = 2;
                                }
                            } else {
                                i13 = i19 + 1;
                                cArr[i19] = (char) 65533;
                                C35487h2 c35487h26 = C35487h2.f133515a;
                                i19 = i13;
                                i14 = 1;
                            }
                        }
                    } else if ((b12 >> 3) == -2) {
                        int i27 = i18 + 3;
                        if (i12 <= i27) {
                            i16 = i19 + 1;
                            cArr[i19] = 65533;
                            C35487h2 c35487h27 = C35487h2.f133515a;
                            int i28 = i18 + 1;
                            if (i12 > i28 && (bArr[i28] & 192) == 128) {
                                int i29 = i18 + 2;
                                if (i12 > i29) {
                                }
                                i19 = i16;
                                i14 = 2;
                            }
                            i19 = i16;
                            i14 = 1;
                        } else {
                            byte b16 = bArr[i18 + 1];
                            if ((b16 & 192) == 128) {
                                byte b17 = bArr[i18 + 2];
                                if ((b17 & 192) == 128) {
                                    byte b18 = bArr[i27];
                                    if ((b18 & 192) == 128) {
                                        int i31 = (b12 << 18) ^ (((b18 ^ 3678080) ^ (b17 << 6)) ^ (b16 << 12));
                                        if (i31 > 1114111) {
                                            i17 = i19 + 1;
                                            cArr[i19] = 65533;
                                        } else if ((55296 > i31 || i31 >= 57344) && i31 >= 65536 && i31 != 65533) {
                                            cArr[i19] = (char) ((i31 >>> 10) + C38219j1.f141063d);
                                            cArr[i19 + 1] = (char) ((i31 & 1023) + C38219j1.f141064e);
                                            i17 = i19 + 2;
                                        } else {
                                            i17 = i19 + 1;
                                            cArr[i19] = 65533;
                                        }
                                        C35487h2 c35487h28 = C35487h2.f133515a;
                                        i14 = 4;
                                        i19 = i17;
                                    } else {
                                        i16 = i19 + 1;
                                        cArr[i19] = 65533;
                                        C35487h2 c35487h29 = C35487h2.f133515a;
                                        i19 = i16;
                                    }
                                } else {
                                    i16 = i19 + 1;
                                    cArr[i19] = 65533;
                                    C35487h2 c35487h210 = C35487h2.f133515a;
                                    i19 = i16;
                                    i14 = 2;
                                }
                            } else {
                                i16 = i19 + 1;
                                cArr[i19] = 65533;
                                C35487h2 c35487h211 = C35487h2.f133515a;
                                i19 = i16;
                                i14 = 1;
                            }
                        }
                    } else {
                        cArr[i19] = 65533;
                        i18++;
                        i19++;
                    }
                    i14 = 3;
                }
                i18 += i14;
            }
        }
        return C36670g0.m149889M1(cArr, 0, i19);
    }

    /* renamed from: c */
    public static /* synthetic */ String m157605c(byte[] bArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = bArr.length;
        }
        return m157604b(bArr, i11, i12);
    }
}
