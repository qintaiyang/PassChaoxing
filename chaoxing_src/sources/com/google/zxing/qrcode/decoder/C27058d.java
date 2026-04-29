package com.google.zxing.qrcode.decoder;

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
/* renamed from: com.google.zxing.qrcode.decoder.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27058d {

    /* renamed from: a */
    public final C35228c f101880a = new C35228c(C35226a.f133068l);

    /* renamed from: a */
    public final void m108878a(byte[] bArr, int i11) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & 255;
        }
        try {
            this.f101880a.m140179a(iArr, bArr.length - i11);
            for (int i13 = 0; i13 < i11; i13++) {
                bArr[i13] = (byte) iArr[i13];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* renamed from: c */
    public C33704d m108880c(C33702b c33702b) throws ChecksumException, FormatException {
        return m108881d(c33702b, null);
    }

    /* renamed from: e */
    public C33704d m108882e(boolean[][] zArr) throws ChecksumException, FormatException {
        return m108883f(zArr, null);
    }

    /* renamed from: d */
    public C33704d m108881d(C33702b c33702b, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        ChecksumException e11;
        C27055a c27055a = new C27055a(c33702b);
        FormatException formatException = null;
        try {
            return m108879b(c27055a, map);
        } catch (ChecksumException e12) {
            e11 = e12;
            try {
                c27055a.m108865f();
                c27055a.m108866g(true);
                c27055a.m108864e();
                c27055a.m108863d();
                c27055a.m108861b();
                C33704d c33704dM108879b = m108879b(c27055a, map);
                c33704dM108879b.m136503p(new C27060f(true));
                return c33704dM108879b;
            } catch (ChecksumException | FormatException unused) {
                if (formatException != null) {
                    throw formatException;
                }
                throw e11;
            }
        } catch (FormatException e13) {
            e11 = null;
            formatException = e13;
            c27055a.m108865f();
            c27055a.m108866g(true);
            c27055a.m108864e();
            c27055a.m108863d();
            c27055a.m108861b();
            C33704d c33704dM108879b2 = m108879b(c27055a, map);
            c33704dM108879b2.m136503p(new C27060f(true));
            return c33704dM108879b2;
        }
    }

    /* renamed from: b */
    public final C33704d m108879b(C27055a c27055a, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        C27061g c27061gM108864e = c27055a.m108864e();
        ErrorCorrectionLevel errorCorrectionLevelM108888d = c27055a.m108863d().m108888d();
        C27056b[] c27056bArrM108867b = C27056b.m108867b(c27055a.m108862c(), c27061gM108864e, errorCorrectionLevelM108888d);
        int iM108869c = 0;
        for (C27056b c27056b : c27056bArrM108867b) {
            iM108869c += c27056b.m108869c();
        }
        byte[] bArr = new byte[iM108869c];
        int i11 = 0;
        for (C27056b c27056b2 : c27056bArrM108867b) {
            byte[] bArrM108868a = c27056b2.m108868a();
            int iM108869c2 = c27056b2.m108869c();
            m108878a(bArrM108868a, iM108869c2);
            int i12 = 0;
            while (i12 < iM108869c2) {
                bArr[i11] = bArrM108868a[i12];
                i12++;
                i11++;
            }
        }
        return C27057c.m108870a(bArr, c27061gM108864e, errorCorrectionLevelM108888d, map);
    }

    /* renamed from: f */
    public C33704d m108883f(boolean[][] zArr, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        return m108881d(C33702b.m136460q(zArr), map);
    }
}
