package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.decoder.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27055a {

    /* renamed from: a */
    public final C33702b f101871a;

    /* renamed from: b */
    public C27061g f101872b;

    /* renamed from: c */
    public C27059e f101873c;

    /* renamed from: d */
    public boolean f101874d;

    /* renamed from: b */
    public void m108861b() {
        int i11 = 0;
        while (i11 < this.f101871a.m136474o()) {
            int i12 = i11 + 1;
            for (int i13 = i12; i13 < this.f101871a.m136470k(); i13++) {
                if (this.f101871a.m136467f(i11, i13) != this.f101871a.m136467f(i13, i11)) {
                    this.f101871a.m136466e(i13, i11);
                    this.f101871a.m136466e(i11, i13);
                }
            }
            i11 = i12;
        }
    }

    /* renamed from: g */
    public void m108866g(boolean z11) {
        this.f101872b = null;
        this.f101873c = null;
        this.f101874d = z11;
    }

    /* renamed from: a */
    public final int m108860a(int i11, int i12, int i13) {
        return this.f101874d ? this.f101871a.m136467f(i12, i11) : this.f101871a.m136467f(i11, i12) ? (i13 << 1) | 1 : i13 << 1;
    }

    /* renamed from: c */
    public byte[] m108862c() throws FormatException {
        C27059e c27059eM108863d = m108863d();
        C27061g c27061gM108864e = m108864e();
        DataMask dataMask = DataMask.values()[c27059eM108863d.m108887c()];
        int iM136470k = this.f101871a.m136470k();
        dataMask.unmaskBitMatrix(this.f101871a, iM136470k);
        C33702b c33702bM108895a = c27061gM108864e.m108895a();
        byte[] bArr = new byte[c27061gM108864e.m108899h()];
        int i11 = iM136470k - 1;
        boolean z11 = true;
        int i12 = i11;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i12 > 0) {
            if (i12 == 6) {
                i12--;
            }
            for (int i16 = 0; i16 < iM136470k; i16++) {
                int i17 = z11 ? i11 - i16 : i16;
                for (int i18 = 0; i18 < 2; i18++) {
                    int i19 = i12 - i18;
                    if (!c33702bM108895a.m136467f(i19, i17)) {
                        i14++;
                        i15 <<= 1;
                        if (this.f101871a.m136467f(i19, i17)) {
                            i15 |= 1;
                        }
                        if (i14 == 8) {
                            bArr[i13] = (byte) i15;
                            i13++;
                            i14 = 0;
                            i15 = 0;
                        }
                    }
                }
            }
            z11 = !z11;
            i12 -= 2;
        }
        if (i13 == c27061gM108864e.m108899h()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: d */
    public C27059e m108863d() throws FormatException {
        C27059e c27059e = this.f101873c;
        if (c27059e != null) {
            return c27059e;
        }
        int iM108860a = 0;
        int iM108860a2 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            iM108860a2 = m108860a(i11, 8, iM108860a2);
        }
        int iM108860a3 = m108860a(8, 7, m108860a(8, 8, m108860a(7, 8, iM108860a2)));
        for (int i12 = 5; i12 >= 0; i12--) {
            iM108860a3 = m108860a(8, i12, iM108860a3);
        }
        int iM136470k = this.f101871a.m136470k();
        int i13 = iM136470k - 7;
        for (int i14 = iM136470k - 1; i14 >= i13; i14--) {
            iM108860a = m108860a(8, i14, iM108860a);
        }
        for (int i15 = iM136470k - 8; i15 < iM136470k; i15++) {
            iM108860a = m108860a(i15, 8, iM108860a);
        }
        C27059e c27059eM108884a = C27059e.m108884a(iM108860a3, iM108860a);
        this.f101873c = c27059eM108884a;
        if (c27059eM108884a != null) {
            return c27059eM108884a;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: e */
    public C27061g m108864e() throws FormatException {
        C27061g c27061g = this.f101872b;
        if (c27061g != null) {
            return c27061g;
        }
        int iM136470k = this.f101871a.m136470k();
        int i11 = (iM136470k - 17) / 4;
        if (i11 <= 6) {
            return C27061g.m108894i(i11);
        }
        int i12 = iM136470k - 11;
        int iM108860a = 0;
        int iM108860a2 = 0;
        for (int i13 = 5; i13 >= 0; i13--) {
            for (int i14 = iM136470k - 9; i14 >= i12; i14--) {
                iM108860a2 = m108860a(i14, i13, iM108860a2);
            }
        }
        C27061g c27061gM108892c = C27061g.m108892c(iM108860a2);
        if (c27061gM108892c != null && c27061gM108892c.m108897e() == iM136470k) {
            this.f101872b = c27061gM108892c;
            return c27061gM108892c;
        }
        for (int i15 = 5; i15 >= 0; i15--) {
            for (int i16 = iM136470k - 9; i16 >= i12; i16--) {
                iM108860a = m108860a(i15, i16, iM108860a);
            }
        }
        C27061g c27061gM108892c2 = C27061g.m108892c(iM108860a);
        if (c27061gM108892c2 == null || c27061gM108892c2.m108897e() != iM136470k) {
            throw FormatException.getFormatInstance();
        }
        this.f101872b = c27061gM108892c2;
        return c27061gM108892c2;
    }

    /* renamed from: f */
    public void m108865f() {
        if (this.f101873c == null) {
            return;
        }
        DataMask.values()[this.f101873c.m108887c()].unmaskBitMatrix(this.f101871a, this.f101871a.m136470k());
    }

    public C27055a(C33702b c33702b) throws FormatException {
        int iM136470k = c33702b.m136470k();
        if (iM136470k >= 21 && (iM136470k & 3) == 1) {
            this.f101871a = c33702b;
            return;
        }
        throw FormatException.getFormatInstance();
    }
}
