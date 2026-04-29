package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40994m2<T> extends C41018p2<T> {

    /* renamed from: A */
    public final AbstractC40927e f149054A;

    /* renamed from: B */
    public final AbstractC40927e f149055B;

    /* renamed from: C */
    public final AbstractC40927e f149056C;

    /* renamed from: D */
    public final AbstractC40927e f149057D;

    /* renamed from: E */
    public final AbstractC40927e f149058E;

    /* renamed from: F */
    public final AbstractC40927e f149059F;

    /* renamed from: y */
    public final AbstractC40927e f149060y;

    /* renamed from: z */
    public final AbstractC40927e f149061z;

    public C40994m2(Class cls, long j11, AbstractC40927e[] abstractC40927eArr) {
        super(cls, j11, abstractC40927eArr);
        this.f149060y = abstractC40927eArr[0];
        this.f149061z = abstractC40927eArr[1];
        this.f149054A = abstractC40927eArr[2];
        this.f149055B = abstractC40927eArr[3];
        this.f149056C = abstractC40927eArr[4];
        this.f149057D = abstractC40927eArr[5];
        this.f149058E = abstractC40927eArr[6];
        this.f149059F = abstractC40927eArr[7];
    }

    @Override // p1035w1.C41018p2, p1035w1.InterfaceC41010o2
    /* renamed from: N */
    public final AbstractC40927e mo9784N(long j11) {
        AbstractC40927e abstractC40927e = this.f149060y;
        if (j11 == abstractC40927e.f148909j) {
            return abstractC40927e;
        }
        AbstractC40927e abstractC40927e2 = this.f149061z;
        if (j11 == abstractC40927e2.f148909j) {
            return abstractC40927e2;
        }
        AbstractC40927e abstractC40927e3 = this.f149054A;
        if (j11 == abstractC40927e3.f148909j) {
            return abstractC40927e3;
        }
        AbstractC40927e abstractC40927e4 = this.f149055B;
        if (j11 == abstractC40927e4.f148909j) {
            return abstractC40927e4;
        }
        AbstractC40927e abstractC40927e5 = this.f149056C;
        if (j11 == abstractC40927e5.f148909j) {
            return abstractC40927e5;
        }
        AbstractC40927e abstractC40927e6 = this.f149057D;
        if (j11 == abstractC40927e6.f148909j) {
            return abstractC40927e6;
        }
        AbstractC40927e abstractC40927e7 = this.f149058E;
        if (j11 == abstractC40927e7.f148909j) {
            return abstractC40927e7;
        }
        AbstractC40927e abstractC40927e8 = this.f149059F;
        if (j11 == abstractC40927e8.f148909j) {
            return abstractC40927e8;
        }
        return null;
    }

    @Override // p1035w1.C41018p2, p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        long jM10272f0 = this.f149122p | j11 | jSONWriter.m10272f0();
        boolean z11 = (JSONWriter.Feature.BeanToArray.mask & jM10272f0) != 0;
        if (jSONWriter.mo10326w0()) {
            if (z11) {
                mo9795z(jSONWriter, obj, obj2, type, j11);
                return;
            } else {
                mo9791m(jSONWriter, obj, obj2, type, j11);
                return;
            }
        }
        if (z11) {
            mo9781H(jSONWriter, obj, obj2, type, j11 | this.f149122p);
            return;
        }
        if (!this.f149126t) {
            if ((JSONWriter.Feature.ErrorOnNoneSerializable.mask & jM10272f0) != 0) {
                m166130a();
                return;
            } else if ((jM10272f0 & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0) {
                jSONWriter.mo10277g2();
                return;
            }
        }
        if (mo9779F(jSONWriter)) {
            mo9777C(jSONWriter, obj, obj2, type, 0L);
            return;
        }
        jSONWriter.mo10276g1();
        if (((this.f149122p | j11) & JSONWriter.Feature.WriteClassName.mask) != 0 || jSONWriter.m10230F0(obj, j11)) {
            mo9780G(jSONWriter);
        }
        this.f149060y.mo165992q(jSONWriter, obj);
        this.f149061z.mo165992q(jSONWriter, obj);
        this.f149054A.mo165992q(jSONWriter, obj);
        this.f149055B.mo165992q(jSONWriter, obj);
        this.f149056C.mo165992q(jSONWriter, obj);
        this.f149057D.mo165992q(jSONWriter, obj);
        this.f149058E.mo165992q(jSONWriter, obj);
        this.f149059F.mo165992q(jSONWriter, obj);
        jSONWriter.mo10281i();
    }

    public C40994m2(Class<T> cls, String str, String str2, long j11, List<AbstractC40927e> list) {
        super(cls, str, str2, j11, list);
        this.f149060y = list.get(0);
        this.f149061z = list.get(1);
        this.f149054A = list.get(2);
        this.f149055B = list.get(3);
        this.f149056C = list.get(4);
        this.f149057D = list.get(5);
        this.f149058E = list.get(6);
        this.f149059F = list.get(7);
    }
}
