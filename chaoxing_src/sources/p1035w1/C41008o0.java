package p1035w1;

import java.lang.reflect.Method;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41008o0<T> extends AbstractC40992m0<T> {

    /* renamed from: w */
    public final Function<T, Integer> f149095w;

    public C41008o0(String str, int i11, long j11, String str2, String str3, Method method, Function<T, Integer> function) {
        super(str, i11, j11, str2, str3, Integer.class, Integer.class, null, method);
        this.f149095w = function;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        return this.f149095w.apply(t11);
    }
}
