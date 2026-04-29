package com.panoramagl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class PLObjectBase {
    public abstract void initializeValues();

    public boolean equals(Object obj) {
        return obj != null && obj.hashCode() == hashCode();
    }

    public PLObjectBase() {
        initializeValues();
    }
}
