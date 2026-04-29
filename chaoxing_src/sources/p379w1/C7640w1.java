package p379w1;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7640w1<T> extends AbstractC7624u1<T> {

    /* renamed from: E */
    public final Function f23556E;

    /* renamed from: F */
    public final boolean f23557F;

    public C7640w1(String str, int i9, long j9, String str2, String str3, Type type, Class cls, Method method, Function function) {
        super(str, i9, j9, str2, str3, type, cls, null, method);
        this.f23556E = function;
        this.f23557F = cls == AtomicIntegerArray.class || cls == AtomicLongArray.class || cls == AtomicReferenceArray.class || cls.isArray();
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        return this.f23556E.apply(obj);
    }
}
