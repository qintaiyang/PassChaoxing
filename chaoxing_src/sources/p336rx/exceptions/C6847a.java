package p336rx.exceptions;

import java.util.HashSet;
import java.util.List;
import p336rx.AbstractC7139k;
import p336rx.InterfaceC6848f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.exceptions.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6847a {

    /* renamed from: a */
    public static final int f20750a = 25;

    /* renamed from: b */
    public static Throwable m22953b(Throwable th) {
        int i9 = 0;
        while (th.getCause() != null) {
            int i10 = i9 + 1;
            if (i9 >= 25) {
                return new RuntimeException("Stack too deep to get final cause");
            }
            th = th.getCause();
            i9 = i10;
        }
        return th;
    }

    /* renamed from: a */
    public static void m22952a(Throwable th, Throwable th2) {
        HashSet hashSet = new HashSet();
        int i9 = 0;
        while (th.getCause() != null) {
            int i10 = i9 + 1;
            if (i9 >= 25) {
                return;
            }
            th = th.getCause();
            if (!hashSet.contains(th.getCause())) {
                hashSet.add(th.getCause());
                i9 = i10;
            }
        }
        try {
            th.initCause(th2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public static RuntimeException m22954c(Throwable th) {
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        throw new RuntimeException(th);
    }

    /* renamed from: d */
    public static void m22955d(List<? extends Throwable> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (list.size() != 1) {
            throw new CompositeException(list);
        }
        Throwable th = list.get(0);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (!(th instanceof Error)) {
            throw new RuntimeException(th);
        }
        throw ((Error) th);
    }

    /* renamed from: e */
    public static void m22956e(Throwable th) {
        if (th instanceof OnErrorNotImplementedException) {
            throw ((OnErrorNotImplementedException) th);
        }
        if (th instanceof OnErrorFailedException) {
            throw ((OnErrorFailedException) th);
        }
        if (th instanceof OnCompletedFailedException) {
            throw ((OnCompletedFailedException) th);
        }
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public C6847a() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: f */
    public static void m22957f(Throwable th, InterfaceC6848f<?> interfaceC6848f) {
        m22956e(th);
        interfaceC6848f.onError(th);
    }

    /* renamed from: g */
    public static void m22958g(Throwable th, InterfaceC6848f<?> interfaceC6848f, Object obj) {
        m22956e(th);
        interfaceC6848f.onError(OnErrorThrowable.addValueAsLastCause(th, obj));
    }

    /* renamed from: h */
    public static void m22959h(Throwable th, AbstractC7139k<?> abstractC7139k) {
        m22956e(th);
        abstractC7139k.onError(th);
    }

    /* renamed from: i */
    public static void m22960i(Throwable th, AbstractC7139k<?> abstractC7139k, Object obj) {
        m22956e(th);
        abstractC7139k.onError(OnErrorThrowable.addValueAsLastCause(th, obj));
    }
}
