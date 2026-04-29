package p637hx;

import com.google.zxing.AbstractC26950a;
import com.google.zxing.AbstractC26978e;
import com.google.zxing.NotFoundException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33710j extends AbstractC26950a {

    /* renamed from: d */
    public static final int f129036d = 5;

    /* renamed from: e */
    public static final int f129037e = 3;

    /* renamed from: f */
    public static final int f129038f = 32;

    /* renamed from: g */
    public static final byte[] f129039g = new byte[0];

    /* renamed from: b */
    public byte[] f129040b;

    /* renamed from: c */
    public final int[] f129041c;

    /* renamed from: g */
    public static int m136528g(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = iArr[i14];
            if (i15 > i11) {
                i13 = i14;
                i11 = i15;
            }
            if (i15 > i12) {
                i12 = i15;
            }
        }
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < length; i18++) {
            int i19 = i18 - i13;
            int i21 = iArr[i18] * i19 * i19;
            if (i21 > i17) {
                i16 = i18;
                i17 = i21;
            }
        }
        if (i13 <= i16) {
            int i22 = i13;
            i13 = i16;
            i16 = i22;
        }
        if (i13 - i16 <= length / 16) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i23 = i13 - 1;
        int i24 = i23;
        int i25 = -1;
        while (i23 > i16) {
            int i26 = i23 - i16;
            int i27 = i26 * i26 * (i13 - i23) * (i12 - iArr[i23]);
            if (i27 > i25) {
                i24 = i23;
                i25 = i27;
            }
            i23--;
        }
        return i24 << 3;
    }

    @Override // com.google.zxing.AbstractC26950a
    /* renamed from: a */
    public AbstractC26950a mo108382a(AbstractC26978e abstractC26978e) {
        return new C33710j(abstractC26978e);
    }

    /* renamed from: h */
    public final void m136529h(int i11) {
        if (this.f129040b.length < i11) {
            this.f129040b = new byte[i11];
        }
        for (int i12 = 0; i12 < 32; i12++) {
            this.f129041c[i12] = 0;
        }
    }

    public C33710j(AbstractC26978e abstractC26978e) {
        super(abstractC26978e);
        this.f129040b = f129039g;
        this.f129041c = new int[32];
    }

    @Override // com.google.zxing.AbstractC26950a
    /* renamed from: b */
    public C33702b mo108383b() throws NotFoundException {
        AbstractC26978e abstractC26978eM108386e = m108386e();
        int iM108595e = abstractC26978eM108386e.m108595e();
        int iM108594b = abstractC26978eM108386e.m108594b();
        C33702b c33702b = new C33702b(iM108595e, iM108594b);
        m136529h(iM108595e);
        int[] iArr = this.f129041c;
        for (int i11 = 1; i11 < 5; i11++) {
            byte[] bArrMo108414d = abstractC26978eM108386e.mo108414d((iM108594b * i11) / 5, this.f129040b);
            int i12 = (iM108595e * 4) / 5;
            for (int i13 = iM108595e / 5; i13 < i12; i13++) {
                int i14 = (bArrMo108414d[i13] & 255) >> 3;
                iArr[i14] = iArr[i14] + 1;
            }
        }
        int iM136528g = m136528g(iArr);
        byte[] bArrMo108413c = abstractC26978eM108386e.mo108413c();
        for (int i15 = 0; i15 < iM108594b; i15++) {
            int i16 = i15 * iM108595e;
            for (int i17 = 0; i17 < iM108595e; i17++) {
                if ((bArrMo108413c[i16 + i17] & 255) < iM136528g) {
                    c33702b.m136478u(i17, i15);
                }
            }
        }
        return c33702b;
    }

    @Override // com.google.zxing.AbstractC26950a
    /* renamed from: c */
    public C33701a mo108384c(int i11, C33701a c33701a) throws NotFoundException {
        AbstractC26978e abstractC26978eM108386e = m108386e();
        int iM108595e = abstractC26978eM108386e.m108595e();
        if (c33701a != null && c33701a.m136450n() >= iM108595e) {
            c33701a.m136442d();
        } else {
            c33701a = new C33701a(iM108595e);
        }
        m136529h(iM108595e);
        byte[] bArrMo108414d = abstractC26978eM108386e.mo108414d(i11, this.f129040b);
        int[] iArr = this.f129041c;
        for (int i12 = 0; i12 < iM108595e; i12++) {
            int i13 = (bArrMo108414d[i12] & 255) >> 3;
            iArr[i13] = iArr[i13] + 1;
        }
        int iM136528g = m136528g(iArr);
        if (iM108595e < 3) {
            for (int i14 = 0; i14 < iM108595e; i14++) {
                if ((bArrMo108414d[i14] & 255) < iM136528g) {
                    c33701a.m136454s(i14);
                }
            }
        } else {
            int i15 = bArrMo108414d[0] & 255;
            int i16 = bArrMo108414d[1] & 255;
            int i17 = 1;
            while (i17 < iM108595e - 1) {
                int i18 = i17 + 1;
                int i19 = bArrMo108414d[i18] & 255;
                if ((((i16 * 4) - i15) - i19) / 2 < iM136528g) {
                    c33701a.m136454s(i17);
                }
                i15 = i16;
                i17 = i18;
                i16 = i19;
            }
        }
        return c33701a;
    }
}
