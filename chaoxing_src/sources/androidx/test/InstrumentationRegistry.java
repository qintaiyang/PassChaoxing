package androidx.test;

import android.app.Instrumentation;
import android.content.Context;
import android.os.Bundle;
import p1029vw.InterfaceC40825l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class InstrumentationRegistry {
    private InstrumentationRegistry() {
    }

    @InterfaceC40825l(replacement = "androidx.test.platform.app.InstrumentationRegistry.getArguments()")
    @Deprecated
    public static Bundle getArguments() {
        return androidx.test.platform.app.InstrumentationRegistry.getArguments();
    }

    @Deprecated
    public static Context getContext() {
        return androidx.test.platform.app.InstrumentationRegistry.getInstrumentation().getContext();
    }

    @InterfaceC40825l(replacement = "androidx.test.platform.app.InstrumentationRegistry.getInstrumentation()")
    @Deprecated
    public static Instrumentation getInstrumentation() {
        return androidx.test.platform.app.InstrumentationRegistry.getInstrumentation();
    }

    @Deprecated
    public static Context getTargetContext() {
        return androidx.test.platform.app.InstrumentationRegistry.getInstrumentation().getTargetContext();
    }

    @InterfaceC40825l(replacement = "androidx.test.platform.app.InstrumentationRegistry.registerInstance(instrumentation, arguments)")
    @Deprecated
    public static void registerInstance(Instrumentation instrumentation, Bundle arguments) {
        androidx.test.platform.app.InstrumentationRegistry.registerInstance(instrumentation, arguments);
    }
}
