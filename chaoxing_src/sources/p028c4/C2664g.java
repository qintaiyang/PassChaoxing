package p028c4;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2664g {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.g$a */
    public class a<T> implements b<T> {

        /* renamed from: a */
        public volatile T f2189a;

        /* renamed from: b */
        public final /* synthetic */ b f2190b;

        public a(b bVar) {
            this.f2190b = bVar;
        }

        @Override // p028c4.C2664g.b
        public T get() {
            if (this.f2189a == null) {
                synchronized (this) {
                    try {
                        if (this.f2189a == null) {
                            this.f2189a = (T) C2669l.m2151d(this.f2190b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.f2189a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.g$b */
    public interface b<T> {
        T get();
    }

    /* renamed from: a */
    public static <T> b<T> m2129a(b<T> bVar) {
        return new a(bVar);
    }
}
