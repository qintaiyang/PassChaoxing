package com.chaoxing.study.screencast.websocket.message;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WSMessage<T> implements Serializable {
    protected String destination;
    protected T payload;

    public static <T> WSMessage<T> create(String str, T t11) {
        return new WSMessage<>(str, t11);
    }

    public String getDestination() {
        return this.destination;
    }

    public T getPayload() {
        return this.payload;
    }

    private WSMessage(String str, T t11) {
        this.destination = str;
        this.payload = t11;
    }
}
