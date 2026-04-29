package kotlinx.coroutines.sync;

import androidx.concurrent.futures.C0995a;
import h50.C33548f;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.C37124r;
import kotlinx.coroutines.C37125r0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC37014g1;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37113o3;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.internal.AbstractC37057m0;
import kotlinx.coroutines.selects.C37202h;
import kotlinx.coroutines.selects.InterfaceC37201g;
import kotlinx.coroutines.selects.InterfaceC37204j;
import kotlinx.coroutines.selects.InterfaceC37205k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n332#2,12:311\n1#3:323\n*S KotlinDebug\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n*L\n175#1:311,12\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MutexImpl extends SemaphoreImpl implements InterfaceC37214a {

    /* renamed from: i */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137535i = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "owner");

    /* renamed from: h */
    @NotNull
    public final InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<Throwable, C35487h2>> f137536h;

    @InterfaceC38939x
    @Nullable
    private volatile Object owner;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$CancellableContinuationWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
    public final class CancellableContinuationWithOwner implements InterfaceC37109o<C35487h2>, InterfaceC37113o3 {

        /* renamed from: a */
        @InterfaceC38922g
        @NotNull
        public final C37114p<C35487h2> f137537a;

        /* renamed from: b */
        @InterfaceC38922g
        @Nullable
        public final Object f137538b;

        @Override // kotlinx.coroutines.InterfaceC37113o3
        public void invokeOnCancellation(@NotNull AbstractC37057m0<?> abstractC37057m0, int i11) {
            this.f137537a.invokeOnCancellation(abstractC37057m0, i11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CancellableContinuationWithOwner(@NotNull C37114p<? super C35487h2> c37114p, @Nullable Object obj) {
            this.f137537a = c37114p;
            this.f137538b = obj;
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        @InterfaceC37170s1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void resumeUndispatched(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull C35487h2 c35487h2) {
            this.f137537a.resumeUndispatched(coroutineDispatcher, c35487h2);
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        @InterfaceC37239y1
        @Nullable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Object tryResume(@NotNull C35487h2 c35487h2, @Nullable Object obj) {
            return this.f137537a.tryResume(c35487h2, obj);
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        public boolean cancel(@Nullable Throwable th2) {
            return this.f137537a.cancel(th2);
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        @InterfaceC37239y1
        public void completeResume(@NotNull Object obj) {
            this.f137537a.completeResume(obj);
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        @Nullable
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object tryResume(@NotNull C35487h2 c35487h2, @Nullable Object obj, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
            final MutexImpl mutexImpl = MutexImpl.this;
            Object objTryResume = this.f137537a.tryResume(c35487h2, obj, new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$tryResume$token$1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                    invoke2(th2);
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Throwable th2) {
                    MutexImpl.f137535i.set(mutexImpl, this.f137538b);
                    mutexImpl.unlock(this.f137538b);
                }
            });
            if (objTryResume != null) {
                MutexImpl.f137535i.set(MutexImpl.this, this.f137538b);
            }
            return objTryResume;
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        @NotNull
        public InterfaceC35450i getContext() {
            return this.f137537a.getContext();
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        @InterfaceC37239y1
        public void initCancellability() {
            this.f137537a.initCancellability();
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        public void invokeOnCancellation(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
            this.f137537a.invokeOnCancellation(interfaceC39210l);
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        public boolean isActive() {
            return this.f137537a.isActive();
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        public boolean isCancelled() {
            return this.f137537a.isCancelled();
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        public boolean isCompleted() {
            return this.f137537a.isCompleted();
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        @InterfaceC37170s1
        public void resumeUndispatchedWithException(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull Throwable th2) {
            this.f137537a.resumeUndispatchedWithException(coroutineDispatcher, th2);
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        public void resumeWith(@NotNull Object obj) {
            this.f137537a.resumeWith(obj);
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        @InterfaceC37239y1
        @Nullable
        public Object tryResumeWithException(@NotNull Throwable th2) {
            return this.f137537a.tryResumeWithException(th2);
        }

        @Override // kotlinx.coroutines.InterfaceC37109o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void resume(@NotNull C35487h2 c35487h2, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
            MutexImpl.f137535i.set(MutexImpl.this, this.f137538b);
            C37114p<C35487h2> c37114p = this.f137537a;
            final MutexImpl mutexImpl = MutexImpl.this;
            c37114p.resume(c35487h2, new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$resume$2
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                    invoke2(th2);
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Throwable th2) {
                    mutexImpl.unlock(this.f137538b);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$SelectInstanceWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
    /* renamed from: kotlinx.coroutines.sync.MutexImpl$a */
    public final class C37212a<Q> implements InterfaceC37205k<Q> {

        /* renamed from: a */
        @InterfaceC38922g
        @NotNull
        public final InterfaceC37205k<Q> f137540a;

        /* renamed from: b */
        @InterfaceC38922g
        @Nullable
        public final Object f137541b;

        public C37212a(@NotNull InterfaceC37205k<Q> interfaceC37205k, @Nullable Object obj) {
            this.f137540a = interfaceC37205k;
            this.f137541b = obj;
        }

        @Override // kotlinx.coroutines.selects.InterfaceC37204j
        @NotNull
        public InterfaceC35450i getContext() {
            return this.f137540a.getContext();
        }

        @Override // kotlinx.coroutines.selects.InterfaceC37204j
        /* renamed from: h */
        public void mo153044h(@NotNull InterfaceC37014g1 interfaceC37014g1) {
            this.f137540a.mo153044h(interfaceC37014g1);
        }

        @Override // kotlinx.coroutines.InterfaceC37113o3
        public void invokeOnCancellation(@NotNull AbstractC37057m0<?> abstractC37057m0, int i11) {
            this.f137540a.invokeOnCancellation(abstractC37057m0, i11);
        }

        @Override // kotlinx.coroutines.selects.InterfaceC37204j
        /* renamed from: k */
        public boolean mo153046k(@NotNull Object obj, @Nullable Object obj2) {
            boolean zMo153046k = this.f137540a.mo153046k(obj, obj2);
            MutexImpl mutexImpl = MutexImpl.this;
            if (zMo153046k) {
                MutexImpl.f137535i.set(mutexImpl, this.f137541b);
            }
            return zMo153046k;
        }

        @Override // kotlinx.coroutines.selects.InterfaceC37204j
        /* renamed from: g */
        public void mo153043g(@Nullable Object obj) {
            MutexImpl.f137535i.set(MutexImpl.this, this.f137541b);
            this.f137540a.mo153043g(obj);
        }
    }

    public MutexImpl(boolean z11) {
        super(1, z11 ? 1 : 0);
        this.owner = z11 ? null : MutexKt.f137543a;
        this.f137536h = new InterfaceC39215q<InterfaceC37204j<?>, Object, Object, InterfaceC39210l<? super Throwable, ? extends C35487h2>>() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1
            {
                super(3);
            }

            @Override // q50.InterfaceC39215q
            @NotNull
            public final InterfaceC39210l<Throwable, C35487h2> invoke(@NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable final Object obj, @Nullable Object obj2) {
                final MutexImpl mutexImpl = this.this$0;
                return new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1.1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                        invoke2(th2);
                        return C35487h2.f133515a;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull Throwable th2) {
                        mutexImpl.unlock(obj);
                    }
                };
            }
        };
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    @NotNull
    public InterfaceC37201g<Object, InterfaceC37214a> getOnLock() {
        MutexImpl$onLock$1 mutexImpl$onLock$1 = MutexImpl$onLock$1.INSTANCE;
        C35645f0.m144274n(mutexImpl$onLock$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        InterfaceC39215q interfaceC39215q = (InterfaceC39215q) C35679w0.m144486q(mutexImpl$onLock$1, 3);
        MutexImpl$onLock$2 mutexImpl$onLock$2 = MutexImpl$onLock$2.INSTANCE;
        C35645f0.m144274n(mutexImpl$onLock$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new C37202h(this, interfaceC39215q, (InterfaceC39215q) C35679w0.m144486q(mutexImpl$onLock$2, 3), this.f137536h);
    }

    @NotNull
    public String toString() {
        return "Mutex@" + C37125r0.m152749b(this) + "[isLocked=" + isLocked() + ",owner=" + f137535i.get(this) + ']';
    }

    /* renamed from: w */
    public void m153105w(@NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj) {
        if (obj != null && holdsLock(obj)) {
            interfaceC37204j.mo153043g(MutexKt.f137544b);
        } else {
            C35645f0.m144274n(interfaceC37204j, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
            m153130m(new C37212a((InterfaceC37205k) interfaceC37204j, obj), obj);
        }
    }

    /* renamed from: t */
    public static /* synthetic */ Object m153101t(MutexImpl mutexImpl, Object obj, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        if (mutexImpl.tryLock(obj)) {
            return C35487h2.f133515a;
        }
        Object objM153103u = mutexImpl.m153103u(obj, interfaceC35446e);
        if (objM153103u == C35460b.m143544l()) {
            return objM153103u;
        }
        return C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    public boolean holdsLock(@NotNull Object obj) {
        if (m153102s(obj) == 1) {
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    public boolean isLocked() {
        if (mo153122b() == 0) {
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    @Nullable
    public Object lock(@Nullable Object obj, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m153101t(this, obj, interfaceC35446e);
    }

    /* renamed from: s */
    public final int m153102s(Object obj) {
        while (isLocked()) {
            Object obj2 = f137535i.get(this);
            if (obj2 != MutexKt.f137543a) {
                if (obj2 == obj) {
                    return 1;
                }
                return 2;
            }
        }
        return 0;
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    public boolean tryLock(@Nullable Object obj) {
        int iM153106x = m153106x(obj);
        if (iM153106x == 0) {
            return true;
        }
        if (iM153106x != 1) {
            if (iM153106x != 2) {
                throw new IllegalStateException("unexpected");
            }
            throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
        }
        return false;
    }

    /* renamed from: u */
    public final Object m153103u(Object obj, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C37114p c37114pM152743b = C37124r.m152743b(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e));
        try {
            m153125g(new CancellableContinuationWithOwner(c37114pM152743b, obj));
            Object result = c37114pM152743b.getResult();
            if (result == C35460b.m143544l()) {
                C33548f.m135800c(interfaceC35446e);
            }
            if (result == C35460b.m143544l()) {
                return result;
            }
            return C35487h2.f133515a;
        } catch (Throwable th2) {
            c37114pM152743b.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37214a
    public void unlock(@Nullable Object obj) {
        while (isLocked()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137535i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 != MutexKt.f137543a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (C0995a.m1537a(atomicReferenceFieldUpdater, this, obj2, MutexKt.f137543a)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @Nullable
    /* renamed from: v */
    public Object m153104v(@Nullable Object obj, @Nullable Object obj2) {
        if (!C35645f0.m144267g(obj2, MutexKt.f137544b)) {
            return this;
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    /* renamed from: x */
    public final int m153106x(Object obj) {
        while (!mo153121a()) {
            if (obj == null) {
                return 1;
            }
            int iM153102s = m153102s(obj);
            if (iM153102s == 1) {
                return 2;
            }
            if (iM153102s == 2) {
                return 1;
            }
        }
        f137535i.set(this, obj);
        return 0;
    }

    /* renamed from: r */
    public static /* synthetic */ void m153100r() {
    }
}
