package io.agora.base.internal.video;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GPUPBOUtil {
    private long nativeHandle = nativeObjectInit();

    private native long nativeObjectInit();

    private native boolean nativeReadFrame(long j11, int i11, int i12, int i13, int i14, int i15, int i16, ByteBuffer byteBuffer);

    private native void nativeRelease(long j11);

    public boolean readFrame(int i11, int i12, int i13, int i14, int i15, int i16, ByteBuffer byteBuffer) {
        long j11 = this.nativeHandle;
        if (j11 == 0) {
            return false;
        }
        return nativeReadFrame(j11, i11, i12, i13, i14, i15, i16, byteBuffer);
    }

    public void release() {
        long j11 = this.nativeHandle;
        if (j11 != 0) {
            nativeRelease(j11);
            this.nativeHandle = 0L;
        }
    }
}
