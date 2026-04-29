package com.chaoxing.mobile.live.voicelive;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12267f;
import com.chaoxing.mobile.live.C16621d3;
import com.chaoxing.mobile.live.RequestLiveParamsActivity;
import com.ksyun.media.streamer.kit.KSYStreamer;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tby.fixcrash.FixAndroidPCrash;
import de.C32535s;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p603gj.InterfaceC33361a;
import p629hj.C33646i;
import p684jg.C35147f;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.voicelive.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16723f extends LinearLayout implements KSYStreamer.OnInfoListener, KSYStreamer.OnErrorListener, StatsLogReport.OnLogEventListener {

    /* renamed from: v */
    public static final String f59535v = "voice_params";

    /* renamed from: a */
    public WindowManager f59536a;

    /* renamed from: b */
    public WindowManager.LayoutParams f59537b;

    /* renamed from: c */
    public ImageView f59538c;

    /* renamed from: d */
    public TextView f59539d;

    /* renamed from: e */
    public VoiceParams f59540e;

    /* renamed from: f */
    public KSYStreamer f59541f;

    /* renamed from: g */
    public AnimationDrawable f59542g;

    /* renamed from: h */
    public View f59543h;

    /* renamed from: i */
    public final b f59544i;

    /* renamed from: j */
    public boolean f59545j;

    /* renamed from: k */
    public long f59546k;

    /* renamed from: l */
    public final c f59547l;

    /* renamed from: m */
    public float f59548m;

    /* renamed from: n */
    public float f59549n;

    /* renamed from: o */
    public float f59550o;

    /* renamed from: p */
    public float f59551p;

    /* renamed from: q */
    public float f59552q;

    /* renamed from: r */
    public float f59553r;

    /* renamed from: s */
    public float f59554s;

    /* renamed from: t */
    public float f59555t;

    /* renamed from: u */
    public InterfaceC16718a f59556u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.f$a */
    public class a implements InterfaceC39534f<String> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.voicelive.f$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        public /* synthetic */ b(C16723f c16723f, a aVar) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C16723f.this.m64865r();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.voicelive.f$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private c() {
        }

        public /* synthetic */ c(C16723f c16723f, a aVar) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C16723f.this.m64866s();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C16723f(Context context) {
        super(context);
        a aVar = null;
        this.f59544i = new b(this, aVar);
        this.f59545j = false;
        this.f59546k = 0L;
        this.f59547l = new c(this, aVar);
        this.f59554s = 0.0f;
        this.f59555t = 0.0f;
        m64854g();
    }

    /* renamed from: n */
    public void m64861n() {
        this.f59556u = null;
    }

    /* renamed from: c */
    public final String m64850c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("liveId", this.f59540e.getLiveId());
            jSONObject2.put(RequestLiveParamsActivity.f59278b, this.f59540e.getStreamName());
            jSONObject2.put(RequestLiveParamsActivity.f59279c, this.f59540e.getVdoid());
            jSONObject2.put("mp4Url", this.f59540e.getMp4Url());
            jSONObject2.put("logType", 2);
            jSONObject.put("data", jSONObject2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: d */
    public final String m64851d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("liveId", this.f59540e.getLiveId());
            jSONObject2.put(RequestLiveParamsActivity.f59278b, this.f59540e.getStreamName());
            jSONObject2.put(RequestLiveParamsActivity.f59279c, this.f59540e.getVdoid());
            jSONObject2.put("logType", 1);
            jSONObject2.put("mp4Url", this.f59540e.getMp4Url());
            jSONObject.put("data", jSONObject2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: e */
    public final String m64852e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("liveId", this.f59540e.getLiveId());
            jSONObject2.put(RequestLiveParamsActivity.f59278b, this.f59540e.getStreamName());
            jSONObject2.put("mp4Url", this.f59540e.getMp4Url());
            jSONObject2.put(RequestLiveParamsActivity.f59279c, this.f59540e.getVdoid());
            jSONObject2.put("logType", 0);
            jSONObject.put("data", jSONObject2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: f */
    public void m64853f() {
        View view = this.f59543h;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: h */
    public void m64855h() {
        if (this.f59541f == null) {
            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "同步课堂语音直播推流初始化");
            KSYStreamer kSYStreamer = new KSYStreamer(getContext());
            this.f59541f = kSYStreamer;
            kSYStreamer.setPreviewResolution(480, 0);
            this.f59541f.setTargetResolution(480, 0);
            this.f59541f.setPreviewFps(15.0f);
            this.f59541f.setTargetFps(15.0f);
            this.f59541f.setVideoKBitrate(400, 600, 200);
            this.f59541f.getImgTexFilterMgt().setFilter(this.f59541f.getGLRender(), 0);
            this.f59541f.setAudioSampleRate(StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE);
            this.f59541f.setAudioKBitrate(48);
            this.f59541f.setFrontCameraMirror(false);
            this.f59541f.setEncodeMethod(3);
            this.f59541f.setEnableStreamStatModule(true);
            this.f59541f.setAudioEncodeProfile(1);
            this.f59541f.setAudioOnly(true);
            this.f59541f.stopCameraPreview();
            this.f59541f.setOnInfoListener(this);
            this.f59541f.setOnErrorListener(this);
            this.f59541f.setOnLogEventListener(this);
            if (Build.VERSION.SDK_INT >= 28) {
                FixAndroidPCrash.fixAndroidPCrash();
            }
        }
    }

    /* renamed from: j */
    public final void m64857j() {
        KSYStreamer kSYStreamer = this.f59541f;
        if (kSYStreamer != null) {
            kSYStreamer.stopStream();
        }
    }

    /* renamed from: k */
    public final void m64858k() throws InterruptedException {
        VoiceParams voiceParams = this.f59540e;
        if (voiceParams != null && voiceParams.getFunConfigs() != null && this.f59540e.getFunConfigs().getFunTag() == 1) {
            C12267f.m47335l().m47340C(getContext(), m64850c());
        }
        C6518a.m23605j(getContext(), C8207R.string.vl_error).m23623s();
        m64857j();
        removeCallbacks(this.f59544i);
        postDelayed(this.f59544i, 3000L);
    }

    /* renamed from: l */
    public void m64859l(VoiceParams params) {
        this.f59540e = params;
        m64865r();
        this.f59538c.setBackgroundResource(C7662R.drawable.voice_record_ball_anim);
        AnimationDrawable animationDrawable = (AnimationDrawable) this.f59538c.getBackground();
        this.f59542g = animationDrawable;
        animationDrawable.setOneShot(false);
        this.f59542g.start();
    }

    /* renamed from: m */
    public void m64860m() throws InterruptedException {
        removeCallbacks(this.f59544i);
        m64867t();
        m64869v();
        AnimationDrawable animationDrawable = this.f59542g;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    /* renamed from: o */
    public void m64862o(InterfaceC16718a onStreamStatusChangeListener) {
        this.f59556u = onStreamStatusChangeListener;
    }

    @Override // com.ksyun.media.streamer.kit.KSYStreamer.OnErrorListener
    public void onError(int what, int msg1, int msg2) throws InterruptedException {
        InterfaceC16718a interfaceC16718a = this.f59556u;
        if (interfaceC16718a != null) {
            interfaceC16718a.mo64847a(2);
        }
        if (what == -1004) {
            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "视频编码器初始化失败");
        } else if (what != -1003) {
            switch (what) {
                case -2006:
                    C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "系统Camera服务进程退出");
                    break;
                case -2005:
                    C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "录音开启未知错误");
                    C6518a.m23606k(getContext(), "录音开启未知错误，请检查是否开启麦克风权限").m23623s();
                    break;
                case -2004:
                    C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "音频采集PTS差值超过：" + msg1 + NBSSpanMetricUnit.Millisecond);
                    break;
                case -2003:
                    C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "录音开启失败");
                    C6518a.m23606k(getContext(), "录音开启失败，请检查是否开启麦克风权限").m23623s();
                    break;
                case -2002:
                    C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "打开摄像头失败");
                    C6518a.m23606k(getContext(), "打开摄像头失败，请检查是否开启摄像头权限").m23623s();
                    break;
                case -2001:
                    C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "摄像头未知错误");
                    C6518a.m23606k(getContext(), "摄像头未知错误，请检查是否开启摄像头权限").m23623s();
                    break;
                default:
                    switch (what) {
                        case StreamerConstants.KSY_STREAMER_AUDIO_ENCODER_ERROR_UNKNOWN /* -1011 */:
                            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "音频编码失败");
                            break;
                        case -1010:
                            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "向服务器推流失败");
                            C6518a.m23606k(getContext(), "向服务器推流失败").m23623s();
                            break;
                        case StreamerConstants.KSY_STREAMER_ERROR_DNS_PARSE_FAILED /* -1009 */:
                            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "URL域名解析失败");
                            break;
                        case -1008:
                            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "音频编码初始化失败");
                            break;
                        case -1007:
                            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "网络连接断开");
                            C6518a.m23606k(getContext(), "网络连接断开").m23623s();
                            break;
                        case StreamerConstants.KSY_STREAMER_ERROR_CONNECT_FAILED /* -1006 */:
                            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "网络连接失败");
                            C6518a.m23606k(getContext(), "网络连接失败").m23623s();
                            break;
                        default:
                            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "onError() what：" + what + " msg1：" + msg1 + " msg2：" + msg2);
                            break;
                    }
            }
        } else {
            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "视频编码失败");
        }
        switch (what) {
            case -2006:
            case -2005:
            case -2003:
            case -2002:
            case -2001:
                break;
            case -2004:
            default:
                m64858k();
                break;
        }
    }

    @Override // com.ksyun.media.streamer.kit.KSYStreamer.OnInfoListener
    public void onInfo(int what, int msg1, int msg2) throws InterruptedException {
        if (what == 0) {
            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "推流成功");
            if (this.f59545j) {
                C12267f.m47335l().m47340C(getContext(), m64851d());
            }
            if (!this.f59545j) {
                this.f59545j = true;
                this.f59546k = SystemClock.elapsedRealtime();
                C12267f.m47335l().m47340C(getContext(), m64851d());
                m64866s();
            }
            InterfaceC16718a interfaceC16718a = this.f59556u;
            if (interfaceC16718a != null) {
                interfaceC16718a.mo64847a(1);
                return;
            }
            return;
        }
        if (what == 1000) {
            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "推流初始化完成");
            return;
        }
        switch (what) {
            case 3001:
                C6335d.m22919d().mo22907e(C16724g.f59558a, "网络状态不佳，当前帧发送时长：" + msg1 + NBSSpanMetricUnit.Millisecond);
                break;
            case 3002:
                C6335d.m22919d().mo22907e(C16724g.f59558a, "码率上调：" + (msg1 / 1000) + "kbps");
                break;
            case 3003:
                C6335d.m22919d().mo22907e(C16724g.f59558a, "码率下调：" + (msg1 / 1000) + "kpbs");
                break;
            default:
                C6335d.m22919d().mo22907e(C16724g.f59558a, "OnInfo() what：" + what + " msg1：" + msg1 + " msg2：" + msg2);
                break;
        }
    }

    /* renamed from: p */
    public void m64863p(WindowManager.LayoutParams layoutParams) {
        this.f59537b = layoutParams;
    }

    /* renamed from: q */
    public void m64864q() {
        View view = this.f59543h;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: r */
    public final void m64865r() {
        if (this.f59541f != null) {
            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "同步课堂语音直播推流开始");
            this.f59541f.setUrl(this.f59540e.getPushUrl());
            this.f59541f.startStream();
            C16621d3.m64611e(true);
            EventBus.getDefault().post(new C33646i());
            C6518a.m23605j(getContext(), C8207R.string.vl_ready).m23623s();
        }
    }

    /* renamed from: t */
    public final void m64867t() throws InterruptedException {
        if (this.f59541f != null) {
            C6335d.m22919d().m23008u().mo22907e(C16724g.f59558a, "同步课堂语音直播推流停止");
            this.f59541f.stopStream();
            C16621d3.m64611e(false);
        }
        VoiceParams voiceParams = this.f59540e;
        if (voiceParams != null && voiceParams.getFunConfigs() != null && this.f59540e.getFunConfigs().getFunTag() == 1) {
            C12267f.m47335l().m47340C(getContext(), m64852e());
        }
        InterfaceC16718a interfaceC16718a = this.f59556u;
        if (interfaceC16718a != null) {
            interfaceC16718a.mo64847a(3);
        }
        m64868u();
    }

    /* renamed from: u */
    public final void m64868u() {
        removeCallbacks(this.f59547l);
    }

    /* renamed from: v */
    public final void m64869v() {
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135223t(this.f59540e.getStreamName(), this.f59540e.getVdoid(), 4, 0).mo160392i(new a());
    }

    /* renamed from: w */
    public final void m64870w() {
        if (this.f59537b != null) {
            this.f59554s = this.f59536a.getDefaultDisplay().getWidth() - getWidth();
            float height = this.f59536a.getDefaultDisplay().getHeight() - getHeight();
            this.f59555t = height;
            float f11 = this.f59550o - this.f59548m;
            float f12 = this.f59551p - this.f59549n;
            WindowManager.LayoutParams layoutParams = this.f59537b;
            layoutParams.gravity = 51;
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
            float f13 = this.f59554s;
            if (f11 > f13) {
                f11 = f13;
            }
            if (f12 <= height) {
                height = f12;
            }
            layoutParams.x = (int) f11;
            layoutParams.y = (int) height;
            this.f59536a.updateViewLayout(this, layoutParams);
        }
    }

    /* renamed from: g */
    public final void m64854g() {
        m64856i();
        m64855h();
    }

    /* renamed from: i */
    public final void m64856i() {
        this.f59536a = (WindowManager) getContext().getSystemService("window");
        this.f59543h = View.inflate(getContext(), C7662R.layout.voice_recording_ball, this);
        this.f59538c = (ImageView) findViewById(C8207R.id.f26737iv);
        TextView textView = (TextView) findViewById(C8207R.id.tvTime);
        this.f59539d = textView;
        textView.setText("00:00");
    }

    @Override // com.ksyun.media.streamer.logstats.StatsLogReport.OnLogEventListener
    public void onLogEvent(StringBuilder stringBuilder) {
        C6335d.m22919d().mo22907e(C16724g.f59558a, "onLogEvent() ：" + ((Object) stringBuilder));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.f59550o = event.getRawX();
        this.f59551p = event.getRawY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m64870w();
                }
            } else {
                this.f59548m = 0.0f;
                this.f59549n = 0.0f;
                C35147f.m139465e().m139476i(C16729l.class.getName(), new C35147f.c().m139485d((int) C6514d.m23592a(getContext(), 72.0f)).m139486e(this.f59537b.x).m139487f(this.f59537b.y));
                if (Math.abs(this.f59550o - this.f59552q) < 3.0f && Math.abs(this.f59551p - this.f59553r) < 3.0f) {
                    Intent intent = new Intent(getContext(), (Class<?>) VoiceActivity.class);
                    intent.setFlags(268435456);
                    intent.putExtra("voiceParams", this.f59540e);
                    getContext().startActivity(intent);
                }
            }
        } else {
            this.f59552q = event.getRawX();
            this.f59553r = event.getRawY();
            this.f59548m = event.getX();
            this.f59549n = event.getY();
        }
        return true;
    }

    /* renamed from: s */
    public final void m64866s() {
        SimpleDateFormat simpleDateFormat;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f59546k;
        if (jElapsedRealtime >= 3600000) {
            simpleDateFormat = new SimpleDateFormat("H:mm:ss");
        } else {
            simpleDateFormat = new SimpleDateFormat("mm:ss");
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        this.f59539d.setText(simpleDateFormat.format(Long.valueOf(jElapsedRealtime)));
        postDelayed(this.f59547l, 1000L);
    }

    public C16723f(Context context, AttributeSet attrs) {
        super(context, attrs);
        a aVar = null;
        this.f59544i = new b(this, aVar);
        this.f59545j = false;
        this.f59546k = 0L;
        this.f59547l = new c(this, aVar);
        this.f59554s = 0.0f;
        this.f59555t = 0.0f;
        m64854g();
    }

    public C16723f(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        a aVar = null;
        this.f59544i = new b(this, aVar);
        this.f59545j = false;
        this.f59546k = 0L;
        this.f59547l = new c(this, aVar);
        this.f59554s = 0.0f;
        this.f59555t = 0.0f;
        m64854g();
    }
}
