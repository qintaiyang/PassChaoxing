package p379w1;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.InterfaceC3707u2;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import com.alibaba.fastjson2.util.C3755z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7468b0 extends AbstractC7494e {

    /* renamed from: t */
    public final byte[][] f23168t;

    /* renamed from: u */
    public final char[][] f23169u;

    /* renamed from: v */
    public final byte[][] f23170v;

    /* renamed from: w */
    public final char[][] f23171w;

    /* renamed from: x */
    public final Class f23172x;

    /* renamed from: y */
    public final Enum[] f23173y;

    /* renamed from: z */
    public final long[] f23174z;

    public AbstractC7468b0(String str, int i9, long j9, String str2, String str3, Class<? extends Enum> cls, Field field, Method method) {
        super(str, i9, j9, str2, str3, cls, cls, field, method);
        this.f23172x = cls;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.f23173y = enumArr;
        this.f23174z = new long[enumArr.length];
        int i10 = 0;
        while (true) {
            Enum[] enumArr2 = this.f23173y;
            if (i10 >= enumArr2.length) {
                this.f23168t = new byte[enumArr2.length][];
                this.f23169u = new char[enumArr2.length][];
                this.f23170v = new byte[enumArr2.length][];
                this.f23171w = new char[enumArr2.length][];
                return;
            }
            this.f23174z[i10] = C3753x.m7964a(enumArr2[i10].name());
            i10++;
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: A */
    public final void mo24939A(JSONWriter jSONWriter, Enum r13) {
        int iMo7343b;
        if (r13 == null) {
            return;
        }
        long jM6990f0 = this.f23246d | jSONWriter.m6990f0();
        long j9 = JSONWriter.Feature.WriteEnumUsingToString.mask;
        boolean z9 = ((JSONWriter.Feature.WriteEnumsUsingName.mask | j9) & jM6990f0) == 0;
        boolean z10 = (jM6990f0 & j9) != 0;
        int iOrdinal = r13.ordinal();
        InterfaceC3707u2 interfaceC3707u2Mo7014n0 = jSONWriter.mo7014n0();
        if (interfaceC3707u2Mo7014n0 != null && z9 && !z10 && (iMo7343b = interfaceC3707u2Mo7014n0.mo7343b(this.f23174z[iOrdinal])) >= 0) {
            m25005B(jSONWriter);
            jSONWriter.mo7002i2(InterfaceC3351j.a.f6139x0);
            jSONWriter.mo6962O1(-iMo7343b);
        } else if (z10) {
            m25005B(jSONWriter);
            jSONWriter.mo7023p2(r13.toString());
        } else if (z9) {
            m25005B(jSONWriter);
            jSONWriter.mo6962O1(iOrdinal);
        } else {
            m25005B(jSONWriter);
            jSONWriter.mo7023p2(r13.name());
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: z */
    public final void mo24940z(JSONWriter jSONWriter, Enum r11) {
        long jM6990f0 = this.f23246d | jSONWriter.m6990f0();
        long j9 = JSONWriter.Feature.WriteEnumUsingToString.mask;
        if ((jM6990f0 & j9) != 0) {
            m25005B(jSONWriter);
            jSONWriter.mo7023p2(r11.toString());
            return;
        }
        boolean z9 = (jM6990f0 & (j9 | JSONWriter.Feature.WriteEnumsUsingName.mask)) == 0;
        boolean zMo6937A0 = jSONWriter.mo6937A0();
        boolean zMo7053z0 = zMo6937A0 ? false : jSONWriter.mo7053z0();
        int iOrdinal = r11.ordinal();
        if (z9) {
            if (zMo6937A0) {
                byte[] bArrCopyOf = this.f23170v[iOrdinal];
                if (bArrCopyOf == null) {
                    int iM7984l = C3755z.m7984l(iOrdinal);
                    byte[] bArr = this.f23253k;
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length + iM7984l);
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf2, bArrCopyOf2.length);
                    C3755z.m7978f(iOrdinal, bArrCopyOf.length, bArrCopyOf);
                    this.f23170v[iOrdinal] = bArrCopyOf;
                }
                jSONWriter.mo6982b2(bArrCopyOf);
                return;
            }
            if (!zMo7053z0) {
                m25005B(jSONWriter);
                jSONWriter.mo6962O1(iOrdinal);
                return;
            }
            char[] cArrCopyOf = this.f23171w[iOrdinal];
            if (cArrCopyOf == null) {
                int iM7984l2 = C3755z.m7984l(iOrdinal);
                char[] cArr = this.f23254l;
                char[] cArrCopyOf2 = Arrays.copyOf(cArr, cArr.length + iM7984l2);
                cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                C3755z.m7979g(iOrdinal, cArrCopyOf.length, cArrCopyOf);
                this.f23171w[iOrdinal] = cArrCopyOf;
            }
            jSONWriter.mo6989e2(cArrCopyOf);
            return;
        }
        if (zMo6937A0) {
            byte[] bArr2 = this.f23168t[iOrdinal];
            if (bArr2 == null) {
                String strName = this.f23173y[iOrdinal].name();
                byte[] bArr3 = this.f23253k;
                byte[] bArrCopyOf3 = Arrays.copyOf(bArr3, bArr3.length + strName.length() + 2);
                bArrCopyOf3[this.f23253k.length] = 34;
                strName.getBytes(0, strName.length(), bArrCopyOf3, this.f23253k.length + 1);
                bArrCopyOf3[bArrCopyOf3.length - 1] = 34;
                this.f23168t[iOrdinal] = bArrCopyOf3;
                bArr2 = bArrCopyOf3;
            }
            jSONWriter.mo6982b2(bArr2);
            return;
        }
        if (!zMo7053z0) {
            if (jSONWriter.mo7044w0()) {
                mo24939A(jSONWriter, r11);
                return;
            } else {
                m25005B(jSONWriter);
                jSONWriter.mo7023p2(r11.name());
                return;
            }
        }
        char[] cArr2 = this.f23169u[iOrdinal];
        if (cArr2 == null) {
            String strName2 = this.f23173y[iOrdinal].name();
            char[] cArr3 = this.f23254l;
            char[] cArrCopyOf3 = Arrays.copyOf(cArr3, cArr3.length + strName2.length() + 2);
            cArrCopyOf3[this.f23254l.length] = '\"';
            strName2.getChars(0, strName2.length(), cArrCopyOf3, this.f23254l.length + 1);
            cArrCopyOf3[cArrCopyOf3.length - 1] = '\"';
            this.f23169u[iOrdinal] = cArrCopyOf3;
            cArr2 = cArrCopyOf3;
        }
        jSONWriter.mo6989e2(cArr2);
    }
}
