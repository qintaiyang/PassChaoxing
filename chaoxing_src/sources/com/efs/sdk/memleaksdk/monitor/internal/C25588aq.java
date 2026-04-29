package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.aq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25588aq {

    /* renamed from: a */
    private final Map<String, Object> f97592a = new LinkedHashMap();

    /* renamed from: a */
    public final <T> T m104556a(@NotNull String key, @NotNull InterfaceC39199a<? extends T> defaultValue) {
        C35645f0.m144276p(key, "key");
        C35645f0.m144276p(defaultValue, "defaultValue");
        Map<String, Object> map = this.f97592a;
        T t11 = (T) map.get(key);
        if (t11 != null) {
            return t11;
        }
        T tInvoke = defaultValue.invoke();
        map.put(key, tInvoke);
        return tInvoke;
    }
}
