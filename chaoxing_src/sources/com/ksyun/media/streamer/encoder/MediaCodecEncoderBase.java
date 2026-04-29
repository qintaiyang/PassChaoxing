package com.ksyun.media.streamer.encoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.os.Bundle;
import android.util.Log;
import com.ksyun.media.streamer.framework.AVFrameBase;
import com.ksyun.media.streamer.framework.AVPacketBase;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(16)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class MediaCodecEncoderBase<I extends AVFrameBase, O extends AVPacketBase> extends Encoder<I, O> {

    /* renamed from: n */
    private static final String f107415n = "MediaCodecEncoderBase";

    /* renamed from: o */
    private static final boolean f107416o = false;

    /* renamed from: p */
    private static final long f107417p = 10000;

    /* renamed from: q */
    private static final int f107418q = 10;

    /* renamed from: k */
    protected MediaCodec f107419k;

    /* renamed from: l */
    protected MediaCodec.BufferInfo f107420l;

    /* renamed from: m */
    protected boolean f107421m = false;

    /* renamed from: r */
    private int f107422r = 0;

    @Override // com.ksyun.media.streamer.encoder.Encoder
    @TargetApi(19)
    /* renamed from: a */
    public void mo114057a(int i11) {
        if (this.f107419k == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("video-bitrate", i11);
        this.f107419k.setParameters(bundle);
    }

    /* renamed from: b */
    public abstract O mo114128b(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

    public void signalEndOfStream() {
        this.f107421m = true;
    }

    /* renamed from: a */
    public void m114130a(ByteBuffer byteBuffer, long j11) throws MediaCodec.CryptoException {
        ByteBuffer[] inputBuffers = this.f107419k.getInputBuffers();
        int iDequeueInputBuffer = this.f107419k.dequeueInputBuffer(0L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer byteBuffer2 = inputBuffers[iDequeueInputBuffer];
            byteBuffer2.clear();
            if (byteBuffer != null) {
                byteBuffer2.put(byteBuffer);
                byteBuffer.rewind();
                this.f107419k.queueInputBuffer(iDequeueInputBuffer, 0, byteBuffer.limit(), j11, 0);
                return;
            }
            this.f107419k.queueInputBuffer(iDequeueInputBuffer, 0, 0, j11, 4);
        }
    }

    /* renamed from: a */
    public void m114131a(boolean z11) {
        m114129a(0L, z11);
    }

    /* renamed from: a */
    public void m114129a(long j11, boolean z11) {
        if (this.f107420l == null) {
            this.f107420l = new MediaCodec.BufferInfo();
        }
        ByteBuffer[] outputBuffers = this.f107419k.getOutputBuffers();
        while (true) {
            try {
                int iDequeueOutputBuffer = this.f107419k.dequeueOutputBuffer(this.f107420l, j11);
                if (iDequeueOutputBuffer == -1) {
                    if (!z11) {
                        return;
                    }
                    int i11 = this.f107422r + 1;
                    this.f107422r = i11;
                    if (i11 > 10) {
                        MediaCodec.BufferInfo bufferInfo = this.f107420l;
                        bufferInfo.flags |= 4;
                        m114101a((MediaCodecEncoderBase<I, O>) mo114128b(null, bufferInfo));
                        return;
                    }
                    j11 = 10000;
                } else if (iDequeueOutputBuffer == -3) {
                    outputBuffers = this.f107419k.getOutputBuffers();
                } else if (iDequeueOutputBuffer == -2) {
                    this.f107419k.getOutputFormat();
                } else if (iDequeueOutputBuffer < 0) {
                    Log.w(f107415n, "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                } else {
                    ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                    if (byteBuffer != null) {
                        MediaCodec.BufferInfo bufferInfo2 = this.f107420l;
                        if (bufferInfo2.size >= 0) {
                            byteBuffer.position(bufferInfo2.offset);
                            MediaCodec.BufferInfo bufferInfo3 = this.f107420l;
                            byteBuffer.limit(bufferInfo3.offset + bufferInfo3.size);
                            if (this.f107421m) {
                                this.f107420l.flags |= 4;
                                Log.i(f107415n, "Forcing EOS");
                            }
                            m114101a((MediaCodecEncoderBase<I, O>) mo114128b(byteBuffer, this.f107420l));
                            this.f107419k.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        }
                        if ((this.f107420l.flags & 4) != 0) {
                            if (z11) {
                                return;
                            }
                            Log.w(f107415n, "reached end of stream unexpectedly");
                            return;
                        }
                    } else {
                        throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                    }
                }
            } catch (Exception unused) {
                return;
            }
        }
    }
}
