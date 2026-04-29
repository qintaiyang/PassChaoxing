package com.tencent.cloud.stream.tts.core.p444ws;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface ConnectionListener {
    void onCancel();

    void onClose(int closeCode, String reason);

    void onMessage(String message);

    void onMessage(ByteBuffer message);

    void onOpen();
}
