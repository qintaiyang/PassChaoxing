package p379w1;

import java.lang.reflect.Method;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7575o0<T> extends AbstractC7559m0<T> {

    /* renamed from: w */
    public final Function<T, Integer> f23438w;

    public C7575o0(String str, int i9, long j9, String str2, String str3, Method method, Function<T, Integer> function) {
        super(str, i9, j9, str2, str3, Integer.class, Integer.class, null, method);
        this.f23438w = function;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return this.f23438w.apply(t9);
    }
}
