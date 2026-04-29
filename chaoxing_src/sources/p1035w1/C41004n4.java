package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.Enum;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.n4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41004n4<E extends Enum<E>> extends C40939f3.a {

    /* renamed from: b */
    public final Member f149085b;

    /* renamed from: c */
    public final Class f149086c;

    /* renamed from: d */
    public final Class f149087d;

    /* renamed from: e */
    public final long f149088e;

    /* renamed from: f */
    public byte[] f149089f;

    /* renamed from: g */
    public long f149090g;

    /* renamed from: h */
    public final Enum[] f149091h;

    /* renamed from: i */
    public final String[] f149092i;

    /* renamed from: j */
    public final long[] f149093j;

    /* renamed from: k */
    public byte[][] f149094k;

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        Enum r32 = (Enum) obj;
        Member member = this.f149085b;
        if (member == null) {
            jSONWriter.mo10305p2(jSONWriter.m10313s0(JSONWriter.Feature.WriteEnumUsingToString) ? r32.toString() : r32.name());
            return;
        }
        try {
            jSONWriter.mo10291l1(member instanceof Field ? ((Field) member).get(obj) : ((Method) member).invoke(obj, null));
        } catch (Exception e11) {
            throw new JSONException("getEnumValue error", e11);
        }
    }

    public C41004n4(Class cls, Class cls2, Member member, long j11) {
        this.f149086c = cls;
        this.f149087d = cls2;
        this.f149088e = j11;
        this.f149085b = member;
        Enum[] enumArr = (Enum[]) cls2.getEnumConstants();
        this.f149091h = enumArr;
        this.f149092i = new String[enumArr.length];
        this.f149093j = new long[enumArr.length];
        int i11 = 0;
        while (true) {
            Enum[] enumArr2 = this.f149091h;
            if (i11 < enumArr2.length) {
                String strName = enumArr2[i11].name();
                this.f149092i[i11] = strName;
                this.f149093j[i11] = C4279x.m11246a(strName);
                i11++;
            } else {
                return;
            }
        }
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (jSONWriter.m10236I0(obj, type, j11)) {
            if (this.f149089f == null) {
                String strM11196l = C4271s0.m11196l(this.f149087d);
                this.f149089f = C3873i.m10550H(strM11196l);
                this.f149090g = C4279x.m11246a(strM11196l);
            }
            jSONWriter.mo10328w2(this.f149089f, this.f149090g);
        }
        Enum r22 = (Enum) obj;
        if (jSONWriter.m10313s0(JSONWriter.Feature.WriteEnumUsingToString)) {
            jSONWriter.mo10305p2(r22.toString());
            return;
        }
        if (this.f149094k == null) {
            this.f149094k = new byte[this.f149092i.length][];
        }
        int iOrdinal = r22.ordinal();
        byte[] bArrM10550H = this.f149094k[iOrdinal];
        if (bArrM10550H == null) {
            bArrM10550H = C3873i.m10550H(this.f149092i[iOrdinal]);
            this.f149094k[iOrdinal] = bArrM10550H;
        }
        jSONWriter.mo10292l2(bArrM10550H);
    }
}
