package org.eclipse.paho.client.mqttv3.internal;

import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttSecurityException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ExceptionHelper {
    public static MqttException createMqttException(int i11) {
        return (i11 == 4 || i11 == 5) ? new MqttSecurityException(i11) : new MqttException(i11);
    }

    private ExceptionHelper() {
    }

    public static MqttException createMqttException(Throwable th2) {
        if (th2.getClass().getName().equals("java.security.GeneralSecurityException")) {
            return new MqttSecurityException(th2);
        }
        return new MqttException(th2);
    }

    public static boolean isClassAvailable(String str) throws ClassNotFoundException {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
