package com.ksyun.media.streamer.demuxer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.ksyun.media.player.p329d.C28264d;
import com.ksyun.media.streamer.demuxer.AVDemuxerWrapper;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.AudioPacket;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import com.ksyun.media.streamer.util.MediaInfo;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVDemuxerCapture implements AVDemuxerWrapper.InterfaceC28347a {
    public static final int AV_DEMUXER_CAPTURE_DEMUX_GOP_FINISHED = 3;
    public static final int AV_DEMUXER_CAPTURE_ON_PREPARED = 2;
    public static final int AV_DEMUXER_CAPTURE_OPEN_FAIlED = -1;
    public static final int AV_DEMUXER_CAPTURE_STARTED = 0;
    public static final int AV_DEMUXER_CAPTURE_START_FAIlED = -1;
    public static final int AV_DEMUXER_CAPTURE_STOP = 1;
    public static final int DEMUXER_STATE_IDLE = 0;
    public static final int DEMUXER_STATE_PREPARED = 2;
    public static final int DEMUXER_STATE_PREPARING = 1;
    public static final int DEMUXER_STATE_STARTED = 3;
    public static final int DEMUXER_STATE_STOPPED = 0;

    /* renamed from: c */
    private static final int f107188c = 0;

    /* renamed from: d */
    private static final int f107189d = 1;

    /* renamed from: e */
    private static final int f107190e = 2;

    /* renamed from: f */
    private static final int f107191f = 3;

    /* renamed from: g */
    private static final int f107192g = 4;

    /* renamed from: h */
    private static final int f107193h = 5;

    /* renamed from: i */
    private static final int f107194i = 6;

    /* renamed from: j */
    private static final int f107195j = 7;

    /* renamed from: k */
    private static final int f107196k = 8;

    /* renamed from: l */
    private static final int f107197l = 9;

    /* renamed from: m */
    private static final String f107198m = "AVDemuxerCapture";

    /* renamed from: n */
    private static final boolean f107199n = false;

    /* renamed from: F */
    private MediaInfo f107205F;

    /* renamed from: a */
    protected HandlerThread f107208a;

    /* renamed from: b */
    protected Handler f107209b;

    /* renamed from: q */
    private String f107212q;

    /* renamed from: t */
    private AudioCodecFormat f107215t;

    /* renamed from: u */
    private VideoCodecFormat f107216u;

    /* renamed from: w */
    private OnInfoListener f107218w;

    /* renamed from: x */
    private OnErrorListener f107219x;

    /* renamed from: y */
    private OnVideoPtsChangedListener f107220y;

    /* renamed from: z */
    private OnAudioPtsChangedListener f107221z;

    /* renamed from: s */
    private volatile boolean f107214s = true;
    public long mDemuxRangeStartTime = 0;
    public long mDemuxRangeStopTime = 0;

    /* renamed from: A */
    private boolean f107200A = false;

    /* renamed from: B */
    private volatile boolean f107201B = false;

    /* renamed from: D */
    private long f107203D = Long.MIN_VALUE;

    /* renamed from: G */
    private boolean f107206G = true;

    /* renamed from: H */
    private int f107207H = 0;

    /* renamed from: o */
    private SrcPin<AudioPacket> f107210o = new SrcPin<>();

    /* renamed from: p */
    private SrcPin<ImgPacket> f107211p = new SrcPin<>();

    /* renamed from: v */
    private AVDemuxerWrapper f107217v = new AVDemuxerWrapper();

    /* renamed from: r */
    private long f107213r = Long.MAX_VALUE;

    /* renamed from: C */
    private AtomicInteger f107202C = new AtomicInteger(0);

    /* renamed from: E */
    private TimeRanges f107204E = new TimeRanges();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnAudioPtsChangedListener {
        void onAudioPtsChanged(long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnErrorListener {
        void onError(AVDemuxerCapture aVDemuxerCapture, int i11, long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnInfoListener {
        void onInfo(AVDemuxerCapture aVDemuxerCapture, int i11, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnVideoPtsChangedListener {
        void onVideoPtsChanged(long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TimeRanges {
        public long endTime;
        public long startTime;

        public TimeRanges() {
        }
    }

    public void readFrame() {
        if (this.f107202C.get() == 3) {
            this.f107209b.sendEmptyMessage(3);
            return;
        }
        Log.d(f107198m, "read in invalid state:" + this.f107202C.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m114018b() {
        Log.d(f107198m, "doPrepare");
        this.f107217v.m114048a(this);
        return this.f107217v.m114047a(this.f107212q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public int m114020c() {
        Log.d(f107198m, "doStart");
        this.f107202C.set(3);
        return this.f107217v.m114043a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m114023d() {
        Log.d(f107198m, "doFormatChanged");
        MediaInfo mediaInfo = this.f107205F;
        AudioCodecFormat audioCodecFormat = new AudioCodecFormat(mediaInfo.auidoCodecId, mediaInfo.sampleFormat, mediaInfo.sampleRate, mediaInfo.channels, mediaInfo.audioBitrate);
        this.f107215t = audioCodecFormat;
        audioCodecFormat.avCodecParPtr = this.f107205F.audioCodecParPtr;
        this.f107210o.onFormatChanged(audioCodecFormat);
        MediaInfo mediaInfo2 = this.f107205F;
        VideoCodecFormat videoCodecFormat = new VideoCodecFormat(mediaInfo2.videoCodecId, mediaInfo2.width, mediaInfo2.height, mediaInfo2.videoBitrate);
        this.f107216u = videoCodecFormat;
        MediaInfo mediaInfo3 = this.f107205F;
        videoCodecFormat.avCodecParPtr = mediaInfo3.videoCodecParPtr;
        videoCodecFormat.orientation = mediaInfo3.degree;
        this.f107211p.onFormatChanged(videoCodecFormat);
    }

    /* renamed from: e */
    private void m114024e() {
        sendEosFrame();
        this.f107217v.m114051c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m114027f() {
        this.f107217v = new AVDemuxerWrapper();
        this.f107213r = Long.MAX_VALUE;
        this.mDemuxRangeStartTime = 0L;
        this.mDemuxRangeStopTime = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m114028g() {
        this.f107217v.m114054e();
        this.f107217v = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public int m114030h() {
        return this.f107217v.m114049b();
    }

    public SrcPin<AudioPacket> getAudioSrcPin() {
        return this.f107210o;
    }

    public TimeRanges getCurrentTimeRange() {
        return this.f107204E;
    }

    public MediaInfo getMediaInfo() {
        return this.f107205F;
    }

    public float getProgress() {
        int i11;
        MediaInfo mediaInfo = this.f107205F;
        if (mediaInfo == null || (i11 = mediaInfo.duration) == 0) {
            return 0.0f;
        }
        if (this.f107213r - this.mDemuxRangeStartTime < 0) {
            return 0.0f;
        }
        return (r2 - r4) / i11;
    }

    public int getState() {
        return this.f107202C.get();
    }

    public SrcPin<ImgPacket> getVideoSrcPin() {
        return this.f107211p;
    }

    public boolean isAutoStart() {
        return this.f107214s;
    }

    public boolean isPause() {
        return this.f107201B;
    }

    @Override // com.ksyun.media.streamer.demuxer.AVDemuxerWrapper.InterfaceC28347a
    public void onDemuxed(long j11, ByteBuffer byteBuffer, long j12, long j13, int i11, int i12) {
        if ((i11 & 4) != 0) {
            if (this.f107206G) {
                Log.d(f107198m, "send eos frame");
                VideoCodecFormat videoCodecFormat = this.f107216u;
                if (videoCodecFormat != null) {
                    ImgPacket imgPacket = new ImgPacket(videoCodecFormat, null, 0L, 0L);
                    if (this.f107200A) {
                        imgPacket.flags |= 32;
                    } else {
                        imgPacket.flags |= 4;
                    }
                    this.f107211p.onFrameAvailable(imgPacket);
                }
                AudioCodecFormat audioCodecFormat = this.f107215t;
                if (audioCodecFormat != null) {
                    AudioPacket audioPacket = new AudioPacket(audioCodecFormat, null, 0L);
                    if (this.f107200A) {
                        audioPacket.flags |= 32;
                    } else {
                        audioPacket.flags |= 4;
                    }
                    this.f107210o.onFrameAvailable(audioPacket);
                }
                if (this.f107200A) {
                    return;
                }
                m114011a(1, (String) null);
                return;
            }
            return;
        }
        long j14 = this.mDemuxRangeStopTime;
        if (j14 == 0 || j13 <= j14) {
            if (i12 == 1 && this.f107207H == 2) {
                return;
            }
            if (i12 == 2 && this.f107207H == 1) {
                return;
            }
            this.f107213r = j13;
            if (i12 != 2 || j13 < this.f107204E.endTime) {
                if (i12 == 1) {
                    AudioPacket audioPacket2 = new AudioPacket(this.f107215t, byteBuffer, j13, j11);
                    audioPacket2.flags = i11;
                    OnAudioPtsChangedListener onAudioPtsChangedListener = this.f107221z;
                    if (onAudioPtsChangedListener != null) {
                        onAudioPtsChangedListener.onAudioPtsChanged(j13);
                    }
                    this.f107210o.onFrameAvailable(audioPacket2);
                    audioPacket2.unref();
                    return;
                }
                ImgPacket imgPacket2 = new ImgPacket(this.f107216u, byteBuffer, j13, j12, j11);
                imgPacket2.flags = i11;
                OnVideoPtsChangedListener onVideoPtsChangedListener = this.f107220y;
                if (onVideoPtsChangedListener != null) {
                    onVideoPtsChangedListener.onVideoPtsChanged(j13);
                }
                this.f107211p.onFrameAvailable(imgPacket2);
                imgPacket2.unref();
            }
        }
    }

    @Override // com.ksyun.media.streamer.demuxer.AVDemuxerWrapper.InterfaceC28347a
    public void onPrepared() {
        if (this.f107217v != null) {
            Log.d(f107198m, C28264d.f106601aq);
            if (this.f107205F == null) {
                this.f107205F = new MediaInfo();
            }
            this.f107205F.videoCodecParPtr = this.f107217v.m114050b(14);
            this.f107205F.audioCodecParPtr = this.f107217v.m114050b(15);
            this.f107205F.videoBitrate = this.f107217v.m114044a(6);
            this.f107205F.audioBitrate = this.f107217v.m114044a(2);
            this.f107205F.frameRate = this.f107217v.m114044a(7);
            this.f107205F.width = this.f107217v.m114044a(8);
            this.f107205F.height = this.f107217v.m114044a(9);
            this.f107205F.degree = this.f107217v.m114044a(11);
            this.f107205F.videoCodecId = this.f107217v.m114044a(13);
            this.f107205F.sampleFormat = this.f107217v.m114044a(4);
            this.f107205F.sampleRate = this.f107217v.m114044a(3);
            this.f107205F.channels = this.f107217v.m114044a(5);
            this.f107205F.auidoCodecId = this.f107217v.m114044a(16);
            this.f107205F.duration = this.f107217v.m114044a(12) / 1000;
            this.f107205F.startTimeStamp = this.f107217v.m114044a(17);
            TimeRanges timeRanges = this.f107204E;
            MediaInfo mediaInfo = this.f107205F;
            int i11 = mediaInfo.duration;
            timeRanges.startTime = i11;
            timeRanges.endTime = i11;
            long j11 = this.mDemuxRangeStopTime;
            if (j11 != 0) {
                mediaInfo.duration = (int) (j11 - this.mDemuxRangeStartTime);
            }
            if (!this.f107214s || this.f107201B) {
                return;
            }
            start();
        }
    }

    public void pause() {
        Log.d(f107198m, "pause: ");
        if (this.f107209b != null) {
            this.f107201B = true;
        }
    }

    public void release() {
        Log.d(f107198m, "release ");
        this.f107202C.set(0);
        this.f107210o.disconnect(true);
        this.f107211p.disconnect(true);
        HandlerThread handlerThread = this.f107208a;
        if (handlerThread != null) {
            this.f107209b.sendMessage(this.f107209b.obtainMessage(4, handlerThread));
            try {
                this.f107208a.join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            } finally {
                this.f107208a = null;
            }
        }
    }

    public void reset() {
        if (this.f107217v == null || this.f107208a == null) {
            return;
        }
        this.f107202C.set(0);
        this.f107209b.sendMessage(this.f107209b.obtainMessage(4, null));
        this.f107209b.sendMessage(this.f107209b.obtainMessage(5, null));
    }

    public void resume() {
        if (this.f107209b != null) {
            Log.d(f107198m, "resume");
            this.f107201B = false;
            if (this.f107202C.get() != 3) {
                start();
            }
            this.f107209b.sendEmptyMessage(3);
        }
    }

    public void seekTo(long j11) {
        if (this.f107202C.get() != 3) {
            Log.d(f107198m, "seekTo in invalid state:" + this.f107202C.get());
            return;
        }
        Log.d(f107198m, "seekTo: " + j11);
        if (j11 < 0) {
            j11 = 0;
        }
        int i11 = this.f107205F.duration;
        if (j11 >= i11) {
            j11 = i11;
        }
        this.f107209b.removeCallbacksAndMessages(null);
        this.f107209b.sendMessage(this.f107209b.obtainMessage(2, Long.valueOf(j11)));
    }

    public void sendEosFrame() {
        Log.d(f107198m, "sendEosFrame");
        VideoCodecFormat videoCodecFormat = this.f107216u;
        if (videoCodecFormat != null && !this.f107200A) {
            ImgPacket imgPacket = new ImgPacket(videoCodecFormat, null, 0L, 0L);
            imgPacket.flags |= 4;
            this.f107211p.onFrameAvailable(imgPacket);
        }
        AudioCodecFormat audioCodecFormat = this.f107215t;
        if (audioCodecFormat != null) {
            AudioPacket audioPacket = new AudioPacket(audioCodecFormat, null, 0L);
            audioPacket.flags |= 4;
            this.f107210o.onFrameAvailable(audioPacket);
        }
    }

    public void sendFlushFrame() {
        this.f107209b.sendEmptyMessage(6);
    }

    public void setAutoStart(boolean z11) {
        this.f107214s = z11;
    }

    public void setAvDemuxerCaptureRanges(long j11, long j12) {
        TimeRanges timeRanges = new TimeRanges();
        timeRanges.startTime = j11;
        timeRanges.endTime = j12;
        this.f107209b.sendMessage(this.f107209b.obtainMessage(8, timeRanges));
    }

    public void setDataSource(String str) {
        if (this.f107202C.get() != 0) {
            Log.d(f107198m, "setDataSource in invalid state:" + this.f107202C.get());
            return;
        }
        Log.d(f107198m, "setDataSource:" + str);
        this.f107212q = str;
        this.f107216u = null;
        this.f107215t = null;
        this.f107213r = 0L;
        this.f107209b.sendEmptyMessage(0);
    }

    public void setDemuxMediaType(int i11) {
        this.f107207H = i11;
    }

    public void setNeedSendEos(boolean z11) {
        this.f107206G = z11;
    }

    public void setOnAudioPtsChangedListener(OnAudioPtsChangedListener onAudioPtsChangedListener) {
        this.f107221z = onAudioPtsChangedListener;
    }

    public void setOnErrorListener(OnErrorListener onErrorListener) {
        this.f107219x = onErrorListener;
    }

    public void setOnInfoListener(OnInfoListener onInfoListener) {
        this.f107218w = onInfoListener;
    }

    public void setOnVideoPtsChangedListener(OnVideoPtsChangedListener onVideoPtsChangedListener) {
        this.f107220y = onVideoPtsChangedListener;
    }

    public void setPreviewLoop(boolean z11) {
        this.f107200A = z11;
    }

    public void start() {
        Log.d(f107198m, "start");
        m114009a();
        this.f107209b.sendEmptyMessage(1);
    }

    public void stop() {
        Log.d(f107198m, "stop");
        if (this.f107202C.get() == 0 || this.f107202C.get() == 0) {
            return;
        }
        this.f107202C.set(0);
        sendEosFrame();
        this.f107209b.sendEmptyMessage(9);
    }

    public AVDemuxerCapture() {
        m114009a();
    }

    public void readFrame(long j11, long j12) {
        if (this.f107202C.get() != 3) {
            Log.d(f107198m, "readFrame in invalid state:" + this.f107202C.get());
            return;
        }
        Log.d(f107198m, "readFrame: [" + j11 + "] to [" + j12 + "]");
        TimeRanges timeRanges = new TimeRanges();
        timeRanges.startTime = j11;
        timeRanges.endTime = j12;
        this.f107209b.sendMessage(this.f107209b.obtainMessage(7, timeRanges));
    }

    /* renamed from: a */
    private void m114009a() {
        if (this.f107208a == null) {
            HandlerThread handlerThread = new HandlerThread("DemuxerThread");
            this.f107208a = handlerThread;
            handlerThread.start();
            this.f107209b = new Handler(this.f107208a.getLooper()) { // from class: com.ksyun.media.streamer.demuxer.AVDemuxerCapture.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    switch (message.what) {
                        case 0:
                            if (AVDemuxerCapture.this.f107202C.get() == 0) {
                                int iM114018b = AVDemuxerCapture.this.m114018b();
                                if (iM114018b != 0) {
                                    Log.e(AVDemuxerCapture.f107198m, "doPrepare err:" + iM114018b);
                                    AVDemuxerCapture.this.f107202C.set(0);
                                    AVDemuxerCapture.this.m114010a(-1, (long) iM114018b);
                                    break;
                                } else {
                                    AVDemuxerCapture.this.f107202C.set(2);
                                    AVDemuxerCapture.this.m114011a(2, (String) null);
                                    break;
                                }
                            } else {
                                Log.e(AVDemuxerCapture.f107198m, "doPrepare on invalid state:" + AVDemuxerCapture.this.f107202C);
                                break;
                            }
                        case 1:
                            if (AVDemuxerCapture.this.f107202C.get() == 2) {
                                AVDemuxerCapture.this.m114023d();
                                int iM114020c = AVDemuxerCapture.this.m114020c();
                                if (iM114020c == 0) {
                                    AVDemuxerCapture.this.m114011a(0, (String) null);
                                    if (AVDemuxerCapture.this.f107214s) {
                                        AVDemuxerCapture.this.f107209b.sendEmptyMessage(3);
                                        break;
                                    }
                                } else {
                                    Log.d(AVDemuxerCapture.f107198m, "doStart err:" + iM114020c);
                                    AVDemuxerCapture.this.f107202C.set(0);
                                    AVDemuxerCapture.this.m114010a(-1, (long) iM114020c);
                                    break;
                                }
                            } else {
                                Log.e(AVDemuxerCapture.f107198m, "doStart on invalid state:" + AVDemuxerCapture.this.f107202C);
                                break;
                            }
                            break;
                        case 2:
                            if (AVDemuxerCapture.this.f107202C.get() == 3) {
                                AVDemuxerCapture.this.m114012a(((Long) message.obj).longValue());
                                break;
                            }
                            break;
                        case 3:
                            if (AVDemuxerCapture.this.f107202C.get() == 3) {
                                int iM114030h = AVDemuxerCapture.this.m114030h();
                                if (iM114030h < 0) {
                                    Log.e(AVDemuxerCapture.f107198m, "doLoop err:" + iM114030h);
                                    AVDemuxerCapture.this.f107202C.set(0);
                                    AVDemuxerCapture.this.m114010a(-1, 0L);
                                } else if (iM114030h == 1) {
                                    AVDemuxerCapture.this.f107209b.removeMessages(3);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                if (AVDemuxerCapture.this.f107214s && !AVDemuxerCapture.this.f107201B) {
                                    AVDemuxerCapture.this.f107209b.sendEmptyMessage(3);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            AVDemuxerCapture.this.m114028g();
                            Object obj = message.obj;
                            if (obj != null && (obj instanceof HandlerThread)) {
                                ((HandlerThread) obj).quit();
                                break;
                            }
                            break;
                        case 5:
                            AVDemuxerCapture.this.m114027f();
                            break;
                        case 6:
                            if (AVDemuxerCapture.this.f107216u != null) {
                                ImgPacket imgPacket = new ImgPacket(AVDemuxerCapture.this.f107216u, null, 0L, 0L);
                                imgPacket.flags |= 64;
                                AVDemuxerCapture.this.f107211p.onFrameAvailable(imgPacket);
                                break;
                            }
                            break;
                        case 7:
                            if (AVDemuxerCapture.this.f107202C.get() == 3) {
                                AVDemuxerCapture.this.m114013a((TimeRanges) message.obj);
                                break;
                            }
                            break;
                        case 8:
                            TimeRanges timeRanges = (TimeRanges) message.obj;
                            AVDemuxerCapture aVDemuxerCapture = AVDemuxerCapture.this;
                            aVDemuxerCapture.mDemuxRangeStartTime = timeRanges.startTime;
                            aVDemuxerCapture.mDemuxRangeStopTime = timeRanges.endTime;
                            AVDemuxerWrapper aVDemuxerWrapper = aVDemuxerCapture.f107217v;
                            AVDemuxerCapture aVDemuxerCapture2 = AVDemuxerCapture.this;
                            aVDemuxerWrapper.m114046a(aVDemuxerCapture2.mDemuxRangeStartTime, aVDemuxerCapture2.mDemuxRangeStopTime);
                            break;
                        case 9:
                            AVDemuxerCapture.this.f107217v.m114051c();
                            break;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114013a(TimeRanges timeRanges) {
        if (this.f107202C.get() != 3) {
            Log.d(f107198m, "doReadFrame in invalid state:" + this.f107202C.get());
            return;
        }
        m114012a(timeRanges.startTime);
        this.f107204E.endTime = timeRanges.endTime;
        this.f107213r = timeRanges.startTime;
        while (this.f107202C.get() == 3 && this.f107213r <= timeRanges.endTime && this.f107217v.m114049b() == 0) {
            long j11 = this.f107213r;
            TimeRanges timeRanges2 = this.f107204E;
            if (j11 < timeRanges2.startTime) {
                timeRanges2.startTime = j11;
            }
        }
        VideoCodecFormat videoCodecFormat = this.f107216u;
        if (videoCodecFormat != null) {
            ImgPacket imgPacket = new ImgPacket(videoCodecFormat, null, 0L, 0L);
            imgPacket.flags |= 32;
            this.f107211p.onFrameAvailable(imgPacket);
        }
        m114011a(3, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114012a(long j11) {
        this.f107217v.m114045a(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114011a(int i11, String str) {
        OnInfoListener onInfoListener = this.f107218w;
        if (onInfoListener != null) {
            onInfoListener.onInfo(this, i11, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114010a(int i11, long j11) {
        OnErrorListener onErrorListener = this.f107219x;
        if (onErrorListener != null) {
            onErrorListener.onError(this, i11, j11);
        }
    }
}
