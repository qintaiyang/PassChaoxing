package androidx.window.area;

import androidx.window.extensions.area.ExtensionWindowAreaStatus;
import androidx.window.extensions.core.util.function.Consumer;
import h50.InterfaceC33546d;
import java.util.Collection;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35411r0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.channels.ProduceKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.window.area.WindowAreaControllerImpl$windowAreaInfos$1", m135786f = "WindowAreaControllerImpl.kt", m135787i = {}, m135788l = {94}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class WindowAreaControllerImpl$windowAreaInfos$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super List<? extends WindowAreaInfo>>, InterfaceC35446e<? super C35487h2>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WindowAreaControllerImpl this$0;

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC36823q<? super List<? extends WindowAreaInfo>> interfaceC36823q, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return invoke2((InterfaceC36823q<? super List<WindowAreaInfo>>) interfaceC36823q, interfaceC35446e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowAreaControllerImpl$windowAreaInfos$1(WindowAreaControllerImpl windowAreaControllerImpl, InterfaceC35446e<? super WindowAreaControllerImpl$windowAreaInfos$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = windowAreaControllerImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(WindowAreaControllerImpl windowAreaControllerImpl, InterfaceC36823q interfaceC36823q, Integer status) {
        C35645f0.m144275o(status, "status");
        windowAreaControllerImpl.updateRearDisplayAvailability(status.intValue());
        InterfaceC36825s interfaceC36825sMo151483g = interfaceC36823q.mo151483g();
        Collection collectionValues = windowAreaControllerImpl.currentWindowAreaInfoMap.values();
        C35645f0.m144275o(collectionValues, "currentWindowAreaInfoMap.values");
        interfaceC36825sMo151483g.mo151188e(C35411r0.m143288a6(collectionValues));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(WindowAreaControllerImpl windowAreaControllerImpl, InterfaceC36823q interfaceC36823q, ExtensionWindowAreaStatus extensionWindowAreaStatus) {
        C35645f0.m144275o(extensionWindowAreaStatus, "extensionWindowAreaStatus");
        windowAreaControllerImpl.updateRearDisplayPresentationAvailability(extensionWindowAreaStatus);
        InterfaceC36825s interfaceC36825sMo151483g = interfaceC36823q.mo151483g();
        Collection collectionValues = windowAreaControllerImpl.currentWindowAreaInfoMap.values();
        C35645f0.m144275o(collectionValues, "currentWindowAreaInfoMap.values");
        interfaceC36825sMo151483g.mo151188e(C35411r0.m143288a6(collectionValues));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        WindowAreaControllerImpl$windowAreaInfos$1 windowAreaControllerImpl$windowAreaInfos$1 = new WindowAreaControllerImpl$windowAreaInfos$1(this.this$0, interfaceC35446e);
        windowAreaControllerImpl$windowAreaInfos$1.L$0 = obj;
        return windowAreaControllerImpl$windowAreaInfos$1;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull InterfaceC36823q<? super List<WindowAreaInfo>> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((WindowAreaControllerImpl$windowAreaInfos$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            final WindowAreaControllerImpl windowAreaControllerImpl = this.this$0;
            final Consumer consumer = new Consumer() { // from class: androidx.window.area.h
                @Override // androidx.window.extensions.core.util.function.Consumer
                public final void accept(Object obj2) {
                    WindowAreaControllerImpl$windowAreaInfos$1.invokeSuspend$lambda$0(windowAreaControllerImpl, interfaceC36823q, (Integer) obj2);
                }
            };
            final WindowAreaControllerImpl windowAreaControllerImpl2 = this.this$0;
            final Consumer consumer2 = new Consumer() { // from class: androidx.window.area.i
                @Override // androidx.window.extensions.core.util.function.Consumer
                public final void accept(Object obj2) {
                    WindowAreaControllerImpl$windowAreaInfos$1.invokeSuspend$lambda$1(windowAreaControllerImpl2, interfaceC36823q, (ExtensionWindowAreaStatus) obj2);
                }
            };
            this.this$0.windowAreaComponent.addRearDisplayStatusListener(consumer);
            if (this.this$0.vendorApiLevel > 2) {
                this.this$0.windowAreaComponent.addRearDisplayPresentationStatusListener(consumer2);
            }
            final WindowAreaControllerImpl windowAreaControllerImpl3 = this.this$0;
            InterfaceC39199a<C35487h2> interfaceC39199a = new InterfaceC39199a<C35487h2>() { // from class: androidx.window.area.WindowAreaControllerImpl$windowAreaInfos$1.1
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
                    windowAreaControllerImpl3.windowAreaComponent.removeRearDisplayStatusListener(consumer);
                    if (windowAreaControllerImpl3.vendorApiLevel > 2) {
                        windowAreaControllerImpl3.windowAreaComponent.removeRearDisplayPresentationStatusListener(consumer2);
                    }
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
