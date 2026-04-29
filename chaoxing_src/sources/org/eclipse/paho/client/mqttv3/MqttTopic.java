package org.eclipse.paho.client.mqttv3;

import java.io.UnsupportedEncodingException;
import org.eclipse.paho.client.mqttv3.internal.ClientComms;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPublish;
import org.eclipse.paho.client.mqttv3.util.Strings;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MqttTopic {
    private static final int MAX_TOPIC_LEN = 65535;
    private static final int MIN_TOPIC_LEN = 1;
    public static final String MULTI_LEVEL_WILDCARD = "#";
    public static final String MULTI_LEVEL_WILDCARD_PATTERN = "/#";
    private static final char NUL = 0;
    public static final String SINGLE_LEVEL_WILDCARD = "+";
    public static final String TOPIC_LEVEL_SEPARATOR = "/";
    public static final String TOPIC_WILDCARDS = "#+";
    private ClientComms comms;
    private String name;

    public MqttDeliveryToken publish(byte[] bArr, int i11, boolean z11) throws IllegalStateException, MqttException {
        MqttMessage mqttMessage = new MqttMessage(bArr);
        mqttMessage.setQos(i11);
        mqttMessage.setRetained(z11);
        return publish(mqttMessage);
    }

    private MqttPublish createPublish(MqttMessage mqttMessage) {
        return new MqttPublish(getName(), mqttMessage);
    }

    public static void validate(String str, boolean z11) throws IllegalArgumentException {
        try {
            int length = str.getBytes("UTF-8").length;
            if (length < 1 || length > 65535) {
                throw new IllegalArgumentException(String.format("Invalid topic length, should be in range[%d, %d]!", 1, 65535));
            }
            if (!z11) {
                if (Strings.containsAny(str, TOPIC_WILDCARDS)) {
                    throw new IllegalArgumentException("The topic name MUST NOT contain any wildcard characters (#+)");
                }
            } else {
                if (Strings.equalsAny(str, new String[]{"#", "+"})) {
                    return;
                }
                if (Strings.countMatches(str, "#") <= 1 && (!str.contains("#") || str.endsWith(MULTI_LEVEL_WILDCARD_PATTERN))) {
                    validateSingleLevelWildcard(str);
                } else {
                    throw new IllegalArgumentException("Invalid usage of multi-level wildcard in topic string: " + str);
                }
            }
        } catch (UnsupportedEncodingException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }

    private static void validateSingleLevelWildcard(String str) {
        char cCharAt = "+".charAt(0);
        char cCharAt2 = "/".charAt(0);
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 - 1;
            char c11 = i12 >= 0 ? charArray[i12] : (char) 0;
            int i13 = i11 + 1;
            char c12 = i13 < length ? charArray[i13] : (char) 0;
            if (charArray[i11] == cCharAt && ((c11 != cCharAt2 && c11 != 0) || (c12 != cCharAt2 && c12 != 0))) {
                throw new IllegalArgumentException(String.format("Invalid usage of single-level wildcard in topic string '%s'!", str));
            }
            i11 = i13;
        }
    }

    public String getName() {
        return this.name;
    }

    public MqttTopic(String str, ClientComms clientComms) {
        this.comms = clientComms;
        this.name = str;
    }

    public static boolean isMatched(String str, String str2) throws IllegalArgumentException {
        int length = str2.length();
        int length2 = str.length();
        validate(str, true);
        validate(str2, false);
        if (str.equals(str2)) {
            return true;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 < length2 && i12 < length) {
                if (str.charAt(i11) == '#') {
                    i12 = length;
                    i11 = length2;
                    break;
                }
                if ((str2.charAt(i12) == '/' && str.charAt(i11) != '/') || (str.charAt(i11) != '+' && str.charAt(i11) != '#' && str.charAt(i11) != str2.charAt(i12))) {
                    break;
                }
                if (str.charAt(i11) == '+') {
                    int i13 = i12 + 1;
                    while (i13 < length && str2.charAt(i13) != '/') {
                        i13 = i12 + 2;
                        i12++;
                    }
                }
                i11++;
                i12++;
            } else {
                break;
            }
        }
        if (i12 == length && i11 == length2) {
            return true;
        }
        if (str.length() - i11 > 0 && i12 == length) {
            if (str2.charAt(i12 - 1) == '/' && str.charAt(i11) == '#') {
                return true;
            }
            if (str.length() - i11 > 1 && str.substring(i11, i11 + 2).equals(MULTI_LEVEL_WILDCARD_PATTERN)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return getName();
    }

    public MqttDeliveryToken publish(MqttMessage mqttMessage) throws MqttException {
        MqttDeliveryToken mqttDeliveryToken = new MqttDeliveryToken(this.comms.getClient().getClientId());
        mqttDeliveryToken.setMessage(mqttMessage);
        this.comms.sendNoWait(createPublish(mqttMessage), mqttDeliveryToken);
        mqttDeliveryToken.internalTok.waitUntilSent();
        return mqttDeliveryToken;
    }
}
