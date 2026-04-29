package androidx.window;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class EmptyDecoratorWindowSdk implements WindowSdkExtensionsDecorator {

    @NotNull
    public static final EmptyDecoratorWindowSdk INSTANCE = new EmptyDecoratorWindowSdk();

    @Override // androidx.window.WindowSdkExtensionsDecorator
    @NotNull
    public WindowSdkExtensions decorate(@NotNull WindowSdkExtensions windowSdkExtensions) {
        C35645f0.m144276p(windowSdkExtensions, "windowSdkExtensions");
        return windowSdkExtensions;
    }

    private EmptyDecoratorWindowSdk() {
    }
}
