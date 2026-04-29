package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40910c0 extends AbstractC40901b0 {

    /* renamed from: A */
    public final Type f148839A;

    /* renamed from: B */
    public final Function f148840B;

    public C40910c0(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Method method, Function function) {
        super(str, i11, j11, str2, str3, cls, null, method);
        this.f148839A = type;
        this.f148840B = function;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo10235H1((Enum) this.f148840B.apply(obj));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return this.f148840B.apply(obj);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, Object obj) {
        Enum r72 = (Enum) this.f148840B.apply(obj);
        if (r72 != null) {
            mo165996z(jSONWriter, r72);
            return true;
        }
        if (((this.f148903d | jSONWriter.m10272f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
            return false;
        }
        m166061B(jSONWriter);
        jSONWriter.mo10277g2();
        return true;
    }
}
