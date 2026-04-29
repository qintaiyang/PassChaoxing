package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4281z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40902b1<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public final byte[][] f148832t;

    /* renamed from: u */
    public final char[][] f148833u;

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            Byte b11 = (Byte) mo165991a(t11);
            if (b11 != null) {
                m165997R(jSONWriter, b11.byteValue());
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

    public AbstractC40902b1(String str, int i11, long j11, String str2, String str3, Class cls, Field field, Method method) {
        super(str, i11, j11, str2, str3, cls, cls, field, method);
        this.f148832t = new byte[256][];
        this.f148833u = new char[256][];
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        Byte b11 = (Byte) mo165991a(t11);
        if (b11 == null) {
            jSONWriter.m10280h2();
        } else {
            jSONWriter.mo10244O1(b11.byteValue());
        }
    }

    /* renamed from: R */
    public void m165997R(JSONWriter jSONWriter, byte b11) {
        int iM11266l;
        int iM11266l2;
        if ((jSONWriter.m10272f0() & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            m166061B(jSONWriter);
            jSONWriter.mo10305p2(Byte.toString(b11));
            return;
        }
        if (jSONWriter.mo10219A0()) {
            int i11 = b11 + 128;
            byte[] bArrCopyOf = this.f148832t[i11];
            if (bArrCopyOf == null) {
                if (b11 < 0) {
                    iM11266l2 = C4281z.m11266l(-b11) + 1;
                } else {
                    iM11266l2 = C4281z.m11266l(b11);
                }
                byte[] bArr = this.f148910k;
                byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length + iM11266l2);
                bArrCopyOf = Arrays.copyOf(bArrCopyOf2, bArrCopyOf2.length);
                C4281z.m11260f(b11, bArrCopyOf.length, bArrCopyOf);
                this.f148832t[i11] = bArrCopyOf;
            }
            jSONWriter.mo10264b2(bArrCopyOf);
            return;
        }
        if (jSONWriter.mo10335z0()) {
            int i12 = b11 + 128;
            char[] cArrCopyOf = this.f148833u[i12];
            if (cArrCopyOf == null) {
                if (b11 < 0) {
                    iM11266l = C4281z.m11266l(-b11) + 1;
                } else {
                    iM11266l = C4281z.m11266l(b11);
                }
                char[] cArr = this.f148911l;
                char[] cArrCopyOf2 = Arrays.copyOf(cArr, cArr.length + iM11266l);
                cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                C4281z.m11261g(b11, cArrCopyOf.length, cArrCopyOf);
                this.f148833u[i12] = cArrCopyOf;
            }
            jSONWriter.mo10271e2(cArrCopyOf);
            return;
        }
        m166061B(jSONWriter);
        jSONWriter.mo10244O1(b11);
    }
}
