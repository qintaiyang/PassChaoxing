package org.webrtc.audio;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface BufferCallback {
    void buffer(ByteBuffer byteBuffer);

    boolean data(int i11);

    void framesPerBuffer(int i11);
}
