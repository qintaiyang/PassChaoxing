package io.agora.base;

import androidx.annotation.Nullable;
import io.agora.base.VideoFrame;
import io.agora.base.internal.RefCountDelegate;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NV21Buffer implements VideoFrame.Buffer {
    private final byte[] data;
    private final int height;
    private final RefCountDelegate refCountDelegate;
    private int sliceHeight;
    private int stride;
    private final int width;

    public NV21Buffer(byte[] bArr, int i11, int i12, @Nullable Runnable runnable) {
        this.data = bArr;
        this.width = i11;
        this.height = i12;
        this.refCountDelegate = new RefCountDelegate(runnable);
    }

    private static native void nativeCropAndScale(int i11, int i12, int i13, int i14, int i15, int i16, byte[] bArr, int i17, int i18, ByteBuffer byteBuffer, int i19, ByteBuffer byteBuffer2, int i21, ByteBuffer byteBuffer3, int i22);

    @Override // io.agora.base.VideoFrame.Buffer
    @Nullable
    public VideoFrame.Buffer mirror(int i11) {
        return null;
    }

    @Override // io.agora.base.VideoFrame.Buffer
    @Nullable
    public VideoFrame.Buffer rotate(int i11) {
        return null;
    }

    @Override // io.agora.base.VideoFrame.Buffer
    @Nullable
    public VideoFrame.Buffer transform(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return null;
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i11, int i12, int i13, int i14, int i15, int i16) {
        JavaI420Buffer javaI420BufferAllocate = JavaI420Buffer.allocate(i15, i16);
        int i17 = this.stride;
        if (i17 == 0) {
            i17 = this.width;
        }
        int i18 = i17;
        int i19 = this.sliceHeight;
        if (i19 == 0) {
            i19 = this.height;
        }
        nativeCropAndScale(i11, i12, i13, i14, i15, i16, this.data, i18, i19, javaI420BufferAllocate.getDataY(), javaI420BufferAllocate.getStrideY(), javaI420BufferAllocate.getDataU(), javaI420BufferAllocate.getStrideU(), javaI420BufferAllocate.getDataV(), javaI420BufferAllocate.getStrideV());
        return javaI420BufferAllocate;
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public int getHeight() {
        return this.height;
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    @Override // io.agora.base.VideoFrame.Buffer, io.agora.base.internal.RefCounted
    public void release() {
        this.refCountDelegate.release();
    }

    @Override // io.agora.base.VideoFrame.Buffer, io.agora.base.internal.RefCounted
    public void retain() {
        this.refCountDelegate.retain();
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        int i11 = this.width;
        int i12 = this.height;
        return (VideoFrame.I420Buffer) cropAndScale(0, 0, i11, i12, i11, i12);
    }

    public NV21Buffer(int i11, int i12, int i13, int i14, ByteBuffer byteBuffer, @Nullable Runnable runnable) {
        if (byteBuffer.isDirect()) {
            this.width = i11;
            this.height = i12;
            this.stride = i13;
            this.sliceHeight = i14;
            byte[] bArr = new byte[byteBuffer.remaining()];
            this.data = bArr;
            byteBuffer.get(bArr, 0, bArr.length);
            this.refCountDelegate = new RefCountDelegate(runnable);
            return;
        }
        throw new IllegalArgumentException("Data buffers must be direct byte buffers.");
    }
}
