package androidx.core.util;

import androidx.annotation.IntRange;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Pools {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Pool<T> {
        @Nullable
        T acquire();

        boolean release(@NotNull T t11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pools.kt\nandroidx/core/util/Pools$SimplePool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
    public static class SimplePool<T> implements Pool<T> {

        @NotNull
        private final Object[] pool;
        private int poolSize;

        private final boolean isInPool(T t11) {
            int i11 = this.poolSize;
            for (int i12 = 0; i12 < i11; i12++) {
                if (this.pool[i12] == t11) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.core.util.Pools.Pool
        @Nullable
        public T acquire() {
            int i11 = this.poolSize;
            if (i11 <= 0) {
                return null;
            }
            int i12 = i11 - 1;
            T t11 = (T) this.pool[i12];
            C35645f0.m144274n(t11, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
            this.pool[i12] = null;
            this.poolSize--;
            return t11;
        }

        @Override // androidx.core.util.Pools.Pool
        public boolean release(@NotNull T instance) {
            C35645f0.m144276p(instance, "instance");
            if (isInPool(instance)) {
                throw new IllegalStateException("Already in the pool!");
            }
            int i11 = this.poolSize;
            Object[] objArr = this.pool;
            if (i11 >= objArr.length) {
                return false;
            }
            objArr[i11] = instance;
            this.poolSize = i11 + 1;
            return true;
        }

        public SimplePool(@IntRange(from = 1) int i11) {
            if (i11 > 0) {
                this.pool = new Object[i11];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pools.kt\nandroidx/core/util/Pools$SynchronizedPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
    public static class SynchronizedPool<T> extends SimplePool<T> {

        @NotNull
        private final Object lock;

        @Override // androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
        @Nullable
        public T acquire() {
            T t11;
            synchronized (this.lock) {
                t11 = (T) super.acquire();
            }
            return t11;
        }

        @Override // androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
        public boolean release(@NotNull T instance) {
            boolean zRelease;
            C35645f0.m144276p(instance, "instance");
            synchronized (this.lock) {
                zRelease = super.release(instance);
            }
            return zRelease;
        }

        public SynchronizedPool(int i11) {
            super(i11);
            this.lock = new Object();
        }
    }

    private Pools() {
    }
}
