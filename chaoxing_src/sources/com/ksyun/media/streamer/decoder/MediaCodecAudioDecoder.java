package com.ksyun.media.streamer.decoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import com.ksyun.media.streamer.encoder.AudioEncodeFormat;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.AudioPacket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(16)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MediaCodecAudioDecoder extends Decoder<AudioPacket, AudioBufFrame> {

    /* renamed from: g */
    private static final String f107138g = "MediaCodecAudioDecoder";

    /* renamed from: h */
    private static final int f107139h = 73729;

    /* renamed from: i */
    private static final int f107140i = 86017;

    /* renamed from: j */
    private static final int f107141j = 86018;

    /* renamed from: k */
    private static final int f107142k = 86019;

    /* renamed from: l */
    private static final int f107143l = 86028;

    /* renamed from: m */
    private static final int f107144m = 86076;

    /* renamed from: w */
    private static final long f107145w = 10000;

    /* renamed from: x */
    private static final int f107146x = 10;

    /* renamed from: n */
    private MediaCodec f107147n;

    /* renamed from: o */
    private AudioBufFormat f107148o;

    /* renamed from: r */
    private MediaCodec.BufferInfo f107151r;

    /* renamed from: p */
    private ByteBuffer[] f107149p = null;

    /* renamed from: q */
    private ByteBuffer[] f107150q = null;

    /* renamed from: s */
    private int f107152s = 0;

    /* renamed from: t */
    private int f107153t = 0;

    /* renamed from: u */
    private int f107154u = 0;

    /* renamed from: v */
    private int f107155v = 0;

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a */
    public int mo113966a() {
        return 0;
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: b */
    public void mo113970b() {
        this.f107147n.stop();
        this.f107147n.release();
        this.f107147n = null;
    }

    /* renamed from: c */
    private void m113987c(AudioPacket audioPacket) throws MediaCodec.CryptoException {
        int i11;
        MediaCodec mediaCodec = this.f107147n;
        if (mediaCodec == null) {
            return;
        }
        boolean z11 = true;
        this.f107153t++;
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
        if (iDequeueInputBuffer >= 0) {
            if ((audioPacket.flags & 4) != 0) {
                i11 = 4;
            } else {
                z11 = false;
                i11 = 0;
            }
            ByteBuffer byteBuffer = audioPacket.buf;
            int iLimit = byteBuffer != null ? byteBuffer.limit() : 0;
            this.f107149p[iDequeueInputBuffer].clear();
            if (iLimit > 0) {
                this.f107149p[iDequeueInputBuffer].put(audioPacket.buf);
            }
            this.f107147n.queueInputBuffer(iDequeueInputBuffer, 0, iLimit, audioPacket.pts * 1000, i11);
            m113985a(z11);
        }
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a */
    public void mo113969a(Object obj) {
        AudioCodecFormat audioCodecFormat = (AudioCodecFormat) obj;
        AudioBufFormat audioBufFormat = new AudioBufFormat(audioCodecFormat.sampleFmt, audioCodecFormat.sampleRate, audioCodecFormat.channels);
        this.f107148o = audioBufFormat;
        this.mSrcPin.onFormatChanged(audioBufFormat);
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    public void release() {
        super.release();
    }

    /* renamed from: b */
    private void m113986b(AudioPacket audioPacket) {
        String str;
        this.f107147n = null;
        AudioCodecFormat audioCodecFormat = audioPacket.format;
        switch (audioCodecFormat.codecId) {
            case f107139h /* 73729 */:
                str = "audio/amr-wb";
                break;
            case f107140i /* 86017 */:
                str = "audio/mpeg";
                break;
            case f107142k /* 86019 */:
                str = "audio/ac3";
                break;
            case f107143l /* 86028 */:
                str = "audio/flac";
                break;
            case f107144m /* 86076 */:
                str = "audio/opus";
                break;
            default:
                str = AudioEncodeFormat.MIME_AAC;
                break;
        }
        try {
            this.f107147n = MediaCodec.createDecoderByType(str);
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, audioCodecFormat.sampleRate, audioCodecFormat.channels);
            ByteBuffer byteBuffer = audioPacket.buf;
            if (byteBuffer != null) {
                mediaFormatCreateAudioFormat.setByteBuffer("csd-0", byteBuffer);
            } else if (audioCodecFormat.codecId == 86018) {
                mediaFormatCreateAudioFormat.setInteger("is-adts", 1);
            }
            this.f107147n.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 0);
            this.f107147n.start();
            this.f107149p = this.f107147n.getInputBuffers();
            this.f107150q = this.f107147n.getOutputBuffers();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int mo113967a(AudioPacket audioPacket) throws MediaCodec.CryptoException {
        if ((audioPacket.flags & 2) != 0) {
            m113986b(audioPacket);
            return 0;
        }
        m113987c(audioPacket);
        return 0;
    }

    /* renamed from: a */
    private void m113985a(boolean z11) {
        if (this.f107151r == null) {
            this.f107151r = new MediaCodec.BufferInfo();
        }
        this.f107155v = 0;
        while (true) {
            int iDequeueOutputBuffer = this.f107147n.dequeueOutputBuffer(this.f107151r, this.f107152s);
            boolean z12 = (this.f107151r.flags & 4) != 0;
            if (iDequeueOutputBuffer >= 0) {
                if (z12) {
                    AudioBufFrame audioBufFrame = new AudioBufFrame(this.f107148o, null, 0L);
                    audioBufFrame.flags |= 4;
                    this.mSrcPin.onFrameAvailable(audioBufFrame);
                    flush();
                    stop();
                    return;
                }
                this.f107154u++;
                ByteBuffer byteBuffer = this.f107150q[iDequeueOutputBuffer];
                byteBuffer.order(ByteOrder.nativeOrder());
                this.mSrcPin.onFrameAvailable(new AudioBufFrame(this.f107148o, byteBuffer, this.f107151r.presentationTimeUs / 1000));
                this.f107147n.releaseOutputBuffer(iDequeueOutputBuffer, false);
            } else if (iDequeueOutputBuffer == -3) {
                this.f107150q = this.f107147n.getOutputBuffers();
                Log.d(f107138g, "decoder output buffers have changed.");
            } else if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.f107147n.getOutputFormat();
                Log.d(f107138g, "decode output format changed: " + outputFormat);
                this.f107148o.channels = outputFormat.getInteger("channel-count");
                this.f107148o.sampleRate = outputFormat.getInteger("sample-rate");
                this.mSrcPin.onFormatChanged(this.f107148o);
            } else {
                if (iDequeueOutputBuffer != -1) {
                    Log.w(f107138g, "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                    return;
                }
                if (!z11) {
                    int i11 = this.f107153t;
                    int i12 = this.f107154u;
                    this.f107152s = ((i11 - i12) * 100) + (((i11 - i12) / 5) * 1000);
                    return;
                }
                int i13 = this.f107155v + 1;
                this.f107155v = i13;
                if (i13 > 10) {
                    Log.i(f107138g, "Force shutting down decoder for MAX_EOS_SPINS reached");
                    AudioBufFrame audioBufFrame2 = new AudioBufFrame(this.f107148o, null, 0L);
                    audioBufFrame2.flags |= 4;
                    this.mSrcPin.onFrameAvailable(audioBufFrame2);
                    flush();
                    stop();
                    return;
                }
                Log.d(f107138g, "waiting decoder flushing...");
                this.f107152s = 10000;
            }
        }
    }
}
