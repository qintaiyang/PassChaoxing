package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.bs */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25617bs {

    /* renamed from: a */
    private final LinkedHashMap<String, String> f97889a;

    @NotNull
    /* renamed from: a */
    public final String m104750a(@NotNull String obfuscatedClassName) {
        C35645f0.m144276p(obfuscatedClassName, "obfuscatedClassName");
        String str = this.f97889a.get(obfuscatedClassName);
        return str != null ? str : obfuscatedClassName;
    }

    @NotNull
    /* renamed from: a */
    public final String m104751a(@NotNull String obfuscatedClass, @NotNull String obfuscatedField) {
        C35645f0.m144276p(obfuscatedClass, "obfuscatedClass");
        C35645f0.m144276p(obfuscatedField, "obfuscatedField");
        String str = this.f97889a.get(obfuscatedClass + '.' + obfuscatedField);
        return str != null ? str : obfuscatedField;
    }
}
