package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.Enum;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.n4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7571n4<E extends Enum<E>> extends C7506f3.a {

    /* renamed from: b */
    public final Member f23428b;

    /* renamed from: c */
    public final Class f23429c;

    /* renamed from: d */
    public final Class f23430d;

    /* renamed from: e */
    public final long f23431e;

    /* renamed from: f */
    public byte[] f23432f;

    /* renamed from: g */
    public long f23433g;

    /* renamed from: h */
    public final Enum[] f23434h;

    /* renamed from: i */
    public final String[] f23435i;

    /* renamed from: j */
    public final long[] f23436j;

    /* renamed from: k */
    public byte[][] f23437k;

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        Enum r32 = (Enum) obj;
        Member member = this.f23428b;
        if (member == null) {
            jSONWriter.mo7023p2(jSONWriter.m7031s0(JSONWriter.Feature.WriteEnumUsingToString) ? r32.toString() : r32.name());
            return;
        }
        try {
            jSONWriter.mo7009l1(member instanceof Field ? ((Field) member).get(obj) : ((Method) member).invoke(obj, null));
        } catch (Exception e10) {
            throw new JSONException("getEnumValue error", e10);
        }
    }

    public C7571n4(Class cls, Class cls2, Member member, long j9) {
        this.f23429c = cls;
        this.f23430d = cls2;
        this.f23431e = j9;
        this.f23428b = member;
        Enum[] enumArr = (Enum[]) cls2.getEnumConstants();
        this.f23434h = enumArr;
        this.f23435i = new String[enumArr.length];
        this.f23436j = new long[enumArr.length];
        int i9 = 0;
        while (true) {
            Enum[] enumArr2 = this.f23434h;
            if (i9 < enumArr2.length) {
                String strName = enumArr2[i9].name();
                this.f23435i[i9] = strName;
                this.f23436j[i9] = C3753x.m7964a(strName);
                i9++;
            } else {
                return;
            }
        }
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (jSONWriter.m6954I0(obj, type, j9)) {
            if (this.f23432f == null) {
                String strM7914l = C3745s0.m7914l(this.f23430d);
                this.f23432f = C3347i.m7268H(strM7914l);
                this.f23433g = C3753x.m7964a(strM7914l);
            }
            jSONWriter.mo7046w2(this.f23432f, this.f23433g);
        }
        Enum r22 = (Enum) obj;
        if (jSONWriter.m7031s0(JSONWriter.Feature.WriteEnumUsingToString)) {
            jSONWriter.mo7023p2(r22.toString());
            return;
        }
        if (this.f23437k == null) {
            this.f23437k = new byte[this.f23435i.length][];
        }
        int iOrdinal = r22.ordinal();
        byte[] bArrM7268H = this.f23437k[iOrdinal];
        if (bArrM7268H == null) {
            bArrM7268H = C3347i.m7268H(this.f23435i[iOrdinal]);
            this.f23437k[iOrdinal] = bArrM7268H;
        }
        jSONWriter.mo7010l2(bArrM7268H);
    }
}
