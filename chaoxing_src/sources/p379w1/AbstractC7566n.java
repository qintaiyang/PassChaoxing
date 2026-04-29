package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7566n extends AbstractC7494e {

    /* renamed from: t */
    public volatile byte[] f23412t;

    /* renamed from: u */
    public volatile byte[] f23413u;

    /* renamed from: v */
    public volatile char[] f23414v;

    /* renamed from: w */
    public volatile char[] f23415w;

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, Object obj) {
        try {
            Boolean bool = (Boolean) mo24935a(obj);
            if (bool != null) {
                mo25027s(jSONWriter, bool.booleanValue());
                return true;
            }
            if (((this.f23246d | jSONWriter.m6990f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullBooleanAsFalse.mask)) == 0) {
                return false;
            }
            m25005B(jSONWriter);
            jSONWriter.m7035t1();
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: h */
    public InterfaceC7577o2 mo25019h(JSONWriter jSONWriter, Class cls) {
        return C7490d4.f23237b;
    }

    public AbstractC7566n(String str, int i9, long j9, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i9, j9, str2, str3, type, cls, field, method);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        Boolean bool = (Boolean) mo24935a(obj);
        if (bool == null) {
            jSONWriter.mo6995g2();
        } else {
            jSONWriter.mo7029r1(bool.booleanValue());
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: s */
    public void mo25027s(JSONWriter jSONWriter, boolean z9) {
        String str;
        if ((jSONWriter.m6990f0() & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            m25005B(jSONWriter);
            if (z9) {
                str = C7227a.f22670j;
            } else {
                str = C7227a.f22671k;
            }
            jSONWriter.mo7023p2(str);
            return;
        }
        if (jSONWriter.mo6937A0()) {
            if (z9) {
                if (this.f23412t == null) {
                    byte[] bArr = this.f23253k;
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + 4);
                    byte[] bArr2 = this.f23253k;
                    bArrCopyOf[bArr2.length] = 116;
                    bArrCopyOf[bArr2.length + 1] = 114;
                    bArrCopyOf[bArr2.length + 2] = 117;
                    bArrCopyOf[bArr2.length + 3] = 101;
                    this.f23412t = bArrCopyOf;
                }
                jSONWriter.mo6982b2(this.f23412t);
                return;
            }
            if (this.f23413u == null) {
                byte[] bArr3 = this.f23253k;
                byte[] bArrCopyOf2 = Arrays.copyOf(bArr3, bArr3.length + 5);
                byte[] bArr4 = this.f23253k;
                bArrCopyOf2[bArr4.length] = 102;
                bArrCopyOf2[bArr4.length + 1] = 97;
                bArrCopyOf2[bArr4.length + 2] = 108;
                bArrCopyOf2[bArr4.length + 3] = 115;
                bArrCopyOf2[bArr4.length + 4] = 101;
                this.f23413u = bArrCopyOf2;
            }
            jSONWriter.mo6982b2(this.f23413u);
            return;
        }
        if (jSONWriter.mo7053z0()) {
            if (z9) {
                if (this.f23414v == null) {
                    char[] cArr = this.f23254l;
                    char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length + 4);
                    char[] cArr2 = this.f23254l;
                    cArrCopyOf[cArr2.length] = 't';
                    cArrCopyOf[cArr2.length + 1] = 'r';
                    cArrCopyOf[cArr2.length + 2] = 'u';
                    cArrCopyOf[cArr2.length + 3] = 'e';
                    this.f23414v = cArrCopyOf;
                }
                jSONWriter.mo6989e2(this.f23414v);
                return;
            }
            if (this.f23415w == null) {
                char[] cArr3 = this.f23254l;
                char[] cArrCopyOf2 = Arrays.copyOf(cArr3, cArr3.length + 5);
                char[] cArr4 = this.f23254l;
                cArrCopyOf2[cArr4.length] = 'f';
                cArrCopyOf2[cArr4.length + 1] = 'a';
                cArrCopyOf2[cArr4.length + 2] = 'l';
                cArrCopyOf2[cArr4.length + 3] = 's';
                cArrCopyOf2[cArr4.length + 4] = 'e';
                this.f23415w = cArrCopyOf2;
            }
            jSONWriter.mo6989e2(this.f23415w);
            return;
        }
        m25005B(jSONWriter);
        jSONWriter.mo7029r1(z9);
    }
}
