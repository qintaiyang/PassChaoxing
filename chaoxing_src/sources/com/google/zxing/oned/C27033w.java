package com.google.zxing.oned;

import com.google.zxing.C26984k;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27033w {

    /* renamed from: c */
    public static final int[] f101785c = {1, 1, 2};

    /* renamed from: a */
    public final C27031u f101786a = new C27031u();

    /* renamed from: b */
    public final C27032v f101787b = new C27032v();

    /* renamed from: a */
    public C26984k m108755a(int i11, C33701a c33701a, int i12) throws NotFoundException {
        int[] iArrM108758n = AbstractC27034x.m108758n(c33701a, i12, false, f101785c);
        try {
            return this.f101787b.m108754b(i11, c33701a, iArrM108758n);
        } catch (ReaderException unused) {
            return this.f101786a.m108748b(i11, c33701a, iArrM108758n);
        }
    }
}
