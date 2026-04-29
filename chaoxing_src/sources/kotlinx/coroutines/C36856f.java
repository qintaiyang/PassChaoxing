package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/BlockingCoroutine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
/* renamed from: kotlinx.coroutines.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36856f<T> extends AbstractC36777a<T> {

    /* renamed from: a */
    @NotNull
    public final Thread f136891a;

    /* renamed from: b */
    @Nullable
    public final AbstractC37091k1 f136892b;

    public C36856f(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Thread thread, @Nullable AbstractC37091k1 abstractC37091k1) {
        super(interfaceC35450i, true, true);
        this.f136891a = thread;
        this.f136892b = abstractC37091k1;
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean isScopedCoroutine() {
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport
    public void afterCompletion(@Nullable Object obj) {
        C35487h2 c35487h2;
        if (!C35645f0.m144267g(Thread.currentThread(), this.f136891a)) {
            Thread thread = this.f136891a;
            AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
            if (abstractC36790bM151149b != null) {
                abstractC36790bM151149b.m151123g(thread);
                c35487h2 = C35487h2.f133515a;
            } else {
                c35487h2 = null;
            }
            if (c35487h2 == null) {
                LockSupport.unpark(thread);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k0 */
    public final T m151753k0() throws Throwable {
        long jProcessNextEvent;
        C35487h2 c35487h2;
        AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
        if (abstractC36790bM151149b != null) {
            abstractC36790bM151149b.m151120d();
        }
        try {
            AbstractC37091k1 abstractC37091k1 = this.f136892b;
            C36796c0 c36796c0 = null;
            if (abstractC37091k1 != null) {
                AbstractC37091k1.incrementUseCount$default(abstractC37091k1, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC37091k1 abstractC37091k12 = this.f136892b;
                    if (abstractC37091k12 != null) {
                        jProcessNextEvent = abstractC37091k12.processNextEvent();
                    } else {
                        jProcessNextEvent = Long.MAX_VALUE;
                    }
                    if (!isCompleted()) {
                        AbstractC36790b abstractC36790bM151149b2 = C36795c.m151149b();
                        if (abstractC36790bM151149b2 != null) {
                            abstractC36790bM151149b2.m151119c(this, jProcessNextEvent);
                            c35487h2 = C35487h2.f133515a;
                        } else {
                            c35487h2 = null;
                        }
                        if (c35487h2 == null) {
                            LockSupport.parkNanos(this, jProcessNextEvent);
                        }
                    } else {
                        AbstractC37091k1 abstractC37091k13 = this.f136892b;
                        if (abstractC37091k13 != null) {
                            AbstractC37091k1.decrementUseCount$default(abstractC37091k13, false, 1, null);
                        }
                        T t11 = (T) C37087j2.m152661h(getState$kotlinx_coroutines_core());
                        if (t11 instanceof C36796c0) {
                            c36796c0 = (C36796c0) t11;
                        }
                        if (c36796c0 == null) {
                            return t11;
                        }
                        throw c36796c0.f136713a;
                    }
                } catch (Throwable th2) {
                    AbstractC37091k1 abstractC37091k14 = this.f136892b;
                    if (abstractC37091k14 != null) {
                        AbstractC37091k1.decrementUseCount$default(abstractC37091k14, false, 1, null);
                    }
                    throw th2;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            cancelCoroutine(interruptedException);
            throw interruptedException;
        } finally {
            AbstractC36790b abstractC36790bM151149b3 = C36795c.m151149b();
            if (abstractC36790bM151149b3 != null) {
                abstractC36790bM151149b3.m151124h();
            }
        }
    }
}
