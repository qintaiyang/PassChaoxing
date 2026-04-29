package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3755z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7623u0<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public volatile byte[][] f23532t;

    /* renamed from: u */
    public volatile char[][] f23533u;

    /* renamed from: v */
    public final boolean f23534v;

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            Long l9 = (Long) mo24935a(t9);
            if (l9 != null) {
                mo25010I(jSONWriter, l9.longValue());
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

    public AbstractC7623u0(String str, int i9, long j9, String str2, String str3, Class cls, Field field, Method method) {
        super(str, i9, j9, str2, str3, cls, cls, field, method);
        this.f23534v = (JSONWriter.Feature.BrowserCompatible.mask & j9) != 0;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: I */
    public void mo25010I(JSONWriter jSONWriter, long j9) {
        boolean z9;
        int iM7985m;
        int iM7985m2;
        if ((jSONWriter.m6990f0() & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        char[] cArrCopyOf = null;
        byte[] bArrCopyOf = null;
        if (jSONWriter.mo6937A0() && !z9) {
            if (j9 >= -1 && j9 < 1039) {
                if (this.f23532t == null) {
                    this.f23532t = new byte[1040][];
                } else {
                    bArrCopyOf = this.f23532t[((int) j9) + 1];
                }
                if (bArrCopyOf == null) {
                    if (j9 < 0) {
                        iM7985m2 = C3755z.m7985m(-j9) + 1;
                    } else {
                        iM7985m2 = C3755z.m7985m(j9);
                    }
                    byte[] bArr = this.f23253k;
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length + iM7985m2);
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf2, bArrCopyOf2.length);
                    C3755z.m7980h(j9, bArrCopyOf.length, bArrCopyOf);
                    this.f23532t[((int) j9) + 1] = bArrCopyOf;
                }
                jSONWriter.mo6982b2(bArrCopyOf);
                return;
            }
        } else if (jSONWriter.mo7053z0() && !z9 && j9 >= -1 && j9 < 1039) {
            if (this.f23533u == null) {
                this.f23533u = new char[1040][];
            } else {
                cArrCopyOf = this.f23533u[((int) j9) + 1];
            }
            if (cArrCopyOf == null) {
                if (j9 < 0) {
                    iM7985m = C3755z.m7985m(-j9) + 1;
                } else {
                    iM7985m = C3755z.m7985m(j9);
                }
                char[] cArr = this.f23254l;
                char[] cArrCopyOf2 = Arrays.copyOf(cArr, cArr.length + iM7985m);
                cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                C3755z.m7981i(j9, cArrCopyOf.length, cArrCopyOf);
                this.f23533u[((int) j9) + 1] = cArrCopyOf;
            }
            jSONWriter.mo6989e2(cArrCopyOf);
            return;
        }
        m25005B(jSONWriter);
        if (this.f23534v && !jSONWriter.mo7044w0() && (j9 > 9007199254740991L || j9 < -9007199254740991L)) {
            jSONWriter.mo7023p2(Long.toString(j9));
        } else {
            jSONWriter.mo6964Q1(j9);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        Long l9 = (Long) mo24935a(t9);
        if (l9 == null) {
            jSONWriter.mo6995g2();
        } else {
            jSONWriter.mo6964Q1(l9.longValue());
        }
    }
}
