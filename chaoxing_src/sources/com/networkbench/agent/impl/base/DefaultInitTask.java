package com.networkbench.agent.impl.base;

import android.app.Application;
import android.os.Build;
import com.networkbench.agent.impl.base.CommonConfig;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class DefaultInitTask implements InitTask {

    @NotNull
    public static final DefaultInitTask INSTANCE = new DefaultInitTask();

    @Override // com.networkbench.agent.impl.base.InitTask
    public void init(@NotNull Application application) {
        C35645f0.m144276p(application, "application");
        MonitorManager.initCommonConfig(new CommonConfig.Builder().setApplication(application).setVersionNameInvoker(new InterfaceC39199a<String>() { // from class: com.networkbench.agent.impl.base.DefaultInitTask$init$config$1
            @Override // q50.InterfaceC39199a
            @NotNull
            public final String invoke() {
                return "1.0.0";
            }
        }).setSdkVersionMatch(Build.VERSION.SDK_INT <= 31).build());
        MonitorManager.onApplicationCreate();
    }

    private DefaultInitTask() {
    }
}
