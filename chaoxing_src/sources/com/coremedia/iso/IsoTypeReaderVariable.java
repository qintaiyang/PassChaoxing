package com.coremedia.iso;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class IsoTypeReaderVariable {
    public static long read(ByteBuffer byteBuffer, int i11) {
        int uInt8;
        if (i11 == 1) {
            uInt8 = IsoTypeReader.readUInt8(byteBuffer);
        } else if (i11 == 2) {
            uInt8 = IsoTypeReader.readUInt16(byteBuffer);
        } else {
            if (i11 != 3) {
                if (i11 == 4) {
                    return IsoTypeReader.readUInt32(byteBuffer);
                }
                if (i11 == 8) {
                    return IsoTypeReader.readUInt64(byteBuffer);
                }
                throw new RuntimeException("I don't know how to read " + i11 + " bytes");
            }
            uInt8 = IsoTypeReader.readUInt24(byteBuffer);
        }
        return uInt8;
    }
}
