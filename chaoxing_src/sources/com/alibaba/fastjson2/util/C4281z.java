package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.Closeable;
import java.io.IOException;
import java.time.ZoneId;
import java.time.zone.ZoneRules;
import okio.C38219j1;
import org.threeten.p836bp.Year;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4281z {

    /* renamed from: a */
    public static final byte[] f8976a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, 106, 107, 108, InterfaceC3877j.a.f7858t0, 110, 111, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7868y0};

    /* renamed from: b */
    public static final byte[] f8977b = {48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 49, 49, 49, 49, 49, 49, 49, 49, 49, 49, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 52, 52, 52, 52, 52, 52, 52, 52, 52, 52, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 54, 54, 54, 54, 54, 54, 54, 54, 54, 54, 55, 55, 55, 55, 55, 55, 55, 55, 55, 55, 56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 57, 57, 57, 57, 57, 57, 57, 57, 57, 57};

    /* renamed from: c */
    public static final byte[] f8978c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57};

    /* renamed from: d */
    public static final int[] f8979d = {9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, Year.MAX_VALUE, Integer.MAX_VALUE};

    /* renamed from: e */
    public static final int f8980e = 28800;

    /* renamed from: f */
    public static final ZoneId f8981f;

    /* renamed from: g */
    public static final String f8982g = "Asia/Shanghai";

    /* renamed from: h */
    public static final ZoneId f8983h;

    /* renamed from: i */
    public static final ZoneRules f8984i;

    /* renamed from: b */
    public static int m11256b(byte[] bArr, int i11, int i12, byte[] bArr2) {
        int i13 = i12 + i11;
        int i14 = 0;
        while (i11 < i13) {
            int i15 = i11 + 1;
            byte b11 = bArr[i11];
            if (b11 >= 0) {
                int i16 = i14 + 1;
                bArr2[i14] = b11;
                i14 += 2;
                bArr2[i16] = 0;
                i11 = i15;
            } else {
                if ((b11 >> 5) != -2 || (b11 & 30) == 0) {
                    if ((b11 >> 4) == -2) {
                        int i17 = i11 + 2;
                        if (i17 < i13) {
                            byte b12 = bArr[i15];
                            i11 += 3;
                            byte b13 = bArr[i17];
                            if ((b11 != -32 || (b12 & SecureStorageProvider.INS_CREATE_SS_ENTRY) != 128) && (b12 & 192) == 128 && (b13 & 192) == 128) {
                                char c11 = (char) (((b12 << 6) ^ (b11 << 12)) ^ ((-123008) ^ b13));
                                if (c11 >= 55296 && c11 < 57344) {
                                    return -1;
                                }
                                int i18 = i14 + 1;
                                bArr2[i14] = (byte) c11;
                                i14 += 2;
                                bArr2[i18] = (byte) (c11 >> '\b');
                            }
                        }
                        return -1;
                    }
                    if ((b11 >> 3) == -2 && i11 + 3 < i13) {
                        byte b14 = bArr[i15];
                        int i19 = i11 + 3;
                        byte b15 = bArr[i11 + 2];
                        i11 += 4;
                        byte b16 = bArr[i19];
                        int i21 = (((b11 << 18) ^ (b14 << 12)) ^ (b15 << 6)) ^ (3678080 ^ b16);
                        if ((b14 & 192) == 128 && (b15 & 192) == 128 && (b16 & 192) == 128 && i21 >= 65536 && i21 < 1114112) {
                            char c12 = (char) ((i21 >>> 10) + C38219j1.f141063d);
                            bArr2[i14] = (byte) c12;
                            bArr2[i14 + 1] = (byte) (c12 >> '\b');
                            char c13 = (char) ((i21 & 1023) + C38219j1.f141064e);
                            int i22 = i14 + 3;
                            bArr2[i14 + 2] = (byte) c13;
                            i14 += 4;
                            bArr2[i22] = (byte) (c13 >> '\b');
                        }
                    }
                    return -1;
                }
                if (i15 >= i13) {
                    int i23 = i14 + 1;
                    bArr2[i14] = b11;
                    int i24 = i14 + 2;
                    bArr2[i23] = 0;
                    return i24;
                }
                i11 += 2;
                byte b17 = bArr[i15];
                if ((b17 & 192) != 128) {
                    return -1;
                }
                char c14 = (char) ((b17 ^ (b11 << 6)) ^ C38219j1.f141065f);
                int i25 = i14 + 1;
                bArr2[i14] = (byte) c14;
                i14 += 2;
                bArr2[i25] = (byte) (c14 >> '\b');
            }
        }
        return i14;
    }

    /* renamed from: d */
    public static int m11258d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        int i14;
        int i15 = i12 + i11;
        while (i11 < i15) {
            byte b11 = bArr[i11];
            int i16 = i11 + 2;
            byte b12 = bArr[i11 + 1];
            if (b12 != 0 || b11 < 0) {
                int i17 = (char) (((b12 & 255) << 8) | (b11 & 255));
                if (i17 < 2048) {
                    int i18 = i13 + 1;
                    bArr2[i13] = (byte) ((i17 >> 6) | 192);
                    i13 += 2;
                    bArr2[i18] = (byte) ((i17 & 63) | 128);
                } else if (i17 < 55296 || i17 >= 57344) {
                    bArr2[i13] = (byte) ((i17 >> 12) | 224);
                    int i19 = i13 + 2;
                    bArr2[i13 + 1] = (byte) ((63 & (i17 >> 6)) | 128);
                    i13 += 3;
                    bArr2[i19] = (byte) ((i17 & 63) | 128);
                } else {
                    int i21 = i11 + 1;
                    if (i17 < 55296 || i17 >= 56320) {
                        if (i17 >= 56320 && i17 < 57344) {
                            return -1;
                        }
                    } else if (i15 - i21 < 2) {
                        i17 = -1;
                    } else {
                        char c11 = (char) ((bArr[i11 + 2] & 255) | ((bArr[i11 + 3] & 255) << 8));
                        if (c11 < 56320 || c11 >= 57344) {
                            return -1;
                        }
                        i16 = i11 + 4;
                        i17 = (-56613888) + (i17 << 10) + c11;
                    }
                    if (i17 < 0) {
                        i14 = i13 + 1;
                        bArr2[i13] = 63;
                    } else {
                        bArr2[i13] = (byte) ((i17 >> 18) | 240);
                        bArr2[i13 + 1] = (byte) (((i17 >> 12) & 63) | 128);
                        bArr2[i13 + 2] = (byte) ((63 & (i17 >> 6)) | 128);
                        bArr2[i13 + 3] = (byte) ((i17 & 63) | 128);
                        i14 = i13 + 4;
                    }
                }
                i11 = i16;
            } else {
                i14 = i13 + 1;
                bArr2[i13] = b11;
            }
            i13 = i14;
            i11 = i16;
        }
        return i13;
    }

    /* renamed from: k */
    public static boolean m11265k(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '+' || cCharAt == '-') {
                if (i11 != 0) {
                    return false;
                }
            } else if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    /* renamed from: l */
    public static int m11266l(int i11) {
        int i12 = 0;
        while (i11 > f8979d[i12]) {
            i12++;
        }
        return i12 + 1;
    }

    static {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        f8981f = zoneIdSystemDefault;
        if (!f8982g.equals(zoneIdSystemDefault.getId())) {
            zoneIdSystemDefault = ZoneId.of(f8982g);
        }
        f8983h = zoneIdSystemDefault;
        f8984i = zoneIdSystemDefault.getRules();
    }

    /* renamed from: a */
    public static void m11255a(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public static int m11257c(byte[] bArr, int i11, int i12, char[] cArr) {
        int i13 = i11 + i12;
        int iMin = Math.min(i12, cArr.length);
        int i14 = 0;
        while (i14 < iMin) {
            byte b11 = bArr[i11];
            if (b11 < 0) {
                break;
            }
            i11++;
            cArr[i14] = (char) b11;
            i14++;
        }
        while (i11 < i13) {
            int i15 = i11 + 1;
            byte b12 = bArr[i11];
            if (b12 >= 0) {
                cArr[i14] = (char) b12;
                i14++;
                i11 = i15;
            } else {
                if ((b12 >> 5) != -2 || (b12 & 30) == 0) {
                    if ((b12 >> 4) == -2) {
                        int i16 = i11 + 2;
                        if (i16 < i13) {
                            byte b13 = bArr[i15];
                            i11 += 3;
                            byte b14 = bArr[i16];
                            if ((b12 != -32 || (b13 & SecureStorageProvider.INS_CREATE_SS_ENTRY) != 128) && (b13 & 192) == 128 && (b14 & 192) == 128) {
                                char c11 = (char) (((b13 << 6) ^ (b12 << 12)) ^ ((-123008) ^ b14));
                                if (c11 >= 55296 && c11 < 57344) {
                                    return -1;
                                }
                                cArr[i14] = c11;
                                i14++;
                            }
                        }
                        return -1;
                    }
                    if ((b12 >> 3) == -2 && i11 + 3 < i13) {
                        byte b15 = bArr[i15];
                        int i17 = i11 + 3;
                        byte b16 = bArr[i11 + 2];
                        i11 += 4;
                        byte b17 = bArr[i17];
                        int i18 = (((b12 << 18) ^ (b15 << 12)) ^ (b16 << 6)) ^ (3678080 ^ b17);
                        if ((b15 & 192) == 128 && (b16 & 192) == 128 && (b17 & 192) == 128 && i18 >= 65536 && i18 < 1114112) {
                            int i19 = i14 + 1;
                            cArr[i14] = (char) ((i18 >>> 10) + C38219j1.f141063d);
                            i14 += 2;
                            cArr[i19] = (char) ((i18 & 1023) + C38219j1.f141064e);
                        }
                    }
                    return -1;
                }
                if (i15 >= i13) {
                    return -1;
                }
                i11 += 2;
                byte b18 = bArr[i15];
                if ((b18 & 192) != 128) {
                    return -1;
                }
                cArr[i14] = (char) ((b18 ^ (b12 << 6)) ^ C38219j1.f141065f);
                i14++;
            }
        }
        return i14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Type inference failed for: r2v0, types: [char, int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m11259e(char[] cArr, int i11, int i12, byte[] bArr, int i13) {
        int i14;
        char c11;
        int i15 = i11 + i12;
        int iMin = Math.min(i12, bArr.length) + i13;
        while (i13 < iMin && (c11 = cArr[i11]) < 128) {
            i11++;
            bArr[i13] = (byte) c11;
            i13++;
        }
        while (i11 < i15) {
            int i16 = i11 + 1;
            char c12 = cArr[i11];
            if (c12 < 128) {
                i14 = i13 + 1;
                bArr[i13] = (byte) c12;
            } else {
                if (c12 < 2048) {
                    int i17 = i13 + 1;
                    bArr[i13] = (byte) ((c12 >> 6) | 192);
                    i13 += 2;
                    bArr[i17] = (byte) ((c12 & 63) | 128);
                } else if (c12 < 55296 || c12 >= 57344) {
                    bArr[i13] = (byte) ((c12 >> 12) | 224);
                    int i18 = i13 + 2;
                    bArr[i13 + 1] = (byte) ((63 & (c12 >> 6)) | 128);
                    i13 += 3;
                    bArr[i18] = (byte) ((c12 & 63) | 128);
                } else if (c12 >= 55296 && c12 < 56320) {
                    if (i15 - i11 < 2) {
                        c12 = -1;
                    } else {
                        char c13 = cArr[i11 + 1];
                        if (c13 < 56320 || c13 >= 57344) {
                            i14 = i13 + 1;
                            bArr[i13] = 63;
                        } else {
                            c12 = ((c12 << 10) + c13) - 56613888;
                        }
                    }
                    if (c12 >= 0) {
                    }
                } else if (c12 >= 56320 && c12 < 57344) {
                    i14 = i13 + 1;
                    bArr[i13] = 63;
                } else if (c12 >= 0) {
                    i14 = i13 + 1;
                    bArr[i13] = 63;
                } else {
                    bArr[i13] = (byte) ((c12 >> 18) | 240);
                    bArr[i13 + 1] = (byte) (((c12 >> 12) & 63) | 128);
                    bArr[i13 + 2] = (byte) ((63 & (c12 >> 6)) | 128);
                    bArr[i13 + 3] = (byte) ((c12 & 63) | 128);
                    i16 = i11 + 2;
                    i14 = i13 + 4;
                }
                i11 = i16;
            }
            i13 = i14;
            i11 = i16;
        }
        return i13;
    }

    /* renamed from: f */
    public static void m11260f(int i11, int i12, byte[] bArr) {
        byte b11;
        if (i11 < 0) {
            i11 = -i11;
            b11 = 45;
        } else {
            b11 = 0;
        }
        while (i11 >= 65536) {
            int i13 = i11 / 100;
            int i14 = i11 - (((i13 << 6) + (i13 << 5)) + (i13 << 2));
            bArr[i12 - 1] = f8978c[i14];
            i12 -= 2;
            bArr[i12] = f8977b[i14];
            i11 = i13;
        }
        while (true) {
            int i15 = (52429 * i11) >>> 19;
            int i16 = i12 - 1;
            bArr[i16] = f8976a[i11 - ((i15 << 3) + (i15 << 1))];
            if (i15 == 0) {
                break;
            }
            i11 = i15;
            i12 = i16;
        }
        if (b11 != 0) {
            bArr[i12 - 2] = b11;
        }
    }

    /* renamed from: g */
    public static void m11261g(int i11, int i12, char[] cArr) {
        char c11;
        if (i11 < 0) {
            i11 = -i11;
            c11 = '-';
        } else {
            c11 = 0;
        }
        while (i11 >= 65536) {
            int i13 = i11 / 100;
            int i14 = i11 - (((i13 << 6) + (i13 << 5)) + (i13 << 2));
            cArr[i12 - 1] = (char) f8978c[i14];
            i12 -= 2;
            cArr[i12] = (char) f8977b[i14];
            i11 = i13;
        }
        while (true) {
            int i15 = (52429 * i11) >>> 19;
            int i16 = i12 - 1;
            cArr[i16] = (char) f8976a[i11 - ((i15 << 3) + (i15 << 1))];
            if (i15 == 0) {
                break;
            }
            i11 = i15;
            i12 = i16;
        }
        if (c11 != 0) {
            cArr[i12 - 2] = c11;
        }
    }

    /* renamed from: h */
    public static void m11262h(long j11, int i11, byte[] bArr) {
        byte b11;
        if (j11 < 0) {
            j11 = -j11;
            b11 = 45;
        } else {
            b11 = 0;
        }
        while (j11 > 2147483647L) {
            long j12 = j11 / 100;
            int i12 = (int) (j11 - (((j12 << 6) + (j12 << 5)) + (j12 << 2)));
            bArr[i11 - 1] = f8978c[i12];
            i11 -= 2;
            bArr[i11] = f8977b[i12];
            j11 = j12;
        }
        int i13 = (int) j11;
        while (i13 >= 65536) {
            int i14 = i13 / 100;
            int i15 = i13 - (((i14 << 6) + (i14 << 5)) + (i14 << 2));
            bArr[i11 - 1] = f8978c[i15];
            i11 -= 2;
            bArr[i11] = f8977b[i15];
            i13 = i14;
        }
        while (true) {
            int i16 = (52429 * i13) >>> 19;
            int i17 = i11 - 1;
            bArr[i17] = f8976a[i13 - ((i16 << 3) + (i16 << 1))];
            if (i16 == 0) {
                break;
            }
            i13 = i16;
            i11 = i17;
        }
        if (b11 != 0) {
            bArr[i11 - 2] = b11;
        }
    }

    /* renamed from: i */
    public static void m11263i(long j11, int i11, char[] cArr) {
        char c11;
        if (j11 < 0) {
            j11 = -j11;
            c11 = '-';
        } else {
            c11 = 0;
        }
        while (j11 > 2147483647L) {
            long j12 = j11 / 100;
            int i12 = (int) (j11 - (((j12 << 6) + (j12 << 5)) + (j12 << 2)));
            cArr[i11 - 1] = (char) f8978c[i12];
            i11 -= 2;
            cArr[i11] = (char) f8977b[i12];
            j11 = j12;
        }
        int i13 = (int) j11;
        while (i13 >= 65536) {
            int i14 = i13 / 100;
            int i15 = i13 - (((i14 << 6) + (i14 << 5)) + (i14 << 2));
            cArr[i11 - 1] = (char) f8978c[i15];
            i11 -= 2;
            cArr[i11] = (char) f8977b[i15];
            i13 = i14;
        }
        while (true) {
            int i16 = (52429 * i13) >>> 19;
            int i17 = i11 - 1;
            cArr[i17] = (char) f8976a[i13 - ((i16 << 3) + (i16 << 1))];
            if (i16 == 0) {
                break;
            }
            i13 = i16;
            i11 = i17;
        }
        if (c11 != 0) {
            cArr[i11 - 2] = c11;
        }
    }

    /* renamed from: j */
    public static int m11264j(long j11) {
        if (j11 >= 684900000) {
            return f8980e;
        }
        if (j11 >= 671598000) {
            return 32400;
        }
        if (j11 >= 653450400) {
            return f8980e;
        }
        if (j11 >= 640148400) {
            return 32400;
        }
        if (j11 >= 622000800) {
            return f8980e;
        }
        if (j11 >= 608698800) {
            return 32400;
        }
        if (j11 >= 589946400) {
            return f8980e;
        }
        if (j11 >= 577249200) {
            return 32400;
        }
        if (j11 >= 558496800) {
            return f8980e;
        }
        if (j11 >= 545194800) {
            return 32400;
        }
        if (j11 >= 527047200) {
            return f8980e;
        }
        if (j11 >= 515559600) {
            return 32400;
        }
        if (j11 >= -649987200) {
            return f8980e;
        }
        if (j11 >= -652316400) {
            return 32400;
        }
        if (j11 >= -670636800) {
            return f8980e;
        }
        if (j11 >= -683852400) {
            return 32400;
        }
        if (j11 >= -699580800) {
            return f8980e;
        }
        if (j11 >= -716857200) {
            return 32400;
        }
        if (j11 >= -733795200) {
            return f8980e;
        }
        if (j11 >= -745801200) {
            return 32400;
        }
        if (j11 >= -767836800) {
            return f8980e;
        }
        if (j11 >= -881017200) {
            return 32400;
        }
        if (j11 >= -888796800) {
            return f8980e;
        }
        if (j11 >= -908838000) {
            return 32400;
        }
        if (j11 >= -922060800) {
            return f8980e;
        }
        if (j11 >= -933634800) {
            return 32400;
        }
        if (j11 >= -1585872000) {
            return f8980e;
        }
        if (j11 >= -1600642800) {
            return 32400;
        }
        if (j11 >= -2177452800L) {
            return f8980e;
        }
        return 29143;
    }

    /* renamed from: m */
    public static int m11267m(long j11) {
        long j12 = 10;
        for (int i11 = 1; i11 < 19; i11++) {
            if (j11 < j12) {
                return i11;
            }
            j12 *= 10;
        }
        return 19;
    }
}
