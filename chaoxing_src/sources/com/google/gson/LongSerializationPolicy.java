package com.google.gson;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public AbstractC26866i serialize(Long l11) {
            return l11 == null ? C26940j.f101486a : new C26943m(l11);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public AbstractC26866i serialize(Long l11) {
            return l11 == null ? C26940j.f101486a : new C26943m(l11.toString());
        }
    };

    public abstract AbstractC26866i serialize(Long l11);
}
