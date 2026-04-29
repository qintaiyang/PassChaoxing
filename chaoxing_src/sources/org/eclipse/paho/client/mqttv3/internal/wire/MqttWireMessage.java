package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.apache.commons.httpclient.ConnectMethod;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttPersistable;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.internal.ExceptionHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class MqttWireMessage {
    private static final long FOUR_BYTE_INT_MAX = 4294967295L;
    public static final byte MESSAGE_TYPE_CONNACK = 2;
    public static final byte MESSAGE_TYPE_CONNECT = 1;
    public static final byte MESSAGE_TYPE_DISCONNECT = 14;
    public static final byte MESSAGE_TYPE_PINGREQ = 12;
    public static final byte MESSAGE_TYPE_PINGRESP = 13;
    public static final byte MESSAGE_TYPE_PUBACK = 4;
    public static final byte MESSAGE_TYPE_PUBCOMP = 7;
    public static final byte MESSAGE_TYPE_PUBLISH = 3;
    public static final byte MESSAGE_TYPE_PUBREC = 5;
    public static final byte MESSAGE_TYPE_PUBREL = 6;
    public static final byte MESSAGE_TYPE_SUBACK = 9;
    public static final byte MESSAGE_TYPE_SUBSCRIBE = 8;
    public static final byte MESSAGE_TYPE_UNSUBACK = 11;
    public static final byte MESSAGE_TYPE_UNSUBSCRIBE = 10;
    private static final int VARIABLE_BYTE_INT_MAX = 268435455;
    protected boolean duplicate = false;
    protected int msgId = 0;
    private MqttToken token;
    private byte type;
    protected static final Charset STRING_ENCODING = StandardCharsets.UTF_8;
    private static final String[] PACKET_NAMES = {"reserved", ConnectMethod.NAME, "CONNACK", "PUBLISH", "PUBACK", "PUBREC", "PUBREL", "PUBCOMP", "SUBSCRIBE", "SUBACK", "UNSUBSCRIBE", "UNSUBACK", "PINGREQ", "PINGRESP", "DISCONNECT"};

    public static MqttWireMessage createWireMessage(MqttPersistable mqttPersistable) throws MqttException {
        byte[] payloadBytes = mqttPersistable.getPayloadBytes();
        if (payloadBytes == null) {
            payloadBytes = new byte[0];
        }
        return createWireMessage(new MultiByteArrayInputStream(mqttPersistable.getHeaderBytes(), mqttPersistable.getHeaderOffset(), mqttPersistable.getHeaderLength(), payloadBytes, mqttPersistable.getPayloadOffset(), mqttPersistable.getPayloadLength()));
    }

    public static byte[] encodeMBI(long j11) throws IllegalArgumentException {
        validateVariableByteInt((int) j11);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        do {
            byte b11 = (byte) (j11 % 128);
            j11 /= 128;
            if (j11 > 0) {
                b11 = (byte) (b11 | 128);
            }
            byteArrayOutputStream.write(b11);
            i11++;
            if (j11 <= 0) {
                break;
            }
        } while (i11 < 4);
        return byteArrayOutputStream.toByteArray();
    }

    public static MultiByteInteger readMBI(DataInputStream dataInputStream) throws IOException {
        byte b11;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        do {
            b11 = dataInputStream.readByte();
            i11++;
            i12 += (b11 & Byte.MAX_VALUE) * i13;
            i13 *= 128;
        } while ((b11 & 128) != 0);
        if (i12 >= 0 && i12 <= 268435455) {
            return new MultiByteInteger(i12, i11);
        }
        throw new IOException("This property must be a number between 0 and 268435455. Read value was: " + i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c A[PHI: r1
  0x003c: PHI (r1v2 int) = (r1v1 int), (r1v1 int), (r1v7 int) binds: [B:25:0x004e, B:29:0x0057, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void validateUTF8String(String str) throws IllegalArgumentException {
        boolean z11;
        int i11;
        int i12 = 0;
        while (i12 < str.length()) {
            char cCharAt = str.charAt(i12);
            if (Character.isHighSurrogate(cCharAt)) {
                i12++;
                if (i12 != str.length()) {
                    char cCharAt2 = str.charAt(i12);
                    z11 = Character.isLowSurrogate(cCharAt2) || (i11 = ((cCharAt2 & 1023) | ((cCharAt & 1023) << 10)) & 65535) == 65535 || i11 == 65534;
                }
            } else if (Character.isISOControl(cCharAt) || Character.isLowSurrogate(cCharAt) || (cCharAt >= 64976 && (cCharAt == 65534 || cCharAt >= 64976 || cCharAt <= 64991))) {
            }
            if (z11) {
                throw new IllegalArgumentException(String.format("Invalid UTF-8 char: [%x]", Integer.valueOf(cCharAt)));
            }
            i12++;
        }
    }

    public abstract byte getMessageInfo();

    public byte[] getPayload() throws MqttException {
        return new byte[0];
    }

    public abstract byte[] getVariableHeader() throws MqttException;

    public boolean isMessageIdRequired() {
        return true;
    }

    public boolean isRetryable() {
        return false;
    }

    public static void validateVariableByteInt(int i11) throws IllegalArgumentException {
        if (i11 < 0 || i11 > 268435455) {
            throw new IllegalArgumentException("This property must be a number between 0 and 268435455");
        }
    }

    public byte[] encodeMessageId() throws MqttException, IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeShort(this.msgId);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e11) {
            throw new MqttException(e11);
        }
    }

    public int getMessageId() {
        return this.msgId;
    }

    public MqttToken getToken() {
        return this.token;
    }

    public byte getType() {
        return this.type;
    }

    public void setDuplicate(boolean z11) {
        this.duplicate = z11;
    }

    public void setMessageId(int i11) {
        this.msgId = i11;
    }

    public void setToken(MqttToken mqttToken) {
        this.token = mqttToken;
    }

    public String toString() {
        return PACKET_NAMES[this.type];
    }

    public MqttWireMessage(byte b11) {
        this.type = b11;
    }

    public static String decodeUTF8(DataInputStream dataInputStream) throws MqttException, IOException, IllegalArgumentException {
        try {
            byte[] bArr = new byte[dataInputStream.readUnsignedShort()];
            dataInputStream.readFully(bArr);
            String str = new String(bArr, STRING_ENCODING);
            validateUTF8String(str);
            return str;
        } catch (IOException e11) {
            throw new MqttException(e11);
        }
    }

    public static void encodeUTF8(DataOutputStream dataOutputStream, String str) throws MqttException, IOException, IllegalArgumentException {
        validateUTF8String(str);
        try {
            byte[] bytes = str.getBytes(STRING_ENCODING);
            byte length = (byte) ((bytes.length >>> 8) & 255);
            byte length2 = (byte) (bytes.length & 255);
            dataOutputStream.write(length);
            dataOutputStream.write(length2);
            dataOutputStream.write(bytes);
        } catch (UnsupportedEncodingException e11) {
            throw new MqttException(e11);
        } catch (IOException e12) {
            throw new MqttException(e12);
        }
    }

    public byte[] getHeader() throws MqttException, IOException {
        try {
            int type = ((getType() & 15) << 4) ^ (getMessageInfo() & 15);
            byte[] variableHeader = getVariableHeader();
            int length = variableHeader.length + getPayload().length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(type);
            dataOutputStream.write(encodeMBI(length));
            dataOutputStream.write(variableHeader);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e11) {
            throw new MqttException(e11);
        }
    }

    public String getKey() {
        return Integer.toString(getMessageId());
    }

    public static MqttWireMessage createWireMessage(byte[] bArr) throws MqttException {
        return createWireMessage(new ByteArrayInputStream(bArr));
    }

    private static MqttWireMessage createWireMessage(InputStream inputStream) throws MqttException, IOException {
        try {
            DataInputStream dataInputStream = new DataInputStream(new CountingInputStream(inputStream));
            int unsignedByte = dataInputStream.readUnsignedByte();
            byte b11 = (byte) (unsignedByte >> 4);
            byte b12 = (byte) (unsignedByte & 15);
            long counter = (r0.getCounter() + readMBI(dataInputStream).getValue()) - r0.getCounter();
            byte[] bArr = new byte[0];
            if (counter > 0) {
                int i11 = (int) counter;
                byte[] bArr2 = new byte[i11];
                dataInputStream.readFully(bArr2, 0, i11);
                bArr = bArr2;
            }
            if (b11 == 1) {
                return new MqttConnect(b12, bArr);
            }
            if (b11 == 3) {
                return new MqttPublish(b12, bArr);
            }
            if (b11 == 4) {
                return new MqttPubAck(b12, bArr);
            }
            if (b11 == 7) {
                return new MqttPubComp(b12, bArr);
            }
            if (b11 == 2) {
                return new MqttConnack(b12, bArr);
            }
            if (b11 == 12) {
                return new MqttPingReq(b12, bArr);
            }
            if (b11 == 13) {
                return new MqttPingResp(b12, bArr);
            }
            if (b11 == 8) {
                return new MqttSubscribe(b12, bArr);
            }
            if (b11 == 9) {
                return new MqttSuback(b12, bArr);
            }
            if (b11 == 10) {
                return new MqttUnsubscribe(b12, bArr);
            }
            if (b11 == 11) {
                return new MqttUnsubAck(b12, bArr);
            }
            if (b11 == 6) {
                return new MqttPubRel(b12, bArr);
            }
            if (b11 == 5) {
                return new MqttPubRec(b12, bArr);
            }
            if (b11 == 14) {
                return new MqttDisconnect(b12, bArr);
            }
            throw ExceptionHelper.createMqttException(6);
        } catch (IOException e11) {
            throw new MqttException(e11);
        }
    }
}
