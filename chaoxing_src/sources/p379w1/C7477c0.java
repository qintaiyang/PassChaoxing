package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7477c0 extends AbstractC7468b0 {

    /* renamed from: A */
    public final Type f23182A;

    /* renamed from: B */
    public final Function f23183B;

    public C7477c0(String str, int i9, long j9, String str2, String str3, Type type, Class cls, Method method, Function function) {
        super(str, i9, j9, str2, str3, cls, null, method);
        this.f23182A = type;
        this.f23183B = function;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo6953H1((Enum) this.f23183B.apply(obj));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        return this.f23183B.apply(obj);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, Object obj) {
        Enum r72 = (Enum) this.f23183B.apply(obj);
        if (r72 != null) {
            mo24940z(jSONWriter, r72);
            return true;
        }
        if (((this.f23246d | jSONWriter.m6990f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
            return false;
        }
        m25005B(jSONWriter);
        jSONWriter.mo6995g2();
        return true;
    }
}
