package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41001n1<T> extends AbstractC41055u<T> {

    /* renamed from: E */
    public final ToLongFunction f149073E;

    /* JADX WARN: Illegal instructions before constructor call */
    public C41001n1(String str, int i11, long j11, String str2, String str3, Method method, ToLongFunction toLongFunction) {
        Class cls = Long.TYPE;
        super(str, i11, j11, str2, str3, cls, cls, null, method);
        this.f149073E = toLongFunction;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        m166086v(jSONWriter, false, this.f149073E.applyAsLong(t11));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        return Long.valueOf(this.f149073E.applyAsLong(t11));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        mo166085u(jSONWriter, this.f149073E.applyAsLong(t11));
        return true;
    }
}
