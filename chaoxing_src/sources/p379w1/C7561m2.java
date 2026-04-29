package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7561m2<T> extends C7585p2<T> {

    /* renamed from: A */
    public final AbstractC7494e f23397A;

    /* renamed from: B */
    public final AbstractC7494e f23398B;

    /* renamed from: C */
    public final AbstractC7494e f23399C;

    /* renamed from: D */
    public final AbstractC7494e f23400D;

    /* renamed from: E */
    public final AbstractC7494e f23401E;

    /* renamed from: F */
    public final AbstractC7494e f23402F;

    /* renamed from: y */
    public final AbstractC7494e f23403y;

    /* renamed from: z */
    public final AbstractC7494e f23404z;

    public C7561m2(Class cls, long j9, AbstractC7494e[] abstractC7494eArr) {
        super(cls, j9, abstractC7494eArr);
        this.f23403y = abstractC7494eArr[0];
        this.f23404z = abstractC7494eArr[1];
        this.f23397A = abstractC7494eArr[2];
        this.f23398B = abstractC7494eArr[3];
        this.f23399C = abstractC7494eArr[4];
        this.f23400D = abstractC7494eArr[5];
        this.f23401E = abstractC7494eArr[6];
        this.f23402F = abstractC7494eArr[7];
    }

    @Override // p379w1.C7585p2, p379w1.InterfaceC7577o2
    /* renamed from: N */
    public final AbstractC7494e mo6496N(long j9) {
        AbstractC7494e abstractC7494e = this.f23403y;
        if (j9 == abstractC7494e.f23252j) {
            return abstractC7494e;
        }
        AbstractC7494e abstractC7494e2 = this.f23404z;
        if (j9 == abstractC7494e2.f23252j) {
            return abstractC7494e2;
        }
        AbstractC7494e abstractC7494e3 = this.f23397A;
        if (j9 == abstractC7494e3.f23252j) {
            return abstractC7494e3;
        }
        AbstractC7494e abstractC7494e4 = this.f23398B;
        if (j9 == abstractC7494e4.f23252j) {
            return abstractC7494e4;
        }
        AbstractC7494e abstractC7494e5 = this.f23399C;
        if (j9 == abstractC7494e5.f23252j) {
            return abstractC7494e5;
        }
        AbstractC7494e abstractC7494e6 = this.f23400D;
        if (j9 == abstractC7494e6.f23252j) {
            return abstractC7494e6;
        }
        AbstractC7494e abstractC7494e7 = this.f23401E;
        if (j9 == abstractC7494e7.f23252j) {
            return abstractC7494e7;
        }
        AbstractC7494e abstractC7494e8 = this.f23402F;
        if (j9 == abstractC7494e8.f23252j) {
            return abstractC7494e8;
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
        this.f23403y.mo24936q(jSONWriter, obj);
        this.f23404z.mo24936q(jSONWriter, obj);
        this.f23397A.mo24936q(jSONWriter, obj);
        this.f23398B.mo24936q(jSONWriter, obj);
        this.f23399C.mo24936q(jSONWriter, obj);
        this.f23400D.mo24936q(jSONWriter, obj);
        this.f23401E.mo24936q(jSONWriter, obj);
        this.f23402F.mo24936q(jSONWriter, obj);
        jSONWriter.mo6999i();
    }

    public C7561m2(Class<T> cls, String str, String str2, long j9, List<AbstractC7494e> list) {
        super(cls, str, str2, j9, list);
        this.f23403y = list.get(0);
        this.f23404z = list.get(1);
        this.f23397A = list.get(2);
        this.f23398B = list.get(3);
        this.f23399C = list.get(4);
        this.f23400D = list.get(5);
        this.f23401E = list.get(6);
        this.f23402F = list.get(7);
    }
}
