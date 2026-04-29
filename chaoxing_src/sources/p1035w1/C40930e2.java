package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40930e2<T> extends C41018p2<T> {

    /* renamed from: A */
    public final AbstractC40927e f148919A;

    /* renamed from: B */
    public final AbstractC40927e f148920B;

    /* renamed from: C */
    public final AbstractC40927e f148921C;

    /* renamed from: D */
    public final AbstractC40927e f148922D;

    /* renamed from: E */
    public final AbstractC40927e f148923E;

    /* renamed from: F */
    public final AbstractC40927e f148924F;

    /* renamed from: G */
    public final AbstractC40927e f148925G;

    /* renamed from: H */
    public final AbstractC40927e f148926H;

    /* renamed from: I */
    public final AbstractC40927e f148927I;

    /* renamed from: J */
    public final AbstractC40927e f148928J;

    /* renamed from: y */
    public final AbstractC40927e f148929y;

    /* renamed from: z */
    public final AbstractC40927e f148930z;

    public C40930e2(Class cls, long j11, AbstractC40927e[] abstractC40927eArr) {
        super(cls, j11, abstractC40927eArr);
        this.f148929y = abstractC40927eArr[0];
        this.f148930z = abstractC40927eArr[1];
        this.f148919A = abstractC40927eArr[2];
        this.f148920B = abstractC40927eArr[3];
        this.f148921C = abstractC40927eArr[4];
        this.f148922D = abstractC40927eArr[5];
        this.f148923E = abstractC40927eArr[6];
        this.f148924F = abstractC40927eArr[7];
        this.f148925G = abstractC40927eArr[8];
        this.f148926H = abstractC40927eArr[9];
        this.f148927I = abstractC40927eArr[10];
        this.f148928J = abstractC40927eArr[11];
    }

    @Override // p1035w1.C41018p2, p1035w1.InterfaceC41010o2
    /* renamed from: N */
    public final AbstractC40927e mo9784N(long j11) {
        AbstractC40927e abstractC40927e = this.f148929y;
        if (j11 == abstractC40927e.f148909j) {
            return abstractC40927e;
        }
        AbstractC40927e abstractC40927e2 = this.f148930z;
        if (j11 == abstractC40927e2.f148909j) {
            return abstractC40927e2;
        }
        AbstractC40927e abstractC40927e3 = this.f148919A;
        if (j11 == abstractC40927e3.f148909j) {
            return abstractC40927e3;
        }
        AbstractC40927e abstractC40927e4 = this.f148920B;
        if (j11 == abstractC40927e4.f148909j) {
            return abstractC40927e4;
        }
        AbstractC40927e abstractC40927e5 = this.f148921C;
        if (j11 == abstractC40927e5.f148909j) {
            return abstractC40927e5;
        }
        AbstractC40927e abstractC40927e6 = this.f148922D;
        if (j11 == abstractC40927e6.f148909j) {
            return abstractC40927e6;
        }
        AbstractC40927e abstractC40927e7 = this.f148923E;
        if (j11 == abstractC40927e7.f148909j) {
            return abstractC40927e7;
        }
        AbstractC40927e abstractC40927e8 = this.f148924F;
        if (j11 == abstractC40927e8.f148909j) {
            return abstractC40927e8;
        }
        AbstractC40927e abstractC40927e9 = this.f148925G;
        if (j11 == abstractC40927e9.f148909j) {
            return abstractC40927e9;
        }
        AbstractC40927e abstractC40927e10 = this.f148926H;
        if (j11 == abstractC40927e10.f148909j) {
            return abstractC40927e10;
        }
        AbstractC40927e abstractC40927e11 = this.f148927I;
        if (j11 == abstractC40927e11.f148909j) {
            return abstractC40927e11;
        }
        AbstractC40927e abstractC40927e12 = this.f148928J;
        if (j11 == abstractC40927e12.f148909j) {
            return abstractC40927e12;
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
        this.f148929y.mo165992q(jSONWriter, obj);
        this.f148930z.mo165992q(jSONWriter, obj);
        this.f148919A.mo165992q(jSONWriter, obj);
        this.f148920B.mo165992q(jSONWriter, obj);
        this.f148921C.mo165992q(jSONWriter, obj);
        this.f148922D.mo165992q(jSONWriter, obj);
        this.f148923E.mo165992q(jSONWriter, obj);
        this.f148924F.mo165992q(jSONWriter, obj);
        this.f148925G.mo165992q(jSONWriter, obj);
        this.f148926H.mo165992q(jSONWriter, obj);
        this.f148927I.mo165992q(jSONWriter, obj);
        this.f148928J.mo165992q(jSONWriter, obj);
        jSONWriter.mo10281i();
    }

    public C40930e2(Class<T> cls, String str, String str2, long j11, List<AbstractC40927e> list) {
        super(cls, str, str2, j11, list);
        this.f148929y = list.get(0);
        this.f148930z = list.get(1);
        this.f148919A = list.get(2);
        this.f148920B = list.get(3);
        this.f148921C = list.get(4);
        this.f148922D = list.get(5);
        this.f148923E = list.get(6);
        this.f148924F = list.get(7);
        this.f148925G = list.get(8);
        this.f148926H = list.get(9);
        this.f148927I = list.get(10);
        this.f148928J = list.get(11);
    }
}
