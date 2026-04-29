package androidx.window.core;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class BuildConfig {

    @NotNull
    public static final BuildConfig INSTANCE = new BuildConfig();

    @NotNull
    private static final VerificationMode verificationMode = VerificationMode.QUIET;

    @NotNull
    public final VerificationMode getVerificationMode() {
        return verificationMode;
    }

    private BuildConfig() {
    }
}
