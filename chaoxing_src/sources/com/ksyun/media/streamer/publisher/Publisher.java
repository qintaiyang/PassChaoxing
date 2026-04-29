package com.ksyun.media.streamer.publisher;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.ksyun.media.streamer.framework.AVPacketBase;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.AudioPacket;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import com.ksyun.media.streamer.publisher.PublisherWrapper;
import com.ksyun.media.streamer.util.FrameBufferCache;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class Publisher {
    protected static final int CMD_ADD_AUDIO_TRACK = 5;
    protected static final int CMD_ADD_VIDEO_TRACK = 6;
    protected static final int CMD_RELEASE = 4;
    protected static final int CMD_START = 1;
    protected static final int CMD_STOP = 2;
    protected static final int CMD_WRITE_FRAME = 3;
    public static final int ERROR_AV_ASYNC_ERROR = -2004;
    public static final int ERROR_INVALID_STATE = -2010;
    public static final int INFO_AUDIO_HEADER_GOT = 2;
    public static final int INFO_STARTED = 1;
    public static final int INFO_STOPPED = 4;
    public static final int INFO_VIDEO_HEADER_GOT = 3;
    protected static final long INVALID_TS = Long.MIN_VALUE;
    public static final int STATE_IDLE = 0;
    public static final int STATE_PUBLISHING = 2;
    public static final int STATE_STARTING = 1;
    public static final int STATE_STOPPING = 3;

    /* renamed from: a */
    private static final String f107953a = "Publisher";

    /* renamed from: b */
    private static final boolean f107954b = false;

    /* renamed from: c */
    private static final int f107955c = 10000;

    /* renamed from: d */
    private static final int f107956d = 204800;

    /* renamed from: e */
    private static final int f107957e = 1024;

    /* renamed from: f */
    private static final int f107958f = 1024;

    /* renamed from: g */
    private FrameBufferCache f107959g;

    /* renamed from: h */
    private FrameBufferCache f107960h;

    /* renamed from: i */
    private BlockingQueue<AVPacketBase> f107961i;

    /* renamed from: k */
    private ByteBuffer f107963k;

    /* renamed from: l */
    private ByteBuffer f107964l;

    /* renamed from: m */
    private final Map<String, String> f107965m;
    protected int mAFrameDropped;
    protected int mAudioBitrate;
    protected boolean mAudioFrameGot;
    protected boolean mAudioHeaderGot;
    protected boolean mAudioTrackAdded;
    protected boolean mForceVideoFrameFirst;
    protected float mFramerate;
    protected long mInitDts;
    protected boolean mIsAudioOnly;
    protected volatile boolean mIsPublishing;
    protected boolean mIsVideoOnly;
    protected long mLastAudioDts;
    protected long mLastVideoDts;
    protected PubListener mPubListener;
    protected PublisherWrapper mPubWrapper;
    protected Handler mPublishHandler;
    protected HandlerThread mPublishThread;
    protected String mUrl;
    protected int mVFrameDroppedInner;
    protected int mVFrameDroppedUpper;
    protected int mVideoBitrate;
    protected boolean mVideoHeaderGot;
    protected boolean mVideoKeyFrameGot;
    protected boolean mVideoTrackAdded;

    /* renamed from: p */
    private boolean f107968p;

    /* renamed from: q */
    private boolean f107969q;

    /* renamed from: s */
    private SinkPin<ImgPacket> f107971s;

    /* renamed from: t */
    private SinkPin<AudioPacket> f107972t;

    /* renamed from: j */
    private final Object f107962j = new Object();
    protected boolean mCheckAVDiff = true;

    /* renamed from: n */
    private boolean f107966n = false;

    /* renamed from: o */
    private boolean f107967o = false;

    /* renamed from: r */
    private ConditionVariable f107970r = new ConditionVariable();
    protected final Handler mMainHandler = new Handler(Looper.getMainLooper());
    protected AtomicInteger mState = new AtomicInteger(0);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface PubListener {
        void onError(int i11, long j11);

        void onInfo(int i11, long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.publisher.Publisher$a */
    public class C28413a extends SinkPin<AudioPacket> {
        private C28413a() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(AudioPacket audioPacket) throws InterruptedException {
            Publisher.this.handleAVFrame(audioPacket);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) {
            if (z11) {
                Publisher publisher = Publisher.this;
                if (publisher.mIsVideoOnly) {
                    return;
                }
                publisher.release();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            Publisher.this.m114467a(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.publisher.Publisher$b */
    public class C28414b extends SinkPin<ImgPacket> {
        private C28414b() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(ImgPacket imgPacket) throws InterruptedException {
            Publisher.this.handleAVFrame(imgPacket);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) {
            if (z11) {
                Publisher publisher = Publisher.this;
                if (publisher.mIsVideoOnly) {
                    publisher.release();
                }
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            Publisher.this.m114467a(obj);
        }
    }

    public int doWriteFrame(AVPacketBase aVPacketBase) {
        if (aVPacketBase instanceof AudioPacket) {
            if (aVPacketBase.pts < 0) {
                return 0;
            }
            return writeFrame(1, aVPacketBase.getAvPacketOpaque(), aVPacketBase.buf, aVPacketBase.dts, aVPacketBase.pts, aVPacketBase.flags);
        }
        if (aVPacketBase instanceof ImgPacket) {
            return writeFrame(2, aVPacketBase.getAvPacketOpaque(), aVPacketBase.buf, aVPacketBase.dts, aVPacketBase.pts, aVPacketBase.flags);
        }
        return 0;
    }

    public abstract boolean isAddExtraForVideoKeyFrame();

    public boolean isUseFFmpeg() {
        return true;
    }

    public void postError(int i11) {
        postError(i11, 0L);
    }

    public void postInfo(int i11) {
        postInfo(i11, 0L);
    }

    public void addMetaOption(String str, String str2) {
        synchronized (this.f107965m) {
            this.f107965m.put(str, str2);
        }
    }

    public void checkAVDiff(boolean z11) {
        this.mCheckAVDiff = z11;
    }

    public int doAddAudioTrack(AudioPacket audioPacket) {
        if (this.mAudioTrackAdded) {
            return 0;
        }
        PublisherWrapper publisherWrapper = this.mPubWrapper;
        AudioCodecFormat audioCodecFormat = audioPacket.format;
        int iM114482a = publisherWrapper.m114482a(audioCodecFormat.codecId, audioCodecFormat.sampleFmt, audioCodecFormat.sampleRate, audioCodecFormat.channels, this.mAudioBitrate, audioPacket.buf, audioCodecFormat.avCodecParPtr);
        if (iM114482a == 0) {
            postInfo(2);
            this.mAudioTrackAdded = true;
        }
        return iM114482a;
    }

    public int doAddVideoTrack(ImgPacket imgPacket) {
        PublisherWrapper publisherWrapper = this.mPubWrapper;
        VideoCodecFormat videoCodecFormat = imgPacket.format;
        int iM114481a = publisherWrapper.m114481a(videoCodecFormat.codecId, videoCodecFormat.width, videoCodecFormat.height, this.mFramerate, this.mVideoBitrate, imgPacket.buf, videoCodecFormat.avCodecParPtr);
        if (iM114481a == 0 && !this.mVideoTrackAdded) {
            postInfo(3);
            this.mVideoTrackAdded = true;
        }
        return iM114481a;
    }

    public void doRelease() {
        PublisherWrapper publisherWrapper = this.mPubWrapper;
        if (publisherWrapper != null) {
            publisherWrapper.m114491b();
            this.mPubWrapper = null;
        }
    }

    public int doStart(String str) {
        int iM114484a = this.mPubWrapper.m114484a(str);
        if (iM114484a != 0) {
            return iM114484a;
        }
        synchronized (this.f107965m) {
            try {
                for (String str2 : this.f107965m.keySet()) {
                    this.mPubWrapper.m114488a(str2, this.f107965m.get(str2));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iM114484a;
    }

    public void doStop() {
        this.mPubWrapper.m114493c();
    }

    public SinkPin<AudioPacket> getAudioSink() {
        return this.f107972t;
    }

    public boolean getAutoWork() {
        return this.f107966n;
    }

    public boolean getBlockingMode() {
        return this.f107967o;
    }

    public boolean getForceVideoFrameFirst() {
        return this.mForceVideoFrameFirst;
    }

    public PubListener getPubListener() {
        return this.mPubListener;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public int getVideoCacheLength() {
        PublisherWrapper publisherWrapper = this.mPubWrapper;
        if (publisherWrapper == null) {
            return 0;
        }
        return publisherWrapper.m114480a(10);
    }

    public SinkPin<ImgPacket> getVideoSink() {
        return this.f107971s;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleAVFrame(AVPacketBase aVPacketBase) throws InterruptedException {
        AVPacketBase imgPacket;
        String str;
        boolean z11;
        boolean z12;
        FrameBufferCache frameBufferCache;
        ByteBuffer byteBuffer;
        Handler handler;
        if (aVPacketBase == null) {
            return;
        }
        if (getAutoWork() && getBlockingMode()) {
            this.f107970r.block();
        }
        if (this.mState.get() != 2) {
            return;
        }
        boolean z13 = false;
        if (aVPacketBase instanceof AudioPacket) {
            imgPacket = new AudioPacket((AudioPacket) aVPacketBase);
            str = "audio";
            z11 = false;
            z12 = false;
        } else {
            if (!(aVPacketBase instanceof ImgPacket)) {
                Log.i(f107953a, "got unknown type frame, dropped");
                return;
            }
            imgPacket = new ImgPacket((ImgPacket) aVPacketBase);
            str = "video";
            z11 = (imgPacket.flags & 1) != 0;
            z12 = true;
        }
        if (!(isAudioOnly() && z12) && (!isVideoOnly() || z12)) {
            int i11 = imgPacket.flags;
            if ((i11 & 2) != 0) {
                if (z12) {
                    this.mVideoHeaderGot = true;
                } else {
                    this.mAudioHeaderGot = true;
                }
                synchronized (this.f107962j) {
                    try {
                        Log.d(f107953a, str + " header got");
                        ByteBuffer byteBuffer2 = imgPacket.buf;
                        if (byteBuffer2 != null) {
                            if (!z12 && this.f107964l == null) {
                                this.f107964l = ByteBuffer.allocateDirect(byteBuffer2.limit());
                            } else if (z12 && this.f107963k == null) {
                                this.f107963k = ByteBuffer.allocateDirect(byteBuffer2.limit());
                            }
                            ByteBuffer byteBufferAllocateDirect = z12 ? this.f107963k : this.f107964l;
                            if (byteBufferAllocateDirect.capacity() < imgPacket.buf.limit()) {
                                byteBufferAllocateDirect = ByteBuffer.allocateDirect(imgPacket.buf.limit());
                                if (z12) {
                                    this.f107963k = byteBufferAllocateDirect;
                                } else {
                                    this.f107964l = byteBufferAllocateDirect;
                                }
                            }
                            byteBufferAllocateDirect.clear();
                            byteBufferAllocateDirect.put(imgPacket.buf);
                            byteBufferAllocateDirect.flip();
                            imgPacket.buf.rewind();
                            imgPacket.buf = byteBufferAllocateDirect;
                        }
                    } finally {
                    }
                }
                if (this.mPublishThread != null) {
                    this.mPublishHandler.sendMessage(this.mPublishHandler.obtainMessage(z12 ? 6 : 5, imgPacket));
                }
            } else if ((i11 & 4) != 0 && getAutoWork()) {
                if (z12) {
                    this.f107968p = true;
                } else {
                    this.f107969q = true;
                }
                Log.d(f107953a, str + " EOS got");
                if ((this.mIsVideoOnly && this.f107968p) || ((this.mIsAudioOnly && this.f107969q) || (this.f107968p && this.f107969q))) {
                    stop();
                }
            } else if (!this.mAudioHeaderGot && !z12) {
                Log.d(f107953a, "drop audio frames before audio header");
            } else if (!this.mVideoHeaderGot && z12) {
                Log.d(f107953a, "drop video frames before video header");
            } else if (z12 && !this.mVideoKeyFrameGot && !z11) {
                Log.d(f107953a, "drop non-key frame");
            } else if (imgPacket.buf != null) {
                if (this.mCheckAVDiff && !this.mIsAudioOnly && !this.mIsVideoOnly && !z12) {
                    long j11 = this.mLastVideoDts;
                    if (j11 != Long.MIN_VALUE) {
                        long jAbs = Math.abs(imgPacket.dts - j11);
                        if (jAbs > 10000) {
                            Log.w(f107953a, "the audio and video capture tsDiff above :" + jAbs);
                            postError(-2004, jAbs);
                        }
                    }
                }
                long j12 = z12 ? this.mLastVideoDts : this.mLastAudioDts;
                if (imgPacket.dts <= j12) {
                    Log.i(f107953a, "non increase " + str + " timestamp, diff=" + (imgPacket.dts - j12));
                    imgPacket.pts = imgPacket.pts + (j12 - imgPacket.dts) + 10;
                    imgPacket.dts = j12 + 10;
                }
                if (z12) {
                    this.mLastVideoDts = imgPacket.dts;
                } else {
                    this.mLastAudioDts = imgPacket.dts;
                }
                if (this.mInitDts == Long.MIN_VALUE) {
                    long j13 = imgPacket.pts;
                    if (j13 <= 0) {
                        j13 = 0;
                    }
                    this.mInitDts = j13;
                }
                if (z11 && !this.mVideoKeyFrameGot) {
                    this.mVideoKeyFrameGot = true;
                    if (this.mForceVideoFrameFirst || imgPacket.pts < this.mInitDts) {
                        long j14 = imgPacket.pts;
                        this.mInitDts = j14 > 0 ? j14 : 0L;
                    }
                }
                if (!z12) {
                    this.mAudioFrameGot = true;
                }
                synchronized (this.f107962j) {
                    if (!z12) {
                        try {
                            if (this.f107959g == null) {
                                this.f107959g = new FrameBufferCache(0, 1024);
                            } else if (z12 && this.f107960h == null) {
                                this.f107960h = new FrameBufferCache(0, f107956d);
                            }
                            if (this.f107961i == null) {
                                this.f107961i = new LinkedBlockingQueue(1024);
                            }
                            frameBufferCache = z12 ? this.f107960h : this.f107959g;
                        } finally {
                        }
                    }
                }
                boolean z14 = z11 && isAddExtraForVideoKeyFrame() && this.f107963k != null;
                if (!imgPacket.isRefCounted() || z14) {
                    int iLimit = imgPacket.buf.limit();
                    synchronized (this.f107962j) {
                        if (z14) {
                            try {
                                iLimit += this.f107963k.limit();
                            } finally {
                            }
                        }
                    }
                    ByteBuffer byteBufferPoll = frameBufferCache.poll(iLimit);
                    if (byteBufferPoll == null) {
                        Log.wtf(f107953a, "cache.poll failed!!!");
                    } else {
                        if (z11) {
                            synchronized (this.f107962j) {
                                try {
                                    if (isAddExtraForVideoKeyFrame() && (byteBuffer = this.f107963k) != null) {
                                        byteBufferPoll.put(byteBuffer);
                                        this.f107963k.rewind();
                                    }
                                } finally {
                                }
                            }
                        }
                        byteBufferPoll.put(imgPacket.buf);
                        byteBufferPoll.flip();
                        imgPacket.buf.rewind();
                        imgPacket.buf = byteBufferPoll;
                        if (imgPacket.isRefCounted()) {
                            imgPacket.unref();
                        }
                    }
                } else {
                    imgPacket.ref();
                }
                if (getBlockingMode()) {
                    try {
                        this.f107961i.put(imgPacket);
                    } catch (InterruptedException unused) {
                        Log.e(f107953a, "put packet to queue interrupted!");
                        z13 = true;
                    }
                } else {
                    z13 = !this.f107961i.offer(imgPacket);
                }
                if (z13) {
                    if (z12) {
                        this.mVFrameDroppedUpper++;
                    } else {
                        this.mAFrameDropped++;
                    }
                    Log.w(f107953a, "dropped " + this.mVFrameDroppedUpper + " " + str + " frames in java layer, this size:" + imgPacket.buf.limit());
                } else if ((this.mIsAudioOnly || this.mIsVideoOnly || (this.mVideoKeyFrameGot && this.mAudioFrameGot)) && (handler = this.mPublishHandler) != null) {
                    handler.sendEmptyMessage(3);
                }
            }
        } else {
            Log.w(f107953a, "get video in audio only mode or get audio in video only mode!");
        }
        if (imgPacket.isRefCounted()) {
            imgPacket.unref();
        }
    }

    public boolean isAudioExtraGot() {
        return this.f107964l != null;
    }

    public boolean isAudioOnly() {
        return this.mIsAudioOnly;
    }

    public boolean isPublishing() {
        return this.mIsPublishing;
    }

    public boolean isVideoExtraGot() {
        return this.f107963k != null;
    }

    public boolean isVideoOnly() {
        return this.mIsVideoOnly;
    }

    public void postError(final int i11, final long j11) {
        if (isPublishing()) {
            this.mMainHandler.post(new Runnable() { // from class: com.ksyun.media.streamer.publisher.Publisher.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (Publisher.this.getPubListener() != null) {
                        Publisher.this.getPubListener().onError(i11, j11);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    public void postInfo(final int i11, final long j11) {
        this.mMainHandler.post(new Runnable() { // from class: com.ksyun.media.streamer.publisher.Publisher.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Publisher.this.getPubListener() != null) {
                    Publisher.this.getPubListener().onInfo(i11, j11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void release() {
        HandlerThread handlerThread = this.mPublishThread;
        if (handlerThread != null) {
            this.mPublishHandler.sendMessage(this.mPublishHandler.obtainMessage(4, handlerThread));
            this.mPublishThread = null;
        }
    }

    public void setAudioBitrate(int i11) {
        this.mAudioBitrate = i11;
    }

    public void setAudioOnly(boolean z11) {
        if (this.mIsVideoOnly && z11) {
            throw new IllegalArgumentException("audioOnly and videoOnly both be true");
        }
        this.mIsAudioOnly = z11;
        this.mPubWrapper.m114489a(z11);
    }

    public void setAutoWork(boolean z11) {
        this.f107966n = z11;
    }

    public void setBlockingMode(boolean z11) {
        this.f107967o = z11;
    }

    public void setForceVideoFrameFirst(boolean z11) {
        this.mForceVideoFrameFirst = z11;
    }

    public void setFramerate(float f11) {
        this.mFramerate = f11;
    }

    public void setPubListener(PubListener pubListener) {
        this.mPubListener = pubListener;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public void setVideoBitrate(int i11) {
        this.mVideoBitrate = i11;
    }

    public void setVideoOnly(boolean z11) {
        if (this.mIsAudioOnly && z11) {
            throw new IllegalArgumentException("audioOnly and videoOnly both be true");
        }
        this.mIsVideoOnly = z11;
        this.mPubWrapper.m114492b(z11);
    }

    public boolean start(String str) {
        if (this.mState.get() != 0 && this.mState.get() != 3) {
            Log.e(f107953a, "startRecording on invalid state");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f107953a, "uri is empty");
            return false;
        }
        this.mIsPublishing = true;
        this.mInitDts = Long.MIN_VALUE;
        this.mLastVideoDts = Long.MIN_VALUE;
        this.mLastAudioDts = Long.MIN_VALUE;
        this.mAFrameDropped = 0;
        this.mVFrameDroppedUpper = 0;
        this.mVFrameDroppedInner = 0;
        this.mUrl = str;
        if (this.mPublishThread == null) {
            return false;
        }
        this.mPublishHandler.sendMessage(this.mPublishHandler.obtainMessage(1, str));
        return true;
    }

    public void stop() {
        if (this.mState.get() == 0 || this.mState.get() == 3) {
            return;
        }
        this.mIsPublishing = false;
        if (this.mState.get() == 1) {
            Log.d(f107953a, "abort connecting...");
            this.mPubWrapper.m114485a();
        }
        if (this.mPublishThread != null) {
            this.mPublishHandler.sendEmptyMessage(2);
        }
        synchronized (this.f107965m) {
            this.f107965m.clear();
        }
    }

    public int writeFrame(int i11, long j11, ByteBuffer byteBuffer, long j12, long j13, int i12) {
        return this.mPubWrapper.m114483a(i11, j11, byteBuffer, j12, j13, i12);
    }

    public Publisher(String str) {
        this.f107971s = new C28414b();
        this.f107972t = new C28413a();
        m114468a(str);
        this.mPubWrapper = new PublisherWrapper();
        this.mPubWrapper.m114487a(new PublisherWrapper.InterfaceC28415a() { // from class: com.ksyun.media.streamer.publisher.Publisher.1
            @Override // com.ksyun.media.streamer.publisher.PublisherWrapper.InterfaceC28415a
            /* renamed from: a */
            public void mo114477a(int i11, long j11) {
                Publisher.this.postInfo(i11, j11);
            }
        });
        this.f107965m = new LinkedHashMap();
    }

    public void setAudioExtra(AVPacketBase aVPacketBase) throws InterruptedException {
        m114465a(aVPacketBase);
    }

    public void setVideoExtra(AVPacketBase aVPacketBase) throws InterruptedException {
        m114465a(aVPacketBase);
    }

    /* renamed from: a */
    private void m114465a(AVPacketBase aVPacketBase) throws InterruptedException {
        if (aVPacketBase == null || aVPacketBase.buf == null) {
            return;
        }
        handleAVFrame(aVPacketBase);
    }

    public int doWriteFrame(boolean z11) {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        int iDoWriteFrame = 0;
        while (true) {
            AVPacketBase aVPacketBasePoll = this.f107961i.poll();
            if (aVPacketBasePoll == null) {
                return iDoWriteFrame;
            }
            long j11 = aVPacketBasePoll.dts;
            long j12 = this.mInitDts;
            aVPacketBasePoll.dts = j11 - j12;
            aVPacketBasePoll.pts -= j12;
            if (iDoWriteFrame == 0 && !z11) {
                iDoWriteFrame = doWriteFrame(aVPacketBasePoll);
            }
            if (aVPacketBasePoll.isRefCounted()) {
                aVPacketBasePoll.unref();
            } else {
                synchronized (this.f107962j) {
                    try {
                        if ((aVPacketBasePoll instanceof AudioPacket) && (byteBuffer2 = aVPacketBasePoll.buf) != null) {
                            this.f107959g.offer(byteBuffer2);
                        } else if ((aVPacketBasePoll instanceof ImgPacket) && (byteBuffer = aVPacketBasePoll.buf) != null) {
                            this.f107960h.offer(byteBuffer);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m114468a(String str) {
        HandlerThread handlerThread = new HandlerThread(str + "thread");
        this.mPublishThread = handlerThread;
        handlerThread.start();
        this.mPublishHandler = new Handler(this.mPublishThread.getLooper()) { // from class: com.ksyun.media.streamer.publisher.Publisher.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int iDoAddAudioTrack;
                int iDoAddVideoTrack;
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = 2;
                switch (message.what) {
                    case 1:
                        if (Publisher.this.mState.get() == 0) {
                            Publisher.this.mState.set(1);
                            Publisher publisher = Publisher.this;
                            publisher.mAudioHeaderGot = false;
                            publisher.mVideoHeaderGot = false;
                            publisher.mAudioTrackAdded = false;
                            publisher.mVideoTrackAdded = false;
                            publisher.mAudioFrameGot = false;
                            publisher.mVideoKeyFrameGot = false;
                            publisher.f107969q = false;
                            Publisher.this.f107968p = false;
                            int iDoStart = Publisher.this.doStart((String) message.obj);
                            AtomicInteger atomicInteger = Publisher.this.mState;
                            if (iDoStart != 0) {
                                i11 = 0;
                            }
                            atomicInteger.set(i11);
                            if (Publisher.this.getAutoWork()) {
                                Publisher.this.f107970r.open();
                            }
                            if (iDoStart == 0) {
                                Publisher.this.postInfo(1);
                                break;
                            } else {
                                Publisher.this.postError(iDoStart);
                                break;
                            }
                        }
                        break;
                    case 2:
                        if (Publisher.this.mState.get() == 2) {
                            Publisher.this.mState.set(3);
                            synchronized (Publisher.this.f107962j) {
                                try {
                                    Publisher.this.f107964l = null;
                                    Publisher.this.f107963k = null;
                                    if (Publisher.this.f107959g != null) {
                                        Publisher.this.f107959g.clear();
                                        Publisher.this.f107959g = null;
                                    }
                                    if (Publisher.this.f107960h != null) {
                                        Publisher.this.f107960h.clear();
                                        Publisher.this.f107960h = null;
                                    }
                                    if (Publisher.this.f107961i != null) {
                                        Publisher.this.f107961i.clear();
                                    }
                                } catch (Throwable th2) {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw th2;
                                }
                            }
                            Publisher.this.doStop();
                            Publisher.this.mState.set(0);
                            Publisher.this.postInfo(4);
                            break;
                        }
                        break;
                    case 3:
                        if (Publisher.this.mState.get() == 2) {
                            int iDoWriteFrame = Publisher.this.doWriteFrame(false);
                            if (iDoWriteFrame != 0) {
                                Publisher.this.postError(iDoWriteFrame);
                                break;
                            }
                        } else {
                            Log.e(Publisher.f107953a, "Please start publisher before encoder, or enable auto work mode!");
                            Publisher.this.doWriteFrame(true);
                            break;
                        }
                        break;
                    case 4:
                        Publisher.this.doRelease();
                        ((HandlerThread) message.obj).quit();
                        break;
                    case 5:
                        if (Publisher.this.mState.get() == 2 && (iDoAddAudioTrack = Publisher.this.doAddAudioTrack((AudioPacket) message.obj)) != 0) {
                            Publisher.this.postError(iDoAddAudioTrack);
                            break;
                        }
                        break;
                    case 6:
                        if (Publisher.this.mState.get() == 2 && (iDoAddVideoTrack = Publisher.this.doAddVideoTrack((ImgPacket) message.obj)) != 0) {
                            Publisher.this.postError(iDoAddVideoTrack);
                            break;
                        }
                        break;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114467a(Object obj) {
        boolean z11;
        if (getAutoWork()) {
            if (obj instanceof VideoCodecFormat) {
                z11 = true;
            } else if (!(obj instanceof AudioCodecFormat)) {
                return;
            } else {
                z11 = false;
            }
            if (isAudioOnly() && z11) {
                return;
            }
            if ((!isVideoOnly() || z11) && !this.mIsPublishing && this.mState.get() == 0) {
                this.f107970r.close();
                if (start(this.mUrl)) {
                    this.f107970r.block();
                } else {
                    this.f107970r.open();
                    postError(-2010);
                }
            }
        }
    }
}
