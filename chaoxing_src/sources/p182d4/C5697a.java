package p182d4;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5697a {

    /* renamed from: a */
    public static final String f17717a = "FactoryPools";

    /* renamed from: b */
    public static final int f17718b = 20;

    /* renamed from: c */
    public static final g<Object> f17719c = new a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$b */
    public class b<T> implements d<List<T>> {
        @Override // p182d4.C5697a.d
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$d */
    public interface d<T> {
        T create();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$e */
    public static final class e<T> implements Pools.Pool<T> {

        /* renamed from: a */
        public final d<T> f17720a;

        /* renamed from: b */
        public final g<T> f17721b;

        /* renamed from: c */
        public final Pools.Pool<T> f17722c;

        @Override // androidx.core.util.Pools.Pool
        public T acquire() {
            T tAcquire = this.f17722c.acquire();
            if (tAcquire == null) {
                tAcquire = this.f17720a.create();
                if (Log.isLoggable(C5697a.f17717a, 2)) {
                    Log.v(C5697a.f17717a, "Created new " + tAcquire.getClass());
                }
            }
            if (tAcquire instanceof f) {
                tAcquire.getVerifier().mo19203b(false);
            }
            return (T) tAcquire;
        }

        @Override // androidx.core.util.Pools.Pool
        public boolean release(@NonNull T t9) {
            if (t9 instanceof f) {
                ((f) t9).getVerifier().mo19203b(true);
            }
            this.f17721b.reset(t9);
            return this.f17722c.release(t9);
        }

        public e(@NonNull Pools.Pool<T> pool, @NonNull d<T> dVar, @NonNull g<T> gVar) {
            this.f17722c = pool;
            this.f17720a = dVar;
            this.f17721b = gVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$f */
    public interface f {
        @NonNull
        AbstractC5699c getVerifier();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$g */
    public interface g<T> {
        void reset(@NonNull T t9);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$c */
    public class c<T> implements g<List<T>> {
        @Override // p182d4.C5697a.g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void reset(@NonNull List<T> list) {
            list.clear();
        }
    }

    @NonNull
    /* renamed from: b */
    public static <T> Pools.Pool<T> m19186b(@NonNull Pools.Pool<T> pool, @NonNull d<T> dVar, @NonNull g<T> gVar) {
        return new e(pool, dVar, gVar);
    }

    @NonNull
    /* renamed from: c */
    public static <T> g<T> m19187c() {
        return (g<T>) f17719c;
    }

    @NonNull
    /* renamed from: d */
    public static <T extends f> Pools.Pool<T> m19188d(int i9, @NonNull d<T> dVar) {
        return m19185a(new Pools.SimplePool(i9), dVar);
    }

    @NonNull
    /* renamed from: e */
    public static <T extends f> Pools.Pool<T> m19189e(int i9, @NonNull d<T> dVar) {
        return m19185a(new Pools.SynchronizedPool(i9), dVar);
    }

    @NonNull
    /* renamed from: f */
    public static <T> Pools.Pool<List<T>> m19190f() {
        return m19191g(20);
    }

    @NonNull
    /* renamed from: g */
    public static <T> Pools.Pool<List<T>> m19191g(int i9) {
        return m19186b(new Pools.SynchronizedPool(i9), new b(), new c());
    }

    @NonNull
    /* renamed from: a */
    public static <T extends f> Pools.Pool<T> m19185a(@NonNull Pools.Pool<T> pool, @NonNull d<T> dVar) {
        return m19186b(pool, dVar, m19187c());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$a */
    public class a implements g<Object> {
        @Override // p182d4.C5697a.g
        public void reset(@NonNull Object obj) {
        }
    }
}
