package com.ksyun.media.streamer.publisher;

import android.util.Log;
import com.ksyun.media.streamer.framework.AVPacketBase;
import com.ksyun.media.streamer.logstats.C28407c;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.TimeDeltaUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RtmpPublisher extends Publisher {
    public static final int BW_EST_STRATEGY_NEGATIVE = 1;
    public static final int BW_EST_STRATEGY_NORMAL = 0;
    public static final int ERROR_AV_ASYNC_ERROR = -2004;
    public static final int ERROR_AkAndUserIsNotMatch = -3112;
    public static final int ERROR_AlreadyExistStreamName = -3103;
    public static final int ERROR_BadParams = -3109;
    public static final int ERROR_CONNECT_BREAKED = -3020;
    public static final int ERROR_CONNECT_FAILED = -3011;
    public static final int ERROR_DNS_PARSE_FAILED = -3010;
    public static final int ERROR_ForbiddenByBlacklist = -3104;
    public static final int ERROR_ForbiddenByRegion = -3110;
    public static final int ERROR_GetServerInfoFailed = -3113;
    public static final int ERROR_GetUserIdFailed = -3111;
    public static final int ERROR_IllegalOutsideUrl = -3114;
    public static final int ERROR_IllegalUserId = -3118;
    public static final int ERROR_InternalError = -3105;
    public static final int ERROR_InvalidAccessKeyId = -3108;
    public static final int ERROR_InvalidAuthType = -3117;
    public static final int ERROR_NonExistApplication = -3102;
    public static final int ERROR_NonExistDomain = -3101;
    public static final int ERROR_OutsideAuthFailed = -3115;
    public static final int ERROR_PUBLISH_FAILED = -3012;
    public static final int ERROR_SignatureDoesNotMatch = -3107;
    public static final int ERROR_SimpleAuthFailed = -3116;
    public static final int ERROR_UNKNOWN = -3000;
    public static final int ERROR_URLExpired = -3106;
    public static final int INFO_CONNECTED = 1;
    public static final int INFO_EST_BW_DROP = 102;
    public static final int INFO_EST_BW_RAISE = 101;
    public static final int INFO_PACKET_SEND_SLOW = 100;

    /* renamed from: a */
    private static final String f108032a = "RtmpPublisher";

    /* renamed from: b */
    private static final boolean f108033b = false;

    /* renamed from: c */
    private BwEstConfig f108034c;

    /* renamed from: d */
    private String f108035d;

    /* renamed from: e */
    private String f108036e;

    /* renamed from: f */
    private int f108037f;

    /* renamed from: g */
    private int f108038g;

    /* renamed from: h */
    private int f108039h;

    /* renamed from: i */
    private int f108040i;

    /* renamed from: j */
    private long f108041j;

    /* renamed from: k */
    private int f108042k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BwEstConfig {
        public int initAudioBitrate;
        public int initVideoBitrate;
        public boolean isAdjustBitrate;
        public int maxVideoBitrate;
        public int minVideoBitrate;
        public int strategy = 0;
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public boolean isAddExtraForVideoKeyFrame() {
        return true;
    }

    public RtmpPublisher() {
        super("RtmpPub");
    }

    /* renamed from: a */
    private int m114497a(String str) {
        int iDoStart = super.doStart(str);
        if (iDoStart == 0) {
            this.mPubWrapper.m114488a("streamId", this.f108035d);
            this.mPubWrapper.m114488a("manufacturer", "KSY-a-v5.0.2.2");
            this.mPubWrapper.m114488a("interval", Long.toString(StatsLogReport.getInstance().getLogInterval()));
            long timeDelta = TimeDeltaUtil.getInstance().getTimeDelta();
            if (timeDelta != Long.MAX_VALUE) {
                this.mPubWrapper.m114488a("utcstarttime", Long.toString(System.currentTimeMillis() + timeDelta));
            }
        }
        return iDoStart;
    }

    public int getDroppedVideoFrames() {
        return this.mVFrameDroppedInner + this.mVFrameDroppedUpper;
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public void postError(final int i11, final long j11) {
        if (this.mIsPublishing) {
            this.mMainHandler.post(new Runnable() { // from class: com.ksyun.media.streamer.publisher.RtmpPublisher.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    StatsLogReport.getInstance().reportError(i11, 5);
                    if (RtmpPublisher.this.getPubListener() != null) {
                        RtmpPublisher.this.getPubListener().onError(i11, j11);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public void postInfo(final int i11, final long j11) {
        if (this.mIsPublishing) {
            final int iM114480a = this.mPubWrapper.m114480a(6);
            final int iM114480a2 = this.mPubWrapper.m114480a(7);
            final int iM114480a3 = this.mPubWrapper.m114480a(8);
            this.mMainHandler.post(new Runnable() { // from class: com.ksyun.media.streamer.publisher.RtmpPublisher.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (!RtmpPublisher.this.mIsPublishing) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    int i12 = i11;
                    if (i12 != 1) {
                        switch (i12) {
                            case 100:
                                StatsLogReport.getInstance().frameDataSendSlow();
                                break;
                            case 101:
                                StatsLogReport.getInstance().estBitrateRaise(RtmpPublisher.this.f108040i, j11);
                                break;
                            case 102:
                                StatsLogReport.getInstance().estBitrateDrop(RtmpPublisher.this.f108040i, j11);
                                break;
                            case 103:
                                StatsLogReport.getInstance().setAudioFrameNum(iM114480a);
                                StatsLogReport.getInstance().setVideoFrameNum(iM114480a2);
                                StatsLogReport.getInstance().setAudioSendDelay(iM114480a3);
                                StatsLogReport.getInstance().setAudioPts(j11);
                                break;
                        }
                    } else {
                        StatsLogReport.getInstance().setCurrentBitrate(RtmpPublisher.this.f108040i);
                        StatsLogReport.getInstance().startStreamSuccess();
                    }
                    if (RtmpPublisher.this.getPubListener() != null) {
                        RtmpPublisher.this.getPubListener().onInfo(i11, j11);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public void release() {
        this.mPubWrapper.m114485a();
        disconnect();
        super.release();
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public void setAudioBitrate(int i11) {
        this.mAudioBitrate = i11;
        StatsLogReport.getInstance().setAudioBitrate(this.mAudioBitrate);
    }

    public void setBwEstConfig(BwEstConfig bwEstConfig) {
        this.mPubWrapper.m114486a(bwEstConfig.initAudioBitrate, bwEstConfig.initVideoBitrate, bwEstConfig.minVideoBitrate, bwEstConfig.maxVideoBitrate, bwEstConfig.strategy);
        StatsLogReport.getInstance().setBwEstStrategy(bwEstConfig.strategy);
        StatsLogReport.getInstance().setAudioBitrate(bwEstConfig.initAudioBitrate);
        StatsLogReport.getInstance().setInitVideoBitrate(bwEstConfig.initVideoBitrate);
        StatsLogReport.getInstance().setMaxVideoBitrate(bwEstConfig.maxVideoBitrate);
        StatsLogReport.getInstance().setMinVideoBitrate(bwEstConfig.minVideoBitrate);
        StatsLogReport.getInstance().setAutoAdjustVideoBitrate(bwEstConfig.isAdjustBitrate);
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public void setFramerate(float f11) {
        this.mFramerate = f11;
        StatsLogReport.getInstance().setFrameRate(this.mFramerate);
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public void setVideoBitrate(int i11) {
        this.mVideoBitrate = i11;
        StatsLogReport.getInstance().setMaxVideoBitrate(this.mVideoBitrate);
    }

    public void connect(String str) {
        super.start(str);
        this.f108036e = null;
        this.f108037f = 0;
        this.f108038g = 0;
        this.f108039h = 0;
        this.f108040i = 0;
        this.f108041j = 0L;
        this.f108042k = 0;
        this.f108035d = C28407c.m114448d(str);
        StatsLogReport.getInstance().startStream(str, this.f108035d);
    }

    public void disconnect() {
        super.stop();
        StatsLogReport.getInstance().stopStream();
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public int doStart(String str) {
        int iM114497a = m114497a(str);
        if (iM114497a == 0) {
            this.f108036e = this.mPubWrapper.m114494c(1);
            StatsLogReport.getInstance().setRtmpHostIp(this.f108036e);
            this.f108037f = (int) this.mPubWrapper.m114490b(2);
            StatsLogReport.getInstance().setDnsParseTime(this.f108037f);
            this.f108038g = (int) this.mPubWrapper.m114490b(3);
            StatsLogReport.getInstance().setConnectTime(this.f108038g);
            return iM114497a;
        }
        this.f108036e = this.mPubWrapper.m114494c(1);
        StatsLogReport.getInstance().setRtmpHostIp(this.f108036e);
        return iM114497a;
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public int doWriteFrame(AVPacketBase aVPacketBase) {
        int iDoWriteFrame = super.doWriteFrame(aVPacketBase);
        if (iDoWriteFrame < 0) {
            postError(iDoWriteFrame);
            return iDoWriteFrame;
        }
        this.mVFrameDroppedInner = (int) this.mPubWrapper.m114490b(5);
        StatsLogReport.getInstance().setRtmpDroppedFrameCount(this.mVFrameDroppedInner + this.mVFrameDroppedUpper);
        this.f108039h = (int) this.mPubWrapper.m114490b(4);
        StatsLogReport.getInstance().setUploadedKBytes(this.f108039h);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f108041j == 0) {
            this.f108041j = jCurrentTimeMillis;
        }
        int i11 = (int) (jCurrentTimeMillis - this.f108041j);
        if (i11 >= 1000) {
            int i12 = this.f108039h;
            this.f108040i = ((i12 - this.f108042k) * 8000) / i11;
            this.f108042k = i12;
            this.f108041j = jCurrentTimeMillis;
        }
        return iDoWriteFrame;
    }

    public int getConnectTime() {
        if (StatsLogReport.getInstance().isPermitLogReport()) {
            return this.f108038g;
        }
        Log.w(f108032a, "you must enableStreamStatModule");
        return 0;
    }

    public int getCurrentUploadKBitrate() {
        if (StatsLogReport.getInstance().isPermitLogReport()) {
            return this.f108040i;
        }
        Log.w(f108032a, "you must enableStreamStatModule");
        return 0;
    }

    public int getDnsParseTime() {
        if (StatsLogReport.getInstance().isPermitLogReport()) {
            return this.f108037f;
        }
        Log.w(f108032a, "you must enableStreamStatModule");
        return 0;
    }

    public String getHostIp() {
        if (StatsLogReport.getInstance().isPermitLogReport()) {
            String str = this.f108036e;
            if (str != null) {
                return str;
            }
            return "unknown";
        }
        Log.w(f108032a, "you must enableStreamStatModule");
        return "";
    }

    public int getUploadedKBytes() {
        if (StatsLogReport.getInstance().isPermitLogReport()) {
            return this.f108039h;
        }
        Log.w(f108032a, "you must enableStreamStatModule");
        return 0;
    }
}
