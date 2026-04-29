package com.ksyun.media.player;

import android.annotation.TargetApi;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import com.ksyun.media.player.KSYMediaMeta;
import com.ksyun.media.player.KSYMediaPlayer;
import com.ksyun.media.player.misc.KSYTrackInfo;
import com.ksyun.media.player.recorder.KSYMediaRecorderConfig;
import com.ksyun.media.streamer.encoder.AudioEncodeFormat;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(18)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYMediaRecorder {

    /* renamed from: a */
    private static final String f106307a = "KSYMediaRecorder";

    /* renamed from: d */
    private static final int f106308d = 20;

    /* renamed from: B */
    private WeakReference<KSYMediaPlayer> f106310B;

    /* renamed from: C */
    private KSYMediaRecorderConfig f106311C;

    /* renamed from: I */
    private Thread f106317I;

    /* renamed from: J */
    private BlockingQueue<C28229c> f106318J;

    /* renamed from: K */
    private BlockingQueue<C28229c> f106319K;

    /* renamed from: f */
    private MediaCodec f106332f;

    /* renamed from: g */
    private MediaCodec f106333g;

    /* renamed from: h */
    private MediaCodec.BufferInfo f106334h;

    /* renamed from: i */
    private MediaCodec.BufferInfo f106335i;

    /* renamed from: j */
    private BlockingQueue<C28229c> f106336j;

    /* renamed from: k */
    private BlockingQueue<C28229c> f106337k;

    /* renamed from: l */
    private Thread f106338l;

    /* renamed from: m */
    private Thread f106339m;

    /* renamed from: n */
    private Thread f106340n;

    /* renamed from: o */
    private Thread f106341o;

    /* renamed from: p */
    private int f106342p;

    /* renamed from: q */
    private String f106343q;

    /* renamed from: r */
    private int f106344r;

    /* renamed from: s */
    private int f106345s;

    /* renamed from: t */
    private boolean f106346t;

    /* renamed from: u */
    private boolean f106347u;

    /* renamed from: v */
    private boolean f106348v;

    /* renamed from: w */
    private boolean f106349w;

    /* renamed from: x */
    private boolean f106350x;

    /* renamed from: y */
    private long f106351y;

    /* renamed from: z */
    private long f106352z;

    /* renamed from: b */
    private final String f106329b = "video/avc";

    /* renamed from: c */
    private final String f106330c = AudioEncodeFormat.MIME_AAC;

    /* renamed from: e */
    private final int f106331e = 10000;

    /* renamed from: A */
    private ByteBuffer[] f106309A = new ByteBuffer[20];

    /* renamed from: D */
    private int f106312D = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;

    /* renamed from: E */
    private int f106313E = 2;

    /* renamed from: F */
    private long f106314F = 0;

    /* renamed from: G */
    private long f106315G = -1;

    /* renamed from: H */
    private int f106316H = 25;

    /* renamed from: L */
    private volatile boolean f106320L = false;

    /* renamed from: M */
    private final int f106321M = 110;

    /* renamed from: N */
    private final int f106322N = 111;

    /* renamed from: O */
    private final int f106323O = 1;

    /* renamed from: P */
    private final int f106324P = 2;

    /* renamed from: Q */
    private final int f106325Q = 4;

    /* renamed from: R */
    private final int f106326R = 8;

    /* renamed from: S */
    private KSYMediaPlayer.OnVideoRawDataListener f106327S = new KSYMediaPlayer.OnVideoRawDataListener() { // from class: com.ksyun.media.player.KSYMediaRecorder.1
        @Override // com.ksyun.media.player.KSYMediaPlayer.OnVideoRawDataListener
        public void onVideoRawDataAvailable(IMediaPlayer iMediaPlayer, byte[] bArr, int i11, int i12, int i13, int i14, long j11) {
            KSYMediaRecorder.this.m113488a(bArr, j11);
            if (KSYMediaRecorder.this.f106310B != null && KSYMediaRecorder.this.f106310B.get() != null) {
                ((KSYMediaPlayer) KSYMediaRecorder.this.f106310B.get()).addVideoRawBuffer(bArr);
            }
            if (KSYMediaRecorder.this.f106338l == null) {
                KSYMediaRecorder kSYMediaRecorder = KSYMediaRecorder.this;
                KSYMediaRecorder kSYMediaRecorder2 = KSYMediaRecorder.this;
                kSYMediaRecorder.f106338l = new Thread(kSYMediaRecorder2.new RunnableC28228b(kSYMediaRecorder2, true, false));
                KSYMediaRecorder.this.f106338l.start();
            }
        }
    };

    /* renamed from: T */
    private KSYMediaPlayer.OnAudioPCMListener f106328T = new KSYMediaPlayer.OnAudioPCMListener() { // from class: com.ksyun.media.player.KSYMediaRecorder.2
        @Override // com.ksyun.media.player.KSYMediaPlayer.OnAudioPCMListener
        public void onAudioPCMAvailable(IMediaPlayer iMediaPlayer, ByteBuffer byteBuffer, long j11, int i11, int i12, int i13) {
            KSYMediaRecorder.this.m113487a(byteBuffer, j11);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.player.KSYMediaRecorder$b */
    public class RunnableC28228b implements Runnable {

        /* renamed from: b */
        private KSYMediaRecorder f106357b;

        /* renamed from: c */
        private boolean f106358c;

        /* renamed from: d */
        private boolean f106359d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC28228b(KSYMediaRecorder kSYMediaRecorder, boolean z11, boolean z12) {
            this.f106357b = kSYMediaRecorder;
            this.f106358c = z11;
            this.f106359d = z12;
        }

        @Override // java.lang.Runnable
        public void run() throws MediaCodec.CryptoException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            KSYMediaRecorder kSYMediaRecorder = this.f106357b;
            if (kSYMediaRecorder != null) {
                if (this.f106359d) {
                    if (this.f106358c) {
                        kSYMediaRecorder.m113500g();
                    } else {
                        kSYMediaRecorder.m113502h();
                    }
                } else if (this.f106358c) {
                    kSYMediaRecorder.m113496e();
                } else {
                    kSYMediaRecorder.m113498f();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.KSYMediaRecorder$c */
    public class C28229c {

        /* renamed from: b */
        private ByteBuffer f106361b;

        /* renamed from: c */
        private long f106362c;

        /* renamed from: d */
        private int f106363d;

        /* renamed from: e */
        private int f106364e;

        public C28229c(int i11, long j11) {
            this.f106361b = ByteBuffer.allocate(i11);
            this.f106362c = j11;
        }

        public C28229c(ByteBuffer byteBuffer, int i11, long j11, int i12) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.limit());
            this.f106361b = byteBufferAllocate;
            byteBuffer.get(byteBufferAllocate.array());
            this.f106361b.flip();
            this.f106363d = i11;
            this.f106362c = j11;
            this.f106364e = i12;
        }
    }

    private native void native_stop();

    /* JADX INFO: Access modifiers changed from: private */
    public native void native_writeKeyData(byte[] bArr, int i11, int i12, int i13);

    /* JADX INFO: Access modifiers changed from: private */
    public native void native_writeSampleData(byte[] bArr, int i11, long j11, int i12);

    public void stop() throws InterruptedException {
        this.f106346t = true;
        WeakReference<KSYMediaPlayer> weakReference = this.f106310B;
        if (weakReference != null && weakReference.get() != null) {
            this.f106310B.get().setVideoRawDataListener(null);
        }
        try {
            Thread thread = this.f106338l;
            if (thread != null) {
                thread.join();
            }
            this.f106338l = null;
            Thread thread2 = this.f106339m;
            if (thread2 != null) {
                thread2.join();
            }
            this.f106339m = null;
            Thread thread3 = this.f106340n;
            if (thread3 != null) {
                thread3.join();
            }
            this.f106340n = null;
            Thread thread4 = this.f106341o;
            if (thread4 != null) {
                thread4.join();
            }
            this.f106341o = null;
            Thread thread5 = this.f106317I;
            if (thread5 != null) {
                thread5.join();
            }
            this.f106317I = null;
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        MediaCodec mediaCodec = this.f106332f;
        if (mediaCodec != null) {
            mediaCodec.release();
        }
        this.f106332f = null;
        MediaCodec mediaCodec2 = this.f106333g;
        if (mediaCodec2 != null) {
            mediaCodec2.release();
        }
        this.f106333g = null;
        native_stop();
        BlockingQueue<C28229c> blockingQueue = this.f106336j;
        if (blockingQueue != null) {
            blockingQueue.clear();
        }
        this.f106336j = null;
        BlockingQueue<C28229c> blockingQueue2 = this.f106337k;
        if (blockingQueue2 != null) {
            blockingQueue2.clear();
        }
        this.f106337k = null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.player.KSYMediaRecorder$a */
    public class RunnableC28227a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC28227a() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            while (!KSYMediaRecorder.this.f106346t) {
                if (!KSYMediaRecorder.this.f106320L) {
                    try {
                        TimeUnit.MILLISECONDS.sleep(100L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                } else {
                    C28229c c28229c = (C28229c) KSYMediaRecorder.this.f106318J.poll();
                    if (c28229c == null) {
                        break;
                    }
                    if (KSYMediaRecorder.this.f106318J.size() > 0) {
                        i11 = 0;
                    } else {
                        i11 = 1;
                    }
                    KSYMediaRecorder.this.native_writeKeyData(c28229c.f106361b.array(), c28229c.f106363d, c28229c.f106364e, i11);
                    if (i11 > 0) {
                        break;
                    }
                }
            }
            while (!KSYMediaRecorder.this.f106346t) {
                C28229c c28229c2 = (C28229c) KSYMediaRecorder.this.f106319K.poll();
                if (c28229c2 != null) {
                    KSYMediaRecorder.this.native_writeSampleData(c28229c2.f106361b.array(), c28229c2.f106363d, c28229c2.f106362c, c28229c2.f106364e);
                } else {
                    try {
                        TimeUnit.MILLISECONDS.sleep(50L);
                    } catch (InterruptedException e12) {
                        e12.printStackTrace();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @TargetApi(21)
    /* renamed from: b */
    private int m113489b() {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        int[] iArr;
        this.f106342p = 2135033992;
        MediaCodecList mediaCodecList = new MediaCodecList(0);
        String strFindEncoderForFormat = mediaCodecList.findEncoderForFormat(MediaFormat.createVideoFormat("video/avc", this.f106344r, this.f106345s));
        MediaCodecInfo[] codecInfos = mediaCodecList.getCodecInfos();
        int length = codecInfos.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                capabilitiesForType = null;
                break;
            }
            MediaCodecInfo mediaCodecInfo = codecInfos[i11];
            if (mediaCodecInfo.getName().equals(strFindEncoderForFormat)) {
                capabilitiesForType = mediaCodecInfo.getCapabilitiesForType("video/avc");
                break;
            }
            i11++;
        }
        if (capabilitiesForType == null || (iArr = capabilitiesForType.colorFormats) == null) {
            return this.f106342p;
        }
        for (int i12 : iArr) {
            if (i12 == 19) {
                this.f106342p = i12;
                return i12;
            }
        }
        return this.f106342p;
    }

    /* renamed from: c */
    private C28229c m113492c() {
        BlockingQueue<C28229c> blockingQueue = this.f106337k;
        if (blockingQueue != null) {
            return blockingQueue.poll();
        }
        return null;
    }

    /* renamed from: d */
    private C28229c m113494d() {
        BlockingQueue<C28229c> blockingQueue = this.f106336j;
        if (blockingQueue != null) {
            return blockingQueue.poll();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m113496e() throws MediaCodec.CryptoException, InterruptedException {
        while (!this.f106346t) {
            C28229c c28229cM113494d = m113494d();
            if (c28229cM113494d == null || c28229cM113494d.f106361b == null) {
                try {
                    TimeUnit.MILLISECONDS.sleep(50L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            } else {
                int iDequeueInputBuffer = this.f106332f.dequeueInputBuffer(10000L);
                if (iDequeueInputBuffer < 0) {
                    continue;
                } else if (m113505i()) {
                    ByteBuffer byteBuffer = this.f106332f.getInputBuffers()[iDequeueInputBuffer];
                    if (byteBuffer == null) {
                        throw new RuntimeException("Video Encoder Input Buffer is null!");
                    }
                    byteBuffer.clear();
                    byteBuffer.put(c28229cM113494d.f106361b.array());
                    this.f106332f.queueInputBuffer(iDequeueInputBuffer, 0, c28229cM113494d.f106361b.array().length, c28229cM113494d.f106362c, 0);
                } else {
                    m113481a(c28229cM113494d, iDequeueInputBuffer);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m113498f() {
        KSYMediaRecorder kSYMediaRecorder;
        ByteBuffer[] outputBuffers = this.f106332f.getOutputBuffers();
        while (!this.f106346t) {
            int iDequeueOutputBuffer = this.f106332f.dequeueOutputBuffer(this.f106334h, 10000L);
            if (iDequeueOutputBuffer != -1 && iDequeueOutputBuffer != -3) {
                if (iDequeueOutputBuffer == -2) {
                    if (this.f106347u) {
                        throw new RuntimeException("format changed twice");
                    }
                    if (this.f106317I == null) {
                        Thread thread = new Thread(new RunnableC28227a());
                        this.f106317I = thread;
                        thread.start();
                    }
                    this.f106347u = true;
                    if (!this.f106350x) {
                        if (this.f106340n == null) {
                            Thread thread2 = new Thread(new RunnableC28228b(this, true, true));
                            this.f106340n = thread2;
                            thread2.start();
                        }
                        if (this.f106341o == null) {
                            Thread thread3 = new Thread(new RunnableC28228b(this, false, true));
                            this.f106341o = thread3;
                            thread3.start();
                        }
                    }
                } else if (iDequeueOutputBuffer < 0) {
                    Log.w(f106307a, "unexpected result from encoder.dequeueVideoOutputBuffer: " + iDequeueOutputBuffer);
                } else {
                    ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                    if (byteBuffer == null) {
                        throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                    }
                    MediaCodec.BufferInfo bufferInfo = this.f106334h;
                    if (bufferInfo.size == 0) {
                        kSYMediaRecorder = this;
                    } else {
                        if (!this.f106347u) {
                            throw new RuntimeException("muxer hasn't started");
                        }
                        byteBuffer.position(bufferInfo.offset);
                        MediaCodec.BufferInfo bufferInfo2 = this.f106334h;
                        byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                        MediaCodec.BufferInfo bufferInfo3 = this.f106334h;
                        int i11 = bufferInfo3.flags;
                        if ((i11 & 2) != 0) {
                            kSYMediaRecorder = this;
                            kSYMediaRecorder.m113491b(byteBuffer, 110, bufferInfo3.presentationTimeUs, 1);
                            if (kSYMediaRecorder.f106350x) {
                                kSYMediaRecorder.f106320L = true;
                            }
                        } else {
                            m113486a(byteBuffer, 110, bufferInfo3.presentationTimeUs, (i11 & 1) > 0 ? 2 : 4);
                            kSYMediaRecorder = this;
                        }
                        kSYMediaRecorder.f106315G = kSYMediaRecorder.f106334h.presentationTimeUs;
                    }
                    kSYMediaRecorder.f106332f.releaseOutputBuffer(iDequeueOutputBuffer, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m113500g() throws MediaCodec.CryptoException {
        ByteBuffer[] inputBuffers = this.f106333g.getInputBuffers();
        while (!this.f106346t) {
            C28229c c28229cM113492c = m113492c();
            if (c28229cM113492c != null && c28229cM113492c.f106361b != null) {
                ByteBuffer byteBuffer = c28229cM113492c.f106361b;
                int iPosition = byteBuffer.position();
                while (iPosition < byteBuffer.limit() && !this.f106346t) {
                    int iDequeueInputBuffer = this.f106333g.dequeueInputBuffer(10000L);
                    if (iDequeueInputBuffer >= 0) {
                        ByteBuffer byteBuffer2 = inputBuffers[iDequeueInputBuffer];
                        int iLimit = byteBuffer.limit() - iPosition;
                        byteBuffer2.clear();
                        if (iLimit > byteBuffer2.limit() - byteBuffer2.position()) {
                            iLimit = byteBuffer2.limit() - byteBuffer2.position();
                        }
                        int i11 = iLimit;
                        long j11 = ((1000000 / this.f106312D) * iPosition) + c28229cM113492c.f106362c;
                        byteBuffer2.put(byteBuffer.array(), iPosition, i11);
                        iPosition += i11;
                        this.f106333g.queueInputBuffer(iDequeueInputBuffer, 0, i11, j11, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m113502h() {
        KSYMediaRecorder kSYMediaRecorder;
        ByteBuffer[] outputBuffers = this.f106333g.getOutputBuffers();
        while (!this.f106346t) {
            int iDequeueOutputBuffer = this.f106333g.dequeueOutputBuffer(this.f106335i, 10000L);
            if (iDequeueOutputBuffer >= 0) {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                byteBuffer.position(this.f106335i.offset);
                MediaCodec.BufferInfo bufferInfo = this.f106335i;
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                if (this.f106314F == 0) {
                    this.f106314F = this.f106335i.presentationTimeUs;
                }
                MediaCodec.BufferInfo bufferInfo2 = this.f106335i;
                if ((bufferInfo2.flags & 2) != 0) {
                    m113491b(byteBuffer, 111, bufferInfo2.presentationTimeUs, 8);
                    this.f106320L = true;
                    kSYMediaRecorder = this;
                } else {
                    kSYMediaRecorder = this;
                    long j11 = kSYMediaRecorder.f106314F;
                    long j12 = bufferInfo2.presentationTimeUs;
                    if (j11 <= j12) {
                        kSYMediaRecorder.f106314F = j12;
                        kSYMediaRecorder.m113486a(byteBuffer, 111, j12, 4);
                    }
                }
                kSYMediaRecorder.f106333g.releaseOutputBuffer(iDequeueOutputBuffer, false);
            }
        }
    }

    /* renamed from: i */
    private boolean m113505i() {
        return this.f106342p == 19;
    }

    public void init(KSYMediaPlayer kSYMediaPlayer) throws IOException {
        int i11;
        int i12;
        int i13;
        if (this.f106310B != null) {
            throw new RuntimeException("Input parameter is null or Android version is too low.");
        }
        this.f106346t = false;
        this.f106349w = false;
        this.f106348v = false;
        this.f106350x = true;
        this.f106310B = new WeakReference<>(kSYMediaPlayer);
        this.f106344r = kSYMediaPlayer.getVideoWidth();
        this.f106345s = kSYMediaPlayer.getVideoHeight();
        boolean z11 = false;
        for (KSYTrackInfo kSYTrackInfo : kSYMediaPlayer.getTrackInfo()) {
            int trackType = kSYTrackInfo.getTrackType();
            if (trackType == 1) {
                z11 = true;
            } else if (trackType == 2) {
                this.f106350x = false;
            }
        }
        KSYMediaMeta kSYMediaMeta = kSYMediaPlayer.getMediaInfo().mMeta;
        if (kSYMediaMeta != null) {
            KSYMediaMeta.KSYStreamMeta kSYStreamMeta = kSYMediaMeta.mVideoStream;
            if (kSYStreamMeta != null && (i11 = kSYStreamMeta.mFpsNum) > 0 && (i12 = kSYStreamMeta.mFpsDen) > 0 && (i13 = i11 / i12) > 0) {
                this.f106316H = i13;
            }
            KSYMediaMeta.KSYStreamMeta kSYStreamMeta2 = kSYMediaMeta.mAudioStream;
            if (kSYStreamMeta2 != null) {
                int i14 = kSYStreamMeta2.mSampleRate;
                if (i14 > 0) {
                    this.f106312D = i14;
                }
                int i15 = kSYStreamMeta2.mChannelNumber;
                if (i15 > 0 && i15 <= 2) {
                    this.f106313E = i15;
                }
            }
        }
        if (!z11) {
            throw new RuntimeException("This media file has no video!");
        }
        if (this.f106344r <= 0 || this.f106345s <= 0) {
            throw new RuntimeException("Video width or height is wrong!");
        }
        this.f106319K = new LinkedBlockingQueue();
        this.f106318J = new LinkedBlockingQueue();
        boolean audioRecordState = this.f106311C.getAudioRecordState();
        this.f106350x = !audioRecordState;
        if (!audioRecordState) {
            this.f106311C.setAudioBitrate(-1);
        }
        this.f106336j = new LinkedBlockingQueue();
        if (!this.f106350x) {
            this.f106337k = new LinkedBlockingQueue();
        }
        File file = new File(this.f106343q);
        if (file.exists()) {
            file.delete();
        }
        m113480a(kSYMediaPlayer);
        m113479a();
    }

    public void start() {
        Thread thread = new Thread(new RunnableC28228b(this, false, false));
        this.f106339m = thread;
        thread.start();
        WeakReference<KSYMediaPlayer> weakReference = this.f106310B;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f106310B.get().setVideoRawDataListener(this.f106327S);
        if (this.f106350x) {
            return;
        }
        this.f106310B.get().setOnAudioPCMAvailableListener(this.f106328T);
    }

    public KSYMediaRecorder(KSYMediaRecorderConfig kSYMediaRecorderConfig, String str) {
        if (!TextUtils.isEmpty(str) && kSYMediaRecorderConfig != null) {
            this.f106343q = str;
            this.f106311C = kSYMediaRecorderConfig;
            return;
        }
        throw new IllegalArgumentException("VideoRecorderConfig or outputPath can't be NULL.");
    }

    /* renamed from: a */
    private void m113479a() throws IOException {
        int i11;
        WeakReference<KSYMediaPlayer> weakReference = this.f106310B;
        if (weakReference != null && weakReference.get() != null) {
            this.f106310B.get().initRecorderMuxer(this.f106343q, this.f106311C.getVideoBitrate(), this.f106311C.getAudioBitrate());
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.f106344r, this.f106345s);
        mediaFormatCreateVideoFormat.setInteger("color-format", m113489b());
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.f106311C.getVideoBitrate());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", this.f106316H);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.f106311C.getKeyFrameIntervalSecond());
        mediaFormatCreateVideoFormat.setInteger("profile", 1);
        mediaFormatCreateVideoFormat.setInteger("level", 512);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        this.f106332f = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.f106332f.start();
        this.f106334h = new MediaCodec.BufferInfo();
        if (this.f106350x) {
            return;
        }
        int i12 = this.f106313E;
        if (i12 == 1) {
            i11 = 16;
        } else {
            if (i12 != 2) {
                throw new IllegalArgumentException("Invalid channel count. Must be 1 or 2");
            }
            i11 = 12;
        }
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(AudioEncodeFormat.MIME_AAC, this.f106312D, i11);
        mediaFormatCreateAudioFormat.setInteger("sample-rate", this.f106312D);
        mediaFormatCreateAudioFormat.setInteger("channel-count", this.f106313E);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.f106311C.getAudioBitrate());
        MediaCodec mediaCodecCreateEncoderByType2 = MediaCodec.createEncoderByType(AudioEncodeFormat.MIME_AAC);
        this.f106333g = mediaCodecCreateEncoderByType2;
        mediaCodecCreateEncoderByType2.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        this.f106333g.start();
        this.f106335i = new MediaCodec.BufferInfo();
    }

    /* renamed from: b */
    private void m113491b(ByteBuffer byteBuffer, int i11, long j11, int i12) {
        if (this.f106318J != null) {
            this.f106318J.offer(new C28229c(byteBuffer, i11, j11, i12));
        }
    }

    /* renamed from: a */
    private void m113480a(KSYMediaPlayer kSYMediaPlayer) {
        int i11 = ((this.f106345s * (((this.f106344r + 15) / 16) * 16)) * 3) / 2;
        for (int i12 = 0; i12 < 20; i12++) {
            this.f106309A[i12] = ByteBuffer.allocate(i11);
            kSYMediaPlayer.addVideoRawBuffer(this.f106309A[i12].array());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113487a(ByteBuffer byteBuffer, long j11) {
        if (!this.f106349w) {
            this.f106352z = j11;
            this.f106349w = true;
        }
        long j12 = (j11 - this.f106352z) * 1000;
        if (this.f106337k != null) {
            C28229c c28229c = new C28229c(byteBuffer.limit(), j12);
            c28229c.f106361b.put(byteBuffer.array(), 0, byteBuffer.limit());
            c28229c.f106361b.flip();
            this.f106337k.offer(c28229c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113488a(byte[] bArr, long j11) {
        if (!this.f106348v) {
            this.f106351y = j11;
            this.f106348v = true;
        }
        long j12 = (j11 - this.f106351y) * 1000;
        if (this.f106336j != null) {
            C28229c c28229c = new C28229c(bArr.length, j12);
            c28229c.f106361b.put(bArr);
            c28229c.f106361b.flip();
            this.f106336j.offer(c28229c);
        }
    }

    /* renamed from: a */
    private void m113486a(ByteBuffer byteBuffer, int i11, long j11, int i12) {
        if (this.f106319K != null) {
            this.f106319K.offer(new C28229c(byteBuffer, i11, j11, i12));
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    private void m113481a(C28229c c28229c, int i11) throws MediaCodec.CryptoException {
        Image inputImage = this.f106332f.getInputImage(i11);
        ByteBuffer byteBuffer = c28229c.f106361b;
        int height = inputImage.getHeight();
        int width = inputImage.getWidth();
        int i12 = 0;
        int i13 = 0;
        while (i12 < inputImage.getPlanes().length) {
            ByteBuffer buffer = inputImage.getPlanes()[i12].getBuffer();
            int i14 = i12 == 0 ? 0 : 1;
            int i15 = width >> i14;
            int i16 = height >> i14;
            int rowStride = inputImage.getPlanes()[i12].getRowStride();
            int i17 = i16 * i15;
            int pixelStride = inputImage.getPlanes()[i12].getPixelStride();
            if (rowStride == i15) {
                buffer.put(byteBuffer.array(), i13, i17);
            } else {
                byte[] bArrArray = byteBuffer.array();
                int i18 = i13;
                for (int i19 = 0; i19 < i16; i19++) {
                    int i21 = i19 * pixelStride * i15;
                    int i22 = 0;
                    while (i22 < i15) {
                        buffer.put(i21 + (i22 * pixelStride), bArrArray[i18 + i22]);
                        i22++;
                        inputImage = inputImage;
                        byteBuffer = byteBuffer;
                    }
                    i18 += i15;
                }
            }
            i13 += i17;
            i12++;
            inputImage = inputImage;
            byteBuffer = byteBuffer;
        }
        this.f106332f.queueInputBuffer(i11, 0, c28229c.f106361b.array().length, c28229c.f106362c, 0);
    }
}
