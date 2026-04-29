package com.networkbench.agent.impl.kshark;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class GraphContext {
    private final Map<String, Object> store = new LinkedHashMap();

    public final boolean contains(@NotNull String key) {
        C35645f0.m144277q(key, "key");
        return this.store.containsKey(key);
    }

    @Nullable
    public final <T> T get(@NotNull String key) {
        C35645f0.m144277q(key, "key");
        return (T) this.store.get(key);
    }

    public final <T> T getOrPut(@NotNull String key, @NotNull InterfaceC39199a<? extends T> defaultValue) {
        C35645f0.m144277q(key, "key");
        C35645f0.m144277q(defaultValue, "defaultValue");
        Map<String, Object> map = this.store;
        T t11 = (T) map.get(key);
        if (t11 != null) {
            return t11;
        }
        T tInvoke = defaultValue.invoke();
        map.put(key, tInvoke);
        return tInvoke;
    }

    public final void minusAssign(@NotNull String key) {
        C35645f0.m144277q(key, "key");
        this.store.remove(key);
    }

    public final <T> void set(@NotNull String key, T t11) {
        C35645f0.m144277q(key, "key");
        this.store.put(key, t11);
    }
}
