package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4281z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40944g0<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public byte[][] f148946t;

    /* renamed from: u */
    public char[][] f148947u;

    /* renamed from: v */
    public volatile byte[][] f148948v;

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            Short sh2 = (Short) mo165991a(t11);
            if (sh2 != null) {
                m166111R(jSONWriter, sh2.shortValue());
                return true;
            }
            if (((this.f148903d | jSONWriter.m10272f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
                return false;
            }
            m166061B(jSONWriter);
            jSONWriter.m10280h2();
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    public AbstractC40944g0(String str, int i11, long j11, String str2, String str3, Class cls, Field field, Method method) {
        super(str, i11, j11, str2, str3, cls, cls, field, method);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: h */
    public InterfaceC41010o2 mo166075h(JSONWriter jSONWriter, Class cls) {
        return C41036r4.f149168b;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        Short sh2 = (Short) mo165991a(t11);
        if (sh2 == null) {
            jSONWriter.m10280h2();
        } else {
            jSONWriter.mo10244O1(sh2.shortValue());
        }
    }

    /* renamed from: R */
    public void m166111R(JSONWriter jSONWriter, short s11) {
        int iM11266l;
        int iM11266l2;
        if ((jSONWriter.m10272f0() & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            m166061B(jSONWriter);
            jSONWriter.mo10305p2(Short.toString(s11));
            return;
        }
        byte[] bArrCopyOf = null;
        byte[] bArrCopyOf2 = null;
        char[] cArrCopyOf = null;
        if (jSONWriter.mo10219A0()) {
            if (s11 >= -1 && s11 < 1039) {
                byte[][] bArr = this.f148946t;
                if (bArr == null) {
                    this.f148946t = new byte[1040][];
                } else {
                    bArrCopyOf2 = bArr[s11 + 1];
                }
                if (bArrCopyOf2 == null) {
                    if (s11 < 0) {
                        iM11266l2 = C4281z.m11266l(-s11) + 1;
                    } else {
                        iM11266l2 = C4281z.m11266l(s11);
                    }
                    byte[] bArr2 = this.f148910k;
                    byte[] bArrCopyOf3 = Arrays.copyOf(bArr2, bArr2.length + iM11266l2);
                    bArrCopyOf2 = Arrays.copyOf(bArrCopyOf3, bArrCopyOf3.length);
                    C4281z.m11260f(s11, bArrCopyOf2.length, bArrCopyOf2);
                    this.f148946t[s11 + 1] = bArrCopyOf2;
                }
                jSONWriter.mo10264b2(bArrCopyOf2);
                return;
            }
        } else if (jSONWriter.mo10335z0()) {
            if (s11 >= -1 && s11 < 1039) {
                char[][] cArr = this.f148947u;
                if (cArr == null) {
                    this.f148947u = new char[1040][];
                } else {
                    cArrCopyOf = cArr[s11 + 1];
                }
                if (cArrCopyOf == null) {
                    if (s11 < 0) {
                        iM11266l = C4281z.m11266l(-s11) + 1;
                    } else {
                        iM11266l = C4281z.m11266l(s11);
                    }
                    char[] cArr2 = this.f148911l;
                    char[] cArrCopyOf2 = Arrays.copyOf(cArr2, cArr2.length + iM11266l);
                    cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                    C4281z.m11261g(s11, cArrCopyOf.length, cArrCopyOf);
                    this.f148947u[s11 + 1] = cArrCopyOf;
                }
                jSONWriter.mo10271e2(cArrCopyOf);
                return;
            }
        } else if (jSONWriter.mo10326w0() && s11 >= -1 && s11 < 1039) {
            if (this.f148948v == null) {
                this.f148948v = new byte[1040][];
            } else {
                bArrCopyOf = this.f148948v[s11 + 1];
            }
            if (bArrCopyOf == null) {
                if (this.f148912m == null) {
                    this.f148912m = C3873i.m10550H(this.f148900a);
                }
                byte[] bArrM10583z = C3873i.m10583z(s11);
                byte[] bArr3 = this.f148912m;
                bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + bArrM10583z.length);
                System.arraycopy(bArrM10583z, 0, bArrCopyOf, this.f148912m.length, bArrM10583z.length);
                this.f148948v[s11 + 1] = bArrCopyOf;
            }
            jSONWriter.mo10292l2(bArrCopyOf);
            return;
        }
        m166061B(jSONWriter);
        jSONWriter.mo10244O1(s11);
    }
}
