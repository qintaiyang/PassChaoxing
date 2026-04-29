package org.eclipse.paho.client.mqttv3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MqttMessage {
    private int messageId;
    private byte[] payload;
    private boolean mutable = true;
    private int qos = 1;
    private boolean retained = false;
    private boolean dup = false;

    public MqttMessage() throws IllegalStateException {
        setPayload(new byte[0]);
    }

    public static void validateQos(int i11) {
        if (i11 < 0 || i11 > 2) {
            throw new IllegalArgumentException();
        }
    }

    public void checkMutable() throws IllegalStateException {
        if (!this.mutable) {
            throw new IllegalStateException();
        }
    }

    public int getId() {
        return this.messageId;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public int getQos() {
        return this.qos;
    }

    public boolean isDuplicate() {
        return this.dup;
    }

    public boolean isRetained() {
        return this.retained;
    }

    public void setDuplicate(boolean z11) {
        this.dup = z11;
    }

    public void setId(int i11) {
        this.messageId = i11;
    }

    public void setMutable(boolean z11) {
        this.mutable = z11;
    }

    public String toString() {
        return new String(this.payload);
    }

    public void clearPayload() throws IllegalStateException {
        checkMutable();
        this.payload = new byte[0];
    }

    public void setPayload(byte[] bArr) throws IllegalStateException {
        checkMutable();
        bArr.getClass();
        this.payload = (byte[]) bArr.clone();
    }

    public void setQos(int i11) throws IllegalStateException {
        checkMutable();
        validateQos(i11);
        this.qos = i11;
    }

    public void setRetained(boolean z11) throws IllegalStateException {
        checkMutable();
        this.retained = z11;
    }

    public MqttMessage(byte[] bArr) throws IllegalStateException {
        setPayload(bArr);
    }
}
