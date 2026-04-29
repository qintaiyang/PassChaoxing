package androidx.window.embedding;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.os.IBinder;
import androidx.annotation.RestrictTo;
import androidx.core.util.Consumer;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.embedding.SplitController;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface EmbeddingBackend {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static InterfaceC39210l<? super EmbeddingBackend, ? extends EmbeddingBackend> decorator = new InterfaceC39210l<EmbeddingBackend, EmbeddingBackend>() { // from class: androidx.window.embedding.EmbeddingBackend$Companion$decorator$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final EmbeddingBackend invoke(@NotNull EmbeddingBackend it) {
                C35645f0.m144276p(it, "it");
                return it;
            }
        };

        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        @NotNull
        public final EmbeddingBackend getInstance(@NotNull Context context) {
            C35645f0.m144276p(context, "context");
            return decorator.invoke(ExtensionEmbeddingBackend.Companion.getInstance(context));
        }

        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final void overrideDecorator(@NotNull EmbeddingBackendDecorator overridingDecorator) {
            C35645f0.m144276p(overridingDecorator, "overridingDecorator");
            decorator = new EmbeddingBackend$Companion$overrideDecorator$1(overridingDecorator);
        }

        @InterfaceC38930o
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final void reset() {
            decorator = new InterfaceC39210l<EmbeddingBackend, EmbeddingBackend>() { // from class: androidx.window.embedding.EmbeddingBackend$Companion$reset$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final EmbeddingBackend invoke(@NotNull EmbeddingBackend it) {
                    C35645f0.m144276p(it, "it");
                    return it;
                }
            };
        }

        private Companion() {
        }
    }

    void addRule(@NotNull EmbeddingRule embeddingRule);

    void addSplitListenerForActivity(@NotNull Activity activity, @NotNull Executor executor, @NotNull Consumer<List<SplitInfo>> consumer);

    @RequiresWindowSdkExtension(version = 2)
    void clearSplitAttributesCalculator();

    @Nullable
    ActivityStack getActivityStack(@NotNull Activity activity);

    @NotNull
    Set<EmbeddingRule> getRules();

    @NotNull
    SplitController.SplitSupportStatus getSplitSupportStatus();

    @RequiresWindowSdkExtension(version = 3)
    void invalidateTopVisibleSplitAttributes();

    boolean isActivityEmbedded(@NotNull Activity activity);

    void removeRule(@NotNull EmbeddingRule embeddingRule);

    void removeSplitListenerForActivity(@NotNull Consumer<List<SplitInfo>> consumer);

    @RequiresWindowSdkExtension(version = 3)
    @NotNull
    ActivityOptions setLaunchingActivityStack(@NotNull ActivityOptions activityOptions, @NotNull IBinder iBinder);

    void setRules(@NotNull Set<? extends EmbeddingRule> set);

    @RequiresWindowSdkExtension(version = 2)
    void setSplitAttributesCalculator(@NotNull InterfaceC39210l<? super SplitAttributesCalculatorParams, SplitAttributes> interfaceC39210l);

    @RequiresWindowSdkExtension(version = 3)
    void updateSplitAttributes(@NotNull SplitInfo splitInfo, @NotNull SplitAttributes splitAttributes);
}
