package io.agora.rtc2.internal;

import java.nio.ByteBuffer;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
interface IMarshallable {
    void marshall(ByteBuffer buf);

    byte[] marshall();

    void unmarshall(ByteBuffer buf);

    void unmarshall(byte[] buf);
}
