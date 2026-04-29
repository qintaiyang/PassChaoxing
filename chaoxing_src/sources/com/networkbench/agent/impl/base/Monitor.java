package com.networkbench.agent.impl.base;

import java.util.Map;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.collections.C35388j1;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class Monitor<C> {
    private CommonConfig _commonConfig;
    private C _monitorConfig;
    private boolean isInitialized;

    public static /* synthetic */ void throwIfNotInitialized$default(Monitor monitor, InterfaceC39199a onDebug, InterfaceC39199a onRelease, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: throwIfNotInitialized");
        }
        if ((i11 & 1) != 0) {
            onDebug = new InterfaceC39199a<C35487h2>() { // from class: com.networkbench.agent.impl.base.Monitor.throwIfNotInitialized.1
                @Override // q50.InterfaceC39199a
                public /* bridge */ /* synthetic */ C35487h2 invoke() {
                    invoke2();
                    return C35487h2.f133515a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    throw new RuntimeException("Monitor is not initialized");
                }
            };
        }
        C35645f0.m144276p(onDebug, "onDebug");
        C35645f0.m144276p(onRelease, "onRelease");
        if (monitor.isInitialized()) {
            return;
        }
        if (MonitorBuildConfig.getDEBUG()) {
            onDebug.invoke();
        } else {
            onRelease.invoke();
        }
    }

    @NotNull
    public final CommonConfig getCommonConfig() {
        CommonConfig commonConfig = this._commonConfig;
        C35645f0.m144273m(commonConfig);
        return commonConfig;
    }

    @NotNull
    public Map<String, Object> getLogParams() {
        StringBuilder sb2 = new StringBuilder();
        String simpleName = getClass().getSimpleName();
        C35645f0.m144275o(simpleName, "javaClass.simpleName");
        sb2.append(C36670g0.m149901S1(simpleName));
        sb2.append("ingEnabled");
        return C35388j1.m142585k(C35632j1.m144207a(sb2.toString(), Boolean.valueOf(isInitialized())));
    }

    public final C getMonitorConfig() {
        C c11 = this._monitorConfig;
        C35645f0.m144273m(c11);
        return c11;
    }

    public void init(@NotNull CommonConfig commonConfig, C c11) {
        C35645f0.m144276p(commonConfig, "commonConfig");
        this._commonConfig = commonConfig;
        this._monitorConfig = c11;
        setInitialized(true);
    }

    public boolean isInitialized() {
        return this.isInitialized;
    }

    public void setInitialized(boolean z11) {
        this.isInitialized = z11;
    }

    public final boolean syncToInitialized(boolean z11) {
        setInitialized(z11 && isInitialized());
        return z11;
    }

    public final void throwIfNotInitialized(@NotNull InterfaceC39199a<C35487h2> onDebug, @NotNull InterfaceC39199a<C35487h2> onRelease) {
        C35645f0.m144276p(onDebug, "onDebug");
        C35645f0.m144276p(onRelease, "onRelease");
        if (isInitialized()) {
            return;
        }
        if (MonitorBuildConfig.getDEBUG()) {
            onDebug.invoke();
        } else {
            onRelease.invoke();
        }
    }
}
