package io.socket.parser;

import com.xiaomi.mipush.sdk.Constants;
import io.socket.emitter.Emitter;
import io.socket.parser.Binary;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.httpclient.ConnectMethod;
import org.json.JSONException;
import org.json.JSONTokener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Parser {
    public static final int ACK = 3;
    public static final int BINARY_ACK = 6;
    public static final int BINARY_EVENT = 5;
    public static final int CONNECT = 0;
    public static final int DISCONNECT = 1;
    public static final int ERROR = 4;
    public static final int EVENT = 2;
    private static final Logger logger = Logger.getLogger(Parser.class.getName());
    public static int protocol = 4;
    public static String[] types = {ConnectMethod.NAME, "DISCONNECT", "EVENT", "ACK", "ERROR", "BINARY_EVENT", "BINARY_ACK"};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BinaryReconstructor {
        List<byte[]> buffers = new ArrayList();
        public Packet reconPack;

        public void finishReconstruction() {
            this.reconPack = null;
            this.buffers = new ArrayList();
        }

        public Packet takeBinaryData(byte[] bArr) {
            this.buffers.add(bArr);
            int size = this.buffers.size();
            Packet packet = this.reconPack;
            if (size != packet.attachments) {
                return null;
            }
            List<byte[]> list = this.buffers;
            Packet packetReconstructPacket = Binary.reconstructPacket(packet, (byte[][]) list.toArray(new byte[list.size()][]));
            finishReconstruction();
            return packetReconstructPacket;
        }

        public BinaryReconstructor(Packet packet) {
            this.reconPack = packet;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Decoder extends Emitter {
        public static String EVENT_DECODED = "decoded";
        BinaryReconstructor reconstructor = null;

        public void add(String str) {
            Packet packetDecodeString = decodeString(str);
            int i11 = packetDecodeString.type;
            if (5 != i11 && 6 != i11) {
                emit(EVENT_DECODED, packetDecodeString);
                return;
            }
            BinaryReconstructor binaryReconstructor = new BinaryReconstructor(packetDecodeString);
            this.reconstructor = binaryReconstructor;
            if (binaryReconstructor.reconPack.attachments == 0) {
                emit(EVENT_DECODED, packetDecodeString);
            }
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
        private static Packet decodeString(String str) {
            int i11;
            int i12;
            Packet packet = new Packet();
            int length = str.length();
            int numericValue = Character.getNumericValue(str.charAt(0));
            packet.type = numericValue;
            if (numericValue < 0 || numericValue > Parser.types.length - 1) {
                return Parser.error();
            }
            if (5 != numericValue && 6 != numericValue) {
                i11 = 0;
            } else {
                if (!str.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER) || length <= 1) {
                    return Parser.error();
                }
                StringBuilder sb2 = new StringBuilder();
                i11 = 0;
                while (true) {
                    i11++;
                    if (str.charAt(i11) == '-') {
                        break;
                    }
                    sb2.append(str.charAt(i11));
                }
                packet.attachments = Integer.parseInt(sb2.toString());
            }
            int i13 = i11 + 1;
            if (length <= i13 || '/' != str.charAt(i13)) {
                packet.nsp = "/";
            } else {
                StringBuilder sb3 = new StringBuilder();
                while (true) {
                    i12 = i11 + 1;
                    char cCharAt = str.charAt(i12);
                    if (',' == cCharAt) {
                        break;
                    }
                    sb3.append(cCharAt);
                    if (i11 + 2 == length) {
                        break;
                    }
                    i11 = i12;
                }
                packet.nsp = sb3.toString();
                i11 = i12;
            }
            int i14 = i11 + 1;
            if (length > i14 && Character.getNumericValue(str.charAt(i14)) > -1) {
                StringBuilder sb4 = new StringBuilder();
                while (true) {
                    int i15 = i11 + 1;
                    char cCharAt2 = str.charAt(i15);
                    if (Character.getNumericValue(cCharAt2) >= 0) {
                        sb4.append(cCharAt2);
                        if (i11 + 2 == length) {
                            i11 = i15;
                            break;
                        }
                        i11 = i15;
                    }
                }
                try {
                    packet.f132275id = Integer.parseInt(sb4.toString());
                    break;
                } catch (NumberFormatException unused) {
                    return Parser.error();
                }
            }
            int i16 = i11 + 1;
            if (length > i16) {
                try {
                    str.charAt(i16);
                    packet.data = new JSONTokener(str.substring(i16)).nextValue();
                } catch (JSONException e11) {
                    Parser.logger.log(Level.WARNING, "An error occured while retrieving data from JSONTokener", (Throwable) e11);
                    return Parser.error();
                }
            }
            Parser.logger.fine(String.format("decoded %s as %s", str, packet));
            return packet;
        }

        public void destroy() {
            BinaryReconstructor binaryReconstructor = this.reconstructor;
            if (binaryReconstructor != null) {
                binaryReconstructor.finishReconstruction();
            }
        }

        public void add(byte[] bArr) {
            BinaryReconstructor binaryReconstructor = this.reconstructor;
            if (binaryReconstructor != null) {
                Packet packetTakeBinaryData = binaryReconstructor.takeBinaryData(bArr);
                if (packetTakeBinaryData != null) {
                    this.reconstructor = null;
                    emit(EVENT_DECODED, packetTakeBinaryData);
                    return;
                }
                return;
            }
            throw new RuntimeException("got binary data when not reconstructing a packet");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Encoder {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public interface Callback {
            void call(Object[] objArr);
        }

        private String encodeAsString(Packet packet) {
            boolean z11;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(packet.type);
            int i11 = packet.type;
            if (5 == i11 || 6 == i11) {
                sb2.append(packet.attachments);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            String str = packet.nsp;
            if (str == null || str.length() == 0 || "/".equals(packet.nsp)) {
                z11 = false;
            } else {
                sb2.append(packet.nsp);
                z11 = true;
            }
            if (packet.f132275id >= 0) {
                if (z11) {
                    sb2.append(",");
                    z11 = false;
                }
                sb2.append(packet.f132275id);
            }
            if (packet.data != 0) {
                if (z11) {
                    sb2.append(",");
                }
                sb2.append(packet.data);
            }
            Parser.logger.fine(String.format("encoded %s as %s", packet, sb2));
            return sb2.toString();
        }

        private void encodeAsBinary(Packet packet, Callback callback) {
            Binary.DeconstructedPacket deconstructedPacketDeconstructPacket = Binary.deconstructPacket(packet);
            String strEncodeAsString = encodeAsString(deconstructedPacketDeconstructPacket.packet);
            ArrayList arrayList = new ArrayList(Arrays.asList(deconstructedPacketDeconstructPacket.buffers));
            arrayList.add(0, strEncodeAsString);
            callback.call(arrayList.toArray());
        }

        public void encode(Packet packet, Callback callback) {
            Parser.logger.fine(String.format("encoding packet %s", packet));
            int i11 = packet.type;
            if (5 != i11 && 6 != i11) {
                callback.call(new String[]{encodeAsString(packet)});
            } else {
                encodeAsBinary(packet, callback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Packet<String> error() {
        return new Packet<>(4, "parser error");
    }

    private Parser() {
    }
}
