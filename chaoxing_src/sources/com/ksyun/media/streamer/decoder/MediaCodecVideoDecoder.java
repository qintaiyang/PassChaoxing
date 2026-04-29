package com.ksyun.media.streamer.decoder;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import com.ksyun.media.streamer.util.gles.TexTransformUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(19)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MediaCodecVideoDecoder extends Decoder<ImgPacket, ImgTexFrame> implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: g */
    private static final String f107156g = "MediaCodecVideoDecoder";

    /* renamed from: h */
    private MediaCodec f107166h;

    /* renamed from: i */
    private MediaCodec.BufferInfo f107167i;

    /* renamed from: l */
    private VideoCodecFormat f107170l;

    /* renamed from: m */
    private GLRender f107171m;

    /* renamed from: n */
    private ImgTexFormat f107172n;

    /* renamed from: o */
    private int f107173o;

    /* renamed from: p */
    private SurfaceTexture f107174p;

    /* renamed from: q */
    private Surface f107175q;

    /* renamed from: r */
    private float[] f107176r;

    /* renamed from: s */
    private int f107177s;

    /* renamed from: u */
    private boolean f107179u;

    /* renamed from: v */
    private AtomicInteger f107180v;

    /* renamed from: w */
    private AtomicInteger f107181w;

    /* renamed from: z */
    private Thread f107184z;

    /* renamed from: j */
    private ByteBuffer[] f107168j = null;

    /* renamed from: k */
    private ByteBuffer[] f107169k = null;

    /* renamed from: t */
    private final Object f107178t = new Object();

    /* renamed from: x */
    private int f107182x = 0;

    /* renamed from: y */
    private long f107183y = 0;

    /* renamed from: A */
    private volatile boolean f107157A = false;

    /* renamed from: B */
    private volatile boolean f107158B = false;

    /* renamed from: C */
    private volatile boolean f107159C = false;

    /* renamed from: D */
    private volatile boolean f107160D = false;

    /* renamed from: E */
    private volatile boolean f107161E = true;

    /* renamed from: F */
    private volatile boolean f107162F = true;

    /* renamed from: G */
    private final Object f107163G = new Object();

    /* renamed from: H */
    private GLRender.OnReadyListener f107164H = new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.decoder.MediaCodecVideoDecoder.1
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
        public void onReady() {
            MediaCodecVideoDecoder.this.f107173o = GlUtil.createOESTextureObject();
            if (MediaCodecVideoDecoder.this.f107174p != null) {
                MediaCodecVideoDecoder.this.f107174p.release();
            }
            if (MediaCodecVideoDecoder.this.f107175q != null) {
                MediaCodecVideoDecoder.this.f107175q.release();
            }
            MediaCodecVideoDecoder.this.f107174p = new SurfaceTexture(MediaCodecVideoDecoder.this.f107173o);
            MediaCodecVideoDecoder.this.f107174p.setOnFrameAvailableListener(MediaCodecVideoDecoder.this);
            synchronized (MediaCodecVideoDecoder.this.f107178t) {
                try {
                    MediaCodecVideoDecoder.this.f107175q = new Surface(MediaCodecVideoDecoder.this.f107174p);
                    if (MediaCodecVideoDecoder.this.f107170l != null) {
                        MediaCodecVideoDecoder.this.f107174p.setDefaultBufferSize(MediaCodecVideoDecoder.this.f107170l.width, MediaCodecVideoDecoder.this.f107170l.height);
                    }
                    MediaCodecVideoDecoder.this.f107178t.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    };

    /* renamed from: I */
    private GLRender.OnReleasedListener f107165I = new GLRender.OnReleasedListener() { // from class: com.ksyun.media.streamer.decoder.MediaCodecVideoDecoder.2
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReleasedListener
        public void onReleased() {
            if (MediaCodecVideoDecoder.this.f107174p != null) {
                MediaCodecVideoDecoder.this.f107174p.release();
                MediaCodecVideoDecoder.this.f107174p = null;
            }
            if (MediaCodecVideoDecoder.this.f107175q != null) {
                MediaCodecVideoDecoder.this.f107175q.release();
                MediaCodecVideoDecoder.this.f107175q = null;
            }
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.decoder.MediaCodecVideoDecoder$a */
    public class C28344a extends Thread {
        private C28344a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!MediaCodecVideoDecoder.this.f107157A) {
                if (MediaCodecVideoDecoder.this.f107180v.get() != MediaCodecVideoDecoder.this.f107181w.get()) {
                    synchronized (MediaCodecVideoDecoder.this.f107163G) {
                        if (MediaCodecVideoDecoder.this.f107160D) {
                            try {
                                MediaCodecVideoDecoder.this.f107163G.wait();
                            } catch (InterruptedException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (MediaCodecVideoDecoder.this.f107159C) {
                        MediaCodecVideoDecoder.this.flushDecoder();
                    } else {
                        MediaCodecVideoDecoder mediaCodecVideoDecoder = MediaCodecVideoDecoder.this;
                        mediaCodecVideoDecoder.drain(mediaCodecVideoDecoder.f107158B);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private void m113997c(ImgPacket imgPacket) throws MediaCodec.CryptoException {
        int i11;
        if (this.f107166h == null) {
            return;
        }
        if ((imgPacket.flags & 64) != 0) {
            this.f107160D = true;
            synchronized (this.f107163G) {
                this.f107166h.flush();
                this.f107160D = false;
                this.f107161E = false;
                this.f107163G.notifyAll();
            }
            this.f107180v.set(0);
            this.f107181w.set(0);
            return;
        }
        this.f107180v.incrementAndGet();
        int iDequeueInputBuffer = this.f107166h.dequeueInputBuffer(-1L);
        if (iDequeueInputBuffer >= 0) {
            this.f107158B = false;
            if ((imgPacket.flags & 1) != 0) {
                this.f107183y = imgPacket.pts;
                i11 = 1;
            } else {
                i11 = 0;
            }
            ByteBuffer byteBuffer = imgPacket.buf;
            int iLimit = byteBuffer != null ? byteBuffer.limit() : 0;
            this.f107168j[iDequeueInputBuffer].clear();
            if (iLimit > 0) {
                this.f107168j[iDequeueInputBuffer].put(imgPacket.buf);
            }
            int i12 = imgPacket.flags;
            if ((i12 & 4) == 0 && (i12 & 32) == 0) {
                this.f107166h.queueInputBuffer(iDequeueInputBuffer, 0, iLimit, imgPacket.pts * 1000, i11);
            } else {
                synchronized (this.f107163G) {
                    try {
                        try {
                            int i13 = imgPacket.flags;
                            if ((i13 & 4) != 0) {
                                i11 |= 4;
                                this.f107158B = true;
                            } else if ((i13 & 32) != 0) {
                                i11 |= 4;
                                this.f107159C = true;
                            }
                            this.f107166h.queueInputBuffer(iDequeueInputBuffer, 0, iLimit, imgPacket.pts * 1000, i11);
                            this.f107163G.wait();
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f107161E = true;
        }
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: b */
    public void mo113970b() {
        this.f107180v.set(0);
        this.f107181w.set(0);
        this.f107158B = false;
        this.f107159C = false;
        this.f107160D = false;
        MediaCodec mediaCodec = this.f107166h;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.f107166h.release();
            this.f107166h = null;
        }
        if (this.f107184z != null) {
            this.f107157A = true;
            this.f107184z = null;
        }
    }

    public void drain(boolean z11) {
        int iDequeueOutputBuffer;
        if (this.f107166h == null || this.f107180v.get() == 0) {
            return;
        }
        if (this.f107167i == null) {
            this.f107167i = new MediaCodec.BufferInfo();
        }
        synchronized (this.f107163G) {
            iDequeueOutputBuffer = this.f107166h.dequeueOutputBuffer(this.f107167i, this.f107182x);
        }
        boolean z12 = (this.f107167i.flags & 4) != 0;
        if (iDequeueOutputBuffer >= 0) {
            this.f107181w.incrementAndGet();
            if (!z12) {
                boolean z13 = this.f107167i.size != 0;
                synchronized (this.f107163G) {
                    try {
                        if (this.f107161E) {
                            this.f107166h.releaseOutputBuffer(iDequeueOutputBuffer, z13);
                            if (z13) {
                                MediaCodec.BufferInfo bufferInfo = this.f107167i;
                                m113993a(bufferInfo.presentationTimeUs, bufferInfo.flags);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            ImgTexFrame imgTexFrame = new ImgTexFrame(this.f107172n, -1, null, 0L);
            if (this.f107158B) {
                imgTexFrame.flags |= 4;
                this.mSrcPin.onFrameAvailable(imgTexFrame);
                flush();
                stop();
            } else {
                this.f107166h.flush();
                this.f107159C = false;
                imgTexFrame.flags |= 32;
                this.mSrcPin.onFrameAvailable(imgTexFrame);
            }
            synchronized (this.f107163G) {
                this.f107163G.notifyAll();
            }
            return;
        }
        if (iDequeueOutputBuffer == -3) {
            this.f107169k = this.f107166h.getOutputBuffers();
            Log.d(f107156g, "decoder output buffers have changed.");
            return;
        }
        if (iDequeueOutputBuffer == -2) {
            MediaFormat outputFormat = this.f107166h.getOutputFormat();
            Log.d(f107156g, "decode output format changed: " + outputFormat);
            int integer = outputFormat.getInteger("width");
            int integer2 = outputFormat.getInteger("height");
            VideoCodecFormat videoCodecFormat = this.f107170l;
            TexTransformUtil.calTransformMatrix(this.f107176r, videoCodecFormat.width / integer, videoCodecFormat.height / integer2, this.f107177s);
            return;
        }
        if (iDequeueOutputBuffer != -1) {
            Log.w(f107156g, "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
            return;
        }
        if (!z11) {
            this.f107182x = 10000;
        } else {
            Log.d(f107156g, "waiting decoder flushing...");
            this.f107182x = 10000;
        }
    }

    public void enableMultiThread(boolean z11) {
        this.f107162F = z11;
    }

    public void flushDecoder() {
        int iDequeueOutputBuffer;
        if (this.f107167i == null) {
            this.f107167i = new MediaCodec.BufferInfo();
        }
        while (true) {
            synchronized (this.f107163G) {
                iDequeueOutputBuffer = this.f107166h.dequeueOutputBuffer(this.f107167i, this.f107182x);
            }
            boolean z11 = (this.f107167i.flags & 4) != 0;
            if (iDequeueOutputBuffer >= 0) {
                this.f107181w.incrementAndGet();
                if (z11) {
                    this.f107166h.flush();
                    this.f107159C = false;
                    ImgTexFormat imgTexFormat = this.f107172n;
                    ImgTexFrame imgTexFrame = new ImgTexFrame(new ImgTexFormat(3, imgTexFormat.width, imgTexFormat.height), -1, null, 0L);
                    imgTexFrame.flags |= 32;
                    this.mSrcPin.onFrameAvailable(imgTexFrame);
                    synchronized (this.f107163G) {
                        this.f107163G.notifyAll();
                    }
                    return;
                }
                boolean z12 = this.f107167i.size != 0;
                synchronized (this.f107163G) {
                    this.f107166h.releaseOutputBuffer(iDequeueOutputBuffer, z12);
                }
                if (z12) {
                    MediaCodec.BufferInfo bufferInfo = this.f107167i;
                    m113993a(bufferInfo.presentationTimeUs, bufferInfo.flags);
                }
            } else if (iDequeueOutputBuffer == -3) {
                this.f107169k = this.f107166h.getOutputBuffers();
                Log.d(f107156g, "decoder output buffers have changed.");
            } else if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.f107166h.getOutputFormat();
                Log.d(f107156g, "do flush decode output format changed: " + outputFormat);
                int integer = outputFormat.getInteger("width");
                int integer2 = outputFormat.getInteger("height");
                VideoCodecFormat videoCodecFormat = this.f107170l;
                TexTransformUtil.calTransformMatrix(this.f107176r, videoCodecFormat.width / integer, videoCodecFormat.height / integer2, this.f107177s);
            } else {
                if (iDequeueOutputBuffer != -1) {
                    Log.w(f107156g, "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                    return;
                }
                Log.d(f107156g, "do flush waiting decoder flushing...");
                this.f107182x = 10000;
            }
        }
    }

    public void flushDequeue() {
        int iDequeueOutputBuffer;
        if (this.f107180v.get() == 0) {
            return;
        }
        if (this.f107167i == null) {
            this.f107167i = new MediaCodec.BufferInfo();
        }
        while (true) {
            synchronized (this.f107163G) {
                iDequeueOutputBuffer = this.f107166h.dequeueOutputBuffer(this.f107167i, this.f107182x);
            }
            boolean z11 = (this.f107167i.flags & 4) != 0;
            if (iDequeueOutputBuffer >= 0) {
                this.f107181w.incrementAndGet();
                if (z11) {
                    synchronized (this.f107163G) {
                        this.f107163G.notifyAll();
                    }
                    flush();
                    stop();
                    return;
                }
                boolean z12 = this.f107167i.size != 0;
                synchronized (this.f107163G) {
                    this.f107166h.releaseOutputBuffer(iDequeueOutputBuffer, z12);
                }
                if (z12) {
                    MediaCodec.BufferInfo bufferInfo = this.f107167i;
                    m113993a(bufferInfo.presentationTimeUs, bufferInfo.flags);
                }
            } else {
                if (iDequeueOutputBuffer != -1) {
                    Log.w(f107156g, "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                    return;
                }
                Log.d(f107156g, "flush waiting decoder flushing...");
                this.f107182x = 10000;
            }
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.f107178t) {
            try {
                if (this.f107179u) {
                    Log.e(f107156g, "mFrameAvailable already set, frame could be dropped");
                    return;
                }
                this.f107174p.updateTexImage();
                this.f107179u = true;
                this.f107178t.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public MediaCodecVideoDecoder(GLRender gLRender) {
        this.f107171m = gLRender;
        gLRender.addListener(this.f107164H);
        this.f107171m.addListener(this.f107165I);
        this.f107176r = new float[16];
        this.f107179u = false;
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    public void release() {
        super.release();
        SurfaceTexture surfaceTexture = this.f107174p;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        this.f107171m.removeListener(this.f107164H);
        this.f107171m.removeListener(this.f107165I);
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a */
    public int mo113966a() {
        this.f107180v = new AtomicInteger();
        this.f107181w = new AtomicInteger();
        this.f107157A = false;
        this.f107158B = false;
        this.f107159C = false;
        this.f107160D = false;
        if (this.f107162F && this.f107184z == null) {
            C28344a c28344a = new C28344a();
            this.f107184z = c28344a;
            c28344a.start();
        }
        return 0;
    }

    /* renamed from: b */
    private void m113995b(ImgPacket imgPacket) {
        String str;
        if (this.f107166h != null) {
            return;
        }
        VideoCodecFormat videoCodecFormat = imgPacket.format;
        int i11 = videoCodecFormat.codecId;
        if (i11 == 1) {
            str = "video/avc";
        } else if (i11 == 2) {
            str = "video/hevc";
        } else if (i11 == 4) {
            str = "video/mp4v-es";
        } else {
            Log.e(f107156g, "startDecoder: unsupport codec id:" + imgPacket.format);
            return;
        }
        try {
            this.f107166h = MediaCodec.createDecoderByType(str);
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, videoCodecFormat.width, videoCodecFormat.height);
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            if (Build.VERSION.SDK_INT >= 23) {
                mediaFormatCreateVideoFormat.setInteger("rotation-degrees", this.f107177s);
            }
            mediaFormatCreateVideoFormat.setByteBuffer("csd-0", imgPacket.buf);
            synchronized (this.f107178t) {
                if (this.f107175q == null) {
                    try {
                        this.f107178t.wait();
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            this.f107166h.configure(mediaFormatCreateVideoFormat, this.f107175q, (MediaCrypto) null, 0);
            this.f107166h.start();
            this.f107168j = this.f107166h.getInputBuffers();
            this.f107169k = this.f107166h.getOutputBuffers();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a */
    public void mo113969a(Object obj) {
        VideoCodecFormat videoCodecFormat = (VideoCodecFormat) obj;
        this.f107170l = videoCodecFormat;
        SurfaceTexture surfaceTexture = this.f107174p;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(videoCodecFormat.width, videoCodecFormat.height);
        }
        VideoCodecFormat videoCodecFormat2 = this.f107170l;
        int i11 = videoCodecFormat2.orientation;
        this.f107177s = i11;
        if (i11 % 180 != 0) {
            this.f107172n = new ImgTexFormat(3, videoCodecFormat2.height, videoCodecFormat2.width);
        } else {
            this.f107172n = new ImgTexFormat(3, videoCodecFormat2.width, videoCodecFormat2.height);
        }
        this.mSrcPin.onFormatChanged(this.f107172n);
    }

    @Override // com.ksyun.media.streamer.decoder.Decoder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int mo113967a(ImgPacket imgPacket) throws MediaCodec.CryptoException {
        if ((imgPacket.flags & 2) != 0) {
            m113995b(imgPacket);
            return 0;
        }
        m113997c(imgPacket);
        return 0;
    }

    /* renamed from: a */
    private void m113993a(long j11, int i11) {
        synchronized (this.f107178t) {
            while (!this.f107179u) {
                try {
                    this.f107178t.wait(500L);
                } catch (InterruptedException e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f107179u = false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            this.f107174p.getTransformMatrix(this.f107176r);
        }
        long j12 = j11 / 1000;
        ImgTexFrame imgTexFrame = new ImgTexFrame(this.f107172n, this.f107173o, this.f107176r, j12);
        if (this.f107183y == j12) {
            imgTexFrame.flags |= 1;
        }
        this.mSrcPin.onFrameAvailable(imgTexFrame);
    }
}
