package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3755z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7511g0<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public byte[][] f23289t;

    /* renamed from: u */
    public char[][] f23290u;

    /* renamed from: v */
    public volatile byte[][] f23291v;

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            Short sh = (Short) mo24935a(t9);
            if (sh != null) {
                m25055R(jSONWriter, sh.shortValue());
                return true;
            }
            if (((this.f23246d | jSONWriter.m6990f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
                return false;
            }
            m25005B(jSONWriter);
            jSONWriter.m6998h2();
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }

    public AbstractC7511g0(String str, int i9, long j9, String str2, String str3, Class cls, Field field, Method method) {
        super(str, i9, j9, str2, str3, cls, cls, field, method);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: h */
    public InterfaceC7577o2 mo25019h(JSONWriter jSONWriter, Class cls) {
        return C7603r4.f23511b;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        Short sh = (Short) mo24935a(t9);
        if (sh == null) {
            jSONWriter.m6998h2();
        } else {
            jSONWriter.mo6962O1(sh.shortValue());
        }
    }

    /* renamed from: R */
    public void m25055R(JSONWriter jSONWriter, short s9) {
        int iM7984l;
        int iM7984l2;
        if ((jSONWriter.m6990f0() & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            m25005B(jSONWriter);
            jSONWriter.mo7023p2(Short.toString(s9));
            return;
        }
        byte[] bArrCopyOf = null;
        byte[] bArrCopyOf2 = null;
        char[] cArrCopyOf = null;
        if (jSONWriter.mo6937A0()) {
            if (s9 >= -1 && s9 < 1039) {
                byte[][] bArr = this.f23289t;
                if (bArr == null) {
                    this.f23289t = new byte[1040][];
                } else {
                    bArrCopyOf2 = bArr[s9 + 1];
                }
                if (bArrCopyOf2 == null) {
                    if (s9 < 0) {
                        iM7984l2 = C3755z.m7984l(-s9) + 1;
                    } else {
                        iM7984l2 = C3755z.m7984l(s9);
                    }
                    byte[] bArr2 = this.f23253k;
                    byte[] bArrCopyOf3 = Arrays.copyOf(bArr2, bArr2.length + iM7984l2);
                    bArrCopyOf2 = Arrays.copyOf(bArrCopyOf3, bArrCopyOf3.length);
                    C3755z.m7978f(s9, bArrCopyOf2.length, bArrCopyOf2);
                    this.f23289t[s9 + 1] = bArrCopyOf2;
                }
                jSONWriter.mo6982b2(bArrCopyOf2);
                return;
            }
        } else if (jSONWriter.mo7053z0()) {
            if (s9 >= -1 && s9 < 1039) {
                char[][] cArr = this.f23290u;
                if (cArr == null) {
                    this.f23290u = new char[1040][];
                } else {
                    cArrCopyOf = cArr[s9 + 1];
                }
                if (cArrCopyOf == null) {
                    if (s9 < 0) {
                        iM7984l = C3755z.m7984l(-s9) + 1;
                    } else {
                        iM7984l = C3755z.m7984l(s9);
                    }
                    char[] cArr2 = this.f23254l;
                    char[] cArrCopyOf2 = Arrays.copyOf(cArr2, cArr2.length + iM7984l);
                    cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                    C3755z.m7979g(s9, cArrCopyOf.length, cArrCopyOf);
                    this.f23290u[s9 + 1] = cArrCopyOf;
                }
                jSONWriter.mo6989e2(cArrCopyOf);
                return;
            }
        } else if (jSONWriter.mo7044w0() && s9 >= -1 && s9 < 1039) {
            if (this.f23291v == null) {
                this.f23291v = new byte[1040][];
            } else {
                bArrCopyOf = this.f23291v[s9 + 1];
            }
            if (bArrCopyOf == null) {
                if (this.f23255m == null) {
                    this.f23255m = C3347i.m7268H(this.f23243a);
                }
                byte[] bArrM7301z = C3347i.m7301z(s9);
                byte[] bArr3 = this.f23255m;
                bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + bArrM7301z.length);
                System.arraycopy(bArrM7301z, 0, bArrCopyOf, this.f23255m.length, bArrM7301z.length);
                this.f23291v[s9 + 1] = bArrCopyOf;
            }
            jSONWriter.mo7010l2(bArrCopyOf);
            return;
        }
        m25005B(jSONWriter);
        jSONWriter.mo6962O1(s9);
    }
}
