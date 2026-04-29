package com.coremedia.iso;

import java.nio.ByteBuffer;
import okhttp3.internal.p819ws.WebSocketProtocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class IsoTypeWriterVariable {
    public static void write(long j11, ByteBuffer byteBuffer, int i11) {
        if (i11 == 1) {
            IsoTypeWriter.writeUInt8(byteBuffer, (int) (j11 & 255));
            return;
        }
        if (i11 == 2) {
            IsoTypeWriter.writeUInt16(byteBuffer, (int) (j11 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
            return;
        }
        if (i11 == 3) {
            IsoTypeWriter.writeUInt24(byteBuffer, (int) (j11 & 16777215));
            return;
        }
        if (i11 == 4) {
            IsoTypeWriter.writeUInt32(byteBuffer, j11);
        } else {
            if (i11 == 8) {
                IsoTypeWriter.writeUInt64(byteBuffer, j11);
                return;
            }
            throw new RuntimeException("I don't know how to read " + i11 + " bytes");
        }
    }
}
