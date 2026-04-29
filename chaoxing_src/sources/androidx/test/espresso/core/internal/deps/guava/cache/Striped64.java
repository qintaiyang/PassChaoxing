package androidx.test.espresso.core.internal.deps.guava.cache;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
abstract class Striped64 extends Number {
    private static final Unsafe UNSAFE;
    private static final long baseOffset;
    private static final long busyOffset;
    volatile transient long base;
    volatile transient int busy;
    volatile transient Cell[] cells;
    static final ThreadLocal threadHashCode = new ThreadLocal();
    static final Random rng = new Random();
    static final int NCPU = Runtime.getRuntime().availableProcessors();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Cell {
        private static final Unsafe UNSAFE;
        private static final long valueOffset;

        /* renamed from: p0 */
        volatile long f1839p0;

        /* renamed from: p1 */
        volatile long f1840p1;

        /* renamed from: p2 */
        volatile long f1841p2;

        /* renamed from: p3 */
        volatile long f1842p3;

        /* renamed from: p4 */
        volatile long f1843p4;

        /* renamed from: p5 */
        volatile long f1844p5;

        /* renamed from: p6 */
        volatile long f1845p6;

        /* renamed from: q0 */
        volatile long f1846q0;

        /* renamed from: q1 */
        volatile long f1847q1;

        /* renamed from: q2 */
        volatile long f1848q2;

        /* renamed from: q3 */
        volatile long f1849q3;

        /* renamed from: q4 */
        volatile long f1850q4;

        /* renamed from: q5 */
        volatile long f1851q5;

        /* renamed from: q6 */
        volatile long f1852q6;
        volatile long value;

        public final boolean cas(long j11, long j12) {
            return UNSAFE.compareAndSwapLong(this, valueOffset, j11, j12);
        }

        static {
            try {
                Unsafe unsafe = Striped64.getUnsafe();
                UNSAFE = unsafe;
                valueOffset = unsafe.objectFieldOffset(Cell.class.getDeclaredField("value"));
            } catch (Exception e11) {
                throw new Error(e11);
            }
        }

        public Cell(long j11) {
            this.value = j11;
        }
    }

    /* renamed from: fn */
    public abstract long mo2175fn(long j11, long j12);

    static {
        try {
            Unsafe unsafe = getUnsafe();
            UNSAFE = unsafe;
            baseOffset = unsafe.objectFieldOffset(Striped64.class.getDeclaredField("base"));
            busyOffset = unsafe.objectFieldOffset(Striped64.class.getDeclaredField("busy"));
        } catch (Exception e11) {
            throw new Error(e11);
        }
    }

    public final boolean casBase(long j11, long j12) {
        return UNSAFE.compareAndSwapLong(this, baseOffset, j11, j12);
    }

    public final boolean casBusy() {
        return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void retryUpdate(long j11, int[] iArr, boolean z11) {
        int iNextInt;
        int[] iArr2;
        boolean z12;
        int length;
        boolean z13;
        int length2;
        if (iArr == null) {
            iArr2 = new int[1];
            threadHashCode.set(iArr2);
            iNextInt = rng.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr2[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
            iArr2 = iArr;
        }
        int i11 = iNextInt;
        boolean z14 = false;
        boolean z15 = z11;
        while (true) {
            Cell[] cellArr = this.cells;
            if (cellArr != null && (length = cellArr.length) > 0) {
                Cell cell = cellArr[(length - 1) & i11];
                if (cell == null) {
                    if (this.busy == 0) {
                        Cell cell2 = new Cell(j11);
                        if (this.busy == 0 && casBusy()) {
                            try {
                                Cell[] cellArr2 = this.cells;
                                if (cellArr2 == null || (length2 = cellArr2.length) <= 0) {
                                    z13 = false;
                                    if (!z13) {
                                        return;
                                    }
                                } else {
                                    int i12 = (length2 - 1) & i11;
                                    if (cellArr2[i12] == null) {
                                        cellArr2[i12] = cell2;
                                        z13 = true;
                                    }
                                    if (!z13) {
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    z14 = false;
                } else if (z15) {
                    long j12 = cell.value;
                    if (cell.cas(j12, mo2175fn(j12, j11))) {
                        return;
                    }
                    if (length >= NCPU || this.cells != cellArr) {
                        z14 = false;
                    } else if (!z14) {
                        z14 = true;
                    } else if (this.busy == 0 && casBusy()) {
                        try {
                            if (this.cells == cellArr) {
                                Cell[] cellArr3 = new Cell[length + length];
                                for (int i13 = 0; i13 < length; i13++) {
                                    cellArr3[i13] = cellArr[i13];
                                }
                                this.cells = cellArr3;
                            }
                            this.busy = 0;
                            z14 = false;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    z15 = true;
                }
                int i14 = i11 ^ (i11 << 13);
                int i15 = i14 ^ (i14 >>> 17);
                i11 = i15 ^ (i15 << 5);
                iArr2[0] = i11;
            } else if (this.busy == 0 && this.cells == cellArr && casBusy()) {
                try {
                    if (this.cells == cellArr) {
                        Cell[] cellArr4 = new Cell[2];
                        cellArr4[i11 & 1] = new Cell(j11);
                        this.cells = cellArr4;
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        return;
                    }
                } finally {
                }
            } else {
                long j13 = this.base;
                if (casBase(j13, mo2175fn(j13, j11))) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unsafe getUnsafe() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e11) {
                throw new RuntimeException("Could not initialize intrinsics", e11.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: androidx.test.espresso.core.internal.deps.guava.cache.Striped64.1
                @Override // java.security.PrivilegedExceptionAction
                public Unsafe run() throws Exception {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            });
        }
    }
}
