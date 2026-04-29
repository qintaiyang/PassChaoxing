package p379w1;

import a1.a0;
import java.lang.reflect.Method;
import java.util.function.Predicate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7558m extends AbstractC7542k {

    /* renamed from: x */
    public final Predicate f23393x;

    public C7558m(String str, int i9, long j9, String str2, String str3, Method method, Predicate predicate) {
        super(str, i9, j9, str2, str3, Boolean.class, Boolean.class, null, method);
        this.f23393x = predicate;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        return Boolean.valueOf(a0.a(this.f23393x, obj));
    }
}
