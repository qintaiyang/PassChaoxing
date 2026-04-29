package com.chaoxing.mobile.live;

import android.content.Context;
import android.os.Build;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.ksyun.media.streamer.kit.KSYStreamer;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.tby.fixcrash.FixAndroidPCrash;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16637h implements KSYStreamer.OnInfoListener, KSYStreamer.OnErrorListener, StatsLogReport.OnLogEventListener {

    /* renamed from: a */
    public Context f59370a;

    /* renamed from: b */
    public KSYStreamer f59371b;

    /* renamed from: c */
    public boolean f59372c;

    /* renamed from: d */
    public final AtomicBoolean f59373d;

    /* renamed from: e */
    public final AtomicBoolean f59374e;

    /* renamed from: f */
    public final AtomicBoolean f59375f;

    /* renamed from: g */
    public final AtomicBoolean f59376g;

    /* renamed from: h */
    public final AtomicBoolean f59377h;

    /* renamed from: i */
    public final AtomicBoolean f59378i;

    /* renamed from: j */
    public final Set<InterfaceC16642i> f59379j;

    /* renamed from: k */
    public final AtomicLong f59380k;

    /* renamed from: l */
    public final AtomicLong f59381l;

    /* renamed from: m */
    public final AtomicBoolean f59382m;

    /* renamed from: n */
    public LiveBeautyRatio f59383n;

    /* renamed from: o */
    public int f59384o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.h$b */
    public static class b {

        /* renamed from: a */
        public static final C16637h f59385a = new C16637h();
    }

    /* renamed from: g */
    public void m64686g(Context context) {
        m64687h(context, 2);
    }

    @Override // com.ksyun.media.streamer.kit.KSYStreamer.OnInfoListener
    public void onInfo(int what, int msg1, int msg2) {
        if (what == 0) {
            C6335d.m22919d().m23008u().mo22905d(C16669n1.f59435a, "推流成功");
            this.f59374e.set(true);
            Iterator<InterfaceC16642i> it = this.f59379j.iterator();
            while (it.hasNext()) {
                it.next().mo64445b();
            }
            return;
        }
        if (what == 1000) {
            C6335d.m22919d().m23008u().mo22905d(C16669n1.f59435a, "推流初始化完成");
            this.f59372c = true;
            Iterator<InterfaceC16642i> it2 = this.f59379j.iterator();
            while (it2.hasNext()) {
                it2.next().mo64444a();
            }
            return;
        }
        switch (what) {
            case 3001:
                C6335d.m22919d().mo22905d(C16669n1.f59435a, "网络状态不佳，当前帧发送时长：" + msg1 + NBSSpanMetricUnit.Millisecond);
                break;
            case 3002:
                C6335d.m22919d().mo22905d(C16669n1.f59435a, "码率上调：" + (msg1 / 1000) + "kbps");
                break;
            case 3003:
                C6335d.m22919d().mo22905d(C16669n1.f59435a, "码率下调：" + (msg1 / 1000) + "kpbs");
                break;
            default:
                C6335d.m22919d().mo22905d(C16669n1.f59435a, "OnInfo() what：" + what + " msg1：" + msg1 + " msg2：" + msg2);
                break;
        }
    }

    public C16637h() {
        this.f59373d = new AtomicBoolean();
        this.f59374e = new AtomicBoolean();
        this.f59375f = new AtomicBoolean();
        this.f59376g = new AtomicBoolean();
        this.f59377h = new AtomicBoolean();
        this.f59378i = new AtomicBoolean(true);
        this.f59379j = new CopyOnWriteArraySet();
        this.f59380k = new AtomicLong();
        this.f59381l = new AtomicLong();
        this.f59382m = new AtomicBoolean(true);
        this.f59384o = 1;
    }

    /* renamed from: A */
    public void m64678A(long startTime) {
        this.f59380k.set(startTime);
    }

    /* renamed from: B */
    public void m64679B(boolean streaming) {
        this.f59373d.set(streaming);
    }

    /* renamed from: C */
    public void m64680C(InterfaceC16642i o11) {
        this.f59379j.remove(o11);
    }

    /* renamed from: a */
    public int m64681a() {
        return this.f59384o;
    }

    /* renamed from: c */
    public KSYStreamer m64682c() {
        return this.f59371b;
    }

    /* renamed from: d */
    public LiveBeautyRatio m64683d() {
        return this.f59383n;
    }

    /* renamed from: e */
    public long m64684e() {
        return this.f59381l.get();
    }

    /* renamed from: f */
    public long m64685f() {
        return this.f59380k.get();
    }

    /* renamed from: h */
    public void m64687h(Context context, int qualityLevel) {
        if (this.f59371b == null) {
            C6335d.m22919d().m23008u().mo22905d(C16669n1.f59435a, "金山直播推流初始化");
            this.f59370a = context.getApplicationContext();
            this.f59383n = new LiveBeautyRatio();
            KSYStreamer kSYStreamer = new KSYStreamer(this.f59370a);
            this.f59371b = kSYStreamer;
            kSYStreamer.setUrl("rtmp://chaoxing.uplive.ks-cdn.com/live/LIVELI1557281DEC6?vdoid=1477499329");
            this.f59371b.setPreviewResolution(480, 0);
            this.f59371b.setTargetResolution(480, 0);
            if (qualityLevel == 1) {
                this.f59371b.setPreviewFps(10.0f);
                this.f59371b.setTargetFps(10.0f);
                this.f59371b.setVideoKBitrate(300, 400, 200);
            } else if (qualityLevel != 3) {
                this.f59371b.setPreviewFps(15.0f);
                this.f59371b.setTargetFps(15.0f);
                this.f59371b.setVideoKBitrate(400, 600, 200);
            } else {
                this.f59371b.setPreviewFps(15.0f);
                this.f59371b.setTargetFps(15.0f);
                this.f59371b.setVideoKBitrate(800, 1200, 400);
            }
            this.f59371b.getImgTexFilterMgt().setFilter(this.f59371b.getGLRender(), 0);
            this.f59371b.setAudioSampleRate(StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE);
            this.f59371b.setAudioKBitrate(48);
            this.f59371b.setFrontCameraMirror(true);
            this.f59371b.setEncodeMethod(3);
            this.f59371b.setRotateDegrees(this.f59370a.getResources().getConfiguration().orientation != 1 ? 90 : 0);
            this.f59371b.setEnableStreamStatModule(true);
            this.f59371b.setAudioEncodeProfile(1);
            this.f59371b.setOnInfoListener(this);
            this.f59371b.setOnErrorListener(this);
            this.f59371b.setOnLogEventListener(this);
            if (Build.VERSION.SDK_INT >= 28) {
                FixAndroidPCrash.fixAndroidPCrash();
            }
        }
    }

    /* renamed from: i */
    public boolean m64688i() {
        return this.f59382m.get();
    }

    /* renamed from: j */
    public boolean m64689j() {
        return this.f59377h.get();
    }

    /* renamed from: k */
    public boolean m64690k() {
        return this.f59372c;
    }

    /* renamed from: l */
    public boolean m64691l() {
        return this.f59371b != null;
    }

    /* renamed from: m */
    public boolean m64692m() {
        return this.f59375f.get();
    }

    /* renamed from: n */
    public boolean m64693n() {
        return this.f59378i.get();
    }

    /* renamed from: o */
    public boolean m64694o() {
        return this.f59376g.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01b1  */
    @Override // com.ksyun.media.streamer.kit.KSYStreamer.OnErrorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onError(int what, int msg1, int msg2) {
        String str;
        this.f59374e.set(false);
        if (what == -1004) {
            C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "视频编码器初始化失败");
        } else {
            if (what != -1003) {
                switch (what) {
                    case -2006:
                        C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "系统Camera服务进程退出");
                        break;
                    case -2005:
                        C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "录音开启未知错误");
                        str = "录音开启未知错误，请检查是否开启麦克风权限";
                        C6518a.m23606k(this.f59370a, "录音开启未知错误，请检查是否开启麦克风权限").m23623s();
                        break;
                    case -2004:
                        C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "音频采集PTS差值超过：" + msg1 + NBSSpanMetricUnit.Millisecond);
                        break;
                    case -2003:
                        C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "录音开启失败");
                        str = "录音开启失败，请检查是否开启麦克风权限";
                        C6518a.m23606k(this.f59370a, "录音开启失败，请检查是否开启麦克风权限").m23623s();
                        break;
                    case -2002:
                        C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "打开摄像头失败");
                        str = "打开摄像头失败，请检查是否开启摄像头权限";
                        C6518a.m23606k(this.f59370a, "打开摄像头失败，请检查是否开启摄像头权限").m23623s();
                        break;
                    case -2001:
                        C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "摄像头未知错误");
                        str = "摄像头未知错误，请检查是否开启摄像头权限";
                        C6518a.m23606k(this.f59370a, "摄像头未知错误，请检查是否开启摄像头权限").m23623s();
                        break;
                    default:
                        switch (what) {
                            case StreamerConstants.KSY_STREAMER_AUDIO_ENCODER_ERROR_UNKNOWN /* -1011 */:
                                C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "音频编码失败");
                                break;
                            case -1010:
                                str = "向服务器推流失败";
                                C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "向服务器推流失败");
                                C6518a.m23606k(this.f59370a, "向服务器推流失败").m23623s();
                                break;
                            case StreamerConstants.KSY_STREAMER_ERROR_DNS_PARSE_FAILED /* -1009 */:
                                C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "URL域名解析失败");
                                break;
                            case -1008:
                                C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "音频编码初始化失败");
                                break;
                            case -1007:
                                str = "网络连接断开";
                                C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "网络连接断开");
                                C6518a.m23606k(this.f59370a, "网络连接断开").m23623s();
                                break;
                            case StreamerConstants.KSY_STREAMER_ERROR_CONNECT_FAILED /* -1006 */:
                                str = "网络连接失败";
                                C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "网络连接失败");
                                C6518a.m23606k(this.f59370a, "网络连接失败").m23623s();
                                break;
                            default:
                                C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "onError() what：" + what + " msg1：" + msg1 + " msg2：" + msg2);
                                break;
                        }
                }
                switch (what) {
                    case -2006:
                        m64677b().m64682c().stopCameraPreview();
                        Iterator<InterfaceC16642i> it = this.f59379j.iterator();
                        while (it.hasNext()) {
                            it.next().mo64447d();
                        }
                        break;
                    case -2005:
                    case -2003:
                    case -2002:
                    case -2001:
                        Iterator<InterfaceC16642i> it2 = this.f59379j.iterator();
                        while (it2.hasNext()) {
                            it2.next().mo64446c(what, str);
                        }
                        break;
                    case -2004:
                    default:
                        Iterator<InterfaceC16642i> it3 = this.f59379j.iterator();
                        while (it3.hasNext()) {
                            it3.next().mo64448e();
                        }
                        break;
                }
            }
            C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "视频编码失败");
        }
        str = null;
        switch (what) {
        }
    }

    /* renamed from: p */
    public boolean m64695p() {
        return this.f59373d.get();
    }

    /* renamed from: q */
    public boolean m64696q() {
        return this.f59374e.get();
    }

    /* renamed from: r */
    public void m64697r(InterfaceC16642i o11) {
        this.f59379j.add(o11);
    }

    /* renamed from: t */
    public void m64699t(boolean val) {
        this.f59382m.set(val);
    }

    /* renamed from: u */
    public void m64700u(int filterPosition) {
        this.f59384o = filterPosition;
    }

    /* renamed from: v */
    public void m64701v(boolean initDanmaku) {
        this.f59377h.set(initDanmaku);
    }

    /* renamed from: w */
    public void m64702w(boolean paused) {
        this.f59375f.set(paused);
    }

    /* renamed from: x */
    public void m64703x(long pausedTime) {
        this.f59381l.set(pausedTime);
    }

    /* renamed from: y */
    public void m64704y(boolean preview) {
        this.f59378i.set(preview);
    }

    /* renamed from: z */
    public void m64705z(boolean released) {
        this.f59376g.set(released);
    }

    /* renamed from: b */
    public static C16637h m64677b() {
        return b.f59385a;
    }

    @Override // com.ksyun.media.streamer.logstats.StatsLogReport.OnLogEventListener
    public void onLogEvent(StringBuilder stringBuilder) {
        C6335d.m22919d().mo22909i(C16669n1.f59435a, "onLogEvent() ：" + ((Object) stringBuilder));
    }

    /* renamed from: s */
    public void m64698s() {
        C6335d.m22919d().m23008u().mo22905d(C16669n1.f59435a, "金山直播推流销毁");
        this.f59380k.set(0L);
        this.f59381l.set(0L);
        this.f59372c = false;
        this.f59373d.set(false);
        this.f59374e.set(false);
        this.f59375f.set(false);
        this.f59376g.set(false);
        this.f59377h.set(false);
        this.f59378i.set(true);
        this.f59382m.set(true);
        this.f59383n = null;
        this.f59384o = 1;
        KSYStreamer kSYStreamer = this.f59371b;
        if (kSYStreamer != null) {
            kSYStreamer.release();
            this.f59371b = null;
        }
        this.f59370a = null;
    }
}
