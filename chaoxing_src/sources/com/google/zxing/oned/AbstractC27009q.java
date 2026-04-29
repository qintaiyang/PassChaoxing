package com.google.zxing.oned;

import com.google.zxing.C26953b;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.InterfaceC26983j;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27009q implements InterfaceC26983j {
    /* renamed from: e */
    public static float m108681e(int[] iArr, int[] iArr2, float f11) {
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            i11 += iArr[i13];
            i12 += iArr2[i13];
        }
        if (i11 < i12) {
            return Float.POSITIVE_INFINITY;
        }
        float f12 = i11;
        float f13 = f12 / i12;
        float f14 = f11 * f13;
        float f15 = 0.0f;
        for (int i14 = 0; i14 < length; i14++) {
            float f16 = iArr2[i14] * f13;
            float f17 = iArr[i14];
            float f18 = f17 > f16 ? f17 - f16 : f16 - f17;
            if (f18 > f14) {
                return Float.POSITIVE_INFINITY;
            }
            f15 += f18;
        }
        return f15 / f12;
    }

    /* renamed from: f */
    public static void m108682f(C33701a c33701a, int i11, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i12 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iM136450n = c33701a.m136450n();
        if (i11 >= iM136450n) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z11 = !c33701a.m136446j(i11);
        while (i11 < iM136450n) {
            if (c33701a.m136446j(i11) != z11) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                i12++;
                if (i12 == length) {
                    break;
                }
                iArr[i12] = 1;
                z11 = !z11;
            }
            i11++;
        }
        if (i12 != length) {
            if (i12 != length - 1 || i11 != iM136450n) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    /* renamed from: g */
    public static void m108683g(C33701a c33701a, int i11, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean zM136446j = c33701a.m136446j(i11);
        while (i11 > 0 && length >= 0) {
            i11--;
            if (c33701a.m136446j(i11) != zM136446j) {
                length--;
                zM136446j = !zM136446j;
            }
        }
        if (length >= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        m108682f(c33701a, i11 + 1, iArr);
    }

    /* renamed from: b */
    public abstract C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: c */
    public C26984k mo108598c(C26953b c26953b) throws NotFoundException, FormatException {
        return mo108596a(c26953b, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0047, code lost:
    
        r3 = r22.m108403c(r11, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f0, code lost:
    
        continue;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C26984k m108684d(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException {
        int i11;
        int i12;
        int i13;
        Map<DecodeHintType, ?> map2;
        int i14;
        Map<DecodeHintType, ?> map3 = map;
        int iM108405e = c26953b.m108405e();
        int iM108404d = c26953b.m108404d();
        C33701a c33701a = new C33701a(iM108405e);
        int i15 = 1;
        boolean z11 = map3 != null && map3.containsKey(DecodeHintType.TRY_HARDER);
        int iMax = Math.max(1, iM108404d >> (z11 ? 8 : 5));
        int i16 = z11 ? iM108404d : 15;
        int i17 = iM108404d / 2;
        int i18 = 0;
        while (i18 < i16) {
            i11 = i18 + 1;
            int i19 = i11 / 2;
            if ((i18 & 1) != 0) {
                i19 = -i19;
            }
            i12 = (i19 * iMax) + i17;
            if (i12 < 0 || i12 >= iM108404d) {
                break;
            }
            i18 = i11;
            iM108405e = iM108405e;
            i15 = 1;
        }
        throw NotFoundException.getNotFoundInstance();
        while (i13 < 2) {
            if (i13 == i15) {
                c33701a.m136453r();
                if (map3 != null) {
                    DecodeHintType decodeHintType = DecodeHintType.NEED_RESULT_POINT_CALLBACK;
                    if (map3.containsKey(decodeHintType)) {
                        EnumMap enumMap = new EnumMap(DecodeHintType.class);
                        enumMap.putAll(map3);
                        enumMap.remove(decodeHintType);
                        map3 = enumMap;
                    }
                }
            }
            try {
                C26984k c26984kMo108644b = mo108644b(i12, c33701a, map3);
                if (i13 == i15) {
                    try {
                        c26984kMo108644b.m108616j(ResultMetadataType.ORIENTATION, 180);
                        C26985l[] c26985lArrM108612f = c26984kMo108644b.m108612f();
                        if (c26985lArrM108612f != null) {
                            float f11 = iM108405e;
                            try {
                                map2 = map3;
                            } catch (ReaderException unused) {
                                map2 = map3;
                            }
                            try {
                                i14 = iM108405e;
                                try {
                                    c26985lArrM108612f[0] = new C26985l((f11 - c26985lArrM108612f[0].m108620c()) - 1.0f, c26985lArrM108612f[0].m108621d());
                                    c26985lArrM108612f[1] = new C26985l((f11 - c26985lArrM108612f[1].m108620c()) - 1.0f, c26985lArrM108612f[1].m108621d());
                                } catch (ReaderException unused2) {
                                    continue;
                                    i13++;
                                    map3 = map2;
                                    iM108405e = i14;
                                    i15 = 1;
                                }
                            } catch (ReaderException unused3) {
                                i14 = iM108405e;
                                i13++;
                                map3 = map2;
                                iM108405e = i14;
                                i15 = 1;
                            }
                        }
                    } catch (ReaderException unused4) {
                        map2 = map3;
                        i14 = iM108405e;
                    }
                }
                return c26984kMo108644b;
            } catch (ReaderException unused5) {
                map2 = map3;
                i14 = iM108405e;
            }
        }
        continue;
        i18 = i11;
        iM108405e = iM108405e;
        i15 = 1;
    }

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: a */
    public C26984k mo108596a(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        try {
            return m108684d(c26953b, map);
        } catch (NotFoundException e11) {
            if (map != null && map.containsKey(DecodeHintType.TRY_HARDER) && c26953b.m108407g()) {
                C26953b c26953bM108408h = c26953b.m108408h();
                C26984k c26984kM108684d = m108684d(c26953bM108408h, map);
                Map<ResultMetadataType, Object> mapM108611e = c26984kM108684d.m108611e();
                int iIntValue = 270;
                if (mapM108611e != null) {
                    ResultMetadataType resultMetadataType = ResultMetadataType.ORIENTATION;
                    if (mapM108611e.containsKey(resultMetadataType)) {
                        iIntValue = (((Integer) mapM108611e.get(resultMetadataType)).intValue() + 270) % 360;
                    }
                }
                c26984kM108684d.m108616j(ResultMetadataType.ORIENTATION, Integer.valueOf(iIntValue));
                C26985l[] c26985lArrM108612f = c26984kM108684d.m108612f();
                if (c26985lArrM108612f != null) {
                    int iM108404d = c26953bM108408h.m108404d();
                    for (int i11 = 0; i11 < c26985lArrM108612f.length; i11++) {
                        c26985lArrM108612f[i11] = new C26985l((iM108404d - c26985lArrM108612f[i11].m108621d()) - 1.0f, c26985lArrM108612f[i11].m108620c());
                    }
                }
                return c26984kM108684d;
            }
            throw e11;
        }
    }

    @Override // com.google.zxing.InterfaceC26983j
    public void reset() {
    }
}
