package p504d4;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C32386a {

    /* renamed from: a */
    public static final String f125383a = "FactoryPools";

    /* renamed from: b */
    public static final int f125384b = 20;

    /* renamed from: c */
    public static final g<Object> f125385c = new a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$b */
    public class b<T> implements d<List<T>> {
        @Override // p504d4.C32386a.d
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
        public final d<T> f125386a;

        /* renamed from: b */
        public final g<T> f125387b;

        /* renamed from: c */
        public final Pools.Pool<T> f125388c;

        @Override // androidx.core.util.Pools.Pool
        public T acquire() {
            T tAcquire = this.f125388c.acquire();
            if (tAcquire == null) {
                tAcquire = this.f125386a.create();
                if (Log.isLoggable(C32386a.f125383a, 2)) {
                    Log.v(C32386a.f125383a, "Created new " + tAcquire.getClass());
                }
            }
            if (tAcquire instanceof f) {
                tAcquire.getVerifier().mo131958b(false);
            }
            return (T) tAcquire;
        }

        @Override // androidx.core.util.Pools.Pool
        public boolean release(@NonNull T t11) {
            if (t11 instanceof f) {
                ((f) t11).getVerifier().mo131958b(true);
            }
            this.f125387b.reset(t11);
            return this.f125388c.release(t11);
        }

        public e(@NonNull Pools.Pool<T> pool, @NonNull d<T> dVar, @NonNull g<T> gVar) {
            this.f125388c = pool;
            this.f125386a = dVar;
            this.f125387b = gVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$f */
    public interface f {
        @NonNull
        AbstractC32388c getVerifier();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$g */
    public interface g<T> {
        void reset(@NonNull T t11);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$c */
    public class c<T> implements g<List<T>> {
        @Override // p504d4.C32386a.g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void reset(@NonNull List<T> list) {
            list.clear();
        }
    }

    @NonNull
    /* renamed from: b */
    public static <T> Pools.Pool<T> m131941b(@NonNull Pools.Pool<T> pool, @NonNull d<T> dVar, @NonNull g<T> gVar) {
        return new e(pool, dVar, gVar);
    }

    @NonNull
    /* renamed from: c */
    public static <T> g<T> m131942c() {
        return (g<T>) f125385c;
    }

    @NonNull
    /* renamed from: d */
    public static <T extends f> Pools.Pool<T> m131943d(int i11, @NonNull d<T> dVar) {
        return m131940a(new Pools.SimplePool(i11), dVar);
    }

    @NonNull
    /* renamed from: e */
    public static <T extends f> Pools.Pool<T> m131944e(int i11, @NonNull d<T> dVar) {
        return m131940a(new Pools.SynchronizedPool(i11), dVar);
    }

    @NonNull
    /* renamed from: f */
    public static <T> Pools.Pool<List<T>> m131945f() {
        return m131946g(20);
    }

    @NonNull
    /* renamed from: g */
    public static <T> Pools.Pool<List<T>> m131946g(int i11) {
        return m131941b(new Pools.SynchronizedPool(i11), new b(), new c());
    }

    @NonNull
    /* renamed from: a */
    public static <T extends f> Pools.Pool<T> m131940a(@NonNull Pools.Pool<T> pool, @NonNull d<T> dVar) {
        return m131941b(pool, dVar, m131942c());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.a$a */
    public class a implements g<Object> {
        @Override // p504d4.C32386a.g
        public void reset(@NonNull Object obj) {
        }
    }
}
