package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40999n extends AbstractC40927e {

    /* renamed from: t */
    public volatile byte[] f149069t;

    /* renamed from: u */
    public volatile byte[] f149070u;

    /* renamed from: v */
    public volatile char[] f149071v;

    /* renamed from: w */
    public volatile char[] f149072w;

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, Object obj) {
        try {
            Boolean bool = (Boolean) mo165991a(obj);
            if (bool != null) {
                mo166083s(jSONWriter, bool.booleanValue());
                return true;
            }
            if (((this.f148903d | jSONWriter.m10272f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullBooleanAsFalse.mask)) == 0) {
                return false;
            }
            m166061B(jSONWriter);
            jSONWriter.m10317t1();
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: h */
    public InterfaceC41010o2 mo166075h(JSONWriter jSONWriter, Class cls) {
        return C40923d4.f148894b;
    }

    public AbstractC40999n(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i11, j11, str2, str3, type, cls, field, method);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        Boolean bool = (Boolean) mo165991a(obj);
        if (bool == null) {
            jSONWriter.mo10277g2();
        } else {
            jSONWriter.mo10311r1(bool.booleanValue());
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: s */
    public void mo166083s(JSONWriter jSONWriter, boolean z11) {
        String str;
        if ((jSONWriter.m10272f0() & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            m166061B(jSONWriter);
            if (z11) {
                str = C40111a.f146200j;
            } else {
                str = "false";
            }
            jSONWriter.mo10305p2(str);
            return;
        }
        if (jSONWriter.mo10219A0()) {
            if (z11) {
                if (this.f149069t == null) {
                    byte[] bArr = this.f148910k;
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + 4);
                    byte[] bArr2 = this.f148910k;
                    bArrCopyOf[bArr2.length] = 116;
                    bArrCopyOf[bArr2.length + 1] = 114;
                    bArrCopyOf[bArr2.length + 2] = 117;
                    bArrCopyOf[bArr2.length + 3] = 101;
                    this.f149069t = bArrCopyOf;
                }
                jSONWriter.mo10264b2(this.f149069t);
                return;
            }
            if (this.f149070u == null) {
                byte[] bArr3 = this.f148910k;
                byte[] bArrCopyOf2 = Arrays.copyOf(bArr3, bArr3.length + 5);
                byte[] bArr4 = this.f148910k;
                bArrCopyOf2[bArr4.length] = 102;
                bArrCopyOf2[bArr4.length + 1] = ASN1.TAG_ApplTemplate;
                bArrCopyOf2[bArr4.length + 2] = 108;
                bArrCopyOf2[bArr4.length + 3] = 115;
                bArrCopyOf2[bArr4.length + 4] = 101;
                this.f149070u = bArrCopyOf2;
            }
            jSONWriter.mo10264b2(this.f149070u);
            return;
        }
        if (jSONWriter.mo10335z0()) {
            if (z11) {
                if (this.f149071v == null) {
                    char[] cArr = this.f148911l;
                    char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length + 4);
                    char[] cArr2 = this.f148911l;
                    cArrCopyOf[cArr2.length] = 't';
                    cArrCopyOf[cArr2.length + 1] = 'r';
                    cArrCopyOf[cArr2.length + 2] = 'u';
                    cArrCopyOf[cArr2.length + 3] = 'e';
                    this.f149071v = cArrCopyOf;
                }
                jSONWriter.mo10271e2(this.f149071v);
                return;
            }
            if (this.f149072w == null) {
                char[] cArr3 = this.f148911l;
                char[] cArrCopyOf2 = Arrays.copyOf(cArr3, cArr3.length + 5);
                char[] cArr4 = this.f148911l;
                cArrCopyOf2[cArr4.length] = 'f';
                cArrCopyOf2[cArr4.length + 1] = 'a';
                cArrCopyOf2[cArr4.length + 2] = 'l';
                cArrCopyOf2[cArr4.length + 3] = 's';
                cArrCopyOf2[cArr4.length + 4] = 'e';
                this.f149072w = cArrCopyOf2;
            }
            jSONWriter.mo10271e2(this.f149072w);
            return;
        }
        m166061B(jSONWriter);
        jSONWriter.mo10311r1(z11);
    }
}
