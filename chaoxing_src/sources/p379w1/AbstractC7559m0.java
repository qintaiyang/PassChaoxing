package p379w1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3755z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7559m0<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public volatile byte[][] f23394t;

    /* renamed from: u */
    public volatile char[][] f23395u;

    /* renamed from: v */
    public final boolean f23396v;

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            Integer num = (Integer) mo24935a(t9);
            if (num != null) {
                mo25009H(jSONWriter, num.intValue());
                return true;
            }
            if (((this.f23246d | jSONWriter.m6990f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullNumberAsZero.mask)) == 0) {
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

    @Override // p379w1.AbstractC7494e
    /* renamed from: H */
    public void mo25009H(JSONWriter jSONWriter, int i9) {
        if (this.f23396v) {
            m25005B(jSONWriter);
            jSONWriter.mo7023p2(Integer.toString(i9));
            return;
        }
        boolean z9 = (jSONWriter.m6990f0() & (JSONWriter.Feature.WriteNonStringValueAsString.mask | JSONWriter.Feature.UseSingleQuotes.mask)) != 0;
        char[] cArrCopyOf = null;
        byte[] bArrCopyOf = null;
        if (!jSONWriter.mo6937A0() || z9) {
            if (jSONWriter.mo7053z0() && !z9 && i9 >= -1 && i9 < 1039) {
                if (this.f23395u == null) {
                    this.f23395u = new char[1040][];
                } else {
                    cArrCopyOf = this.f23395u[i9 + 1];
                }
                if (cArrCopyOf == null) {
                    int iM7984l = i9 < 0 ? C3755z.m7984l(-i9) + 1 : C3755z.m7984l(i9);
                    char[] cArr = this.f23254l;
                    char[] cArrCopyOf2 = Arrays.copyOf(cArr, cArr.length + iM7984l);
                    cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                    C3755z.m7979g(i9, cArrCopyOf.length, cArrCopyOf);
                    this.f23395u[i9 + 1] = cArrCopyOf;
                }
                jSONWriter.mo6989e2(cArrCopyOf);
                return;
            }
        } else if (i9 >= -1 && i9 < 1039) {
            if (this.f23394t == null) {
                this.f23394t = new byte[1040][];
            } else {
                bArrCopyOf = this.f23394t[i9 + 1];
            }
            if (bArrCopyOf == null) {
                int iM7984l2 = i9 < 0 ? C3755z.m7984l(-i9) + 1 : C3755z.m7984l(i9);
                byte[] bArr = this.f23253k;
                byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length + iM7984l2);
                bArrCopyOf = Arrays.copyOf(bArrCopyOf2, bArrCopyOf2.length);
                C3755z.m7978f(i9, bArrCopyOf.length, bArrCopyOf);
                this.f23394t[i9 + 1] = bArrCopyOf;
            }
            jSONWriter.mo6982b2(bArrCopyOf);
            return;
        }
        m25005B(jSONWriter);
        jSONWriter.mo6962O1(i9);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: h */
    public InterfaceC7577o2 mo25019h(JSONWriter jSONWriter, Class cls) {
        return cls == this.f23245c ? C7619t4.f23520b : jSONWriter.m7008l0(cls);
    }

    public AbstractC7559m0(String str, int i9, long j9, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z9;
        super(str, i9, j9, str2, str3, type, cls, field, method);
        if ((j9 & JSONWriter.Feature.WriteNonStringValueAsString.mask) == 0 && !TypedValues.Custom.S_STRING.equals(str2)) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.f23396v = z9;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        Integer num = (Integer) mo24935a(t9);
        if (num == null) {
            jSONWriter.m6998h2();
        } else {
            jSONWriter.mo6962O1(num.intValue());
        }
    }
}
