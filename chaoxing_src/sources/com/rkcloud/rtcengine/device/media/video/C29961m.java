package com.rkcloud.rtcengine.device.media.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import l00.C37291c;
import org.webrtc.C38815s0;
import org.webrtc.EglBase;
import org.webrtc.EncodedImage;
import org.webrtc.JavaI420Buffer;
import org.webrtc.NV12Buffer;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoCodecMimeType;
import org.webrtc.VideoCodecStatus;
import org.webrtc.VideoDecoder;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.YuvHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29961m implements VideoDecoder, VideoSink {

    /* renamed from: a */
    public final InterfaceC29957i f113771a;

    /* renamed from: b */
    public String f113772b;

    /* renamed from: c */
    public final LinkedList f113773c;

    /* renamed from: d */
    public final VideoCodecMimeType f113774d;

    /* renamed from: e */
    public final BlockingDeque f113775e;

    /* renamed from: f */
    public int f113776f;

    /* renamed from: g */
    public Thread f113777g;

    /* renamed from: h */
    public ThreadUtils.ThreadChecker f113778h;

    /* renamed from: i */
    public ThreadUtils.ThreadChecker f113779i;

    /* renamed from: j */
    public volatile boolean f113780j;

    /* renamed from: k */
    public volatile Exception f113781k;

    /* renamed from: m */
    public int f113783m;

    /* renamed from: n */
    public int f113784n;

    /* renamed from: o */
    public int f113785o;

    /* renamed from: p */
    public int f113786p;

    /* renamed from: q */
    public boolean f113787q;

    /* renamed from: r */
    public boolean f113788r;

    /* renamed from: s */
    public final EglBase.Context f113789s;

    /* renamed from: t */
    public SurfaceTextureHelper f113790t;

    /* renamed from: u */
    public Surface f113791u;

    /* renamed from: w */
    public b f113793w;

    /* renamed from: x */
    public VideoDecoder.Callback f113794x;

    /* renamed from: y */
    public InterfaceC29955h f113795y;

    /* renamed from: l */
    public final Object f113782l = new Object();

    /* renamed from: v */
    public final Object f113792v = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.m$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            C29961m.this.f113778h = new ThreadUtils.ThreadChecker();
            while (C29961m.this.f113780j) {
                C29961m.this.m121416m();
            }
            C29961m.this.m121417n();
        }
    }

    @Override // org.webrtc.VideoDecoder
    public boolean getPrefersLateDecoding() {
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.m$b */
    public static class b {

        /* renamed from: a */
        public final long f113797a;

        /* renamed from: b */
        public final Integer f113798b;

        public b(long j11, Integer num) {
            this.f113797a = j11;
            this.f113798b = num;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.m$c */
    public static class c {

        /* renamed from: a */
        public final long f113799a;

        /* renamed from: b */
        public final int f113800b;

        public c(long j11, int i11) {
            this.f113799a = j11;
            this.f113800b = i11;
        }
    }

    /* renamed from: a */
    public final Thread m121404a() {
        return new a("AndroidVideoDecoder.outputThread");
    }

    /* renamed from: b */
    public final VideoFrame.Buffer m121405b(ByteBuffer byteBuffer, int i11, int i12, int i13, int i14) {
        if (i11 % 2 != 0) {
            throw new AssertionError("Stride is not divisible by two: " + i11);
        }
        int i15 = (i13 + 1) / 2;
        int i16 = i12 % 2;
        int i17 = i16 == 0 ? (i14 + 1) / 2 : i14 / 2;
        int i18 = i11 / 2;
        int i19 = i11 * i12;
        int i21 = i18 * i17;
        int i22 = i19 + ((i18 * i12) / 2);
        int i23 = i22 + i21;
        VideoFrame.I420Buffer i420BufferM121406c = m121406c(i13, i14);
        byteBuffer.limit(i11 * i14);
        byteBuffer.position(0);
        m121410g(byteBuffer.slice(), i11, i420BufferM121406c.getDataY(), i420BufferM121406c.getStrideY(), i13, i14);
        byteBuffer.limit(i19 + i21);
        byteBuffer.position(i19);
        m121410g(byteBuffer.slice(), i18, i420BufferM121406c.getDataU(), i420BufferM121406c.getStrideU(), i15, i17);
        if (i16 == 1) {
            byteBuffer.position(i19 + (i18 * (i17 - 1)));
            ByteBuffer dataU = i420BufferM121406c.getDataU();
            dataU.position(i420BufferM121406c.getStrideU() * i17);
            dataU.put(byteBuffer);
        }
        byteBuffer.limit(i23);
        byteBuffer.position(i22);
        m121410g(byteBuffer.slice(), i18, i420BufferM121406c.getDataV(), i420BufferM121406c.getStrideV(), i15, i17);
        if (i16 == 1) {
            byteBuffer.position(i22 + (i18 * (i17 - 1)));
            ByteBuffer dataV = i420BufferM121406c.getDataV();
            dataV.position(i420BufferM121406c.getStrideV() * i17);
            dataV.put(byteBuffer);
        }
        return i420BufferM121406c;
    }

    /* renamed from: d */
    public final void m121407d(int i11, MediaCodec.BufferInfo bufferInfo, int i12, Integer num) throws Throwable {
        int i13;
        int i14;
        int i15;
        int i16;
        C29961m c29961m;
        VideoFrame.Buffer bufferM121413j;
        synchronized (this.f113782l) {
            try {
                i13 = this.f113783m;
                i14 = this.f113784n;
                i15 = this.f113785o;
                i16 = this.f113786p;
            } catch (Throwable th2) {
                th = th2;
                while (true) {
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        }
        int i17 = bufferInfo.size;
        if (i17 < ((i13 * i14) * 3) / 2) {
            C37291c.m153265g("RkVideoDecoder", "Insufficient output buffer size: " + bufferInfo.size);
            return;
        }
        if (i17 < ((i15 * i14) * 3) / 2 && i16 == i14 && i15 > i13) {
            i15 = (i17 * 2) / (i14 * 3);
        }
        int i18 = i15;
        ByteBuffer byteBuffer = this.f113795y.getOutputBuffers()[i11];
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        if (this.f113776f == 19) {
            c29961m = this;
            bufferM121413j = c29961m.m121405b(byteBufferSlice, i18, i16, i13, i14);
        } else {
            c29961m = this;
            bufferM121413j = c29961m.m121413j(byteBufferSlice, i18, i16, i13, i14);
        }
        c29961m.f113795y.releaseOutputBuffer(i11, false);
        VideoFrame videoFrame = new VideoFrame(bufferM121413j, i12, bufferInfo.presentationTimeUs * 1000);
        c29961m.f113794x.onDecodedFrame(videoFrame, num, null);
        videoFrame.release();
    }

    @Override // org.webrtc.VideoDecoder
    public VideoCodecStatus decode(EncodedImage encodedImage, VideoDecoder.DecodeInfo decodeInfo) {
        int i11;
        int i12;
        VideoCodecStatus videoCodecStatusM121415l;
        this.f113779i.checkIsOnValidThread();
        if (this.f113795y == null || this.f113794x == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("decode uninitalized, codec: ");
            sb2.append(this.f113795y != null);
            sb2.append(", callback: ");
            sb2.append(this.f113794x);
            C37291c.m153262d("RkVideoDecoder", sb2.toString());
            return VideoCodecStatus.UNINITIALIZED;
        }
        ByteBuffer byteBuffer = encodedImage.buffer;
        if (byteBuffer == null) {
            C37291c.m153265g("RkVideoDecoder", "decode() - no input data");
            return VideoCodecStatus.ERR_PARAMETER;
        }
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            C37291c.m153265g("RkVideoDecoder", "decode() - input buffer empty");
            return VideoCodecStatus.ERR_PARAMETER;
        }
        synchronized (this.f113782l) {
            i11 = this.f113783m;
            i12 = this.f113784n;
        }
        int i13 = encodedImage.encodedWidth;
        int i14 = encodedImage.encodedHeight;
        if (i13 * i14 > 0 && ((i13 != i11 || i14 != i12) && (videoCodecStatusM121415l = m121415l(i13, i14)) != VideoCodecStatus.OK)) {
            return videoCodecStatusM121415l;
        }
        if (this.f113788r) {
            if (encodedImage.frameType != EncodedImage.FrameType.VideoFrameKey) {
                C37291c.m153265g("RkVideoDecoder", "decode() - key frame required first");
                return VideoCodecStatus.NO_OUTPUT;
            }
            if (!encodedImage.completeFrame) {
                C37291c.m153265g("RkVideoDecoder", "decode() - complete frame required first");
                return VideoCodecStatus.NO_OUTPUT;
            }
        }
        try {
            int iDequeueInputBuffer = this.f113795y.dequeueInputBuffer(500000L);
            if (iDequeueInputBuffer < 0) {
                C37291c.m153265g("RkVideoDecoder", "decode() - no HW buffers available; decoder falling behind");
                return VideoCodecStatus.ERROR;
            }
            try {
                ByteBuffer byteBuffer2 = this.f113795y.getInputBuffers()[iDequeueInputBuffer];
                if (byteBuffer2.capacity() < iRemaining) {
                    C37291c.m153265g("RkVideoDecoder", "decode() - HW buffer too small");
                    return VideoCodecStatus.ERROR;
                }
                byteBuffer2.put(encodedImage.buffer);
                this.f113775e.offer(new c(SystemClock.elapsedRealtime(), encodedImage.rotation));
                try {
                    this.f113795y.queueInputBuffer(iDequeueInputBuffer, 0, iRemaining, TimeUnit.NANOSECONDS.toMicros(encodedImage.captureTimeNs), 0);
                    if (this.f113788r) {
                        this.f113788r = false;
                    }
                    return VideoCodecStatus.OK;
                } catch (IllegalStateException e11) {
                    C37291c.m153263e("RkVideoDecoder", "queueInputBuffer failed", e11);
                    this.f113775e.pollLast();
                    return VideoCodecStatus.ERROR;
                }
            } catch (IllegalStateException e12) {
                C37291c.m153263e("RkVideoDecoder", "getInputBuffers failed", e12);
                return VideoCodecStatus.ERROR;
            }
        } catch (IllegalStateException e13) {
            C37291c.m153263e("RkVideoDecoder", "dequeueInputBuffer failed", e13);
            return VideoCodecStatus.ERROR;
        }
    }

    /* renamed from: e */
    public final void m121408e(MediaFormat mediaFormat) {
        int integer;
        int integer2;
        this.f113778h.checkIsOnValidThread();
        C37291c.m153262d("RkVideoDecoder", "Decoder format changed: " + mediaFormat.toString());
        if (mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
            integer = (mediaFormat.getInteger("crop-right") + 1) - mediaFormat.getInteger("crop-left");
            integer2 = (mediaFormat.getInteger("crop-bottom") + 1) - mediaFormat.getInteger("crop-top");
        } else {
            integer = mediaFormat.getInteger("width");
            integer2 = mediaFormat.getInteger("height");
        }
        synchronized (this.f113782l) {
            try {
                if (!this.f113787q || (this.f113783m == integer && this.f113784n == integer2)) {
                    this.f113783m = integer;
                    this.f113784n = integer2;
                    if (this.f113790t == null && mediaFormat.containsKey("color-format")) {
                        this.f113776f = mediaFormat.getInteger("color-format");
                        C37291c.m153262d("RkVideoDecoder", "Color: 0x" + Integer.toHexString(this.f113776f));
                        if (!C29953g.m121343d(this.f113776f)) {
                            m121409f(new IllegalStateException("Unsupported color format: " + this.f113776f));
                            return;
                        }
                    }
                    synchronized (this.f113782l) {
                        try {
                            if (mediaFormat.containsKey("stride")) {
                                this.f113785o = mediaFormat.getInteger("stride");
                            }
                            if (mediaFormat.containsKey("slice-height")) {
                                this.f113786p = mediaFormat.getInteger("slice-height");
                            }
                            C37291c.m153262d("RkVideoDecoder", "Frame stride and slice height: " + this.f113785o + " x " + this.f113786p);
                            this.f113785o = Math.max(this.f113783m, this.f113785o);
                            this.f113786p = Math.max(this.f113784n, this.f113786p);
                        } finally {
                        }
                    }
                    return;
                }
                m121409f(new RuntimeException("Unexpected size change. Configured " + this.f113783m + "*" + this.f113784n + ". New " + integer + "*" + integer2));
            } finally {
            }
        }
    }

    /* renamed from: f */
    public final void m121409f(Exception exc) {
        this.f113778h.checkIsOnValidThread();
        this.f113780j = false;
        this.f113781k = exc;
    }

    @Override // org.webrtc.VideoDecoder
    public String getImplementationName() {
        return this.f113772b;
    }

    /* renamed from: h */
    public SurfaceTextureHelper m121411h() {
        return SurfaceTextureHelper.create("decoder-texture-thread", this.f113789s);
    }

    /* renamed from: i */
    public final VideoCodecStatus m121412i(int i11, int i12) {
        this.f113779i.checkIsOnValidThread();
        C37291c.m153262d("RkVideoDecoder", "initDecodeInternal name: " + this.f113772b + " type: " + this.f113774d + " width: " + i11 + " height: " + i12);
        if (this.f113777g != null) {
            C37291c.m153265g("RkVideoDecoder", "initDecodeInternal called while the codec is already running");
            return m121420q();
        }
        this.f113783m = i11;
        this.f113784n = i12;
        this.f113785o = i11;
        this.f113786p = i12;
        this.f113787q = false;
        this.f113788r = true;
        try {
            this.f113795y = this.f113771a.createByCodecName(this.f113772b);
            try {
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.f113774d.mimeType(), i11, i12);
                if (this.f113789s == null) {
                    mediaFormatCreateVideoFormat.setInteger("color-format", this.f113776f);
                }
                this.f113795y.configure(mediaFormatCreateVideoFormat, this.f113791u, null, 0);
                this.f113795y.start();
                this.f113780j = true;
                Thread threadM121404a = m121404a();
                this.f113777g = threadM121404a;
                threadM121404a.start();
                C37291c.m153262d("RkVideoDecoder", "initDecodeInternal done");
                return VideoCodecStatus.OK;
            } catch (Exception e11) {
                C37291c.m153263e("RkVideoDecoder", "initDecode failed", e11);
                release();
                return m121420q();
            }
        } catch (Exception unused) {
            C37291c.m153265g("RkVideoDecoder", "Cannot create media decoder " + this.f113772b);
            return m121420q();
        }
    }

    @Override // org.webrtc.VideoDecoder
    public VideoCodecStatus initDecode(VideoDecoder.Settings settings, VideoDecoder.Callback callback) {
        this.f113779i = new ThreadUtils.ThreadChecker();
        this.f113794x = callback;
        if (this.f113789s != null) {
            this.f113790t = m121411h();
            this.f113791u = new Surface(this.f113790t.getSurfaceTexture());
            this.f113790t.startListening(this);
        }
        return m121412i(settings.width, settings.height);
    }

    /* renamed from: j */
    public final VideoFrame.Buffer m121413j(ByteBuffer byteBuffer, int i11, int i12, int i13, int i14) {
        return new NV12Buffer(i13, i14, i11, i12, byteBuffer, null).toI420();
    }

    /* renamed from: k */
    public final void m121414k(int i11, MediaCodec.BufferInfo bufferInfo, int i12, Integer num) {
        int i13;
        int i14;
        synchronized (this.f113782l) {
            i13 = this.f113783m;
            i14 = this.f113784n;
        }
        synchronized (this.f113792v) {
            try {
                if (this.f113793w != null) {
                    this.f113795y.releaseOutputBuffer(i11, false);
                    return;
                }
                this.f113790t.setTextureSize(i13, i14);
                this.f113790t.setFrameRotation(i12);
                this.f113793w = new b(bufferInfo.presentationTimeUs, num);
                this.f113795y.releaseOutputBuffer(i11, true);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public final VideoCodecStatus m121415l(int i11, int i12) {
        this.f113779i.checkIsOnValidThread();
        VideoCodecStatus videoCodecStatusM121418o = m121418o();
        return videoCodecStatusM121418o != VideoCodecStatus.OK ? videoCodecStatusM121418o : m121412i(i11, i12);
    }

    /* renamed from: m */
    public void m121416m() throws Throwable {
        Integer numValueOf;
        int i11;
        this.f113778h.checkIsOnValidThread();
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = this.f113795y.dequeueOutputBuffer(bufferInfo, 100000L);
            if (iDequeueOutputBuffer == -2) {
                m121408e(this.f113795y.getOutputFormat());
                return;
            }
            if (iDequeueOutputBuffer < 0) {
                C37291c.m153267i("RkVideoDecoder", "dequeueOutputBuffer returned " + iDequeueOutputBuffer);
                return;
            }
            c cVar = (c) this.f113775e.poll();
            if (cVar != null) {
                numValueOf = Integer.valueOf((int) (SystemClock.elapsedRealtime() - cVar.f113799a));
                i11 = cVar.f113800b;
            } else {
                numValueOf = null;
                i11 = 0;
            }
            this.f113787q = true;
            if (this.f113790t != null) {
                m121414k(iDequeueOutputBuffer, bufferInfo, i11, numValueOf);
            } else {
                m121407d(iDequeueOutputBuffer, bufferInfo, i11, numValueOf);
            }
        } catch (IllegalStateException e11) {
            C37291c.m153263e("RkVideoDecoder", "deliverDecodedFrame failed", e11);
        }
    }

    /* renamed from: n */
    public final void m121417n() {
        this.f113778h.checkIsOnValidThread();
        C37291c.m153262d("RkVideoDecoder", "Releasing MediaCodec on output thread");
        try {
            this.f113795y.stop();
        } catch (Exception e11) {
            C37291c.m153263e("RkVideoDecoder", "Media decoder stop failed", e11);
        }
        try {
            this.f113795y.release();
        } catch (Exception e12) {
            C37291c.m153263e("RkVideoDecoder", "Media decoder release failed", e12);
            this.f113781k = e12;
        }
        C37291c.m153262d("RkVideoDecoder", "Release on output thread done");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final VideoCodecStatus m121418o() {
        if (!this.f113780j) {
            C37291c.m153262d("RkVideoDecoder", "release: Decoder is not running.");
            return VideoCodecStatus.OK;
        }
        try {
            this.f113780j = false;
            if (!ThreadUtils.joinUninterruptibly(this.f113777g, 5000L)) {
                C37291c.m153263e("RkVideoDecoder", "Media decoder release timeout", new RuntimeException());
                return VideoCodecStatus.TIMEOUT;
            }
            if (this.f113781k != null) {
                C37291c.m153263e("RkVideoDecoder", "Media decoder release error", new RuntimeException(this.f113781k));
                this.f113781k = null;
                return VideoCodecStatus.ERROR;
            }
            this.f113795y = null;
            this.f113777g = null;
            return VideoCodecStatus.OK;
        } finally {
            this.f113795y = null;
            this.f113777g = null;
        }
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        long j11;
        Integer num;
        synchronized (this.f113792v) {
            b bVar = this.f113793w;
            if (bVar == null) {
                throw new IllegalStateException("Rendered texture metadata was null in onTextureFrameAvailable.");
            }
            j11 = bVar.f113797a * 1000;
            num = bVar.f113798b;
            this.f113793w = null;
        }
        this.f113794x.onDecodedFrame(new VideoFrame(videoFrame.getBuffer(), videoFrame.getRotation(), j11), num, null);
    }

    /* renamed from: p */
    public void m121419p() {
        this.f113791u.release();
    }

    /* renamed from: q */
    public final VideoCodecStatus m121420q() {
        String str = (String) this.f113773c.poll();
        if (str == null) {
            return VideoCodecStatus.FALLBACK_SOFTWARE;
        }
        this.f113772b = str;
        return m121415l(this.f113783m, this.f113784n);
    }

    @Override // org.webrtc.VideoDecoder
    public VideoCodecStatus release() {
        C37291c.m153262d("RkVideoDecoder", "release");
        VideoCodecStatus videoCodecStatusM121418o = m121418o();
        if (this.f113791u != null) {
            m121419p();
            this.f113791u = null;
            this.f113790t.stopListening();
            this.f113790t.dispose();
            this.f113790t = null;
        }
        synchronized (this.f113792v) {
            this.f113793w = null;
        }
        this.f113794x = null;
        this.f113775e.clear();
        return videoCodecStatusM121418o;
    }

    public C29961m(InterfaceC29957i interfaceC29957i, LinkedList linkedList, VideoCodecMimeType videoCodecMimeType, int i11, EglBase.Context context) {
        if (C29953g.m121343d(i11)) {
            this.f113771a = interfaceC29957i;
            this.f113773c = linkedList;
            this.f113772b = (String) linkedList.poll();
            this.f113774d = videoCodecMimeType;
            this.f113776f = i11;
            this.f113789s = context;
            this.f113775e = new LinkedBlockingDeque();
            C37291c.m153262d("RkVideoDecoder", "ctor name: " + this.f113772b + " type: " + videoCodecMimeType + " color format: " + i11 + " context: " + context);
            return;
        }
        throw new IllegalArgumentException("Unsupported color format: " + i11);
    }

    /* renamed from: c */
    public VideoFrame.I420Buffer m121406c(int i11, int i12) {
        return JavaI420Buffer.allocate(i11, i12);
    }

    @Override // org.webrtc.VideoDecoder
    public /* synthetic */ long createNativeVideoDecoder() {
        return C38815s0.m158572a(this);
    }

    /* renamed from: g */
    public void m121410g(ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, int i12, int i13, int i14) {
        YuvHelper.copyPlane(byteBuffer, i11, byteBuffer2, i12, i13, i14);
    }
}
