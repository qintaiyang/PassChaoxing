package com.ksyun.media.streamer.encoder;

import android.util.Log;
import com.ksyun.media.streamer.encoder.AVEncoderWrapper;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.AudioPacket;
import com.ksyun.media.streamer.util.FrameBufferCache;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVCodecAudioEncoder extends Encoder<AudioBufFrame, AudioPacket> implements AVEncoderWrapper.InterfaceC28350a {

    /* renamed from: k */
    private static final String f107285k = "AVCodecAudioEncoder";

    /* renamed from: l */
    private static final boolean f107286l = false;

    /* renamed from: m */
    private static final int f107287m = 16;

    /* renamed from: n */
    private static final int f107288n = 8192;

    /* renamed from: o */
    private FrameBufferCache f107289o = new FrameBufferCache(16, 8192);

    /* renamed from: p */
    private AVEncoderWrapper f107290p;

    /* renamed from: q */
    private AudioCodecFormat f107291q;

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public int mo114055a(Object obj) {
        int i11;
        if (!(obj instanceof AudioCodecFormat)) {
            return -1002;
        }
        AudioCodecFormat audioCodecFormat = (AudioCodecFormat) obj;
        AVEncoderWrapper aVEncoderWrapper = new AVEncoderWrapper();
        this.f107290p = aVEncoderWrapper;
        aVEncoderWrapper.m114087a(this);
        int i12 = audioCodecFormat.profile;
        if (i12 == 28 && audioCodecFormat.channels == 1) {
            Log.w(f107285k, "set aac_he_v2 for mono audio, fallback to aac_he");
            i11 = 4;
        } else {
            i11 = i12;
        }
        return this.f107290p.m114085a(256, audioCodecFormat.bitrate, audioCodecFormat.sampleFmt, audioCodecFormat.sampleRate, audioCodecFormat.channels, i11);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b */
    public void mo114063b() {
        this.f107290p.m114086a(null, 0L, 0);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo114058a(AudioBufFrame audioBufFrame) {
        ByteBuffer byteBuffer;
        if (audioBufFrame == null || (byteBuffer = audioBufFrame.buf) == null) {
            return;
        }
        this.f107289o.offer(byteBuffer);
    }

    @Override // com.ksyun.media.streamer.encoder.AVEncoderWrapper.InterfaceC28350a
    public void onEncoded(long j11, ByteBuffer byteBuffer, long j12, long j13, int i11) {
        if ((i11 & 2) != 0) {
            AudioCodecFormat audioCodecFormat = new AudioCodecFormat((AudioCodecFormat) this.f107356b);
            this.f107291q = audioCodecFormat;
            audioCodecFormat.avCodecParPtr = this.f107290p.m114089c();
            m114103c(this.f107291q);
        }
        AudioPacket audioPacket = new AudioPacket(this.f107291q, byteBuffer, j13, j11);
        audioPacket.flags = i11;
        m114101a((AVCodecAudioEncoder) audioPacket);
        audioPacket.unref();
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int mo114061b(AudioBufFrame audioBufFrame) {
        if (audioBufFrame == null || audioBufFrame.buf == null) {
            return 0;
        }
        if (this.f107359e) {
            for (int i11 = 0; i11 < audioBufFrame.buf.limit(); i11++) {
                audioBufFrame.buf.put(i11, (byte) 0);
            }
            audioBufFrame.buf.rewind();
        }
        int iM114086a = this.f107290p.m114086a(audioBufFrame.buf, audioBufFrame.pts, audioBufFrame.flags);
        this.f107289o.offer(audioBufFrame.buf);
        return iM114086a;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public void mo114056a() {
        this.f107290p.m114082a();
        this.f107290p.m114088b();
        this.f107290p = null;
        onEncoded(0L, null, 0L, 0L, 4);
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
    /* renamed from: a */
    public void mo114057a(int i11) {
        this.f107290p.m114083a(i11);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean mo114065c(AudioBufFrame audioBufFrame) {
        ByteBuffer byteBuffer;
        if (audioBufFrame != null && (byteBuffer = audioBufFrame.buf) != null) {
            ByteBuffer byteBufferPoll = this.f107289o.poll(byteBuffer.limit());
            if (byteBufferPoll == null) {
                Log.w(f107285k, "Audio frame dropped, size=" + audioBufFrame.buf.limit() + " pts=" + audioBufFrame.pts);
                return true;
            }
            byteBufferPoll.put(audioBufFrame.buf);
            byteBufferPoll.flip();
            audioBufFrame.buf.rewind();
            audioBufFrame.buf = byteBufferPoll;
        }
        return false;
    }
}
