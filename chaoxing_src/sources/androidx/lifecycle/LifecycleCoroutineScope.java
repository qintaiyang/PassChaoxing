package androidx.lifecycle;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class LifecycleCoroutineScope implements InterfaceC37110o0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", m135786f = "Lifecycle.kt", m135787i = {}, m135788l = {337}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1 */
    public static final class C16961 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16961(InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C16961> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$block = interfaceC39214p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            return LifecycleCoroutineScope.this.new C16961(this.$block, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C16961) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> interfaceC39214p = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenCreated(lifecycle$lifecycle_common, interfaceC39214p, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", m135786f = "Lifecycle.kt", m135787i = {}, m135788l = {375}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1 */
    public static final class C16971 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16971(InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C16971> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$block = interfaceC39214p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            return LifecycleCoroutineScope.this.new C16971(this.$block, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C16971) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> interfaceC39214p = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenResumed(lifecycle$lifecycle_common, interfaceC39214p, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", m135786f = "Lifecycle.kt", m135787i = {}, m135788l = {356}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1 */
    public static final class C16981 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16981(InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C16981> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$block = interfaceC39214p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            return LifecycleCoroutineScope.this.new C16981(this.$block, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C16981) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> interfaceC39214p = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenStarted(lifecycle$lifecycle_common, interfaceC39214p, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    @NotNull
    public abstract Lifecycle getLifecycle$lifecycle_common();

    @InterfaceC35700o(message = "launchWhenCreated is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.CREATED.")
    @NotNull
    public final InterfaceC36798c2 launchWhenCreated(@NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> block) {
        C35645f0.m144276p(block, "block");
        return C37084j.m152652f(this, null, null, new C16961(block, null), 3, null);
    }

    @InterfaceC35700o(message = "launchWhenResumed is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.RESUMED.")
    @NotNull
    public final InterfaceC36798c2 launchWhenResumed(@NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> block) {
        C35645f0.m144276p(block, "block");
        return C37084j.m152652f(this, null, null, new C16971(block, null), 3, null);
    }

    @InterfaceC35700o(message = "launchWhenStarted is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.STARTED.")
    @NotNull
    public final InterfaceC36798c2 launchWhenStarted(@NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> block) {
        C35645f0.m144276p(block, "block");
        return C37084j.m152652f(this, null, null, new C16981(block, null), 3, null);
    }
}
