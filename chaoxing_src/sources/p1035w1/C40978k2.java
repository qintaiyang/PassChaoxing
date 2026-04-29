package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.k2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40978k2<T> extends C41018p2<T> {

    /* renamed from: A */
    public final AbstractC40927e f149006A;

    /* renamed from: B */
    public final AbstractC40927e f149007B;

    /* renamed from: C */
    public final AbstractC40927e f149008C;

    /* renamed from: D */
    public final AbstractC40927e f149009D;

    /* renamed from: y */
    public final AbstractC40927e f149010y;

    /* renamed from: z */
    public final AbstractC40927e f149011z;

    public C40978k2(Class cls, long j11, AbstractC40927e[] abstractC40927eArr) {
        super(cls, j11, abstractC40927eArr);
        this.f149010y = abstractC40927eArr[0];
        this.f149011z = abstractC40927eArr[1];
        this.f149006A = abstractC40927eArr[2];
        this.f149007B = abstractC40927eArr[3];
        this.f149008C = abstractC40927eArr[4];
        this.f149009D = abstractC40927eArr[5];
    }

    @Override // p1035w1.C41018p2, p1035w1.InterfaceC41010o2
    /* renamed from: N */
    public final AbstractC40927e mo9784N(long j11) {
        AbstractC40927e abstractC40927e = this.f149010y;
        if (j11 == abstractC40927e.f148909j) {
            return abstractC40927e;
        }
        AbstractC40927e abstractC40927e2 = this.f149011z;
        if (j11 == abstractC40927e2.f148909j) {
            return abstractC40927e2;
        }
        AbstractC40927e abstractC40927e3 = this.f149006A;
        if (j11 == abstractC40927e3.f148909j) {
            return abstractC40927e3;
        }
        AbstractC40927e abstractC40927e4 = this.f149007B;
        if (j11 == abstractC40927e4.f148909j) {
            return abstractC40927e4;
        }
        AbstractC40927e abstractC40927e5 = this.f149008C;
        if (j11 == abstractC40927e5.f148909j) {
            return abstractC40927e5;
        }
        AbstractC40927e abstractC40927e6 = this.f149009D;
        if (j11 == abstractC40927e6.f148909j) {
            return abstractC40927e6;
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
        this.f149010y.mo165992q(jSONWriter, obj);
        this.f149011z.mo165992q(jSONWriter, obj);
        this.f149006A.mo165992q(jSONWriter, obj);
        this.f149007B.mo165992q(jSONWriter, obj);
        this.f149008C.mo165992q(jSONWriter, obj);
        this.f149009D.mo165992q(jSONWriter, obj);
        jSONWriter.mo10281i();
    }

    public C40978k2(Class<T> cls, String str, String str2, long j11, List<AbstractC40927e> list) {
        super(cls, str, str2, j11, list);
        this.f149010y = list.get(0);
        this.f149011z = list.get(1);
        this.f149006A = list.get(2);
        this.f149007B = list.get(3);
        this.f149008C = list.get(4);
        this.f149009D = list.get(5);
    }
}
