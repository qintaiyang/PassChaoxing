package p058c4;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3109g {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.g$a */
    public class a<T> implements b<T> {

        /* renamed from: a */
        public volatile T f3680a;

        /* renamed from: b */
        public final /* synthetic */ b f3681b;

        public a(b bVar) {
            this.f3681b = bVar;
        }

        @Override // p058c4.C3109g.b
        public T get() {
            if (this.f3680a == null) {
                synchronized (this) {
                    try {
                        if (this.f3680a == null) {
                            this.f3680a = (T) C3114l.m5082d(this.f3681b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.f3680a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.g$b */
    public interface b<T> {
        T get();
    }

    /* renamed from: a */
    public static <T> b<T> m5060a(b<T> bVar) {
        return new a(bVar);
    }
}
