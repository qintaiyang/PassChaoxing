package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40921d2<T> extends C41018p2<T> {

    /* renamed from: A */
    public final AbstractC40927e f148883A;

    /* renamed from: B */
    public final AbstractC40927e f148884B;

    /* renamed from: C */
    public final AbstractC40927e f148885C;

    /* renamed from: D */
    public final AbstractC40927e f148886D;

    /* renamed from: E */
    public final AbstractC40927e f148887E;

    /* renamed from: F */
    public final AbstractC40927e f148888F;

    /* renamed from: G */
    public final AbstractC40927e f148889G;

    /* renamed from: H */
    public final AbstractC40927e f148890H;

    /* renamed from: I */
    public final AbstractC40927e f148891I;

    /* renamed from: y */
    public final AbstractC40927e f148892y;

    /* renamed from: z */
    public final AbstractC40927e f148893z;

    public C40921d2(Class cls, long j11, AbstractC40927e[] abstractC40927eArr) {
        super(cls, j11, abstractC40927eArr);
        this.f148892y = abstractC40927eArr[0];
        this.f148893z = abstractC40927eArr[1];
        this.f148883A = abstractC40927eArr[2];
        this.f148884B = abstractC40927eArr[3];
        this.f148885C = abstractC40927eArr[4];
        this.f148886D = abstractC40927eArr[5];
        this.f148887E = abstractC40927eArr[6];
        this.f148888F = abstractC40927eArr[7];
        this.f148889G = abstractC40927eArr[8];
        this.f148890H = abstractC40927eArr[9];
        this.f148891I = abstractC40927eArr[10];
    }

    @Override // p1035w1.C41018p2, p1035w1.InterfaceC41010o2
    /* renamed from: N */
    public final AbstractC40927e mo9784N(long j11) {
        AbstractC40927e abstractC40927e = this.f148892y;
        if (j11 == abstractC40927e.f148909j) {
            return abstractC40927e;
        }
        AbstractC40927e abstractC40927e2 = this.f148893z;
        if (j11 == abstractC40927e2.f148909j) {
            return abstractC40927e2;
        }
        AbstractC40927e abstractC40927e3 = this.f148883A;
        if (j11 == abstractC40927e3.f148909j) {
            return abstractC40927e3;
        }
        AbstractC40927e abstractC40927e4 = this.f148884B;
        if (j11 == abstractC40927e4.f148909j) {
            return abstractC40927e4;
        }
        AbstractC40927e abstractC40927e5 = this.f148885C;
        if (j11 == abstractC40927e5.f148909j) {
            return abstractC40927e5;
        }
        AbstractC40927e abstractC40927e6 = this.f148886D;
        if (j11 == abstractC40927e6.f148909j) {
            return abstractC40927e6;
        }
        AbstractC40927e abstractC40927e7 = this.f148887E;
        if (j11 == abstractC40927e7.f148909j) {
            return abstractC40927e7;
        }
        AbstractC40927e abstractC40927e8 = this.f148888F;
        if (j11 == abstractC40927e8.f148909j) {
            return abstractC40927e8;
        }
        AbstractC40927e abstractC40927e9 = this.f148889G;
        if (j11 == abstractC40927e9.f148909j) {
            return abstractC40927e9;
        }
        AbstractC40927e abstractC40927e10 = this.f148890H;
        if (j11 == abstractC40927e10.f148909j) {
            return abstractC40927e10;
        }
        AbstractC40927e abstractC40927e11 = this.f148891I;
        if (j11 == abstractC40927e11.f148909j) {
            return abstractC40927e11;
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
        this.f148892y.mo165992q(jSONWriter, obj);
        this.f148893z.mo165992q(jSONWriter, obj);
        this.f148883A.mo165992q(jSONWriter, obj);
        this.f148884B.mo165992q(jSONWriter, obj);
        this.f148885C.mo165992q(jSONWriter, obj);
        this.f148886D.mo165992q(jSONWriter, obj);
        this.f148887E.mo165992q(jSONWriter, obj);
        this.f148888F.mo165992q(jSONWriter, obj);
        this.f148889G.mo165992q(jSONWriter, obj);
        this.f148890H.mo165992q(jSONWriter, obj);
        this.f148891I.mo165992q(jSONWriter, obj);
        jSONWriter.mo10281i();
    }

    public C40921d2(Class<T> cls, String str, String str2, long j11, List<AbstractC40927e> list) {
        super(cls, str, str2, j11, list);
        this.f148892y = list.get(0);
        this.f148893z = list.get(1);
        this.f148883A = list.get(2);
        this.f148884B = list.get(3);
        this.f148885C = list.get(4);
        this.f148886D = list.get(5);
        this.f148887E = list.get(6);
        this.f148888F = list.get(7);
        this.f148889G = list.get(8);
        this.f148890H = list.get(9);
        this.f148891I = list.get(10);
    }
}
