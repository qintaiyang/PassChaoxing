package p1035w1;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41065v1<T> extends AbstractC41017p1<T> {

    /* renamed from: A */
    public final Function f149201A;

    /* renamed from: B */
    public final boolean f149202B;

    public C41065v1(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Method method, Function function) {
        super(str, i11, j11, str2, str3, type, cls, null, method);
        this.f149201A = function;
        this.f149202B = cls == AtomicIntegerArray.class || cls == AtomicLongArray.class || cls == AtomicReferenceArray.class || cls.isArray();
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return this.f149201A.apply(obj);
    }
}
