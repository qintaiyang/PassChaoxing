package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import androidx.core.util.Consumer;
import androidx.profileinstaller.ExecutorC1856c;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.core.ExperimentalWindowApi;
import h50.InterfaceC33546d;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36951e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SplitController {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final boolean sDebug = false;

    @NotNull
    private final EmbeddingBackend embeddingBackend;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @InterfaceC38930o
        @NotNull
        public final SplitController getInstance(@NotNull Context context) {
            C35645f0.m144276p(context, "context");
            return new SplitController(EmbeddingBackend.Companion.getInstance(context));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SplitSupportStatus {
        private final int rawValue;

        @NotNull
        public static final Companion Companion = new Companion(null);

        @InterfaceC38922g
        @NotNull
        public static final SplitSupportStatus SPLIT_AVAILABLE = new SplitSupportStatus(0);

        @InterfaceC38922g
        @NotNull
        public static final SplitSupportStatus SPLIT_UNAVAILABLE = new SplitSupportStatus(1);

        @InterfaceC38922g
        @NotNull
        public static final SplitSupportStatus SPLIT_ERROR_PROPERTY_NOT_DECLARED = new SplitSupportStatus(2);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        @NotNull
        public String toString() {
            int i11 = this.rawValue;
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? "UNKNOWN" : "SplitSupportStatus: ERROR_SPLIT_PROPERTY_NOT_DECLARED" : "SplitSupportStatus: UNAVAILABLE" : "SplitSupportStatus: AVAILABLE";
        }

        private SplitSupportStatus(int i11) {
            this.rawValue = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.window.embedding.SplitController$splitInfoList$1", m135786f = "SplitController.kt", m135787i = {}, m135788l = {64}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.window.embedding.SplitController$splitInfoList$1 */
    public static final class C25551 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super List<? extends SplitInfo>>, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ Activity $activity;
        private /* synthetic */ Object L$0;
        int label;

        @Override // q50.InterfaceC39214p
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC36823q<? super List<? extends SplitInfo>> interfaceC36823q, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return invoke2((InterfaceC36823q<? super List<SplitInfo>>) interfaceC36823q, interfaceC35446e);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25551(Activity activity, InterfaceC35446e<? super C25551> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C25551 c25551 = SplitController.this.new C25551(this.$activity, interfaceC35446e);
            c25551.L$0 = obj;
            return c25551;
        }

        @Nullable
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull InterfaceC36823q<? super List<SplitInfo>> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C25551) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
                final Consumer<List<SplitInfo>> consumer = new Consumer() { // from class: androidx.window.embedding.q
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj2) {
                        interfaceC36823q.mo151188e((List) obj2);
                    }
                };
                SplitController.this.embeddingBackend.addSplitListenerForActivity(this.$activity, new ExecutorC1856c(), consumer);
                final SplitController splitController = SplitController.this;
                InterfaceC39199a<C35487h2> interfaceC39199a = new InterfaceC39199a<C35487h2>() { // from class: androidx.window.embedding.SplitController.splitInfoList.1.2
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
                        splitController.embeddingBackend.removeSplitListenerForActivity(consumer);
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

    public SplitController(@NotNull EmbeddingBackend embeddingBackend) {
        C35645f0.m144276p(embeddingBackend, "embeddingBackend");
        this.embeddingBackend = embeddingBackend;
    }

    @InterfaceC38930o
    @NotNull
    public static final SplitController getInstance(@NotNull Context context) {
        return Companion.getInstance(context);
    }

    @RequiresWindowSdkExtension(version = 2)
    public final void clearSplitAttributesCalculator() {
        this.embeddingBackend.clearSplitAttributesCalculator();
    }

    @NotNull
    public final SplitSupportStatus getSplitSupportStatus() {
        return this.embeddingBackend.getSplitSupportStatus();
    }

    @ExperimentalWindowApi
    @RequiresWindowSdkExtension(version = 3)
    public final void invalidateTopVisibleSplitAttributes() {
        this.embeddingBackend.invalidateTopVisibleSplitAttributes();
    }

    @RequiresWindowSdkExtension(version = 2)
    public final void setSplitAttributesCalculator(@NotNull InterfaceC39210l<? super SplitAttributesCalculatorParams, SplitAttributes> calculator) {
        C35645f0.m144276p(calculator, "calculator");
        this.embeddingBackend.setSplitAttributesCalculator(calculator);
    }

    @NotNull
    public final InterfaceC36951e<List<SplitInfo>> splitInfoList(@NotNull Activity activity) {
        C35645f0.m144276p(activity, "activity");
        return C36953g.m152211s(new C25551(activity, null));
    }

    @ExperimentalWindowApi
    @RequiresWindowSdkExtension(version = 3)
    public final void updateSplitAttributes(@NotNull SplitInfo splitInfo, @NotNull SplitAttributes splitAttributes) {
        C35645f0.m144276p(splitInfo, "splitInfo");
        C35645f0.m144276p(splitAttributes, "splitAttributes");
        this.embeddingBackend.updateSplitAttributes(splitInfo, splitAttributes);
    }
}
