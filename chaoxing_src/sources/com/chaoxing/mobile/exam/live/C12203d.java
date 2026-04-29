package com.chaoxing.mobile.exam.live;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.TextureView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.live.LiveParams;
import com.ksyun.media.streamer.kit.KSYStreamer;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tby.fixcrash.FixAndroidPCrash;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.live.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12203d implements KSYStreamer.OnInfoListener, KSYStreamer.OnErrorListener, StatsLogReport.OnLogEventListener {

    /* renamed from: a */
    public Context f42002a;

    /* renamed from: b */
    public KSYStreamer f42003b;

    /* renamed from: d */
    public LiveParams f42005d;

    /* renamed from: h */
    public final e f42009h;

    /* renamed from: i */
    public final c f42010i;

    /* renamed from: j */
    public final b f42011j;

    /* renamed from: k */
    public d f42012k;

    /* renamed from: c */
    public final Handler f42004c = new Handler();

    /* renamed from: e */
    public int f42006e = 1;

    /* renamed from: f */
    public int f42007f = 0;

    /* renamed from: g */
    public boolean f42008g = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.live.d$d */
    public interface d {
        /* renamed from: a */
        void mo47112a(int status);
    }

    /* renamed from: h */
    public void m47120h() {
        this.f42007f = 0;
        this.f42008g = false;
        if (m47127o()) {
            this.f42003b.release();
            this.f42003b = null;
        }
        d dVar = this.f42012k;
        if (dVar != null) {
            dVar.mo47112a(30);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.live.d$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C12203d c12203d = C12203d.this;
            c12203d.m47125m(c12203d.f42006e);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.live.d$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C12203d.this.f42012k != null) {
                C12203d.this.f42012k.mo47112a(20);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.live.d$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C12203d.m47113a(C12203d.this);
            C12203d c12203d = C12203d.this;
            c12203d.m47124l(c12203d.f42005d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m47113a(C12203d c12203d) {
        int i11 = c12203d.f42007f;
        c12203d.f42007f = i11 + 1;
        return i11;
    }

    /* renamed from: f */
    public void m47118f(Context context) {
        this.f42002a = context;
        if (m47127o()) {
            return;
        }
        KSYStreamer kSYStreamer = new KSYStreamer(context);
        this.f42003b = kSYStreamer;
        kSYStreamer.setUrl("rtmp://chaoxing.uplive.ks-cdn.com/live/LIVELI1557281DEC6?vdoid=1477499329");
        this.f42003b.setPreviewResolution(480, 0);
        this.f42003b.setTargetResolution(480, 0);
        this.f42003b.setPreviewFps(15.0f);
        this.f42003b.setTargetFps(15.0f);
        this.f42003b.setVideoKBitrate(400, 600, 200);
        this.f42003b.getImgTexFilterMgt().setFilter(this.f42003b.getGLRender(), 0);
        this.f42003b.setAudioSampleRate(StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE);
        this.f42003b.setAudioKBitrate(48);
        this.f42003b.setFrontCameraMirror(true);
        this.f42003b.setEncodeMethod(3);
        this.f42003b.setRotateDegrees(context.getResources().getConfiguration().orientation != 1 ? 90 : 0);
        this.f42003b.setEnableStreamStatModule(true);
        this.f42003b.setAudioEncodeProfile(1);
        this.f42003b.setOnInfoListener(this);
        this.f42003b.setOnErrorListener(this);
        this.f42003b.setOnLogEventListener(this);
        if (Build.VERSION.SDK_INT >= 28) {
            FixAndroidPCrash.fixAndroidPCrash();
        }
    }

    /* renamed from: k */
    public void m47123k(d onExamLiveStatusListener) {
        this.f42012k = onExamLiveStatusListener;
    }

    /* renamed from: o */
    public final boolean m47127o() {
        return this.f42003b != null;
    }

    @Override // com.ksyun.media.streamer.kit.KSYStreamer.OnErrorListener
    public void onError(int what, int msg1, int msg2) {
        d dVar;
        if (what == -1004) {
            C6335d.m22919d().mo22935D("视频编码器初始化失败");
        } else if (what != -1003) {
            switch (what) {
                case -2006:
                    C6335d.m22919d().mo22935D("系统Camera服务进程退出");
                    break;
                case -2005:
                    C6335d.m22919d().mo22935D("录音开启未知错误");
                    C6518a.m23606k(this.f42002a, "录音开启未知错误，请检查是否开启麦克风权限").m23623s();
                    break;
                case -2004:
                    C6335d.m22919d().mo22935D("音频采集PTS差值超过：" + msg1 + NBSSpanMetricUnit.Millisecond);
                    break;
                case -2003:
                    C6335d.m22919d().mo22935D("录音开启失败");
                    C6518a.m23606k(this.f42002a, "录音开启失败，请检查是否开启麦克风权限").m23623s();
                    break;
                case -2002:
                    C6335d.m22919d().mo22935D("打开摄像头失败");
                    C6518a.m23606k(this.f42002a, "打开摄像头失败，请检查是否开启摄像头权限").m23623s();
                    break;
                case -2001:
                    C6335d.m22919d().mo22935D("摄像头未知错误");
                    C6518a.m23606k(this.f42002a, "摄像头未知错误，请检查是否开启摄像头权限").m23623s();
                    break;
                default:
                    switch (what) {
                        case StreamerConstants.KSY_STREAMER_AUDIO_ENCODER_ERROR_UNKNOWN /* -1011 */:
                            C6335d.m22919d().mo22935D("音频编码失败");
                            break;
                        case -1010:
                            C6335d.m22919d().mo22935D("向服务器推流失败");
                            break;
                        case StreamerConstants.KSY_STREAMER_ERROR_DNS_PARSE_FAILED /* -1009 */:
                            C6335d.m22919d().mo22935D("URL域名解析失败");
                            break;
                        case -1008:
                            C6335d.m22919d().mo22935D("音频编码初始化失败");
                            break;
                        case -1007:
                            C6335d.m22919d().mo22935D("网络连接断开");
                            break;
                        case StreamerConstants.KSY_STREAMER_ERROR_CONNECT_FAILED /* -1006 */:
                            C6335d.m22919d().mo22935D("网络连接失败");
                            break;
                        default:
                            C6335d.m22919d().mo22935D("onError() what：" + what + " msg1：" + msg1 + " msg2：" + msg2);
                            break;
                    }
            }
        } else {
            C6335d.m22919d().mo22935D("视频编码失败");
        }
        switch (what) {
            case -2006:
                if (m47127o()) {
                    this.f42003b.stopCameraPreview();
                }
                this.f42004c.postDelayed(this.f42011j, 5000L);
                break;
            case -2005:
            case -2003:
            case -2002:
            case -2001:
                break;
            case -2004:
            default:
                if (this.f42007f == 3 && (dVar = this.f42012k) != null) {
                    dVar.mo47112a(23);
                    return;
                }
                m47126n();
                this.f42004c.removeCallbacks(this.f42009h);
                this.f42004c.postDelayed(this.f42009h, 3000L);
                break;
                break;
        }
        this.f42004c.removeCallbacks(this.f42010i);
        this.f42004c.postDelayed(this.f42010i, 1000L);
    }

    @Override // com.ksyun.media.streamer.kit.KSYStreamer.OnInfoListener
    public void onInfo(int what, int msg1, int msg2) {
        d dVar;
        if (what == 0) {
            C6335d.m22919d().mo22935D("推流成功");
            this.f42007f = 0;
            if (this.f42008g && (dVar = this.f42012k) != null) {
                dVar.mo47112a(13);
            }
            if (this.f42008g) {
                return;
            }
            this.f42008g = true;
            d dVar2 = this.f42012k;
            if (dVar2 != null) {
                dVar2.mo47112a(12);
                return;
            }
            return;
        }
        if (what == 1000) {
            C6335d.m22919d().mo22935D("推流初始化完成");
            d dVar3 = this.f42012k;
            if (dVar3 != null) {
                dVar3.mo47112a(11);
                return;
            }
            return;
        }
        switch (what) {
            case 3001:
                C6335d.m22919d().mo22935D("网络状态不佳，当前帧发送时长：" + msg1 + NBSSpanMetricUnit.Millisecond);
                break;
            case 3002:
                C6335d.m22919d().mo22935D("码率上调：" + (msg1 / 1000) + "kbps");
                break;
            case 3003:
                C6335d.m22919d().mo22935D("码率下调：" + (msg1 / 1000) + "kpbs");
                break;
            default:
                C6335d.m22919d().mo22935D("OnInfo() what：" + what + " msg1：" + msg1 + " msg2：" + msg2);
                break;
        }
    }

    public C12203d() {
        this.f42009h = new e();
        this.f42010i = new c();
        this.f42011j = new b();
    }

    /* renamed from: g */
    public void m47119g() {
        if (m47127o()) {
            this.f42003b.stopCameraPreview();
            this.f42003b.onPause();
        }
    }

    /* renamed from: i */
    public void m47121i() {
        if (m47127o()) {
            this.f42003b.startCameraPreview();
            this.f42003b.onResume();
        }
    }

    /* renamed from: j */
    public void m47122j(TextureView surfaceView) {
        if (m47127o()) {
            this.f42003b.setDisplayPreview(surfaceView);
        }
    }

    /* renamed from: l */
    public void m47124l(LiveParams liveParams) {
        if (m47127o()) {
            this.f42005d = liveParams;
            this.f42003b.setUrl(liveParams.getPushUrl());
            m47125m(this.f42006e);
            this.f42003b.startStream();
        }
    }

    /* renamed from: m */
    public final void m47125m(int previewFace) {
        if (m47127o()) {
            this.f42003b.startCameraPreview(previewFace);
        }
    }

    /* renamed from: n */
    public void m47126n() {
        if (m47127o()) {
            this.f42003b.stopCameraPreview();
            this.f42003b.stopStream();
        }
    }

    @Override // com.ksyun.media.streamer.logstats.StatsLogReport.OnLogEventListener
    public void onLogEvent(StringBuilder stringBuilder) {
        C6335d.m22919d().mo22935D("onLogEvent() ：" + ((Object) stringBuilder));
    }

    /* renamed from: p */
    public void m47128p() {
        if (m47127o()) {
            this.f42003b.switchCamera();
        }
    }
}
