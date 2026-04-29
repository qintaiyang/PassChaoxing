package com.coremedia.iso;

import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.nio.ByteBuffer;
import okhttp3.internal.p819ws.WebSocketProtocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class IsoTypeWriter {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public static void writeUInt32(ByteBuffer byteBuffer, long j11) {
        byteBuffer.putInt((int) j11);
    }

    public static void writeUInt32BE(ByteBuffer byteBuffer, long j11) {
        writeUInt16BE(byteBuffer, ((int) j11) & 65535);
        writeUInt16BE(byteBuffer, (int) ((j11 >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    public static void writeFixedPoint0230(ByteBuffer byteBuffer, double d11) {
        int i11 = (int) (d11 * 1.073741824E9d);
        byteBuffer.put((byte) (((-16777216) & i11) >> 24));
        byteBuffer.put((byte) ((16711680 & i11) >> 16));
        byteBuffer.put((byte) ((65280 & i11) >> 8));
        byteBuffer.put((byte) (i11 & 255));
    }

    public static void writeFixedPoint1616(ByteBuffer byteBuffer, double d11) {
        int i11 = (int) (d11 * 65536.0d);
        byteBuffer.put((byte) (((-16777216) & i11) >> 24));
        byteBuffer.put((byte) ((16711680 & i11) >> 16));
        byteBuffer.put((byte) ((65280 & i11) >> 8));
        byteBuffer.put((byte) (i11 & 255));
    }

    public static void writeFixedPoint88(ByteBuffer byteBuffer, double d11) {
        short s11 = (short) (d11 * 256.0d);
        byteBuffer.put((byte) ((65280 & s11) >> 8));
        byteBuffer.put((byte) (s11 & 255));
    }

    public static void writeUInt8(ByteBuffer byteBuffer, int i11) {
        byteBuffer.put((byte) (i11 & 255));
    }

    public static void writeIso639(ByteBuffer byteBuffer, String str) {
        if (str.getBytes().length == 3) {
            int i11 = 0;
            for (int i12 = 0; i12 < 3; i12++) {
                i11 += (str.getBytes()[i12] + ISO7816.INS_SEARCH_BINARY_A0) << ((2 - i12) * 5);
            }
            writeUInt16(byteBuffer, i11);
            return;
        }
        throw new IllegalArgumentException("\"" + str + "\" language string isn't exactly 3 characters long!");
    }

    public static void writePascalUtfString(ByteBuffer byteBuffer, String str) {
        byte[] bArrConvert = Utf8.convert(str);
        writeUInt8(byteBuffer, bArrConvert.length);
        byteBuffer.put(bArrConvert);
    }

    public static void writeUInt16(ByteBuffer byteBuffer, int i11) {
        writeUInt8(byteBuffer, (65535 & i11) >> 8);
        writeUInt8(byteBuffer, i11 & 255);
    }

    public static void writeUInt16BE(ByteBuffer byteBuffer, int i11) {
        writeUInt8(byteBuffer, i11 & 255);
        writeUInt8(byteBuffer, (65535 & i11) >> 8);
    }

    public static void writeUInt24(ByteBuffer byteBuffer, int i11) {
        int i12 = i11 & 16777215;
        writeUInt16(byteBuffer, i12 >> 8);
        writeUInt8(byteBuffer, i12);
    }

    public static void writeUInt64(ByteBuffer byteBuffer, long j11) {
        byteBuffer.putLong(j11);
    }

    public static void writeUtf8String(ByteBuffer byteBuffer, String str) {
        byteBuffer.put(Utf8.convert(str));
        writeUInt8(byteBuffer, 0);
    }

    public static void writeZeroTermUtf8String(ByteBuffer byteBuffer, String str) {
        byteBuffer.put(Utf8.convert(str));
        writeUInt8(byteBuffer, 0);
    }

    public static void writeUInt48(ByteBuffer byteBuffer, long j11) {
        writeUInt16(byteBuffer, (int) ((281474976710655L & j11) >> 32));
        writeUInt32(byteBuffer, j11 & 4294967295L);
    }
}
