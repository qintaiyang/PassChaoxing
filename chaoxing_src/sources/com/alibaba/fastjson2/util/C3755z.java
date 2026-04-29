package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import java.io.Closeable;
import java.io.IOException;
import java.time.ZoneId;
import java.time.zone.ZoneRules;
import org.threeten.p305bp.Year;
import org.threeten.p305bp.chrono.HijrahDate;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3755z {

    /* renamed from: a */
    public static final byte[] f7249a = {InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, 97, 98, 99, 100, 101, 102, 103, 104, InterfaceC3351j.a.f6129s0, 106, 107, 108, InterfaceC3351j.a.f6131t0, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, InterfaceC3351j.a.f6137w0, InterfaceC3351j.a.f6139x0, InterfaceC3351j.a.f6141y0};

    /* renamed from: b */
    public static final byte[] f7250b = {InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, 49, 49, 49, 49, 49, 49, 49, 49, 49, 49, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 52, 52, 52, 52, 52, 52, 52, 52, 52, 52, 53, 53, 53, 53, 53, 53, 53, 53, 53, 53, 54, 54, 54, 54, 54, 54, 54, 54, 54, 54, 55, 55, 55, 55, 55, 55, 55, 55, 55, 55, InterfaceC3351j.a.f6101e0, InterfaceC3351j.a.f6101e0, InterfaceC3351j.a.f6101e0, InterfaceC3351j.a.f6101e0, InterfaceC3351j.a.f6101e0, InterfaceC3351j.a.f6101e0, InterfaceC3351j.a.f6101e0, InterfaceC3351j.a.f6101e0, InterfaceC3351j.a.f6101e0, InterfaceC3351j.a.f6101e0, 57, 57, 57, 57, 57, 57, 57, 57, 57, 57};

    /* renamed from: c */
    public static final byte[] f7251c = {InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57};

    /* renamed from: d */
    public static final int[] f7252d = {9, 99, 999, HijrahDate.MAX_VALUE_OF_ERA, 99999, 999999, 9999999, 99999999, Year.MAX_VALUE, Integer.MAX_VALUE};

    /* renamed from: e */
    public static final int f7253e = 28800;

    /* renamed from: f */
    public static final ZoneId f7254f;

    /* renamed from: g */
    public static final String f7255g = "Asia/Shanghai";

    /* renamed from: h */
    public static final ZoneId f7256h;

    /* renamed from: i */
    public static final ZoneRules f7257i;

    /* renamed from: b */
    public static int m7974b(byte[] bArr, int i9, int i10, byte[] bArr2) {
        int i11 = i10 + i9;
        int i12 = 0;
        while (i9 < i11) {
            int i13 = i9 + 1;
            byte b2 = bArr[i9];
            if (b2 >= 0) {
                int i14 = i12 + 1;
                bArr2[i12] = b2;
                i12 += 2;
                bArr2[i14] = 0;
                i9 = i13;
            } else {
                if ((b2 >> 5) != -2 || (b2 & 30) == 0) {
                    if ((b2 >> 4) == -2) {
                        int i15 = i9 + 2;
                        if (i15 < i11) {
                            byte b10 = bArr[i13];
                            i9 += 3;
                            byte b11 = bArr[i15];
                            if ((b2 != -32 || (b10 & 224) != 128) && (b10 & InterfaceC3351j.a.f6080O) == 128 && (b11 & InterfaceC3351j.a.f6080O) == 128) {
                                char c10 = (char) (((b10 << 6) ^ (b2 << JSONReader.f5907J)) ^ ((-123008) ^ b11));
                                if (c10 >= 55296 && c10 < 57344) {
                                    return -1;
                                }
                                int i16 = i12 + 1;
                                bArr2[i12] = (byte) c10;
                                i12 += 2;
                                bArr2[i16] = (byte) (c10 >> '\b');
                            }
                        }
                        return -1;
                    }
                    if ((b2 >> 3) == -2 && i9 + 3 < i11) {
                        byte b12 = bArr[i13];
                        int i17 = i9 + 3;
                        byte b13 = bArr[i9 + 2];
                        i9 += 4;
                        byte b14 = bArr[i17];
                        int i18 = (((b2 << 18) ^ (b12 << JSONReader.f5907J)) ^ (b13 << 6)) ^ (3678080 ^ b14);
                        if ((b12 & InterfaceC3351j.a.f6080O) == 128 && (b13 & InterfaceC3351j.a.f6080O) == 128 && (b14 & InterfaceC3351j.a.f6080O) == 128 && i18 >= 65536 && i18 < 1114112) {
                            char c11 = (char) ((i18 >>> 10) + 55232);
                            bArr2[i12] = (byte) c11;
                            bArr2[i12 + 1] = (byte) (c11 >> '\b');
                            char c12 = (char) ((i18 & 1023) + 56320);
                            int i19 = i12 + 3;
                            bArr2[i12 + 2] = (byte) c12;
                            i12 += 4;
                            bArr2[i19] = (byte) (c12 >> '\b');
                        }
                    }
                    return -1;
                }
                if (i13 >= i11) {
                    int i20 = i12 + 1;
                    bArr2[i12] = b2;
                    int i21 = i12 + 2;
                    bArr2[i20] = 0;
                    return i21;
                }
                i9 += 2;
                byte b15 = bArr[i13];
                if ((b15 & InterfaceC3351j.a.f6080O) != 128) {
                    return -1;
                }
                char c13 = (char) ((b15 ^ (b2 << 6)) ^ 3968);
                int i22 = i12 + 1;
                bArr2[i12] = (byte) c13;
                i12 += 2;
                bArr2[i22] = (byte) (c13 >> '\b');
            }
        }
        return i12;
    }

    /* renamed from: d */
    public static int m7976d(byte[] bArr, int i9, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13 = i10 + i9;
        while (i9 < i13) {
            byte b2 = bArr[i9];
            int i14 = i9 + 2;
            byte b10 = bArr[i9 + 1];
            if (b10 != 0 || b2 < 0) {
                int i15 = (char) (((b10 & 255) << 8) | (b2 & 255));
                if (i15 < 2048) {
                    int i16 = i11 + 1;
                    bArr2[i11] = (byte) ((i15 >> 6) | InterfaceC5687r.f17574p1);
                    i11 += 2;
                    bArr2[i16] = (byte) ((i15 & 63) | 128);
                } else if (i15 < 55296 || i15 >= 57344) {
                    bArr2[i11] = (byte) ((i15 >> 12) | 224);
                    int i17 = i11 + 2;
                    bArr2[i11 + 1] = (byte) ((63 & (i15 >> 6)) | 128);
                    i11 += 3;
                    bArr2[i17] = (byte) ((i15 & 63) | 128);
                } else {
                    int i18 = i9 + 1;
                    if (i15 < 55296 || i15 >= 56320) {
                        if (i15 >= 56320 && i15 < 57344) {
                            return -1;
                        }
                    } else if (i13 - i18 < 2) {
                        i15 = -1;
                    } else {
                        char c10 = (char) ((bArr[i9 + 2] & 255) | ((bArr[i9 + 3] & 255) << 8));
                        if (c10 < 56320 || c10 >= 57344) {
                            return -1;
                        }
                        i14 = i9 + 4;
                        i15 = (-56613888) + (i15 << 10) + c10;
                    }
                    if (i15 < 0) {
                        i12 = i11 + 1;
                        bArr2[i11] = InterfaceC3351j.a.f6103f0;
                    } else {
                        bArr2[i11] = (byte) ((i15 >> 18) | 240);
                        bArr2[i11 + 1] = (byte) (((i15 >> 12) & 63) | 128);
                        bArr2[i11 + 2] = (byte) ((63 & (i15 >> 6)) | 128);
                        bArr2[i11 + 3] = (byte) ((i15 & 63) | 128);
                        i12 = i11 + 4;
                    }
                }
                i9 = i14;
            } else {
                i12 = i11 + 1;
                bArr2[i11] = b2;
            }
            i11 = i12;
            i9 = i14;
        }
        return i11;
    }

    /* renamed from: k */
    public static boolean m7983k(String str) {
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt == '+' || cCharAt == '-') {
                if (i9 != 0) {
                    return false;
                }
            } else if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    /* renamed from: l */
    public static int m7984l(int i9) {
        int i10 = 0;
        while (i9 > f7252d[i10]) {
            i10++;
        }
        return i10 + 1;
    }

    static {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        f7254f = zoneIdSystemDefault;
        if (!f7255g.equals(zoneIdSystemDefault.getId())) {
            zoneIdSystemDefault = ZoneId.of(f7255g);
        }
        f7256h = zoneIdSystemDefault;
        f7257i = zoneIdSystemDefault.getRules();
    }

    /* renamed from: a */
    public static void m7973a(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public static int m7975c(byte[] bArr, int i9, int i10, char[] cArr) {
        int i11 = i9 + i10;
        int iMin = Math.min(i10, cArr.length);
        int i12 = 0;
        while (i12 < iMin) {
            byte b2 = bArr[i9];
            if (b2 < 0) {
                break;
            }
            i9++;
            cArr[i12] = (char) b2;
            i12++;
        }
        while (i9 < i11) {
            int i13 = i9 + 1;
            byte b10 = bArr[i9];
            if (b10 >= 0) {
                cArr[i12] = (char) b10;
                i12++;
                i9 = i13;
            } else {
                if ((b10 >> 5) != -2 || (b10 & 30) == 0) {
                    if ((b10 >> 4) == -2) {
                        int i14 = i9 + 2;
                        if (i14 < i11) {
                            byte b11 = bArr[i13];
                            i9 += 3;
                            byte b12 = bArr[i14];
                            if ((b10 != -32 || (b11 & 224) != 128) && (b11 & InterfaceC3351j.a.f6080O) == 128 && (b12 & InterfaceC3351j.a.f6080O) == 128) {
                                char c10 = (char) (((b11 << 6) ^ (b10 << JSONReader.f5907J)) ^ ((-123008) ^ b12));
                                if (c10 >= 55296 && c10 < 57344) {
                                    return -1;
                                }
                                cArr[i12] = c10;
                                i12++;
                            }
                        }
                        return -1;
                    }
                    if ((b10 >> 3) == -2 && i9 + 3 < i11) {
                        byte b13 = bArr[i13];
                        int i15 = i9 + 3;
                        byte b14 = bArr[i9 + 2];
                        i9 += 4;
                        byte b15 = bArr[i15];
                        int i16 = (((b10 << 18) ^ (b13 << JSONReader.f5907J)) ^ (b14 << 6)) ^ (3678080 ^ b15);
                        if ((b13 & InterfaceC3351j.a.f6080O) == 128 && (b14 & InterfaceC3351j.a.f6080O) == 128 && (b15 & InterfaceC3351j.a.f6080O) == 128 && i16 >= 65536 && i16 < 1114112) {
                            int i17 = i12 + 1;
                            cArr[i12] = (char) ((i16 >>> 10) + 55232);
                            i12 += 2;
                            cArr[i17] = (char) ((i16 & 1023) + 56320);
                        }
                    }
                    return -1;
                }
                if (i13 >= i11) {
                    return -1;
                }
                i9 += 2;
                byte b16 = bArr[i13];
                if ((b16 & InterfaceC3351j.a.f6080O) != 128) {
                    return -1;
                }
                cArr[i12] = (char) ((b16 ^ (b10 << 6)) ^ 3968);
                i12++;
            }
        }
        return i12;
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
    public static int m7977e(char[] cArr, int i9, int i10, byte[] bArr, int i11) {
        int i12;
        char c10;
        int i13 = i9 + i10;
        int iMin = Math.min(i10, bArr.length) + i11;
        while (i11 < iMin && (c10 = cArr[i9]) < 128) {
            i9++;
            bArr[i11] = (byte) c10;
            i11++;
        }
        while (i9 < i13) {
            int i14 = i9 + 1;
            char c11 = cArr[i9];
            if (c11 < 128) {
                i12 = i11 + 1;
                bArr[i11] = (byte) c11;
            } else {
                if (c11 < 2048) {
                    int i15 = i11 + 1;
                    bArr[i11] = (byte) ((c11 >> 6) | InterfaceC5687r.f17574p1);
                    i11 += 2;
                    bArr[i15] = (byte) ((c11 & 63) | 128);
                } else if (c11 < 55296 || c11 >= 57344) {
                    bArr[i11] = (byte) ((c11 >> 12) | 224);
                    int i16 = i11 + 2;
                    bArr[i11 + 1] = (byte) ((63 & (c11 >> 6)) | 128);
                    i11 += 3;
                    bArr[i16] = (byte) ((c11 & 63) | 128);
                } else if (c11 >= 55296 && c11 < 56320) {
                    if (i13 - i9 < 2) {
                        c11 = -1;
                    } else {
                        char c12 = cArr[i9 + 1];
                        if (c12 < 56320 || c12 >= 57344) {
                            i12 = i11 + 1;
                            bArr[i11] = InterfaceC3351j.a.f6103f0;
                        } else {
                            c11 = ((c11 << 10) + c12) - 56613888;
                        }
                    }
                    if (c11 >= 0) {
                    }
                } else if (c11 >= 56320 && c11 < 57344) {
                    i12 = i11 + 1;
                    bArr[i11] = InterfaceC3351j.a.f6103f0;
                } else if (c11 >= 0) {
                    i12 = i11 + 1;
                    bArr[i11] = InterfaceC3351j.a.f6103f0;
                } else {
                    bArr[i11] = (byte) ((c11 >> 18) | 240);
                    bArr[i11 + 1] = (byte) (((c11 >> 12) & 63) | 128);
                    bArr[i11 + 2] = (byte) ((63 & (c11 >> 6)) | 128);
                    bArr[i11 + 3] = (byte) ((c11 & 63) | 128);
                    i14 = i9 + 2;
                    i12 = i11 + 4;
                }
                i9 = i14;
            }
            i11 = i12;
            i9 = i14;
        }
        return i11;
    }

    /* renamed from: f */
    public static void m7978f(int i9, int i10, byte[] bArr) {
        byte b2;
        if (i9 < 0) {
            i9 = -i9;
            b2 = 45;
        } else {
            b2 = 0;
        }
        while (i9 >= 65536) {
            int i11 = i9 / 100;
            int i12 = i9 - (((i11 << 6) + (i11 << 5)) + (i11 << 2));
            bArr[i10 - 1] = f7251c[i12];
            i10 -= 2;
            bArr[i10] = f7250b[i12];
            i9 = i11;
        }
        while (true) {
            int i13 = (52429 * i9) >>> 19;
            int i14 = i10 - 1;
            bArr[i14] = f7249a[i9 - ((i13 << 3) + (i13 << 1))];
            if (i13 == 0) {
                break;
            }
            i9 = i13;
            i10 = i14;
        }
        if (b2 != 0) {
            bArr[i10 - 2] = b2;
        }
    }

    /* renamed from: g */
    public static void m7979g(int i9, int i10, char[] cArr) {
        char c10;
        if (i9 < 0) {
            i9 = -i9;
            c10 = '-';
        } else {
            c10 = 0;
        }
        while (i9 >= 65536) {
            int i11 = i9 / 100;
            int i12 = i9 - (((i11 << 6) + (i11 << 5)) + (i11 << 2));
            cArr[i10 - 1] = (char) f7251c[i12];
            i10 -= 2;
            cArr[i10] = (char) f7250b[i12];
            i9 = i11;
        }
        while (true) {
            int i13 = (52429 * i9) >>> 19;
            int i14 = i10 - 1;
            cArr[i14] = (char) f7249a[i9 - ((i13 << 3) + (i13 << 1))];
            if (i13 == 0) {
                break;
            }
            i9 = i13;
            i10 = i14;
        }
        if (c10 != 0) {
            cArr[i10 - 2] = c10;
        }
    }

    /* renamed from: h */
    public static void m7980h(long j9, int i9, byte[] bArr) {
        byte b2;
        if (j9 < 0) {
            j9 = -j9;
            b2 = 45;
        } else {
            b2 = 0;
        }
        while (j9 > 2147483647L) {
            long j10 = j9 / 100;
            int i10 = (int) (j9 - (((j10 << 6) + (j10 << 5)) + (j10 << 2)));
            bArr[i9 - 1] = f7251c[i10];
            i9 -= 2;
            bArr[i9] = f7250b[i10];
            j9 = j10;
        }
        int i11 = (int) j9;
        while (i11 >= 65536) {
            int i12 = i11 / 100;
            int i13 = i11 - (((i12 << 6) + (i12 << 5)) + (i12 << 2));
            bArr[i9 - 1] = f7251c[i13];
            i9 -= 2;
            bArr[i9] = f7250b[i13];
            i11 = i12;
        }
        while (true) {
            int i14 = (52429 * i11) >>> 19;
            int i15 = i9 - 1;
            bArr[i15] = f7249a[i11 - ((i14 << 3) + (i14 << 1))];
            if (i14 == 0) {
                break;
            }
            i11 = i14;
            i9 = i15;
        }
        if (b2 != 0) {
            bArr[i9 - 2] = b2;
        }
    }

    /* renamed from: i */
    public static void m7981i(long j9, int i9, char[] cArr) {
        char c10;
        if (j9 < 0) {
            j9 = -j9;
            c10 = '-';
        } else {
            c10 = 0;
        }
        while (j9 > 2147483647L) {
            long j10 = j9 / 100;
            int i10 = (int) (j9 - (((j10 << 6) + (j10 << 5)) + (j10 << 2)));
            cArr[i9 - 1] = (char) f7251c[i10];
            i9 -= 2;
            cArr[i9] = (char) f7250b[i10];
            j9 = j10;
        }
        int i11 = (int) j9;
        while (i11 >= 65536) {
            int i12 = i11 / 100;
            int i13 = i11 - (((i12 << 6) + (i12 << 5)) + (i12 << 2));
            cArr[i9 - 1] = (char) f7251c[i13];
            i9 -= 2;
            cArr[i9] = (char) f7250b[i13];
            i11 = i12;
        }
        while (true) {
            int i14 = (52429 * i11) >>> 19;
            int i15 = i9 - 1;
            cArr[i15] = (char) f7249a[i11 - ((i14 << 3) + (i14 << 1))];
            if (i14 == 0) {
                break;
            }
            i11 = i14;
            i9 = i15;
        }
        if (c10 != 0) {
            cArr[i9 - 2] = c10;
        }
    }

    /* renamed from: j */
    public static int m7982j(long j9) {
        if (j9 >= 684900000) {
            return f7253e;
        }
        if (j9 >= 671598000) {
            return 32400;
        }
        if (j9 >= 653450400) {
            return f7253e;
        }
        if (j9 >= 640148400) {
            return 32400;
        }
        if (j9 >= 622000800) {
            return f7253e;
        }
        if (j9 >= 608698800) {
            return 32400;
        }
        if (j9 >= 589946400) {
            return f7253e;
        }
        if (j9 >= 577249200) {
            return 32400;
        }
        if (j9 >= 558496800) {
            return f7253e;
        }
        if (j9 >= 545194800) {
            return 32400;
        }
        if (j9 >= 527047200) {
            return f7253e;
        }
        if (j9 >= 515559600) {
            return 32400;
        }
        if (j9 >= -649987200) {
            return f7253e;
        }
        if (j9 >= -652316400) {
            return 32400;
        }
        if (j9 >= -670636800) {
            return f7253e;
        }
        if (j9 >= -683852400) {
            return 32400;
        }
        if (j9 >= -699580800) {
            return f7253e;
        }
        if (j9 >= -716857200) {
            return 32400;
        }
        if (j9 >= -733795200) {
            return f7253e;
        }
        if (j9 >= -745801200) {
            return 32400;
        }
        if (j9 >= -767836800) {
            return f7253e;
        }
        if (j9 >= -881017200) {
            return 32400;
        }
        if (j9 >= -888796800) {
            return f7253e;
        }
        if (j9 >= -908838000) {
            return 32400;
        }
        if (j9 >= -922060800) {
            return f7253e;
        }
        if (j9 >= -933634800) {
            return 32400;
        }
        if (j9 >= -1585872000) {
            return f7253e;
        }
        if (j9 >= -1600642800) {
            return 32400;
        }
        if (j9 >= -2177452800L) {
            return f7253e;
        }
        return 29143;
    }

    /* renamed from: m */
    public static int m7985m(long j9) {
        long j10 = 10;
        for (int i9 = 1; i9 < 19; i9++) {
            if (j9 < j10) {
                return i9;
            }
            j10 *= 10;
        }
        return 19;
    }
}
