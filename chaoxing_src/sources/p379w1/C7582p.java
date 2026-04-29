package p379w1;

import java.lang.reflect.Method;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7582p extends AbstractC7566n {

    /* renamed from: x */
    public final Function f23442x;

    public C7582p(String str, int i9, long j9, String str2, String str3, Method method, Function function) {
        super(str, i9, j9, str2, str3, Boolean.class, Boolean.class, null, method);
        this.f23442x = function;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        return this.f23442x.apply(obj);
    }
}
