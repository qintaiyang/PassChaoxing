package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7497e2<T> extends C7585p2<T> {

    /* renamed from: A */
    public final AbstractC7494e f23262A;

    /* renamed from: B */
    public final AbstractC7494e f23263B;

    /* renamed from: C */
    public final AbstractC7494e f23264C;

    /* renamed from: D */
    public final AbstractC7494e f23265D;

    /* renamed from: E */
    public final AbstractC7494e f23266E;

    /* renamed from: F */
    public final AbstractC7494e f23267F;

    /* renamed from: G */
    public final AbstractC7494e f23268G;

    /* renamed from: H */
    public final AbstractC7494e f23269H;

    /* renamed from: I */
    public final AbstractC7494e f23270I;

    /* renamed from: J */
    public final AbstractC7494e f23271J;

    /* renamed from: y */
    public final AbstractC7494e f23272y;

    /* renamed from: z */
    public final AbstractC7494e f23273z;

    public C7497e2(Class cls, long j9, AbstractC7494e[] abstractC7494eArr) {
        super(cls, j9, abstractC7494eArr);
        this.f23272y = abstractC7494eArr[0];
        this.f23273z = abstractC7494eArr[1];
        this.f23262A = abstractC7494eArr[2];
        this.f23263B = abstractC7494eArr[3];
        this.f23264C = abstractC7494eArr[4];
        this.f23265D = abstractC7494eArr[5];
        this.f23266E = abstractC7494eArr[6];
        this.f23267F = abstractC7494eArr[7];
        this.f23268G = abstractC7494eArr[8];
        this.f23269H = abstractC7494eArr[9];
        this.f23270I = abstractC7494eArr[10];
        this.f23271J = abstractC7494eArr[11];
    }

    @Override // p379w1.C7585p2, p379w1.InterfaceC7577o2
    /* renamed from: N */
    public final AbstractC7494e mo6496N(long j9) {
        AbstractC7494e abstractC7494e = this.f23272y;
        if (j9 == abstractC7494e.f23252j) {
            return abstractC7494e;
        }
        AbstractC7494e abstractC7494e2 = this.f23273z;
        if (j9 == abstractC7494e2.f23252j) {
            return abstractC7494e2;
        }
        AbstractC7494e abstractC7494e3 = this.f23262A;
        if (j9 == abstractC7494e3.f23252j) {
            return abstractC7494e3;
        }
        AbstractC7494e abstractC7494e4 = this.f23263B;
        if (j9 == abstractC7494e4.f23252j) {
            return abstractC7494e4;
        }
        AbstractC7494e abstractC7494e5 = this.f23264C;
        if (j9 == abstractC7494e5.f23252j) {
            return abstractC7494e5;
        }
        AbstractC7494e abstractC7494e6 = this.f23265D;
        if (j9 == abstractC7494e6.f23252j) {
            return abstractC7494e6;
        }
        AbstractC7494e abstractC7494e7 = this.f23266E;
        if (j9 == abstractC7494e7.f23252j) {
            return abstractC7494e7;
        }
        AbstractC7494e abstractC7494e8 = this.f23267F;
        if (j9 == abstractC7494e8.f23252j) {
            return abstractC7494e8;
        }
        AbstractC7494e abstractC7494e9 = this.f23268G;
        if (j9 == abstractC7494e9.f23252j) {
            return abstractC7494e9;
        }
        AbstractC7494e abstractC7494e10 = this.f23269H;
        if (j9 == abstractC7494e10.f23252j) {
            return abstractC7494e10;
        }
        AbstractC7494e abstractC7494e11 = this.f23270I;
        if (j9 == abstractC7494e11.f23252j) {
            return abstractC7494e11;
        }
        AbstractC7494e abstractC7494e12 = this.f23271J;
        if (j9 == abstractC7494e12.f23252j) {
            return abstractC7494e12;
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
        this.f23272y.mo24936q(jSONWriter, obj);
        this.f23273z.mo24936q(jSONWriter, obj);
        this.f23262A.mo24936q(jSONWriter, obj);
        this.f23263B.mo24936q(jSONWriter, obj);
        this.f23264C.mo24936q(jSONWriter, obj);
        this.f23265D.mo24936q(jSONWriter, obj);
        this.f23266E.mo24936q(jSONWriter, obj);
        this.f23267F.mo24936q(jSONWriter, obj);
        this.f23268G.mo24936q(jSONWriter, obj);
        this.f23269H.mo24936q(jSONWriter, obj);
        this.f23270I.mo24936q(jSONWriter, obj);
        this.f23271J.mo24936q(jSONWriter, obj);
        jSONWriter.mo6999i();
    }

    public C7497e2(Class<T> cls, String str, String str2, long j9, List<AbstractC7494e> list) {
        super(cls, str, str2, j9, list);
        this.f23272y = list.get(0);
        this.f23273z = list.get(1);
        this.f23262A = list.get(2);
        this.f23263B = list.get(3);
        this.f23264C = list.get(4);
        this.f23265D = list.get(5);
        this.f23266E = list.get(6);
        this.f23267F = list.get(7);
        this.f23268G = list.get(8);
        this.f23269H = list.get(9);
        this.f23270I = list.get(10);
        this.f23271J = list.get(11);
    }
}
