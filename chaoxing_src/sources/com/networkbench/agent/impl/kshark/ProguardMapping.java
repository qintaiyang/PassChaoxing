package com.networkbench.agent.impl.kshark;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ProguardMapping {
    private final LinkedHashMap<String, String> obfuscatedToClearNamesMap = new LinkedHashMap<>();

    public final void addMapping(@NotNull String obfuscatedName, @NotNull String clearName) {
        C35645f0.m144277q(obfuscatedName, "obfuscatedName");
        C35645f0.m144277q(clearName, "clearName");
        this.obfuscatedToClearNamesMap.put(obfuscatedName, clearName);
    }

    @NotNull
    public final String deobfuscateClassName(@NotNull String obfuscatedClassName) {
        C35645f0.m144277q(obfuscatedClassName, "obfuscatedClassName");
        String str = this.obfuscatedToClearNamesMap.get(obfuscatedClassName);
        return str != null ? str : obfuscatedClassName;
    }

    @NotNull
    public final String deobfuscateFieldName(@NotNull String obfuscatedClass, @NotNull String obfuscatedField) {
        C35645f0.m144277q(obfuscatedClass, "obfuscatedClass");
        C35645f0.m144277q(obfuscatedField, "obfuscatedField");
        String str = this.obfuscatedToClearNamesMap.get(obfuscatedClass + '.' + obfuscatedField);
        return str != null ? str : obfuscatedField;
    }
}
