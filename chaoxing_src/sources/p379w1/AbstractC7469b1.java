package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3755z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7469b1<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public final byte[][] f23175t;

    /* renamed from: u */
    public final char[][] f23176u;

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            Byte b2 = (Byte) mo24935a(t9);
            if (b2 != null) {
                m24941R(jSONWriter, b2.byteValue());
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

    public AbstractC7469b1(String str, int i9, long j9, String str2, String str3, Class cls, Field field, Method method) {
        super(str, i9, j9, str2, str3, cls, cls, field, method);
        this.f23175t = new byte[256][];
        this.f23176u = new char[256][];
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        Byte b2 = (Byte) mo24935a(t9);
        if (b2 == null) {
            jSONWriter.m6998h2();
        } else {
            jSONWriter.mo6962O1(b2.byteValue());
        }
    }

    /* renamed from: R */
    public void m24941R(JSONWriter jSONWriter, byte b2) {
        int iM7984l;
        int iM7984l2;
        if ((jSONWriter.m6990f0() & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            m25005B(jSONWriter);
            jSONWriter.mo7023p2(Byte.toString(b2));
            return;
        }
        if (jSONWriter.mo6937A0()) {
            int i9 = b2 + 128;
            byte[] bArrCopyOf = this.f23175t[i9];
            if (bArrCopyOf == null) {
                if (b2 < 0) {
                    iM7984l2 = C3755z.m7984l(-b2) + 1;
                } else {
                    iM7984l2 = C3755z.m7984l(b2);
                }
                byte[] bArr = this.f23253k;
                byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length + iM7984l2);
                bArrCopyOf = Arrays.copyOf(bArrCopyOf2, bArrCopyOf2.length);
                C3755z.m7978f(b2, bArrCopyOf.length, bArrCopyOf);
                this.f23175t[i9] = bArrCopyOf;
            }
            jSONWriter.mo6982b2(bArrCopyOf);
            return;
        }
        if (jSONWriter.mo7053z0()) {
            int i10 = b2 + 128;
            char[] cArrCopyOf = this.f23176u[i10];
            if (cArrCopyOf == null) {
                if (b2 < 0) {
                    iM7984l = C3755z.m7984l(-b2) + 1;
                } else {
                    iM7984l = C3755z.m7984l(b2);
                }
                char[] cArr = this.f23254l;
                char[] cArrCopyOf2 = Arrays.copyOf(cArr, cArr.length + iM7984l);
                cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                C3755z.m7979g(b2, cArrCopyOf.length, cArrCopyOf);
                this.f23176u[i10] = cArrCopyOf;
            }
            jSONWriter.mo6989e2(cArrCopyOf);
            return;
        }
        m25005B(jSONWriter);
        jSONWriter.mo6962O1(b2);
    }
}
