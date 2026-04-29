package d90;

import java.lang.reflect.Field;
import p336rx.internal.util.InterfaceC7137m;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5761n0 {

    /* renamed from: a */
    public static final Unsafe f17986a;

    /* renamed from: b */
    public static final boolean f17987b;

    static {
        f17987b = System.getProperty("rx.unsafe-disable") != null;
        Unsafe unsafe = null;
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            unsafe = (Unsafe) declaredField.get(null);
        } catch (Throwable unused) {
        }
        f17986a = unsafe;
    }

    /* renamed from: b */
    public static boolean m19311b(Object obj, long j9, int i9, int i10) {
        return f17986a.compareAndSwapInt(obj, j9, i9, i10);
    }

    /* renamed from: c */
    public static int m19312c(Object obj, long j9, int i9) {
        while (true) {
            Unsafe unsafe = f17986a;
            int intVolatile = unsafe.getIntVolatile(obj, j9);
            Object obj2 = obj;
            long j10 = j9;
            if (unsafe.compareAndSwapInt(obj2, j10, intVolatile, intVolatile + i9)) {
                return intVolatile;
            }
            obj = obj2;
            j9 = j10;
        }
    }

    /* renamed from: d */
    public static int m19313d(Object obj, long j9) {
        while (true) {
            Unsafe unsafe = f17986a;
            int intVolatile = unsafe.getIntVolatile(obj, j9);
            Object obj2 = obj;
            long j10 = j9;
            if (unsafe.compareAndSwapInt(obj2, j10, intVolatile, intVolatile + 1)) {
                return intVolatile;
            }
            obj = obj2;
            j9 = j10;
        }
    }

    /* renamed from: e */
    public static int m19314e(Object obj, long j9, int i9) {
        while (true) {
            Unsafe unsafe = f17986a;
            int intVolatile = unsafe.getIntVolatile(obj, j9);
            Object obj2 = obj;
            long j10 = j9;
            int i10 = i9;
            if (unsafe.compareAndSwapInt(obj2, j10, intVolatile, i10)) {
                return intVolatile;
            }
            obj = obj2;
            j9 = j10;
            i9 = i10;
        }
    }

    /* renamed from: f */
    public static boolean m19315f() {
        return (f17986a == null || f17987b) ? false : true;
    }

    public C5761n0() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static long m19310a(Class<?> cls, String str) throws NoSuchFieldException {
        try {
            return f17986a.objectFieldOffset(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e10) {
            InternalError internalError = new InternalError();
            internalError.initCause(e10);
            throw internalError;
        }
    }
}
