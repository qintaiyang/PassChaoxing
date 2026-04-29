package p933rx.exceptions;

import java.util.HashSet;
import java.util.List;
import p933rx.AbstractC39922k;
import p933rx.InterfaceC39631f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.exceptions.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39630a {

    /* renamed from: a */
    public static final int f143974a = 25;

    /* renamed from: b */
    public static Throwable m161399b(Throwable th2) {
        int i11 = 0;
        while (th2.getCause() != null) {
            int i12 = i11 + 1;
            if (i11 >= 25) {
                return new RuntimeException("Stack too deep to get final cause");
            }
            th2 = th2.getCause();
            i11 = i12;
        }
        return th2;
    }

    /* renamed from: a */
    public static void m161398a(Throwable th2, Throwable th3) {
        HashSet hashSet = new HashSet();
        int i11 = 0;
        while (th2.getCause() != null) {
            int i12 = i11 + 1;
            if (i11 >= 25) {
                return;
            }
            th2 = th2.getCause();
            if (!hashSet.contains(th2.getCause())) {
                hashSet.add(th2.getCause());
                i11 = i12;
            }
        }
        try {
            th2.initCause(th3);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public static RuntimeException m161400c(Throwable th2) {
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
        if (th2 instanceof Error) {
            throw ((Error) th2);
        }
        throw new RuntimeException(th2);
    }

    /* renamed from: d */
    public static void m161401d(List<? extends Throwable> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (list.size() != 1) {
            throw new CompositeException(list);
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
        if (!(th2 instanceof Error)) {
            throw new RuntimeException(th2);
        }
        throw ((Error) th2);
    }

    /* renamed from: e */
    public static void m161402e(Throwable th2) {
        if (th2 instanceof OnErrorNotImplementedException) {
            throw ((OnErrorNotImplementedException) th2);
        }
        if (th2 instanceof OnErrorFailedException) {
            throw ((OnErrorFailedException) th2);
        }
        if (th2 instanceof OnCompletedFailedException) {
            throw ((OnCompletedFailedException) th2);
        }
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    public C39630a() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: f */
    public static void m161403f(Throwable th2, InterfaceC39631f<?> interfaceC39631f) {
        m161402e(th2);
        interfaceC39631f.onError(th2);
    }

    /* renamed from: g */
    public static void m161404g(Throwable th2, InterfaceC39631f<?> interfaceC39631f, Object obj) {
        m161402e(th2);
        interfaceC39631f.onError(OnErrorThrowable.addValueAsLastCause(th2, obj));
    }

    /* renamed from: h */
    public static void m161405h(Throwable th2, AbstractC39922k<?> abstractC39922k) {
        m161402e(th2);
        abstractC39922k.onError(th2);
    }

    /* renamed from: i */
    public static void m161406i(Throwable th2, AbstractC39922k<?> abstractC39922k, Object obj) {
        m161402e(th2);
        abstractC39922k.onError(OnErrorThrowable.addValueAsLastCause(th2, obj));
    }
}
