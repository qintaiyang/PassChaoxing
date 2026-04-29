package com.networkbench.com.google.gson;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.networkbench.com.google.gson.LongSerializationPolicy.1
        @Override // com.networkbench.com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l11) {
            return new JsonPrimitive((Number) l11);
        }
    },
    STRING { // from class: com.networkbench.com.google.gson.LongSerializationPolicy.2
        @Override // com.networkbench.com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l11) {
            return new JsonPrimitive(String.valueOf(l11));
        }
    };

    public abstract JsonElement serialize(Long l11);
}
