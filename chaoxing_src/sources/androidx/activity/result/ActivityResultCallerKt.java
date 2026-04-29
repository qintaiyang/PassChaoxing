package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActivityResultCallerKt {
    @NotNull
    public static final <I, O> ActivityResultLauncher<C35487h2> registerForActivityResult(@NotNull ActivityResultCaller activityResultCaller, @NotNull ActivityResultContract<I, O> contract, I i11, @NotNull ActivityResultRegistry registry, @NotNull final InterfaceC39210l<O, C35487h2> callback) {
        C35645f0.m144276p(activityResultCaller, "<this>");
        C35645f0.m144276p(contract, "contract");
        C35645f0.m144276p(registry, "registry");
        C35645f0.m144276p(callback, "callback");
        return new ActivityResultCallerLauncher(activityResultCaller.registerForActivityResult(contract, registry, new ActivityResultCallback() { // from class: androidx.activity.result.a
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResultCallerKt.registerForActivityResult$lambda$0(callback, obj);
            }
        }), contract, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerForActivityResult$lambda$0(InterfaceC39210l callback, Object obj) {
        C35645f0.m144276p(callback, "$callback");
        callback.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerForActivityResult$lambda$1(InterfaceC39210l callback, Object obj) {
        C35645f0.m144276p(callback, "$callback");
        callback.invoke(obj);
    }

    @NotNull
    public static final <I, O> ActivityResultLauncher<C35487h2> registerForActivityResult(@NotNull ActivityResultCaller activityResultCaller, @NotNull ActivityResultContract<I, O> contract, I i11, @NotNull final InterfaceC39210l<O, C35487h2> callback) {
        C35645f0.m144276p(activityResultCaller, "<this>");
        C35645f0.m144276p(contract, "contract");
        C35645f0.m144276p(callback, "callback");
        return new ActivityResultCallerLauncher(activityResultCaller.registerForActivityResult(contract, new ActivityResultCallback() { // from class: androidx.activity.result.b
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResultCallerKt.registerForActivityResult$lambda$1(callback, obj);
            }
        }), contract, i11);
    }
}
