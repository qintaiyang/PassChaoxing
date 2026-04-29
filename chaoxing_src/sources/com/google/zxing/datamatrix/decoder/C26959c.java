package com.google.zxing.datamatrix.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import p637hx.C33702b;
import p637hx.C33704d;
import p698jx.C35226a;
import p698jx.C35228c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.decoder.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26959c {

    /* renamed from: a */
    public final C35228c f101525a = new C35228c(C35226a.f133069m);

    /* renamed from: a */
    public final void m108443a(byte[] bArr, int i11) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & 255;
        }
        try {
            this.f101525a.m140179a(iArr, bArr.length - i11);
            for (int i13 = 0; i13 < i11; i13++) {
                bArr[i13] = (byte) iArr[i13];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* renamed from: b */
    public C33704d m108444b(C33702b c33702b) throws ChecksumException, FormatException {
        C26957a c26957a = new C26957a(c33702b);
        C26958b[] c26958bArrM108440b = C26958b.m108440b(c26957a.m108433c(), c26957a.m108432b());
        int iM108442c = 0;
        for (C26958b c26958b : c26958bArrM108440b) {
            iM108442c += c26958b.m108442c();
        }
        byte[] bArr = new byte[iM108442c];
        int length = c26958bArrM108440b.length;
        for (int i11 = 0; i11 < length; i11++) {
            C26958b c26958b2 = c26958bArrM108440b[i11];
            byte[] bArrM108441a = c26958b2.m108441a();
            int iM108442c2 = c26958b2.m108442c();
            m108443a(bArrM108441a, iM108442c2);
            for (int i12 = 0; i12 < iM108442c2; i12++) {
                bArr[(i12 * length) + i11] = bArrM108441a[i12];
            }
        }
        return DecodedBitStreamParser.m108420a(bArr);
    }

    /* renamed from: c */
    public C33704d m108445c(boolean[][] zArr) throws ChecksumException, FormatException {
        return m108444b(C33702b.m136460q(zArr));
    }
}
