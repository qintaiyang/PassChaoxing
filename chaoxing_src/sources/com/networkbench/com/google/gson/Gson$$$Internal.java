package com.networkbench.com.google.gson;

import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Gson$$$Internal {
    public static void addGeneratedTypeAdapter(Gson gson, TypeAdapter<?> typeAdapter) {
        if (gson.inConstructorPhase) {
            gson.preconfiguredGeneratedTypeAdapters.add(typeAdapter);
        } else {
            getRuntimeGeneratedTypeAdapters(gson).add(typeAdapter);
        }
    }

    private static Set<TypeAdapter<?>> getRuntimeGeneratedTypeAdapters(Gson gson) {
        Set<TypeAdapter<?>> hashSet = (Set) gson.runtimeGeneratedTypeAdapters.get();
        if (hashSet == null) {
            hashSet = new HashSet<>();
        }
        gson.runtimeGeneratedTypeAdapters.set(hashSet);
        return hashSet;
    }

    public static boolean isGeneratedTypeAdapter(Gson gson, TypeAdapter<?> typeAdapter) {
        boolean zContains = gson.preconfiguredGeneratedTypeAdapters.contains(typeAdapter);
        if (!zContains) {
            return getRuntimeGeneratedTypeAdapters(gson).contains(typeAdapter);
        }
        return zContains;
    }
}
