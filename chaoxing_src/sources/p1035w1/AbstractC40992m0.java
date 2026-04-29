package p1035w1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4281z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40992m0<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public volatile byte[][] f149051t;

    /* renamed from: u */
    public volatile char[][] f149052u;

    /* renamed from: v */
    public final boolean f149053v;

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            Integer num = (Integer) mo165991a(t11);
            if (num != null) {
                mo166065H(jSONWriter, num.intValue());
                return true;
            }
            if (((this.f148903d | jSONWriter.m10272f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullNumberAsZero.mask)) == 0) {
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

    @Override // p1035w1.AbstractC40927e
    /* renamed from: H */
    public void mo166065H(JSONWriter jSONWriter, int i11) {
        if (this.f149053v) {
            m166061B(jSONWriter);
            jSONWriter.mo10305p2(Integer.toString(i11));
            return;
        }
        boolean z11 = (jSONWriter.m10272f0() & (JSONWriter.Feature.WriteNonStringValueAsString.mask | JSONWriter.Feature.UseSingleQuotes.mask)) != 0;
        char[] cArrCopyOf = null;
        byte[] bArrCopyOf = null;
        if (!jSONWriter.mo10219A0() || z11) {
            if (jSONWriter.mo10335z0() && !z11 && i11 >= -1 && i11 < 1039) {
                if (this.f149052u == null) {
                    this.f149052u = new char[1040][];
                } else {
                    cArrCopyOf = this.f149052u[i11 + 1];
                }
                if (cArrCopyOf == null) {
                    int iM11266l = i11 < 0 ? C4281z.m11266l(-i11) + 1 : C4281z.m11266l(i11);
                    char[] cArr = this.f148911l;
                    char[] cArrCopyOf2 = Arrays.copyOf(cArr, cArr.length + iM11266l);
                    cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                    C4281z.m11261g(i11, cArrCopyOf.length, cArrCopyOf);
                    this.f149052u[i11 + 1] = cArrCopyOf;
                }
                jSONWriter.mo10271e2(cArrCopyOf);
                return;
            }
        } else if (i11 >= -1 && i11 < 1039) {
            if (this.f149051t == null) {
                this.f149051t = new byte[1040][];
            } else {
                bArrCopyOf = this.f149051t[i11 + 1];
            }
            if (bArrCopyOf == null) {
                int iM11266l2 = i11 < 0 ? C4281z.m11266l(-i11) + 1 : C4281z.m11266l(i11);
                byte[] bArr = this.f148910k;
                byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length + iM11266l2);
                bArrCopyOf = Arrays.copyOf(bArrCopyOf2, bArrCopyOf2.length);
                C4281z.m11260f(i11, bArrCopyOf.length, bArrCopyOf);
                this.f149051t[i11 + 1] = bArrCopyOf;
            }
            jSONWriter.mo10264b2(bArrCopyOf);
            return;
        }
        m166061B(jSONWriter);
        jSONWriter.mo10244O1(i11);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: h */
    public InterfaceC41010o2 mo166075h(JSONWriter jSONWriter, Class cls) {
        return cls == this.f148902c ? C41052t4.f149177b : jSONWriter.m10290l0(cls);
    }

    public AbstractC40992m0(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z11;
        super(str, i11, j11, str2, str3, type, cls, field, method);
        if ((j11 & JSONWriter.Feature.WriteNonStringValueAsString.mask) == 0 && !TypedValues.Custom.S_STRING.equals(str2)) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f149053v = z11;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        Integer num = (Integer) mo165991a(t11);
        if (num == null) {
            jSONWriter.m10280h2();
        } else {
            jSONWriter.mo10244O1(num.intValue());
        }
    }
}
