package p794nx;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Map;
import p637hx.C33702b;
import p637hx.C33704d;
import p698jx.C35226a;
import p698jx.C35228c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C38028c {

    /* renamed from: b */
    public static final int f140461b = 0;

    /* renamed from: c */
    public static final int f140462c = 1;

    /* renamed from: d */
    public static final int f140463d = 2;

    /* renamed from: a */
    public final C35228c f140464a = new C35228c(C35226a.f133071o);

    /* renamed from: b */
    public C33704d m156650b(C33702b c33702b) throws ChecksumException, FormatException {
        return m156651c(c33702b, null);
    }

    /* renamed from: a */
    public final void m156649a(byte[] bArr, int i11, int i12, int i13, int i14) throws ChecksumException {
        int i15 = i12 + i13;
        int i16 = i14 == 0 ? 1 : 2;
        int[] iArr = new int[i15 / i16];
        for (int i17 = 0; i17 < i15; i17++) {
            if (i14 == 0 || i17 % 2 == i14 - 1) {
                iArr[i17 / i16] = bArr[i17 + i11] & 255;
            }
        }
        try {
            this.f140464a.m140179a(iArr, i13 / i16);
            for (int i18 = 0; i18 < i12; i18++) {
                if (i14 == 0 || i18 % 2 == i14 - 1) {
                    bArr[i18 + i11] = (byte) iArr[i18 / i16];
                }
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* renamed from: c */
    public C33704d m156651c(C33702b c33702b, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        byte[] bArr;
        byte[] bArrM156639a = new C38026a(c33702b).m156639a();
        m156649a(bArrM156639a, 0, 10, 10, 0);
        int i11 = bArrM156639a[0] & 15;
        if (i11 == 2 || i11 == 3 || i11 == 4) {
            m156649a(bArrM156639a, 20, 84, 40, 1);
            m156649a(bArrM156639a, 20, 84, 40, 2);
            bArr = new byte[94];
        } else {
            if (i11 != 5) {
                throw FormatException.getFormatInstance();
            }
            m156649a(bArrM156639a, 20, 68, 56, 1);
            m156649a(bArrM156639a, 20, 68, 56, 2);
            bArr = new byte[78];
        }
        System.arraycopy(bArrM156639a, 0, bArr, 0, 10);
        System.arraycopy(bArrM156639a, 20, bArr, 10, bArr.length - 10);
        return C38027b.m156640a(bArr, i11);
    }
}
