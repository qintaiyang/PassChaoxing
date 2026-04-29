package androidx.window.core;

import android.util.Log;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AndroidLogger implements Logger {

    @NotNull
    public static final AndroidLogger INSTANCE = new AndroidLogger();

    @Override // androidx.window.core.Logger
    public void debug(@NotNull String tag, @NotNull String message) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(message, "message");
        Log.d(tag, message);
    }

    private AndroidLogger() {
    }
}
