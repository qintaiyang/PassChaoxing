package sx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.InterfaceC26990n;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.encoder.Compaction;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import p1030vx.C40837c;
import p1030vx.C40838d;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sx.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C40107d implements InterfaceC26990n {

    /* renamed from: a */
    public static final int f146187a = 30;

    /* renamed from: b */
    public static final int f146188b = 2;

    /* renamed from: e */
    public static byte[][] m163066e(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i11 = 0; i11 < bArr.length; i11++) {
            int length = (bArr.length - i11) - 1;
            for (int i12 = 0; i12 < bArr[0].length; i12++) {
                bArr2[i12][length] = bArr[i11][i12];
            }
        }
        return bArr2;
    }

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: b */
    public C33702b mo108602b(String str, BarcodeFormat barcodeFormat, int i11, int i12) throws WriterException {
        return mo108601a(str, barcodeFormat, i11, i12, null);
    }

    /* renamed from: c */
    public static C33702b m163064c(byte[][] bArr, int i11) {
        int i12 = i11 * 2;
        C33702b c33702b = new C33702b(bArr[0].length + i12, bArr.length + i12);
        c33702b.m136463b();
        int iM136470k = (c33702b.m136470k() - i11) - 1;
        int i13 = 0;
        while (i13 < bArr.length) {
            byte[] bArr2 = bArr[i13];
            for (int i14 = 0; i14 < bArr[0].length; i14++) {
                if (bArr2[i14] == 1) {
                    c33702b.m136478u(i14 + i11, iM136470k);
                }
            }
            i13++;
            iM136470k--;
        }
        return c33702b;
    }

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: a */
    public C33702b mo108601a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EncodeHintType, ?> map) throws WriterException {
        int i13;
        int i14;
        boolean z11;
        String str2;
        int i15;
        int i16;
        if (barcodeFormat != BarcodeFormat.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got " + barcodeFormat);
        }
        C40838d c40838d = new C40838d();
        boolean z12 = false;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.PDF417_COMPACT;
            if (map.containsKey(encodeHintType)) {
                c40838d.m165794i(Boolean.parseBoolean(map.get(encodeHintType).toString()));
            }
            EncodeHintType encodeHintType2 = EncodeHintType.PDF417_COMPACTION;
            if (map.containsKey(encodeHintType2)) {
                c40838d.m165795j(Compaction.valueOf(map.get(encodeHintType2).toString()));
            }
            EncodeHintType encodeHintType3 = EncodeHintType.PDF417_DIMENSIONS;
            if (map.containsKey(encodeHintType3)) {
                C40837c c40837c = (C40837c) map.get(encodeHintType3);
                c40838d.m165796k(c40837c.m165782a(), c40837c.m165784c(), c40837c.m165783b(), c40837c.m165785d());
            }
            EncodeHintType encodeHintType4 = EncodeHintType.MARGIN;
            int i17 = map.containsKey(encodeHintType4) ? Integer.parseInt(map.get(encodeHintType4).toString()) : 30;
            EncodeHintType encodeHintType5 = EncodeHintType.ERROR_CORRECTION;
            int i18 = map.containsKey(encodeHintType5) ? Integer.parseInt(map.get(encodeHintType5).toString()) : 2;
            EncodeHintType encodeHintType6 = EncodeHintType.CHARACTER_SET;
            if (map.containsKey(encodeHintType6)) {
                c40838d.m165797l(Charset.forName(map.get(encodeHintType6).toString()));
            }
            EncodeHintType encodeHintType7 = EncodeHintType.PDF417_AUTO_ECI;
            if (map.containsKey(encodeHintType7) && Boolean.parseBoolean(map.get(encodeHintType7).toString())) {
                z12 = true;
            }
            z11 = z12;
            i14 = i17;
            i13 = i18;
            i15 = i11;
            i16 = i12;
            str2 = str;
        } else {
            i13 = 2;
            i14 = 30;
            z11 = false;
            str2 = str;
            i15 = i11;
            i16 = i12;
        }
        return m163065d(c40838d, str2, i13, i15, i16, i14, z11);
    }

    /* renamed from: d */
    public static C33702b m163065d(C40838d c40838d, String str, int i11, int i12, int i13, int i14, boolean z11) throws WriterException {
        boolean z12;
        boolean z13;
        boolean z14;
        c40838d.m165792f(str, i11, z11);
        byte[][] bArrM165775c = c40838d.m165793g().m165775c(1, 4);
        if (i13 > i12) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (bArrM165775c[0].length < bArrM165775c.length) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z12 != z13) {
            bArrM165775c = m163066e(bArrM165775c);
            z14 = true;
        } else {
            z14 = false;
        }
        int iMin = Math.min(i12 / bArrM165775c[0].length, i13 / bArrM165775c.length);
        if (iMin > 1) {
            byte[][] bArrM165775c2 = c40838d.m165793g().m165775c(iMin, iMin * 4);
            if (z14) {
                bArrM165775c2 = m163066e(bArrM165775c2);
            }
            return m163064c(bArrM165775c2, i14);
        }
        return m163064c(bArrM165775c, i14);
    }
}
