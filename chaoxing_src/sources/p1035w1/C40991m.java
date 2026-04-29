package p1035w1;

import java.lang.reflect.Method;
import java.util.function.Predicate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40991m extends AbstractC40975k {

    /* renamed from: x */
    public final Predicate f149050x;

    public C40991m(String str, int i11, long j11, String str2, String str3, Method method, Predicate predicate) {
        super(str, i11, j11, str2, str3, Boolean.class, Boolean.class, null, method);
        this.f149050x = predicate;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return Boolean.valueOf(this.f149050x.test(obj));
    }
}
