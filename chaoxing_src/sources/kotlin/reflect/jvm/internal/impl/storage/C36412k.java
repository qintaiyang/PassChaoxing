package kotlin.reflect.jvm.internal.impl.storage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.storage.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36412k<T> {

    /* renamed from: a */
    public final T f135984a;

    /* renamed from: b */
    public final Thread f135985b = Thread.currentThread();

    /* renamed from: b */
    public boolean m148596b() {
        return this.f135985b == Thread.currentThread();
    }

    public C36412k(T t11) {
        this.f135984a = t11;
    }

    /* renamed from: a */
    public T m148595a() {
        if (m148596b()) {
            return this.f135984a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }
}
