package p1035w1;

import java.lang.reflect.Method;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41015p extends AbstractC40999n {

    /* renamed from: x */
    public final Function f149099x;

    public C41015p(String str, int i11, long j11, String str2, String str3, Method method, Function function) {
        super(str, i11, j11, str2, str3, Boolean.class, Boolean.class, null, method);
        this.f149099x = function;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return this.f149099x.apply(obj);
    }
}
