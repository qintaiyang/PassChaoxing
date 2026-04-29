package com.ksyun.media.streamer.encoder;

import android.util.Log;
import com.ksyun.media.streamer.encoder.AVEncoderWrapper;
import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.ImgBufFrame;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import com.ksyun.media.streamer.util.FrameBufferCache;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVCodecVideoEncoder extends Encoder<ImgBufFrame, ImgPacket> implements AVEncoderWrapper.InterfaceC28350a {

    /* renamed from: k */
    private static final String f107307k = "AVCodecVideoEncoder";

    /* renamed from: l */
    private static final boolean f107308l = false;

    /* renamed from: m */
    private static final int f107309m = 1;

    /* renamed from: n */
    private static final int f107310n = 2097152;

    /* renamed from: o */
    private AVEncoderWrapper f107311o;

    /* renamed from: p */
    private VideoCodecFormat f107312p;

    /* renamed from: q */
    private FrameBufferCache f107313q = new FrameBufferCache(1, 2097152);

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public int mo114055a(Object obj) {
        if (!(obj instanceof VideoCodecFormat)) {
            return -1002;
        }
        VideoCodecFormat videoCodecFormat = (VideoCodecFormat) obj;
        AVEncoderWrapper aVEncoderWrapper = new AVEncoderWrapper();
        this.f107311o = aVEncoderWrapper;
        aVEncoderWrapper.m114087a(this);
        return this.f107311o.m114084a(videoCodecFormat.codecId, videoCodecFormat.bitrate, videoCodecFormat.pixFmt, videoCodecFormat.width, videoCodecFormat.height, videoCodecFormat.frameRate, videoCodecFormat.iFrameInterval, videoCodecFormat.scene, videoCodecFormat.profile, videoCodecFormat.crf, videoCodecFormat.liveStreaming, videoCodecFormat.bitrateMode);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b */
    public void mo114077b(Object obj) {
        ImgBufFormat imgBufFormat = (ImgBufFormat) obj;
        VideoCodecFormat videoCodecFormat = (VideoCodecFormat) this.f107356b;
        if (getState() == 2) {
            if (videoCodecFormat.width == imgBufFormat.width && videoCodecFormat.height == imgBufFormat.height) {
                return;
            }
            Log.d(f107307k, "restart encoder");
            mo114063b();
            mo114056a();
            videoCodecFormat.width = imgBufFormat.width;
            videoCodecFormat.height = imgBufFormat.height;
            mo114055a(this.f107356b);
        }
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo114058a(ImgBufFrame imgBufFrame) {
        if (imgBufFrame == null || imgBufFrame.buf == null) {
            return;
        }
        if (imgBufFrame.isRefCounted()) {
            imgBufFrame.unref();
        } else {
            this.f107313q.offer(imgBufFrame.buf);
        }
    }

    @Override // com.ksyun.media.streamer.encoder.AVEncoderWrapper.InterfaceC28350a
    public void onEncoded(long j11, ByteBuffer byteBuffer, long j12, long j13, int i11) {
        if ((i11 & 2) != 0) {
            VideoCodecFormat videoCodecFormat = new VideoCodecFormat((VideoCodecFormat) this.f107356b);
            this.f107312p = videoCodecFormat;
            videoCodecFormat.avCodecParPtr = this.f107311o.m114089c();
            m114103c(this.f107312p);
        }
        ImgPacket imgPacket = new ImgPacket(this.f107312p, byteBuffer, j13, j12, j11);
        imgPacket.flags = i11;
        m114101a((AVCodecVideoEncoder) imgPacket);
        imgPacket.unref();
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public void mo114056a() {
        this.f107311o.m114082a();
        this.f107311o.m114088b();
        this.f107311o = null;
        onEncoded(0L, null, 0L, 0L, 4);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public boolean mo114060a(Object obj, Object obj2) {
        ImgBufFormat imgBufFormat = (ImgBufFormat) obj;
        VideoCodecFormat videoCodecFormat = (VideoCodecFormat) obj2;
        videoCodecFormat.width = imgBufFormat.width;
        videoCodecFormat.height = imgBufFormat.height;
        videoCodecFormat.pixFmt = imgBufFormat.pixFmt;
        return true;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b */
    public void mo114063b() {
        this.f107311o.m114086a(null, 0L, 0);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int mo114061b(ImgBufFrame imgBufFrame) {
        if (imgBufFrame == null) {
            return 0;
        }
        if (this.f107364j) {
            imgBufFrame.flags |= 1;
            this.f107364j = false;
        }
        int iM114086a = this.f107311o.m114086a(imgBufFrame.buf, imgBufFrame.pts, imgBufFrame.flags);
        if (imgBufFrame.buf != null) {
            if (imgBufFrame.isRefCounted()) {
                imgBufFrame.unref();
                return iM114086a;
            }
            this.f107313q.offer(imgBufFrame.buf);
        }
        return iM114086a;
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a */
    public void mo114057a(int i11) {
        this.f107311o.m114083a(i11);
    }

    @Override // com.ksyun.media.streamer.encoder.Encoder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean mo114065c(ImgBufFrame imgBufFrame) {
        if (imgBufFrame != null && imgBufFrame.buf != null) {
            if (imgBufFrame.isRefCounted()) {
                imgBufFrame.ref();
            } else {
                ByteBuffer byteBufferPoll = this.f107313q.poll(imgBufFrame.buf.limit());
                if (byteBufferPoll == null) {
                    Log.w(f107307k, "Video frame dropped, size=" + imgBufFrame.buf.limit() + " pts=" + imgBufFrame.pts);
                    return true;
                }
                ByteBuffer byteBuffer = imgBufFrame.buf;
                if (byteBufferPoll != byteBuffer) {
                    byteBufferPoll.put(byteBuffer);
                    byteBufferPoll.flip();
                    imgBufFrame.buf.rewind();
                    imgBufFrame.buf = byteBufferPoll;
                }
            }
        }
        return false;
    }
}
