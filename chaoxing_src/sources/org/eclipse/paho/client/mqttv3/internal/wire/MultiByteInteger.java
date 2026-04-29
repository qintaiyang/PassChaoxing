package org.eclipse.paho.client.mqttv3.internal.wire;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MultiByteInteger {
    private int length;
    private int value;

    public MultiByteInteger(int i11) {
        this(i11, -1);
    }

    public MultiByteInteger(int i11, int i12) {
        this.value = i11;
        this.length = i12;
    }

    public int getEncodedLength() {
        return this.length;
    }

    public int getValue() {
        return this.value;
    }
}
