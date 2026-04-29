package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4281z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41056u0<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public volatile byte[][] f149189t;

    /* renamed from: u */
    public volatile char[][] f149190u;

    /* renamed from: v */
    public final boolean f149191v;

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            Long l11 = (Long) mo165991a(t11);
            if (l11 != null) {
                mo166066I(jSONWriter, l11.longValue());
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

    public AbstractC41056u0(String str, int i11, long j11, String str2, String str3, Class cls, Field field, Method method) {
        super(str, i11, j11, str2, str3, cls, cls, field, method);
        this.f149191v = (JSONWriter.Feature.BrowserCompatible.mask & j11) != 0;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: I */
    public void mo166066I(JSONWriter jSONWriter, long j11) {
        boolean z11;
        int iM11267m;
        int iM11267m2;
        if ((jSONWriter.m10272f0() & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        char[] cArrCopyOf = null;
        byte[] bArrCopyOf = null;
        if (jSONWriter.mo10219A0() && !z11) {
            if (j11 >= -1 && j11 < 1039) {
                if (this.f149189t == null) {
                    this.f149189t = new byte[1040][];
                } else {
                    bArrCopyOf = this.f149189t[((int) j11) + 1];
                }
                if (bArrCopyOf == null) {
                    if (j11 < 0) {
                        iM11267m2 = C4281z.m11267m(-j11) + 1;
                    } else {
                        iM11267m2 = C4281z.m11267m(j11);
                    }
                    byte[] bArr = this.f148910k;
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length + iM11267m2);
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf2, bArrCopyOf2.length);
                    C4281z.m11262h(j11, bArrCopyOf.length, bArrCopyOf);
                    this.f149189t[((int) j11) + 1] = bArrCopyOf;
                }
                jSONWriter.mo10264b2(bArrCopyOf);
                return;
            }
        } else if (jSONWriter.mo10335z0() && !z11 && j11 >= -1 && j11 < 1039) {
            if (this.f149190u == null) {
                this.f149190u = new char[1040][];
            } else {
                cArrCopyOf = this.f149190u[((int) j11) + 1];
            }
            if (cArrCopyOf == null) {
                if (j11 < 0) {
                    iM11267m = C4281z.m11267m(-j11) + 1;
                } else {
                    iM11267m = C4281z.m11267m(j11);
                }
                char[] cArr = this.f148911l;
                char[] cArrCopyOf2 = Arrays.copyOf(cArr, cArr.length + iM11267m);
                cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                C4281z.m11263i(j11, cArrCopyOf.length, cArrCopyOf);
                this.f149190u[((int) j11) + 1] = cArrCopyOf;
            }
            jSONWriter.mo10271e2(cArrCopyOf);
            return;
        }
        m166061B(jSONWriter);
        if (this.f149191v && !jSONWriter.mo10326w0() && (j11 > 9007199254740991L || j11 < -9007199254740991L)) {
            jSONWriter.mo10305p2(Long.toString(j11));
        } else {
            jSONWriter.mo10246Q1(j11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        Long l11 = (Long) mo165991a(t11);
        if (l11 == null) {
            jSONWriter.mo10277g2();
        } else {
            jSONWriter.mo10246Q1(l11.longValue());
        }
    }
}
