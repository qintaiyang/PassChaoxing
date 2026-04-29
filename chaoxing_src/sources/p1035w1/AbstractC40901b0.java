package p1035w1;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.InterfaceC4233u2;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40901b0 extends AbstractC40927e {

    /* renamed from: t */
    public final byte[][] f148825t;

    /* renamed from: u */
    public final char[][] f148826u;

    /* renamed from: v */
    public final byte[][] f148827v;

    /* renamed from: w */
    public final char[][] f148828w;

    /* renamed from: x */
    public final Class f148829x;

    /* renamed from: y */
    public final Enum[] f148830y;

    /* renamed from: z */
    public final long[] f148831z;

    public AbstractC40901b0(String str, int i11, long j11, String str2, String str3, Class<? extends Enum> cls, Field field, Method method) {
        super(str, i11, j11, str2, str3, cls, cls, field, method);
        this.f148829x = cls;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.f148830y = enumArr;
        this.f148831z = new long[enumArr.length];
        int i12 = 0;
        while (true) {
            Enum[] enumArr2 = this.f148830y;
            if (i12 >= enumArr2.length) {
                this.f148825t = new byte[enumArr2.length][];
                this.f148826u = new char[enumArr2.length][];
                this.f148827v = new byte[enumArr2.length][];
                this.f148828w = new char[enumArr2.length][];
                return;
            }
            this.f148831z[i12] = C4279x.m11246a(enumArr2[i12].name());
            i12++;
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: A */
    public final void mo165995A(JSONWriter jSONWriter, Enum r13) {
        int iMo10625b;
        if (r13 == null) {
            return;
        }
        long jM10272f0 = this.f148903d | jSONWriter.m10272f0();
        long j11 = JSONWriter.Feature.WriteEnumUsingToString.mask;
        boolean z11 = ((JSONWriter.Feature.WriteEnumsUsingName.mask | j11) & jM10272f0) == 0;
        boolean z12 = (jM10272f0 & j11) != 0;
        int iOrdinal = r13.ordinal();
        InterfaceC4233u2 interfaceC4233u2Mo10296n0 = jSONWriter.mo10296n0();
        if (interfaceC4233u2Mo10296n0 != null && z11 && !z12 && (iMo10625b = interfaceC4233u2Mo10296n0.mo10625b(this.f148831z[iOrdinal])) >= 0) {
            m166061B(jSONWriter);
            jSONWriter.mo10284i2(InterfaceC3877j.a.f7866x0);
            jSONWriter.mo10244O1(-iMo10625b);
        } else if (z12) {
            m166061B(jSONWriter);
            jSONWriter.mo10305p2(r13.toString());
        } else if (z11) {
            m166061B(jSONWriter);
            jSONWriter.mo10244O1(iOrdinal);
        } else {
            m166061B(jSONWriter);
            jSONWriter.mo10305p2(r13.name());
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: z */
    public final void mo165996z(JSONWriter jSONWriter, Enum r11) {
        long jM10272f0 = this.f148903d | jSONWriter.m10272f0();
        long j11 = JSONWriter.Feature.WriteEnumUsingToString.mask;
        if ((jM10272f0 & j11) != 0) {
            m166061B(jSONWriter);
            jSONWriter.mo10305p2(r11.toString());
            return;
        }
        boolean z11 = (jM10272f0 & (j11 | JSONWriter.Feature.WriteEnumsUsingName.mask)) == 0;
        boolean zMo10219A0 = jSONWriter.mo10219A0();
        boolean zMo10335z0 = zMo10219A0 ? false : jSONWriter.mo10335z0();
        int iOrdinal = r11.ordinal();
        if (z11) {
            if (zMo10219A0) {
                byte[] bArrCopyOf = this.f148827v[iOrdinal];
                if (bArrCopyOf == null) {
                    int iM11266l = C4281z.m11266l(iOrdinal);
                    byte[] bArr = this.f148910k;
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length + iM11266l);
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf2, bArrCopyOf2.length);
                    C4281z.m11260f(iOrdinal, bArrCopyOf.length, bArrCopyOf);
                    this.f148827v[iOrdinal] = bArrCopyOf;
                }
                jSONWriter.mo10264b2(bArrCopyOf);
                return;
            }
            if (!zMo10335z0) {
                m166061B(jSONWriter);
                jSONWriter.mo10244O1(iOrdinal);
                return;
            }
            char[] cArrCopyOf = this.f148828w[iOrdinal];
            if (cArrCopyOf == null) {
                int iM11266l2 = C4281z.m11266l(iOrdinal);
                char[] cArr = this.f148911l;
                char[] cArrCopyOf2 = Arrays.copyOf(cArr, cArr.length + iM11266l2);
                cArrCopyOf = Arrays.copyOf(cArrCopyOf2, cArrCopyOf2.length);
                C4281z.m11261g(iOrdinal, cArrCopyOf.length, cArrCopyOf);
                this.f148828w[iOrdinal] = cArrCopyOf;
            }
            jSONWriter.mo10271e2(cArrCopyOf);
            return;
        }
        if (zMo10219A0) {
            byte[] bArr2 = this.f148825t[iOrdinal];
            if (bArr2 == null) {
                String strName = this.f148830y[iOrdinal].name();
                byte[] bArr3 = this.f148910k;
                byte[] bArrCopyOf3 = Arrays.copyOf(bArr3, bArr3.length + strName.length() + 2);
                bArrCopyOf3[this.f148910k.length] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                strName.getBytes(0, strName.length(), bArrCopyOf3, this.f148910k.length + 1);
                bArrCopyOf3[bArrCopyOf3.length - 1] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                this.f148825t[iOrdinal] = bArrCopyOf3;
                bArr2 = bArrCopyOf3;
            }
            jSONWriter.mo10264b2(bArr2);
            return;
        }
        if (!zMo10335z0) {
            if (jSONWriter.mo10326w0()) {
                mo165995A(jSONWriter, r11);
                return;
            } else {
                m166061B(jSONWriter);
                jSONWriter.mo10305p2(r11.name());
                return;
            }
        }
        char[] cArr2 = this.f148826u[iOrdinal];
        if (cArr2 == null) {
            String strName2 = this.f148830y[iOrdinal].name();
            char[] cArr3 = this.f148911l;
            char[] cArrCopyOf3 = Arrays.copyOf(cArr3, cArr3.length + strName2.length() + 2);
            cArrCopyOf3[this.f148911l.length] = C36700v0.f136558b;
            strName2.getChars(0, strName2.length(), cArrCopyOf3, this.f148911l.length + 1);
            cArrCopyOf3[cArrCopyOf3.length - 1] = C36700v0.f136558b;
            this.f148826u[iOrdinal] = cArrCopyOf3;
            cArr2 = cArrCopyOf3;
        }
        jSONWriter.mo10271e2(cArr2);
    }
}
