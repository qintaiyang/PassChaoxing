package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.k2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7545k2<T> extends C7585p2<T> {

    /* renamed from: A */
    public final AbstractC7494e f23349A;

    /* renamed from: B */
    public final AbstractC7494e f23350B;

    /* renamed from: C */
    public final AbstractC7494e f23351C;

    /* renamed from: D */
    public final AbstractC7494e f23352D;

    /* renamed from: y */
    public final AbstractC7494e f23353y;

    /* renamed from: z */
    public final AbstractC7494e f23354z;

    public C7545k2(Class cls, long j9, AbstractC7494e[] abstractC7494eArr) {
        super(cls, j9, abstractC7494eArr);
        this.f23353y = abstractC7494eArr[0];
        this.f23354z = abstractC7494eArr[1];
        this.f23349A = abstractC7494eArr[2];
        this.f23350B = abstractC7494eArr[3];
        this.f23351C = abstractC7494eArr[4];
        this.f23352D = abstractC7494eArr[5];
    }

    @Override // p379w1.C7585p2, p379w1.InterfaceC7577o2
    /* renamed from: N */
    public final AbstractC7494e mo6496N(long j9) {
        AbstractC7494e abstractC7494e = this.f23353y;
        if (j9 == abstractC7494e.f23252j) {
            return abstractC7494e;
        }
        AbstractC7494e abstractC7494e2 = this.f23354z;
        if (j9 == abstractC7494e2.f23252j) {
            return abstractC7494e2;
        }
        AbstractC7494e abstractC7494e3 = this.f23349A;
        if (j9 == abstractC7494e3.f23252j) {
            return abstractC7494e3;
        }
        AbstractC7494e abstractC7494e4 = this.f23350B;
        if (j9 == abstractC7494e4.f23252j) {
            return abstractC7494e4;
        }
        AbstractC7494e abstractC7494e5 = this.f23351C;
        if (j9 == abstractC7494e5.f23252j) {
            return abstractC7494e5;
        }
        AbstractC7494e abstractC7494e6 = this.f23352D;
        if (j9 == abstractC7494e6.f23252j) {
            return abstractC7494e6;
        }
        return null;
    }

    @Override // p379w1.C7585p2, p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        long jM6990f0 = this.f23465p | j9 | jSONWriter.m6990f0();
        boolean z9 = (JSONWriter.Feature.BeanToArray.mask & jM6990f0) != 0;
        if (jSONWriter.mo7044w0()) {
            if (z9) {
                mo6507z(jSONWriter, obj, obj2, type, j9);
                return;
            } else {
                mo6503m(jSONWriter, obj, obj2, type, j9);
                return;
            }
        }
        if (z9) {
            mo6493H(jSONWriter, obj, obj2, type, j9 | this.f23465p);
            return;
        }
        if (!this.f23469t) {
            if ((JSONWriter.Feature.ErrorOnNoneSerializable.mask & jM6990f0) != 0) {
                m25074a();
                return;
            } else if ((jM6990f0 & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0) {
                jSONWriter.mo6995g2();
                return;
            }
        }
        if (mo6491F(jSONWriter)) {
            mo6489C(jSONWriter, obj, obj2, type, 0L);
            return;
        }
        jSONWriter.mo6994g1();
        if (((this.f23465p | j9) & JSONWriter.Feature.WriteClassName.mask) != 0 || jSONWriter.m6948F0(obj, j9)) {
            mo6492G(jSONWriter);
        }
        this.f23353y.mo24936q(jSONWriter, obj);
        this.f23354z.mo24936q(jSONWriter, obj);
        this.f23349A.mo24936q(jSONWriter, obj);
        this.f23350B.mo24936q(jSONWriter, obj);
        this.f23351C.mo24936q(jSONWriter, obj);
        this.f23352D.mo24936q(jSONWriter, obj);
        jSONWriter.mo6999i();
    }

    public C7545k2(Class<T> cls, String str, String str2, long j9, List<AbstractC7494e> list) {
        super(cls, str, str2, j9, list);
        this.f23353y = list.get(0);
        this.f23354z = list.get(1);
        this.f23349A = list.get(2);
        this.f23350B = list.get(3);
        this.f23351C = list.get(4);
        this.f23352D = list.get(5);
    }
}
