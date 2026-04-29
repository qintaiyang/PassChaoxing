package com.ksyun.media.streamer.encoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.AudioPacket;
import com.ksyun.media.streamer.util.FrameBufferCache;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(16)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MediaCodecAudioEncoder extends MediaCodecEncoderBase<AudioBufFrame, AudioPacket> {

    /* renamed from: n */
    private static final String f107410n = "HWAudioEncoder";

    /* renamed from: o */
    private static final int f107411o = 16;

    /* renamed from: p */
    private static final int f107412p = 8192;

    /* renamed from: q */
    private AudioCodecFormat f107413q;

    /* renamed from: r */
    private FrameBufferCache f107414r = new FrameBufferCache(16, 8192);

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public int mo114055a(Object obj) throws IOException {
        int i11;
        AudioCodecFormat audioCodecFormat = (AudioCodecFormat) obj;
        int i12 = audioCodecFormat.channels;
        int i13 = 2;
        if (i12 == 1) {
            i11 = 16;
        } else {
            if (i12 != 2) {
                throw new IllegalArgumentException("Invalid channel count. Must be 1 or 2");
            }
            i11 = 12;
        }
        if (audioCodecFormat.codecId != 256) {
            throw new IllegalArgumentException("Only aac supported");
        }
        int i14 = audioCodecFormat.profile;
        if (i14 == 28 && i12 == 1) {
            Log.w(f107410n, "set aac_he_v2 for mono audio, fallback to aac_he");
            i14 = 4;
        }
        if (i14 == 4) {
            i13 = 5;
        } else if (i14 == 28) {
            i13 = 29;
        }
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(AudioEncodeFormat.MIME_AAC, audioCodecFormat.sampleRate, i11);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", i13);
        mediaFormatCreateAudioFormat.setInteger("channel-count", audioCodecFormat.channels);
        mediaFormatCreateAudioFormat.setInteger("bitrate", audioCodecFormat.bitrate);
        mediaFormatCreateAudioFormat.setInteger("max-input-size", 16384);
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(AudioEncodeFormat.MIME_AAC);
            this.f107419k = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.f107419k.start();
            AudioCodecFormat audioCodecFormat2 = new AudioCodecFormat((AudioCodecFormat) this.f107356b);
            this.f107413q = audioCodecFormat2;
            m114103c(audioCodecFormat2);
            m114129a(20000L, false);
            return 0;
        } catch (Exception e11) {
            Log.e(f107410n, "Failed to start MediaCodec audio encoder");
            e11.printStackTrace();
            return -1002;
        }
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int mo114061b(AudioBufFrame audioBufFrame) {
        int i11 = 0;
        if (audioBufFrame != null && audioBufFrame.buf != null) {
            if (this.f107359e) {
                for (int i12 = 0; i12 < audioBufFrame.buf.limit(); i12++) {
                    audioBufFrame.buf.put(i12, (byte) 0);
                }
                audioBufFrame.buf.rewind();
            }
            try {
                m114131a(false);
                m114130a(audioBufFrame.buf, audioBufFrame.pts * 1000);
            } catch (Exception e11) {
                Log.e(f107410n, "Encode frame failed!");
                e11.printStackTrace();
                i11 = -1001;
            }
            this.f107414r.offer(audioBufFrame.buf);
        }
        return i11;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public void mo114056a() {
        try {
            m114130a((ByteBuffer) null, 0L);
            m114131a(true);
        } catch (Exception unused) {
        }
        try {
            this.f107419k.stop();
        } catch (Exception unused2) {
            Log.e(f107410n, "stop encoder failed, ignore");
        }
        this.f107419k.release();
        this.f107419k = null;
        Log.i(f107410n, "MediaCodec released");
        AudioPacket audioPacket = new AudioPacket(this.f107413q, null, 0L);
        audioPacket.flags |= 4;
        m114101a((MediaCodecAudioEncoder) audioPacket);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public boolean mo114060a(Object obj, Object obj2) {
        AudioBufFormat audioBufFormat = (AudioBufFormat) obj;
        AudioCodecFormat audioCodecFormat = (AudioCodecFormat) obj2;
        audioCodecFormat.sampleFmt = audioBufFormat.sampleFormat;
        audioCodecFormat.sampleRate = audioBufFormat.sampleRate;
        audioCodecFormat.channels = audioBufFormat.channels;
        return true;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean mo114065c(AudioBufFrame audioBufFrame) {
        ByteBuffer byteBuffer;
        if (audioBufFrame != null && (byteBuffer = audioBufFrame.buf) != null) {
            ByteBuffer byteBufferPoll = this.f107414r.poll(byteBuffer.limit());
            if (byteBufferPoll == null) {
                Log.w(f107410n, "Audio frame dropped, size=" + audioBufFrame.buf.limit() + " pts=" + audioBufFrame.pts);
                return true;
            }
            byteBufferPoll.put(audioBufFrame.buf);
            byteBufferPoll.flip();
            audioBufFrame.buf.rewind();
            audioBufFrame.buf = byteBufferPoll;
        }
        return false;
    }

    @Override // com.ksyun.media.streamer.encoder.MediaCodecEncoderBase
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AudioPacket mo114128b(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        AudioPacket audioPacket = new AudioPacket(this.f107413q, byteBuffer, bufferInfo.presentationTimeUs / 1000);
        int i11 = bufferInfo.flags;
        if ((i11 & 4) != 0) {
            audioPacket.flags |= 4;
        }
        if ((i11 & 1) != 0) {
            audioPacket.flags |= 1;
        }
        if ((i11 & 2) != 0) {
            audioPacket.flags |= 2;
        }
        return audioPacket;
    }
}
