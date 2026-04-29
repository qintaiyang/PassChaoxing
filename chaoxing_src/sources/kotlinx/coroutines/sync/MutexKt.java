package kotlinx.coroutines.sync;

import kotlin.C35328a1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MutexKt {

    /* renamed from: a */
    @NotNull
    public static final C37063p0 f137543a = new C37063p0("NO_OWNER");

    /* renamed from: b */
    @NotNull
    public static final C37063p0 f137544b = new C37063p0("ALREADY_LOCKED_BY_OWNER");

    /* renamed from: c */
    public static final int f137545c = 0;

    /* renamed from: d */
    public static final int f137546d = 1;

    /* renamed from: e */
    public static final int f137547e = 2;

    /* renamed from: f */
    public static final int f137548f = 0;

    /* renamed from: g */
    public static final int f137549g = 1;

    /* renamed from: h */
    public static final int f137550h = 2;

    /* renamed from: f */
    public static final <T> Object m153116f(InterfaceC37214a interfaceC37214a, Object obj, InterfaceC39199a<? extends T> interfaceC39199a, InterfaceC35446e<? super T> interfaceC35446e) {
        C35639c0.m144234e(0);
        interfaceC37214a.lock(obj, interfaceC35446e);
        C35639c0.m144234e(1);
        try {
            return interfaceC39199a.invoke();
        } finally {
            C35639c0.m144233d(1);
            interfaceC37214a.unlock(obj);
            C35639c0.m144232c(1);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ Object m153117g(InterfaceC37214a interfaceC37214a, Object obj, InterfaceC39199a interfaceC39199a, InterfaceC35446e interfaceC35446e, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = null;
        }
        C35639c0.m144234e(0);
        interfaceC37214a.lock(obj, interfaceC35446e);
        C35639c0.m144234e(1);
        try {
            return interfaceC39199a.invoke();
        } finally {
            C35639c0.m144233d(1);
            interfaceC37214a.unlock(obj);
            C35639c0.m144232c(1);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC37214a m153111a(boolean z11) {
        return new MutexImpl(z11);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC37214a m153112b(boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return m153111a(z11);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m153115e(@NotNull InterfaceC37214a interfaceC37214a, @Nullable Object obj, @NotNull InterfaceC39199a<? extends T> interfaceC39199a, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        MutexKt$withLock$1 mutexKt$withLock$1;
        if (interfaceC35446e instanceof MutexKt$withLock$1) {
            mutexKt$withLock$1 = (MutexKt$withLock$1) interfaceC35446e;
            int i11 = mutexKt$withLock$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                mutexKt$withLock$1.label = i11 - Integer.MIN_VALUE;
            } else {
                mutexKt$withLock$1 = new MutexKt$withLock$1(interfaceC35446e);
            }
        }
        Object obj2 = mutexKt$withLock$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = mutexKt$withLock$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj2);
            mutexKt$withLock$1.L$0 = interfaceC37214a;
            mutexKt$withLock$1.L$1 = obj;
            mutexKt$withLock$1.L$2 = interfaceC39199a;
            mutexKt$withLock$1.label = 1;
            if (interfaceC37214a.lock(obj, mutexKt$withLock$1) == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC39199a = (InterfaceC39199a) mutexKt$withLock$1.L$2;
            obj = mutexKt$withLock$1.L$1;
            interfaceC37214a = (InterfaceC37214a) mutexKt$withLock$1.L$0;
            C35328a1.m140697n(obj2);
        }
        try {
            return interfaceC39199a.invoke();
        } finally {
            C35639c0.m144233d(1);
            interfaceC37214a.unlock(obj);
            C35639c0.m144232c(1);
        }
    }
}
