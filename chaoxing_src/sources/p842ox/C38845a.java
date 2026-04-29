package p842ox;

import com.google.zxing.C26953b;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.InterfaceC26983j;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ox.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C38845a implements InterfaceC26983j {

    /* renamed from: a */
    public final InterfaceC26983j f141662a;

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: c */
    public C26984k mo108598c(C26953b c26953b) throws NotFoundException, ChecksumException, FormatException {
        return mo108596a(c26953b, null);
    }

    /* renamed from: b */
    public static void m158638b(C26985l[] c26985lArr, int i11, int i12) {
        if (c26985lArr != null) {
            for (int i13 = 0; i13 < c26985lArr.length; i13++) {
                C26985l c26985l = c26985lArr[i13];
                if (c26985l != null) {
                    c26985lArr[i13] = new C26985l(c26985l.m108620c() + i11, c26985l.m108621d() + i12);
                }
            }
        }
    }

    @Override // com.google.zxing.InterfaceC26983j
    public void reset() {
        this.f141662a.reset();
    }

    public C38845a(InterfaceC26983j interfaceC26983j) {
        this.f141662a = interfaceC26983j;
    }

    @Override // com.google.zxing.InterfaceC26983j
    /* renamed from: a */
    public C26984k mo108596a(C26953b c26953b, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int iM108405e = c26953b.m108405e() / 2;
        int iM108404d = c26953b.m108404d() / 2;
        try {
            try {
                try {
                    try {
                        return this.f141662a.mo108596a(c26953b.m108401a(0, 0, iM108405e, iM108404d), map);
                    } catch (NotFoundException unused) {
                        int i11 = iM108405e / 2;
                        int i12 = iM108404d / 2;
                        C26984k c26984kMo108596a = this.f141662a.mo108596a(c26953b.m108401a(i11, i12, iM108405e, iM108404d), map);
                        m158638b(c26984kMo108596a.m108612f(), i11, i12);
                        return c26984kMo108596a;
                    }
                } catch (NotFoundException unused2) {
                    C26984k c26984kMo108596a2 = this.f141662a.mo108596a(c26953b.m108401a(iM108405e, iM108404d, iM108405e, iM108404d), map);
                    m158638b(c26984kMo108596a2.m108612f(), iM108405e, iM108404d);
                    return c26984kMo108596a2;
                }
            } catch (NotFoundException unused3) {
                C26984k c26984kMo108596a3 = this.f141662a.mo108596a(c26953b.m108401a(0, iM108404d, iM108405e, iM108404d), map);
                m158638b(c26984kMo108596a3.m108612f(), 0, iM108404d);
                return c26984kMo108596a3;
            }
        } catch (NotFoundException unused4) {
            C26984k c26984kMo108596a4 = this.f141662a.mo108596a(c26953b.m108401a(iM108405e, 0, iM108405e, iM108404d), map);
            m158638b(c26984kMo108596a4.m108612f(), iM108405e, 0);
            return c26984kMo108596a4;
        }
    }
}
