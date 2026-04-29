package kotlinx.coroutines.sync;

import kotlin.C35328a1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlinx.coroutines.internal.C37063p0;
import kotlinx.coroutines.internal.C37073u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SemaphoreKt {

    /* renamed from: a */
    public static final int f137558a = C37073u0.m152582e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* renamed from: b */
    @NotNull
    public static final C37063p0 f137559b = new C37063p0("PERMIT");

    /* renamed from: c */
    @NotNull
    public static final C37063p0 f137560c = new C37063p0("TAKEN");

    /* renamed from: d */
    @NotNull
    public static final C37063p0 f137561d = new C37063p0("BROKEN");

    /* renamed from: e */
    @NotNull
    public static final C37063p0 f137562e = new C37063p0("CANCELLED");

    /* renamed from: f */
    public static final int f137563f = C37073u0.m152582e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* renamed from: l */
    public static final <T> Object m153144l(InterfaceC37215b interfaceC37215b, InterfaceC39199a<? extends T> interfaceC39199a, InterfaceC35446e<? super T> interfaceC35446e) {
        C35639c0.m144234e(0);
        interfaceC37215b.mo153123c(interfaceC35446e);
        C35639c0.m144234e(1);
        try {
            return interfaceC39199a.invoke();
        } finally {
            C35639c0.m144233d(1);
            interfaceC37215b.release();
            C35639c0.m144232c(1);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC37215b m153133a(int i11, int i12) {
        return new SemaphoreImpl(i11, i12);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC37215b m153134b(int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return m153133a(i11, i12);
    }

    /* renamed from: j */
    public static final C37216c m153142j(long j11, C37216c c37216c) {
        return new C37216c(j11, c37216c, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m153143k(@NotNull InterfaceC37215b interfaceC37215b, @NotNull InterfaceC39199a<? extends T> interfaceC39199a, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        SemaphoreKt$withPermit$1 semaphoreKt$withPermit$1;
        if (interfaceC35446e instanceof SemaphoreKt$withPermit$1) {
            semaphoreKt$withPermit$1 = (SemaphoreKt$withPermit$1) interfaceC35446e;
            int i11 = semaphoreKt$withPermit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                semaphoreKt$withPermit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                semaphoreKt$withPermit$1 = new SemaphoreKt$withPermit$1(interfaceC35446e);
            }
        }
        Object obj = semaphoreKt$withPermit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = semaphoreKt$withPermit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            semaphoreKt$withPermit$1.L$0 = interfaceC37215b;
            semaphoreKt$withPermit$1.L$1 = interfaceC39199a;
            semaphoreKt$withPermit$1.label = 1;
            if (interfaceC37215b.mo153123c(semaphoreKt$withPermit$1) == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC39199a = (InterfaceC39199a) semaphoreKt$withPermit$1.L$1;
            interfaceC37215b = (InterfaceC37215b) semaphoreKt$withPermit$1.L$0;
            C35328a1.m140697n(obj);
        }
        try {
            return interfaceC39199a.invoke();
        } finally {
            C35639c0.m144233d(1);
            interfaceC37215b.release();
            C35639c0.m144232c(1);
        }
    }
}
