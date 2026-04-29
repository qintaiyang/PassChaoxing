package androidx.window.area.reflectionguard;

import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import androidx.window.reflection.ReflectionUtils;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class WindowAreaComponentValidator {

    @NotNull
    public static final WindowAreaComponentValidator INSTANCE = new WindowAreaComponentValidator();

    public final boolean isExtensionWindowAreaPresentationValid$window_release(@NotNull Class<?> extensionWindowAreaPresentation, int i11) {
        C35645f0.m144276p(extensionWindowAreaPresentation, "extensionWindowAreaPresentation");
        if (i11 <= 2) {
            return false;
        }
        return ReflectionUtils.INSTANCE.validateImplementation$window_release(extensionWindowAreaPresentation, ExtensionWindowAreaPresentation.class);
    }

    public final boolean isExtensionWindowAreaStatusValid$window_release(@NotNull Class<?> extensionWindowAreaStatus, int i11) {
        C35645f0.m144276p(extensionWindowAreaStatus, "extensionWindowAreaStatus");
        if (i11 <= 1) {
            return false;
        }
        return ReflectionUtils.INSTANCE.validateImplementation$window_release(extensionWindowAreaStatus, ExtensionWindowAreaStatusRequirements.class);
    }

    public final boolean isWindowAreaComponentValid$window_release(@NotNull Class<?> windowAreaComponent, int i11) {
        C35645f0.m144276p(windowAreaComponent, "windowAreaComponent");
        if (i11 <= 1) {
            return false;
        }
        return i11 == 2 ? ReflectionUtils.INSTANCE.validateImplementation$window_release(windowAreaComponent, WindowAreaComponentApi2Requirements.class) : ReflectionUtils.INSTANCE.validateImplementation$window_release(windowAreaComponent, WindowAreaComponentApi3Requirements.class);
    }

    private WindowAreaComponentValidator() {
    }
}
