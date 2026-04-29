package cn.fly.tools.utils;

import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FlyPools implements PublicMemberKeeper {

    public interface Pool<T> extends PublicMemberKeeper {
        T acquire();

        boolean release(T t11);
    }

    public static class SimplePool<T> implements Pool<T> {

        /* renamed from: a */
        private final Object[] f6046a;

        /* renamed from: b */
        private int f6047b;

        /* renamed from: a */
        private boolean m8126a(T t11) {
            for (int i11 = 0; i11 < this.f6047b; i11++) {
                if (this.f6046a[i11] == t11) {
                    return true;
                }
            }
            return false;
        }

        @Override // cn.fly.tools.utils.FlyPools.Pool
        public T acquire() {
            int i11 = this.f6047b;
            if (i11 > 0) {
                int i12 = i11 - 1;
                try {
                    Object[] objArr = this.f6046a;
                    T t11 = (T) objArr[i12];
                    objArr[i12] = null;
                    this.f6047b = i11 - 1;
                    return t11;
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
            }
            return null;
        }

        public SimplePool(int i11) {
            if (i11 > 0) {
                this.f6046a = new Object[i11];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // cn.fly.tools.utils.FlyPools.Pool
        public boolean release(T t11) {
            if (!m8126a(t11)) {
                int i11 = this.f6047b;
                Object[] objArr = this.f6046a;
                if (i11 < objArr.length) {
                    objArr[i11] = t11;
                    this.f6047b = i11 + 1;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("Already in the pool!");
        }
    }

    public static class SynchronizedPool<T> extends SimplePool<T> {

        /* renamed from: a */
        private final Object f6048a;

        public SynchronizedPool(int i11, Object obj) {
            super(i11);
            this.f6048a = obj;
        }

        @Override // cn.fly.tools.utils.FlyPools.SimplePool, cn.fly.tools.utils.FlyPools.Pool
        public T acquire() {
            T t11;
            synchronized (this.f6048a) {
                t11 = (T) super.acquire();
            }
            return t11;
        }

        @Override // cn.fly.tools.utils.FlyPools.SimplePool, cn.fly.tools.utils.FlyPools.Pool
        public boolean release(T t11) {
            boolean zRelease;
            synchronized (this.f6048a) {
                zRelease = super.release(t11);
            }
            return zRelease;
        }

        public SynchronizedPool(int i11) {
            this(i11, new Object());
        }
    }
}
