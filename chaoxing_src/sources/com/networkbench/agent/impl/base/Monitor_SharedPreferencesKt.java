package com.networkbench.agent.impl.base;

import android.content.SharedPreferences;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Monitor_SharedPreferencesKt {
    @NotNull
    public static final Set<String> getAllKeys(@NotNull SharedPreferences allKeys) {
        C35645f0.m144276p(allKeys, "$this$allKeys");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getSharedPreferencesKeysInvoker().invoke(allKeys);
    }
}
