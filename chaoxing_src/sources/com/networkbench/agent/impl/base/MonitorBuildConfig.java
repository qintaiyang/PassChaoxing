package com.networkbench.agent.impl.base;

import android.os.Build;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class MonitorBuildConfig {

    @NotNull
    public static final MonitorBuildConfig INSTANCE = new MonitorBuildConfig();

    @NotNull
    private static final InterfaceC35477f0 DEBUG$delegate = C35485h0.m143661c(new InterfaceC39199a<Boolean>() { // from class: com.networkbench.agent.impl.base.MonitorBuildConfig$DEBUG$2
        @Override // q50.InterfaceC39199a
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getDebugMode$koom_monitor_base_release();
        }
    });

    @NotNull
    private static final InterfaceC35477f0 VERSION_NAME$delegate = C35485h0.m143661c(new InterfaceC39199a<String>() { // from class: com.networkbench.agent.impl.base.MonitorBuildConfig$VERSION_NAME$2
        @Override // q50.InterfaceC39199a
        @NotNull
        public final String invoke() {
            return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getVersionNameInvoker$koom_monitor_base_release().invoke();
        }
    });

    @NotNull
    private static final InterfaceC35477f0 ROM$delegate = C35485h0.m143661c(new InterfaceC39199a<String>() { // from class: com.networkbench.agent.impl.base.MonitorBuildConfig$ROM$2
        @Override // q50.InterfaceC39199a
        @NotNull
        public final String invoke() {
            String str = Build.MANUFACTURER;
            C35645f0.m144275o(str, "Build.MANUFACTURER");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase();
            C35645f0.m144275o(upperCase, "(this as java.lang.String).toUpperCase()");
            return C35645f0.m144267g(upperCase, "HUAWEI") ? "EMUI" : "OTHER";
        }
    });

    public static final boolean getDEBUG() {
        return ((Boolean) DEBUG$delegate.getValue()).booleanValue();
    }

    @NotNull
    public static final String getROM() {
        return (String) ROM$delegate.getValue();
    }

    @NotNull
    public static final String getVERSION_NAME() {
        return (String) VERSION_NAME$delegate.getValue();
    }

    private MonitorBuildConfig() {
    }

    @InterfaceC38930o
    public static /* synthetic */ void getDEBUG$annotations() {
    }

    @InterfaceC38930o
    public static /* synthetic */ void getROM$annotations() {
    }

    @InterfaceC38930o
    public static /* synthetic */ void getVERSION_NAME$annotations() {
    }
}
