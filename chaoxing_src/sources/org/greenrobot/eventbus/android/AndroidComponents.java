package org.greenrobot.eventbus.android;

import org.greenrobot.eventbus.Logger;
import org.greenrobot.eventbus.MainThreadSupport;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AndroidComponents {
    private static final AndroidComponents implementation;
    public final MainThreadSupport defaultMainThreadSupport;
    public final Logger logger;

    public static boolean areAvailable() {
        return implementation != null;
    }

    public static AndroidComponents get() {
        return implementation;
    }

    static {
        AndroidComponents androidComponentsInstantiateAndroidComponents;
        if (AndroidDependenciesDetector.isAndroidSDKAvailable()) {
            androidComponentsInstantiateAndroidComponents = AndroidDependenciesDetector.instantiateAndroidComponents();
        } else {
            androidComponentsInstantiateAndroidComponents = null;
        }
        implementation = androidComponentsInstantiateAndroidComponents;
    }

    public AndroidComponents(Logger logger, MainThreadSupport mainThreadSupport) {
        this.logger = logger;
        this.defaultMainThreadSupport = mainThreadSupport;
    }
}
