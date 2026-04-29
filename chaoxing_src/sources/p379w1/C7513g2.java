package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.g2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7513g2<T> extends C7585p2<T> {

    /* renamed from: y */
    public final AbstractC7494e f23293y;

    /* renamed from: z */
    public final AbstractC7494e f23294z;

    public C7513g2(Class<T> cls, long j9, AbstractC7494e[] abstractC7494eArr) {
        super(cls, j9, abstractC7494eArr);
        this.f23293y = abstractC7494eArr[0];
        this.f23294z = abstractC7494eArr[1];
    }

    @Override // p379w1.C7585p2, p379w1.InterfaceC7577o2
    /* renamed from: N */
    public final AbstractC7494e mo6496N(long j9) {
        AbstractC7494e abstractC7494e = this.f23293y;
        if (j9 == abstractC7494e.f23252j) {
            return abstractC7494e;
        }
        AbstractC7494e abstractC7494e2 = this.f23294z;
        if (j9 == abstractC7494e2.f23252j) {
            return abstractC7494e2;
        }
        return null;
    }

    @Override // p379w1.C7585p2, p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        long jM6990f0 = this.f23465p | j9 | jSONWriter.m6990f0();
        if (jSONWriter.mo7044w0()) {
            if ((jM6990f0 & JSONWriter.Feature.BeanToArray.mask) != 0) {
                mo6507z(jSONWriter, obj, obj2, type, j9);
                return;
            } else {
                mo6503m(jSONWriter, obj, obj2, type, j9);
                return;
            }
        }
        if ((JSONWriter.Feature.BeanToArray.mask & jM6990f0) != 0) {
            mo6493H(jSONWriter, obj, obj2, type, j9);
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
        this.f23293y.mo24936q(jSONWriter, obj);
        this.f23294z.mo24936q(jSONWriter, obj);
        jSONWriter.mo6999i();
    }

    public C7513g2(Class<T> cls, String str, String str2, long j9, List<AbstractC7494e> list) {
        super(cls, str, str2, j9, list);
        this.f23293y = list.get(0);
        this.f23294z = list.get(1);
    }
}
