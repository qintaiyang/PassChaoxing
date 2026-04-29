package com.googlecode.mp4parser.authoring.tracks.h265;

import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SEIMessage {
    public SEIMessage(BitReaderBuffer bitReaderBuffer) throws IOException {
        int i11 = 0;
        while (bitReaderBuffer.readBits(8) == 255) {
            i11 += 255;
        }
        int bits = bitReaderBuffer.readBits(8) + i11;
        while (bitReaderBuffer.readBits(8) == 255) {
        }
        bitReaderBuffer.readBits(8);
        System.err.println("payloadType " + bits);
    }
}
