package p582fq;

import android.graphics.BitmapFactory;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33130b {

    /* renamed from: a */
    public static final String f127370a = "CameraExif";

    /* renamed from: b */
    public static int m134517b(int i11) {
        if (i11 == 6) {
            return 90;
        }
        if (i11 == 3) {
            return 180;
        }
        return i11 == 8 ? 270 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x005d, code lost:
    
        android.util.Log.e(p582fq.C33130b.f127370a, "Invalid length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0063, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
    
        r9 = 0;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m134518c(byte[] bArr) {
        int i11;
        if (bArr == null) {
            return 0;
        }
        int i12 = 0;
        while (true) {
            if (i12 + 3 >= bArr.length) {
                break;
            }
            int i13 = i12 + 1;
            if ((bArr[i12] & 255) != 255) {
                break;
            }
            int i14 = bArr[i13] & 255;
            if (i14 != 255) {
                i13 = i12 + 2;
                if (i14 != 216 && i14 != 1) {
                    if (i14 != 217 && i14 != 218) {
                        int iM134519d = m134519d(bArr, i13, 2, false);
                        if (iM134519d >= 2 && (i13 = i13 + iM134519d) <= bArr.length) {
                            if (i14 == 225 && iM134519d >= 8 && m134519d(bArr, i12 + 4, 4, false) == 1165519206 && m134519d(bArr, i12 + 8, 2, false) == 0) {
                                i12 += 10;
                                i11 = iM134519d - 8;
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            i12 = i13;
        }
        if (i11 > 8) {
            int iM134519d2 = m134519d(bArr, i12, 4, false);
            if (iM134519d2 != 1229531648 && iM134519d2 != 1296891946) {
                Log.e(f127370a, "Invalid byte order");
                return 0;
            }
            boolean z11 = iM134519d2 == 1229531648;
            int iM134519d3 = m134519d(bArr, i12 + 4, 4, z11) + 2;
            if (iM134519d3 < 10 || iM134519d3 > i11) {
                Log.e(f127370a, "Invalid offset");
                return 0;
            }
            int i15 = i12 + iM134519d3;
            int i16 = i11 - iM134519d3;
            int iM134519d4 = m134519d(bArr, i15 - 2, 2, z11);
            while (true) {
                int i17 = iM134519d4 - 1;
                if (iM134519d4 <= 0 || i16 < 12) {
                    break;
                }
                if (m134519d(bArr, i15, 2, z11) == 274) {
                    int iM134519d5 = m134519d(bArr, i15 + 8, 2, z11);
                    if (iM134519d5 == 3) {
                        return 180;
                    }
                    if (iM134519d5 != 6) {
                        return iM134519d5 != 8 ? 0 : 270;
                    }
                    return 90;
                }
                i15 += 12;
                i16 -= 12;
                iM134519d4 = i17;
            }
        }
        Log.i(f127370a, "Orientation not found");
        return 0;
    }

    /* renamed from: a */
    public static int m134516a(BitmapFactory.Options options, int i11, int i12) {
        int i13 = options.outHeight;
        int i14 = options.outWidth;
        int i15 = 1;
        if (i13 <= i12 && i14 <= i11) {
            return 1;
        }
        int i16 = i13 / 2;
        int i17 = i14 / 2;
        while (i16 / i15 >= i12 && i17 / i15 >= i11) {
            i15 *= 2;
        }
        return i15;
    }

    /* renamed from: d */
    public static int m134519d(byte[] bArr, int i11, int i12, boolean z11) {
        int i13;
        if (z11) {
            i11 += i12 - 1;
            i13 = -1;
        } else {
            i13 = 1;
        }
        int i14 = 0;
        while (true) {
            int i15 = i12 - 1;
            if (i12 <= 0) {
                return i14;
            }
            i14 = (bArr[i11] & 255) | (i14 << 8);
            i11 += i13;
            i12 = i15;
        }
    }
}
