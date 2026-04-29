package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.core.util.Consumer;
import androidx.profileinstaller.ExecutorC1856c;
import androidx.window.layout.adapter.WindowBackend;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36951e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class WindowInfoTrackerImpl implements WindowInfoTracker {

    @NotNull
    private final WindowBackend windowBackend;

    @NotNull
    private final WindowMetricsCalculator windowMetricsCalculator;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", m135786f = "WindowInfoTrackerImpl.kt", m135787i = {}, m135788l = {50}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1 */
    public static final class C25801 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super WindowLayoutInfo>, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25801(Context context, InterfaceC35446e<? super C25801> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C25801 c25801 = WindowInfoTrackerImpl.this.new C25801(this.$context, interfaceC35446e);
            c25801.L$0 = obj;
            return c25801;
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC36823q<? super WindowLayoutInfo> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C25801) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
                final InterfaceC36823q interfaceC36823q = (InterfaceC36823q) this.L$0;
                final Consumer<WindowLayoutInfo> consumer = new Consumer() { // from class: androidx.window.layout.b
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj2) {
                        interfaceC36823q.mo151188e((WindowLayoutInfo) obj2);
                    }
                };
                WindowInfoTrackerImpl.this.windowBackend.registerLayoutChangeCallback(this.$context, new ExecutorC1856c(), consumer);
                final WindowInfoTrackerImpl windowInfoTrackerImpl = WindowInfoTrackerImpl.this;
                InterfaceC39199a<C35487h2> interfaceC39199a = new InterfaceC39199a<C35487h2>() { // from class: androidx.window.layout.WindowInfoTrackerImpl.windowLayoutInfo.1.2
                    @Override // q50.InterfaceC39199a
                    public /* bridge */ /* synthetic */ C35487h2 invoke() {
                        invoke2();
                        return C35487h2.f133515a;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        windowInfoTrackerImpl.windowBackend.unregisterLayoutChangeCallback(consumer);
                    }
                };
                this.label = 1;
                if (ProduceKt.m151448a(interfaceC36823q, interfaceC39199a, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2", m135786f = "WindowInfoTrackerImpl.kt", m135787i = {}, m135788l = {63}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2 */
    public static final class C25812 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super WindowLayoutInfo>, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ Activity $activity;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25812(Activity activity, InterfaceC35446e<? super C25812> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C25812 c25812 = WindowInfoTrackerImpl.this.new C25812(this.$activity, interfaceC35446e);
            c25812.L$0 = obj;
            return c25812;
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC36823q<? super WindowLayoutInfo> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C25812) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
                final InterfaceC36823q interfaceC36823q = (InterfaceC36823q) this.L$0;
                final Consumer<WindowLayoutInfo> consumer = new Consumer() { // from class: androidx.window.layout.c
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj2) {
                        interfaceC36823q.mo151188e((WindowLayoutInfo) obj2);
                    }
                };
                WindowInfoTrackerImpl.this.windowBackend.registerLayoutChangeCallback(this.$activity, new ExecutorC1856c(), consumer);
                final WindowInfoTrackerImpl windowInfoTrackerImpl = WindowInfoTrackerImpl.this;
                InterfaceC39199a<C35487h2> interfaceC39199a = new InterfaceC39199a<C35487h2>() { // from class: androidx.window.layout.WindowInfoTrackerImpl.windowLayoutInfo.2.2
                    @Override // q50.InterfaceC39199a
                    public /* bridge */ /* synthetic */ C35487h2 invoke() {
                        invoke2();
                        return C35487h2.f133515a;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        windowInfoTrackerImpl.windowBackend.unregisterLayoutChangeCallback(consumer);
                    }
                };
                this.label = 1;
                if (ProduceKt.m151448a(interfaceC36823q, interfaceC39199a, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    @Override // androidx.window.layout.WindowInfoTracker
    @NotNull
    public InterfaceC36951e<WindowLayoutInfo> windowLayoutInfo(@NotNull Context context) {
        C35645f0.m144276p(context, "context");
        return C36953g.m152114O0(C36953g.m152211s(new C25801(context, null)), C36829d1.m151623e());
    }

    public WindowInfoTrackerImpl(@NotNull WindowMetricsCalculator windowMetricsCalculator, @NotNull WindowBackend windowBackend) {
        C35645f0.m144276p(windowMetricsCalculator, "windowMetricsCalculator");
        C35645f0.m144276p(windowBackend, "windowBackend");
        this.windowMetricsCalculator = windowMetricsCalculator;
        this.windowBackend = windowBackend;
    }

    @Override // androidx.window.layout.WindowInfoTracker
    @NotNull
    public InterfaceC36951e<WindowLayoutInfo> windowLayoutInfo(@NotNull Activity activity) {
        C35645f0.m144276p(activity, "activity");
        return C36953g.m152114O0(C36953g.m152211s(new C25812(activity, null)), C36829d1.m151623e());
    }
}
