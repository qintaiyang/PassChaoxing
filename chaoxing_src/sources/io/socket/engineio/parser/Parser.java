package io.socket.engineio.parser;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.socket.utf8.UTF8;
import io.socket.utf8.UTF8Exception;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Parser {
    private static final int MAX_INT_CHAR_LENGTH = String.valueOf(Integer.MAX_VALUE).length();
    public static final int PROTOCOL = 3;
    private static Packet<String> err;
    private static final Map<String, Integer> packets;
    private static final Map<Integer, String> packetslist;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DecodePayloadCallback<T> {
        boolean call(Packet<T> packet, int i11, int i12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface EncodeCallback<T> {
        void call(T t11);
    }

    public static Packet<String> decodePacket(String str) {
        return decodePacket(str, false);
    }

    public static void decodePayload(String str, DecodePayloadCallback<String> decodePayloadCallback) throws NumberFormatException {
        if (str == null || str.length() == 0) {
            decodePayloadCallback.call(err, 0, 1);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (':' != cCharAt) {
                sb2.append(cCharAt);
            } else {
                try {
                    int i12 = Integer.parseInt(sb2.toString());
                    int i13 = i11 + 1;
                    try {
                        String strSubstring = str.substring(i13, i13 + i12);
                        if (strSubstring.length() != 0) {
                            Packet<String> packetDecodePacket = decodePacket(strSubstring, true);
                            if (err.type.equals(packetDecodePacket.type) && err.data.equals(packetDecodePacket.data)) {
                                decodePayloadCallback.call(err, 0, 1);
                                return;
                            } else if (!decodePayloadCallback.call(packetDecodePacket, i11 + i12, length)) {
                                return;
                            }
                        }
                        i11 += i12;
                        sb2 = new StringBuilder();
                    } catch (IndexOutOfBoundsException unused) {
                        decodePayloadCallback.call(err, 0, 1);
                        return;
                    }
                } catch (NumberFormatException unused2) {
                    decodePayloadCallback.call(err, 0, 1);
                    return;
                }
            }
            i11++;
        }
        if (sb2.length() > 0) {
            decodePayloadCallback.call(err, 0, 1);
        }
    }

    public static void encodePacket(Packet packet, EncodeCallback encodeCallback) throws UTF8Exception {
        encodePacket(packet, false, encodeCallback);
    }

    public static void encodePayload(Packet[] packetArr, EncodeCallback<byte[]> encodeCallback) throws UTF8Exception {
        if (packetArr.length == 0) {
            encodeCallback.call(new byte[0]);
            return;
        }
        final ArrayList arrayList = new ArrayList(packetArr.length);
        for (Packet packet : packetArr) {
            encodePacket(packet, true, new EncodeCallback() { // from class: io.socket.engineio.parser.Parser.2
                @Override // io.socket.engineio.parser.Parser.EncodeCallback
                public void call(Object obj) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (obj instanceof String) {
                        String str = (String) obj;
                        String strValueOf = String.valueOf(str.length());
                        int length = strValueOf.length();
                        byte[] bArr = new byte[length + 2];
                        bArr[0] = 0;
                        int i11 = 0;
                        while (i11 < strValueOf.length()) {
                            int i12 = i11 + 1;
                            bArr[i12] = (byte) Character.getNumericValue(strValueOf.charAt(i11));
                            i11 = i12;
                        }
                        bArr[length + 1] = -1;
                        arrayList.add(Buffer.concat(new byte[][]{bArr, Parser.stringToByteArray(str)}));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    byte[] bArr2 = (byte[]) obj;
                    String strValueOf2 = String.valueOf(bArr2.length);
                    int length2 = strValueOf2.length();
                    byte[] bArr3 = new byte[length2 + 2];
                    bArr3[0] = 1;
                    int i13 = 0;
                    while (i13 < strValueOf2.length()) {
                        int i14 = i13 + 1;
                        bArr3[i14] = (byte) Character.getNumericValue(strValueOf2.charAt(i13));
                        i13 = i14;
                    }
                    bArr3[length2 + 1] = -1;
                    arrayList.add(Buffer.concat(new byte[][]{bArr3, bArr2}));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        encodeCallback.call(Buffer.concat((byte[][]) arrayList.toArray(new byte[arrayList.size()][])));
    }

    private static String byteArrayToString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            sb2.appendCodePoint(b11 & 255);
        }
        return sb2.toString();
    }

    public static Packet<String> decodePacket(String str, boolean z11) {
        int numericValue;
        try {
            numericValue = Character.getNumericValue(str.charAt(0));
        } catch (IndexOutOfBoundsException unused) {
            numericValue = -1;
        }
        if (z11) {
            try {
                str = UTF8.decode(str);
            } catch (UTF8Exception unused2) {
                return err;
            }
        }
        if (numericValue >= 0) {
            Map<Integer, String> map = packetslist;
            if (numericValue < map.size()) {
                return str.length() > 1 ? new Packet<>(map.get(Integer.valueOf(numericValue)), str.substring(1)) : new Packet<>(map.get(Integer.valueOf(numericValue)));
            }
        }
        return err;
    }

    private static void encodeByteArray(Packet<byte[]> packet, EncodeCallback<byte[]> encodeCallback) {
        byte[] bArr = packet.data;
        byte[] bArr2 = new byte[bArr.length + 1];
        bArr2[0] = packets.get(packet.type).byteValue();
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        encodeCallback.call(bArr2);
    }

    public static void encodePacket(Packet packet, boolean z11, EncodeCallback encodeCallback) throws UTF8Exception {
        if (packet.data instanceof byte[]) {
            encodeByteArray(packet, encodeCallback);
            return;
        }
        String strValueOf = String.valueOf(packets.get(packet.type));
        if (packet.data != 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strValueOf);
            String strValueOf2 = String.valueOf(packet.data);
            if (z11) {
                strValueOf2 = UTF8.encode(strValueOf2);
            }
            sb2.append(strValueOf2);
            strValueOf = sb2.toString();
        }
        encodeCallback.call(strValueOf);
    }

    static {
        HashMap<String, Integer> map = new HashMap<String, Integer>() { // from class: io.socket.engineio.parser.Parser.1
            {
                put("open", 0);
                put("close", 1);
                put("ping", 2);
                put("pong", 3);
                put("message", 4);
                put("upgrade", 5);
                put(Packet.NOOP, 6);
            }
        };
        packets = map;
        packetslist = new HashMap();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            packetslist.put(entry.getValue(), entry.getKey());
        }
        err = new Packet<>("error", "parser error");
    }

    private Parser() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] stringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = (byte) Character.codePointAt(str, i11);
        }
        return bArr;
    }

    public static Packet<byte[]> decodePacket(byte[] bArr) {
        byte b11 = bArr[0];
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        return new Packet<>(packetslist.get(Integer.valueOf(b11)), bArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        r10.position(r1.length() + 1);
        r10 = r10.slice();
        r1 = java.lang.Integer.parseInt(r1.toString());
        r10.position(1);
        r1 = r1 + 1;
        r10.limit(r1);
        r2 = new byte[r10.remaining()];
        r10.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r4 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        r0.add(byteArrayToString(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        r0.add(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void decodePayload(byte[] bArr, DecodePayloadCallback decodePayloadCallback) throws NumberFormatException {
        ByteBuffer byteBufferSlice;
        int i11;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (byteBufferWrap.capacity() > 0) {
                StringBuilder sb2 = new StringBuilder();
                boolean z11 = (byteBufferWrap.get(0) & 255) == 0;
                int i12 = 1;
                while (true) {
                    int i13 = byteBufferWrap.get(i12) & 255;
                    if (i13 == 255) {
                        break;
                    }
                    if (sb2.length() > MAX_INT_CHAR_LENGTH) {
                        decodePayloadCallback.call(err, 0, 1);
                        return;
                    } else {
                        sb2.append(i13);
                        i12++;
                    }
                }
            } else {
                int size = arrayList.size();
                for (int i14 = 0; i14 < size; i14++) {
                    Object obj = arrayList.get(i14);
                    if (obj instanceof String) {
                        decodePayloadCallback.call(decodePacket((String) obj, true), i14, size);
                    } else if (obj instanceof byte[]) {
                        decodePayloadCallback.call(decodePacket((byte[]) obj), i14, size);
                    }
                }
                return;
            }
            byteBufferSlice.clear();
            byteBufferSlice.position(i11);
            byteBufferWrap = byteBufferSlice.slice();
        }
    }
}
