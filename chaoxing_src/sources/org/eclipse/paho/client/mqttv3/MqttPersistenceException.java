package org.eclipse.paho.client.mqttv3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MqttPersistenceException extends MqttException {
    public static final short REASON_CODE_PERSISTENCE_IN_USE = 32200;
    private static final long serialVersionUID = 300;

    public MqttPersistenceException() {
        super(0);
    }

    public MqttPersistenceException(int i11) {
        super(i11);
    }

    public MqttPersistenceException(Throwable th2) {
        super(th2);
    }

    public MqttPersistenceException(int i11, Throwable th2) {
        super(i11, th2);
    }
}
