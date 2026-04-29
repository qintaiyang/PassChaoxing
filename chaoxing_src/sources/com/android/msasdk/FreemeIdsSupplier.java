package com.android.msasdk;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface FreemeIdsSupplier {
    void connect(IConnect iConnect);

    String getAAID(String str);

    String getOAID();

    String getUDID(String str);

    String getVAID(String str);

    boolean isSupported();

    void shutDown();
}
