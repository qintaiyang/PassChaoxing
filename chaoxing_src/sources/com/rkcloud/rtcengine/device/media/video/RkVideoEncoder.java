package com.rkcloud.rtcengine.device.media.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Bundle;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import l00.C37291c;
import org.webrtc.BitrateAdjuster;
import org.webrtc.C38796j;
import org.webrtc.C38821v0;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.EncodedImage;
import org.webrtc.GlRectDrawer;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoCodecMimeType;
import org.webrtc.VideoCodecStatus;
import org.webrtc.VideoEncoder;
import org.webrtc.VideoFrame;
import org.webrtc.VideoFrameDrawer;
import org.webrtc.YuvHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RkVideoEncoder implements VideoEncoder {

    /* renamed from: A */
    public int f113677A;

    /* renamed from: B */
    public boolean f113678B;

    /* renamed from: C */
    public long f113679C;

    /* renamed from: D */
    public ByteBuffer f113680D;

    /* renamed from: E */
    public int f113681E;

    /* renamed from: F */
    public volatile boolean f113682F;

    /* renamed from: G */
    public volatile Exception f113683G;

    /* renamed from: a */
    public final InterfaceC29957i f113684a;

    /* renamed from: b */
    public String f113685b;

    /* renamed from: c */
    public final LinkedList f113686c;

    /* renamed from: d */
    public final VideoCodecMimeType f113687d;

    /* renamed from: e */
    public final Integer f113688e;

    /* renamed from: f */
    public final Integer f113689f;

    /* renamed from: g */
    public final YuvFormat f113690g;

    /* renamed from: h */
    public final Map f113691h;

    /* renamed from: i */
    public final int f113692i;

    /* renamed from: j */
    public final long f113693j;

    /* renamed from: k */
    public final BitrateAdjuster f113694k;

    /* renamed from: l */
    public final EglBase14.Context f113695l;

    /* renamed from: m */
    public final GlRectDrawer f113696m = new GlRectDrawer();

    /* renamed from: n */
    public final VideoFrameDrawer f113697n = new VideoFrameDrawer();

    /* renamed from: o */
    public final BlockingDeque f113698o = new LinkedBlockingDeque();

    /* renamed from: p */
    public final ThreadUtils.ThreadChecker f113699p;

    /* renamed from: q */
    public final ThreadUtils.ThreadChecker f113700q;

    /* renamed from: r */
    public final C29940b f113701r;

    /* renamed from: s */
    public VideoEncoder.Callback f113702s;

    /* renamed from: t */
    public boolean f113703t;

    /* renamed from: u */
    public InterfaceC29955h f113704u;

    /* renamed from: v */
    public ByteBuffer[] f113705v;

    /* renamed from: w */
    public Thread f113706w;

    /* renamed from: x */
    public EglBase14 f113707x;

    /* renamed from: y */
    public Surface f113708y;

    /* renamed from: z */
    public int f113709z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class YuvFormat {
        private static final /* synthetic */ YuvFormat[] $VALUES = $values();
        public static final YuvFormat I420;
        public static final YuvFormat NV12;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.rkcloud.rtcengine.device.media.video.RkVideoEncoder$YuvFormat$1 */
        public enum C299371 extends YuvFormat {
            private C299371(String str, int i11) {
                super(str, i11);
            }

            @Override // com.rkcloud.rtcengine.device.media.video.RkVideoEncoder.YuvFormat
            public void fillBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer) {
                VideoFrame.I420Buffer i420 = buffer.toI420();
                YuvHelper.I420Copy(i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), byteBuffer, i420.getWidth(), i420.getHeight());
                i420.release();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.rkcloud.rtcengine.device.media.video.RkVideoEncoder$YuvFormat$2 */
        public enum C299382 extends YuvFormat {
            private C299382(String str, int i11) {
                super(str, i11);
            }

            @Override // com.rkcloud.rtcengine.device.media.video.RkVideoEncoder.YuvFormat
            public void fillBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer) {
                VideoFrame.I420Buffer i420 = buffer.toI420();
                YuvHelper.I420ToNV12(i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), byteBuffer, i420.getWidth(), i420.getHeight());
                i420.release();
            }
        }

        private static /* synthetic */ YuvFormat[] $values() {
            return new YuvFormat[]{I420, NV12};
        }

        public static YuvFormat valueOf(String str) {
            return (YuvFormat) Enum.valueOf(YuvFormat.class, str);
        }

        public abstract void fillBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer);

        static {
            I420 = new C299371("I420", 0);
            NV12 = new C299382("NV12", 1);
        }

        private YuvFormat(String str, int i11) {
        }

        public static YuvFormat valueOf(int i11) {
            if (i11 == 19) {
                return I420;
            }
            if (i11 == 21 || i11 == 2141391872 || i11 == 2141391876) {
                return NV12;
            }
            throw new IllegalArgumentException("Unsupported colorFormat: " + i11);
        }

        public static YuvFormat[] values() {
            return (YuvFormat[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.RkVideoEncoder$a */
    public class C29939a extends Thread {
        public C29939a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (RkVideoEncoder.this.f113682F) {
                RkVideoEncoder.this.m121320j();
            }
            RkVideoEncoder.this.m121322l();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.RkVideoEncoder$b */
    public static class C29940b {

        /* renamed from: a */
        public final Object f113711a = new Object();

        /* renamed from: b */
        public int f113712b;

        /* renamed from: a */
        public void m121325a() {
            synchronized (this.f113711a) {
                try {
                    int i11 = this.f113712b - 1;
                    this.f113712b = i11;
                    if (i11 == 0) {
                        this.f113711a.notifyAll();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: b */
        public void m121326b() {
            synchronized (this.f113711a) {
                this.f113712b++;
            }
        }

        /* renamed from: c */
        public void m121327c() {
            boolean z11;
            synchronized (this.f113711a) {
                z11 = false;
                while (this.f113712b > 0) {
                    try {
                        this.f113711a.wait();
                    } catch (InterruptedException e11) {
                        C37291c.m153263e("RkVideoEncoder", "Interrupted while waiting on busy count", e11);
                        z11 = true;
                    }
                }
            }
            if (z11) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: a */
    public final VideoCodecStatus m121311a(int i11, int i12, boolean z11) {
        this.f113699p.checkIsOnValidThread();
        VideoCodecStatus videoCodecStatusRelease = release();
        if (videoCodecStatusRelease != VideoCodecStatus.OK) {
            return videoCodecStatusRelease;
        }
        this.f113709z = i11;
        this.f113677A = i12;
        this.f113678B = z11;
        return m121321k();
    }

    /* renamed from: b */
    public final VideoCodecStatus m121312b(VideoFrame videoFrame) {
        this.f113699p.checkIsOnValidThread();
        try {
            GLES20.glClear(16384);
            this.f113697n.drawFrame(new VideoFrame(videoFrame.getBuffer(), 0, videoFrame.getTimestampNs()), this.f113696m, null);
            this.f113707x.swapBuffers(videoFrame.getTimestampNs());
            return VideoCodecStatus.OK;
        } catch (RuntimeException e11) {
            C37291c.m153263e("RkVideoEncoder", "encodeTexture failed", e11);
            return VideoCodecStatus.ERROR;
        }
    }

    /* renamed from: c */
    public final VideoCodecStatus m121313c(VideoFrame videoFrame, VideoFrame.Buffer buffer, int i11) {
        this.f113699p.checkIsOnValidThread();
        long timestampNs = (videoFrame.getTimestampNs() + 500) / 1000;
        try {
            int iDequeueInputBuffer = this.f113704u.dequeueInputBuffer(0L);
            if (iDequeueInputBuffer == -1) {
                C37291c.m153262d("RkVideoEncoder", "Dropped frame, no input buffers available");
                return VideoCodecStatus.NO_OUTPUT;
            }
            try {
                m121316f(this.f113704u.getInputBuffers()[iDequeueInputBuffer], buffer);
                try {
                    this.f113704u.queueInputBuffer(iDequeueInputBuffer, 0, i11, timestampNs, 0);
                    return VideoCodecStatus.OK;
                } catch (IllegalStateException e11) {
                    C37291c.m153263e("RkVideoEncoder", "queueInputBuffer failed", e11);
                    return VideoCodecStatus.ERROR;
                }
            } catch (IllegalStateException e12) {
                C37291c.m153263e("RkVideoEncoder", "getInputBuffers failed", e12);
                return VideoCodecStatus.ERROR;
            }
        } catch (IllegalStateException e13) {
            C37291c.m153263e("RkVideoEncoder", "dequeueInputBuffer failed", e13);
            return VideoCodecStatus.ERROR;
        }
    }

    /* renamed from: d */
    public final /* synthetic */ void m121314d(int i11) {
        try {
            this.f113704u.releaseOutputBuffer(i11, false);
        } catch (Exception e11) {
            C37291c.m153263e("RkVideoEncoder", "releaseOutputBuffer failed", e11);
        }
        this.f113701r.m121325a();
    }

    /* renamed from: e */
    public final void m121315e(long j11) {
        this.f113699p.checkIsOnValidThread();
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.f113704u.setParameters(bundle);
            this.f113679C = j11;
        } catch (IllegalStateException e11) {
            C37291c.m153263e("RkVideoEncoder", "requestKeyFrame failed", e11);
        }
    }

    @Override // org.webrtc.VideoEncoder
    public VideoCodecStatus encode(VideoFrame videoFrame, VideoEncoder.EncodeInfo encodeInfo) {
        VideoCodecStatus videoCodecStatusM121311a;
        this.f113699p.checkIsOnValidThread();
        if (this.f113704u == null) {
            return VideoCodecStatus.UNINITIALIZED;
        }
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        boolean z11 = buffer instanceof VideoFrame.TextureBuffer;
        int width = videoFrame.getBuffer().getWidth();
        int height = videoFrame.getBuffer().getHeight();
        int i11 = 0;
        boolean z12 = m121317g() && z11;
        if ((width != this.f113709z || height != this.f113677A || z12 != this.f113678B) && (videoCodecStatusM121311a = m121311a(width, height, z12)) != VideoCodecStatus.OK) {
            return videoCodecStatusM121311a;
        }
        int size = this.f113698o.size();
        if (size > 2) {
            C37291c.m153262d("RkVideoEncoder", "encoder queue = " + size);
            VideoCodecStatus videoCodecStatusM121311a2 = m121311a(width, height, z12);
            if (videoCodecStatusM121311a2 != VideoCodecStatus.OK) {
                return videoCodecStatusM121311a2;
            }
            C37291c.m153265g("RkVideoEncoder", "Dropped frame, encoder queue full");
            return VideoCodecStatus.NO_OUTPUT;
        }
        EncodedImage.FrameType[] frameTypeArr = encodeInfo.frameTypes;
        int length = frameTypeArr.length;
        while (true) {
            if (i11 >= length) {
                if (m121319i(videoFrame.getTimestampNs())) {
                    break;
                }
            } else {
                if (frameTypeArr[i11] == EncodedImage.FrameType.VideoFrameKey) {
                    break;
                }
                i11++;
            }
        }
        m121315e(videoFrame.getTimestampNs());
        int height2 = ((buffer.getHeight() * buffer.getWidth()) * 3) / 2;
        this.f113698o.offer(EncodedImage.builder().setCaptureTimeNs(videoFrame.getTimestampNs()).setCompleteFrame(true).setEncodedWidth(videoFrame.getBuffer().getWidth()).setEncodedHeight(videoFrame.getBuffer().getHeight()).setRotation(videoFrame.getRotation()));
        VideoCodecStatus videoCodecStatusM121312b = this.f113678B ? m121312b(videoFrame) : m121313c(videoFrame, buffer, height2);
        if (videoCodecStatusM121312b != VideoCodecStatus.OK) {
            this.f113698o.pollLast();
        }
        return videoCodecStatusM121312b;
    }

    /* renamed from: f */
    public void m121316f(ByteBuffer byteBuffer, VideoFrame.Buffer buffer) {
        this.f113690g.fillBuffer(byteBuffer, buffer);
    }

    /* renamed from: g */
    public final boolean m121317g() {
        return (this.f113695l == null || this.f113688e == null) ? false : true;
    }

    @Override // org.webrtc.VideoEncoder
    public String getImplementationName() {
        return this.f113685b;
    }

    @Override // org.webrtc.VideoEncoder
    public VideoEncoder.ScalingSettings getScalingSettings() {
        this.f113699p.checkIsOnValidThread();
        if (this.f113703t) {
            VideoCodecMimeType videoCodecMimeType = this.f113687d;
            if (videoCodecMimeType == VideoCodecMimeType.VP8) {
                return new VideoEncoder.ScalingSettings(29, 95);
            }
            if (videoCodecMimeType == VideoCodecMimeType.H264) {
                return new VideoEncoder.ScalingSettings(24, 37);
            }
        }
        return VideoEncoder.ScalingSettings.OFF;
    }

    /* renamed from: h */
    public final Thread m121318h() {
        return new C29939a();
    }

    /* renamed from: i */
    public final boolean m121319i(long j11) {
        this.f113699p.checkIsOnValidThread();
        long j12 = this.f113693j;
        return j12 > 0 && j11 > this.f113679C + j12;
    }

    @Override // org.webrtc.VideoEncoder
    public VideoCodecStatus initEncode(VideoEncoder.Settings settings, VideoEncoder.Callback callback) {
        this.f113699p.checkIsOnValidThread();
        this.f113702s = callback;
        this.f113703t = settings.automaticResizeOn;
        this.f113709z = settings.width;
        this.f113677A = settings.height;
        this.f113678B = m121317g();
        int i11 = settings.startBitrate;
        if (i11 != 0 && settings.maxFramerate != 0) {
            this.f113694k.setTargets(i11 * 1000, 15);
        }
        this.f113681E = this.f113694k.getAdjustedBitrateBps();
        C37291c.m153262d("RkVideoEncoder", "initEncode: " + this.f113709z + " x " + this.f113677A + ". @ " + settings.startBitrate + "kbps. Fps: 15 Use surface mode: " + this.f113678B);
        return m121321k();
    }

    /* renamed from: j */
    public void m121320j() {
        ByteBuffer byteBufferSlice;
        this.f113700q.checkIsOnValidThread();
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            final int iDequeueOutputBuffer = this.f113704u.dequeueOutputBuffer(bufferInfo, 100000L);
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer == -3) {
                    this.f113701r.m121327c();
                    this.f113705v = this.f113704u.getOutputBuffers();
                    return;
                }
                return;
            }
            ByteBuffer byteBuffer = this.f113705v[iDequeueOutputBuffer];
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            if ((bufferInfo.flags & 2) != 0) {
                C37291c.m153262d("RkVideoEncoder", "Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
                this.f113680D = byteBufferAllocateDirect;
                byteBufferAllocateDirect.put(byteBuffer);
                return;
            }
            this.f113694k.reportEncodedFrame(bufferInfo.size);
            if (this.f113681E != this.f113694k.getAdjustedBitrateBps()) {
                m121324n();
            }
            boolean z11 = true;
            if ((bufferInfo.flags & 1) == 0) {
                z11 = false;
            }
            if (z11) {
                C37291c.m153262d("RkVideoEncoder", "Sync frame generated");
            }
            if (z11 && this.f113687d == VideoCodecMimeType.H264) {
                C37291c.m153262d("RkVideoEncoder", "Prepending config frame of size " + this.f113680D.capacity() + " to output buffer with offset " + bufferInfo.offset + ", size " + bufferInfo.size);
                byteBufferSlice = ByteBuffer.allocateDirect(bufferInfo.size + this.f113680D.capacity());
                this.f113680D.rewind();
                byteBufferSlice.put(this.f113680D);
                byteBufferSlice.put(byteBuffer);
                byteBufferSlice.rewind();
            } else {
                byteBufferSlice = byteBuffer.slice();
            }
            EncodedImage.FrameType frameType = z11 ? EncodedImage.FrameType.VideoFrameKey : EncodedImage.FrameType.VideoFrameDelta;
            this.f113701r.m121326b();
            EncodedImage encodedImageCreateEncodedImage = ((EncodedImage.Builder) this.f113698o.poll()).setBuffer(byteBufferSlice, new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f113713a.m121314d(iDequeueOutputBuffer);
                }
            }).setFrameType(frameType).createEncodedImage();
            this.f113702s.onEncodedFrame(encodedImageCreateEncodedImage, new VideoEncoder.CodecSpecificInfo());
            encodedImageCreateEncodedImage.release();
        } catch (IllegalStateException e11) {
            C37291c.m153263e("RkVideoEncoder", "deliverOutput failed", e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2 A[Catch: Exception -> 0x008c, TryCatch #0 {Exception -> 0x008c, blocks: (B:9:0x0023, B:11:0x0061, B:15:0x0072, B:31:0x009c, B:32:0x00b2, B:20:0x0081, B:25:0x008f, B:33:0x00c2, B:35:0x00e1, B:36:0x00fd), top: B:46:0x0023 }] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final VideoCodecStatus m121321k() {
        char c11;
        this.f113699p.checkIsOnValidThread();
        this.f113679C = -1L;
        try {
            this.f113704u = this.f113684a.createByCodecName(this.f113685b);
            int iIntValue = (this.f113678B ? this.f113688e : this.f113689f).intValue();
            try {
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.f113687d.mimeType(), this.f113709z, this.f113677A);
                mediaFormatCreateVideoFormat.setInteger("bitrate", this.f113681E);
                mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 2);
                mediaFormatCreateVideoFormat.setInteger("color-format", iIntValue);
                mediaFormatCreateVideoFormat.setInteger("frame-rate", this.f113694k.getCodecConfigFramerate());
                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.f113692i);
                if (this.f113687d == VideoCodecMimeType.H264) {
                    String str = (String) this.f113691h.get("profile-level-id");
                    if (str == null) {
                        str = "42e01f";
                    }
                    int iHashCode = str.hashCode();
                    if (iHashCode != 1537948542) {
                        c11 = (iHashCode == 1595523974 && str.equals("640c1f")) ? (char) 0 : (char) 65535;
                        if (c11 != 0) {
                            mediaFormatCreateVideoFormat.setInteger("profile", 8);
                            mediaFormatCreateVideoFormat.setInteger("level", 256);
                        } else if (c11 != 1) {
                            C37291c.m153268j("RkVideoEncoder", "Unknown profile level id: " + str);
                        }
                    } else {
                        if (str.equals("42e01f")) {
                            c11 = 1;
                        }
                        if (c11 != 0) {
                        }
                    }
                }
                C37291c.m153262d("RkVideoEncoder", "Format: " + mediaFormatCreateVideoFormat);
                this.f113704u.configure(mediaFormatCreateVideoFormat, null, null, 1);
                if (this.f113678B) {
                    this.f113707x = C38796j.m158569i(this.f113695l, EglBase.CONFIG_RECORDABLE);
                    Surface surfaceCreateInputSurface = this.f113704u.createInputSurface();
                    this.f113708y = surfaceCreateInputSurface;
                    this.f113707x.createSurface(surfaceCreateInputSurface);
                    this.f113707x.makeCurrent();
                }
                this.f113704u.start();
                this.f113705v = this.f113704u.getOutputBuffers();
                this.f113682F = true;
                this.f113700q.detachThread();
                Thread threadM121318h = m121318h();
                this.f113706w = threadM121318h;
                threadM121318h.start();
                return VideoCodecStatus.OK;
            } catch (Exception e11) {
                C37291c.m153263e("RkVideoEncoder", "initEncodeInternal failed", e11);
                release();
                return m121323m();
            }
        } catch (IOException | IllegalArgumentException e12) {
            C37291c.m153263e("RkVideoEncoder", "Cannot create media encoder " + this.f113685b, e12);
            return m121323m();
        }
    }

    /* renamed from: l */
    public final void m121322l() {
        this.f113700q.checkIsOnValidThread();
        C37291c.m153262d("RkVideoEncoder", "Releasing MediaCodec on output thread");
        this.f113701r.m121327c();
        try {
            this.f113704u.stop();
        } catch (Exception e11) {
            C37291c.m153263e("RkVideoEncoder", "Media encoder stop failed", e11);
        }
        try {
            this.f113704u.release();
        } catch (Exception e12) {
            C37291c.m153263e("RkVideoEncoder", "Media encoder release failed", e12);
            this.f113683G = e12;
        }
        this.f113680D = null;
        C37291c.m153262d("RkVideoEncoder", "Release on output thread done");
    }

    /* renamed from: m */
    public final VideoCodecStatus m121323m() {
        String str = (String) this.f113686c.poll();
        if (str == null) {
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        this.f113685b = str;
        return m121321k();
    }

    /* renamed from: n */
    public final VideoCodecStatus m121324n() {
        this.f113700q.checkIsOnValidThread();
        this.f113681E = this.f113694k.getAdjustedBitrateBps();
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", this.f113681E);
            this.f113704u.setParameters(bundle);
            return VideoCodecStatus.OK;
        } catch (IllegalStateException e11) {
            C37291c.m153263e("RkVideoEncoder", "updateBitrate failed", e11);
            return VideoCodecStatus.ERROR;
        }
    }

    @Override // org.webrtc.VideoEncoder
    public VideoCodecStatus release() {
        VideoCodecStatus videoCodecStatus;
        this.f113699p.checkIsOnValidThread();
        if (this.f113706w == null) {
            videoCodecStatus = VideoCodecStatus.OK;
        } else {
            this.f113682F = false;
            if (!ThreadUtils.joinUninterruptibly(this.f113706w, 5000L)) {
                C37291c.m153265g("RkVideoEncoder", "Media encoder release timeout");
                videoCodecStatus = VideoCodecStatus.TIMEOUT;
            } else if (this.f113683G != null) {
                C37291c.m153263e("RkVideoEncoder", "Media encoder release exception", this.f113683G);
                videoCodecStatus = VideoCodecStatus.ERROR;
            } else {
                videoCodecStatus = VideoCodecStatus.OK;
            }
        }
        this.f113696m.release();
        this.f113697n.release();
        EglBase14 eglBase14 = this.f113707x;
        if (eglBase14 != null) {
            eglBase14.release();
            this.f113707x = null;
        }
        Surface surface = this.f113708y;
        if (surface != null) {
            surface.release();
            this.f113708y = null;
        }
        this.f113698o.clear();
        this.f113704u = null;
        this.f113705v = null;
        this.f113706w = null;
        this.f113699p.detachThread();
        return videoCodecStatus;
    }

    @Override // org.webrtc.VideoEncoder
    public VideoCodecStatus setRateAllocation(VideoEncoder.BitrateAllocation bitrateAllocation, int i11) {
        this.f113699p.checkIsOnValidThread();
        if (i11 > 15) {
            i11 = 15;
        }
        this.f113694k.setTargets(bitrateAllocation.getSum(), i11);
        return VideoCodecStatus.OK;
    }

    public RkVideoEncoder(InterfaceC29957i interfaceC29957i, LinkedList linkedList, VideoCodecMimeType videoCodecMimeType, Integer num, Integer num2, Map map, int i11, int i12, BitrateAdjuster bitrateAdjuster, EglBase14.Context context) {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.f113699p = threadChecker;
        this.f113700q = new ThreadUtils.ThreadChecker();
        this.f113701r = new C29940b();
        this.f113684a = interfaceC29957i;
        this.f113686c = linkedList;
        this.f113685b = (String) linkedList.poll();
        this.f113687d = videoCodecMimeType;
        this.f113688e = num;
        this.f113689f = num2;
        this.f113690g = YuvFormat.valueOf(num2.intValue());
        this.f113691h = map;
        this.f113692i = i11;
        this.f113693j = TimeUnit.MILLISECONDS.toNanos(i12);
        this.f113694k = bitrateAdjuster;
        this.f113695l = context;
        C37291c.m153262d("RkVideoEncoder", "ctor name: " + this.f113685b + " type: " + videoCodecMimeType);
        threadChecker.detachThread();
    }

    @Override // org.webrtc.VideoEncoder
    public /* synthetic */ long createNativeVideoEncoder() {
        return C38821v0.m158576a(this);
    }

    @Override // org.webrtc.VideoEncoder
    public /* synthetic */ VideoEncoder.ResolutionBitrateLimits[] getResolutionBitrateLimits() {
        return C38821v0.m158577b(this);
    }

    @Override // org.webrtc.VideoEncoder
    public /* synthetic */ boolean isHardwareEncoder() {
        return C38821v0.m158578c(this);
    }
}
