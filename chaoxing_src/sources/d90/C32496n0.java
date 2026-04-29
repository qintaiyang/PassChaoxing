package d90;

import java.lang.reflect.Field;
import p933rx.internal.util.InterfaceC39920m;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C32496n0 {

    /* renamed from: a */
    public static final Unsafe f125761a;

    /* renamed from: b */
    public static final boolean f125762b;

    static {
        f125762b = System.getProperty("rx.unsafe-disable") != null;
        Unsafe unsafe = null;
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            unsafe = (Unsafe) declaredField.get(null);
        } catch (Throwable unused) {
        }
        f125761a = unsafe;
    }

    /* renamed from: b */
    public static boolean m132329b(Object obj, long j11, int i11, int i12) {
        return f125761a.compareAndSwapInt(obj, j11, i11, i12);
    }

    /* renamed from: c */
    public static int m132330c(Object obj, long j11, int i11) {
        while (true) {
            Unsafe unsafe = f125761a;
            int intVolatile = unsafe.getIntVolatile(obj, j11);
            Object obj2 = obj;
            long j12 = j11;
            if (unsafe.compareAndSwapInt(obj2, j12, intVolatile, intVolatile + i11)) {
                return intVolatile;
            }
            obj = obj2;
            j11 = j12;
        }
    }

    /* renamed from: d */
    public static int m132331d(Object obj, long j11) {
        while (true) {
            Unsafe unsafe = f125761a;
            int intVolatile = unsafe.getIntVolatile(obj, j11);
            Object obj2 = obj;
            long j12 = j11;
            if (unsafe.compareAndSwapInt(obj2, j12, intVolatile, intVolatile + 1)) {
                return intVolatile;
            }
            obj = obj2;
            j11 = j12;
        }
    }

    /* renamed from: e */
    public static int m132332e(Object obj, long j11, int i11) {
        while (true) {
            Unsafe unsafe = f125761a;
            int intVolatile = unsafe.getIntVolatile(obj, j11);
            Object obj2 = obj;
            long j12 = j11;
            int i12 = i11;
            if (unsafe.compareAndSwapInt(obj2, j12, intVolatile, i12)) {
                return intVolatile;
            }
            obj = obj2;
            j11 = j12;
            i11 = i12;
        }
    }

    /* renamed from: f */
    public static boolean m132333f() {
        return (f125761a == null || f125762b) ? false : true;
    }

    public C32496n0() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static long m132328a(Class<?> cls, String str) throws NoSuchFieldException {
        try {
            return f125761a.objectFieldOffset(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e11) {
            InternalError internalError = new InternalError();
            internalError.initCause(e11);
            throw internalError;
        }
    }
}
