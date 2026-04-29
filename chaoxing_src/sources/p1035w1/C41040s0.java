package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.util.function.ToIntFunction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41040s0 extends AbstractC40992m0 {

    /* renamed from: w */
    public final ToIntFunction f149169w;

    /* JADX WARN: Illegal instructions before constructor call */
    public C41040s0(String str, int i11, long j11, String str2, String str3, Method method, ToIntFunction toIntFunction) {
        Class cls = Integer.TYPE;
        super(str, i11, j11, str2, str3, cls, cls, null, method);
        this.f149169w = toIntFunction;
    }

    @Override // p1035w1.AbstractC40992m0, p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo10244O1(this.f149169w.applyAsInt(obj));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return Integer.valueOf(this.f149169w.applyAsInt(obj));
    }

    @Override // p1035w1.AbstractC40992m0, p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, Object obj) {
        try {
            mo166065H(jSONWriter, this.f149169w.applyAsInt(obj));
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }
}
