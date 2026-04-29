package org.easydarwin.video;

import java.nio.ByteBuffer;
import org.easydarwin.video.Client;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class VideoCodec {
    public static final int DECODER_H264 = 0;
    public static final int DECODER_H265 = 1;
    protected long mHandle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class VideoDecoderLite extends VideoCodec {
        private int[] mSize;
        private Object surface;

        public void create(Object obj, boolean z11) {
            this.surface = obj;
            decoder_create(obj, !z11 ? 1 : 0);
            this.mSize = new int[2];
        }

        public int decodeFrame(Client.FrameInfo aFrame, int[] size) {
            return decoder_decode(aFrame.buffer, aFrame.offset, aFrame.length, size);
        }

        public ByteBuffer decodeFrameYUV(Client.FrameInfo aFrame, int[] size) {
            return decoder_decodeYUV(aFrame.buffer, aFrame.offset, aFrame.length, size);
        }

        public void close() {
            decoder_close();
        }

        public void releaseBuffer(ByteBuffer buffer) {
            decoder_releaseBuffer(buffer);
        }
    }

    private native void close(long handle);

    private native long create(Object surface, int codec);

    private native int decode(long handle, byte[] in2, int offset, int length, int[] size);

    private native ByteBuffer decodeYUV(long handle, byte[] in2, int offset, int length, int[] size);

    private native void decodeYUV2(long handle, ByteBuffer buffer, int width, int height);

    private native void releaseYUV(ByteBuffer buffer);

    static {
        System.loadLibrary("proffmpeg");
        System.loadLibrary("VideoCodecer");
    }

    public void decoder_close() {
        long j11 = this.mHandle;
        if (j11 == 0) {
            return;
        }
        close(j11);
        this.mHandle = 0L;
    }

    public int decoder_decode(byte[] in2, int offset, int length, int[] size) {
        return decode(this.mHandle, in2, offset, length, size);
    }

    public void decoder_decodeBuffer(ByteBuffer buffer, int width, int height) {
        decodeYUV2(this.mHandle, buffer, width, height);
    }

    public ByteBuffer decoder_decodeYUV(byte[] in2, int offset, int length, int[] size) {
        return decodeYUV(this.mHandle, in2, offset, length, size);
    }

    public int decoder_create(Object surface, int codec) {
        long jCreate = create(surface, codec);
        this.mHandle = jCreate;
        if (jCreate != 0) {
            return 0;
        }
        return -1;
    }

    public void decoder_releaseBuffer(ByteBuffer buffer) {
        releaseYUV(buffer);
    }
}
