package androidx.test.core.app;

import androidx.test.internal.platform.ServiceLoaderWrapper;
import androidx.test.internal.platform.p024os.ControlledLooper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class ActivityScenario$$ExternalSyntheticLambda1 implements ServiceLoaderWrapper.Factory {
    public static final /* synthetic */ ActivityScenario$$ExternalSyntheticLambda1 INSTANCE = new ActivityScenario$$ExternalSyntheticLambda1();

    private /* synthetic */ ActivityScenario$$ExternalSyntheticLambda1() {
    }

    @Override // androidx.test.internal.platform.ServiceLoaderWrapper.Factory
    public final Object create() {
        return ControlledLooper.NO_OP_CONTROLLED_LOOPER;
    }
}
