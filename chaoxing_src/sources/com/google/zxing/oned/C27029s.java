package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26953b;
import com.google.zxing.C26984k;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27029s extends AbstractC27034x {

    /* renamed from: k */
    public final AbstractC27034x f101778k = new C27000h();

    @Override // com.google.zxing.oned.AbstractC27009q, com.google.zxing.InterfaceC26983j
    /* renamed from: a */
    public C26984k mo108596a(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return m108744s(this.f101778k.mo108596a(c26953b, map));
    }

    @Override // com.google.zxing.oned.AbstractC27034x, com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return m108744s(this.f101778k.mo108644b(i11, c33701a, map));
    }

    @Override // com.google.zxing.oned.AbstractC27009q, com.google.zxing.InterfaceC26983j
    /* renamed from: c */
    public C26984k mo108598c(C26953b c26953b) throws NotFoundException, FormatException {
        return m108744s(this.f101778k.mo108598c(c26953b));
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: l */
    public int mo108669l(C33701a c33701a, int[] iArr, StringBuilder sb2) throws NotFoundException {
        return this.f101778k.mo108669l(c33701a, iArr, sb2);
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: m */
    public C26984k mo108745m(int i11, C33701a c33701a, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return m108744s(this.f101778k.mo108745m(i11, c33701a, iArr, map));
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: q */
    public BarcodeFormat mo108670q() {
        return BarcodeFormat.UPC_A;
    }

    /* renamed from: s */
    public static C26984k m108744s(C26984k c26984k) throws FormatException {
        String strM108613g = c26984k.m108613g();
        if (strM108613g.charAt(0) == '0') {
            C26984k c26984k2 = new C26984k(strM108613g.substring(1), null, c26984k.m108612f(), BarcodeFormat.UPC_A);
            if (c26984k.m108611e() != null) {
                c26984k2.m108615i(c26984k.m108611e());
            }
            return c26984k2;
        }
        throw FormatException.getFormatInstance();
    }
}
