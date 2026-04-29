package p1035w1;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41073w1<T> extends AbstractC41057u1<T> {

    /* renamed from: E */
    public final Function f149213E;

    /* renamed from: F */
    public final boolean f149214F;

    public C41073w1(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Method method, Function function) {
        super(str, i11, j11, str2, str3, type, cls, null, method);
        this.f149213E = function;
        this.f149214F = cls == AtomicIntegerArray.class || cls == AtomicLongArray.class || cls == AtomicReferenceArray.class || cls.isArray();
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return this.f149213E.apply(obj);
    }
}
