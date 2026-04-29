package com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.C16265b;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.HandlerC30494b;
import ht.C33688c;
import java.io.IOException;
import u20.C40421a;
import u20.InterfaceC40426f;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VideoPlayActivity extends BaseFeituActivity {

    /* renamed from: t */
    public static final String f58039t = "VideoPlayActivity";

    /* renamed from: a */
    public ImageView f58040a;

    /* renamed from: b */
    public ImageView f58041b;

    /* renamed from: c */
    public ImageView f58042c;

    /* renamed from: d */
    public ImageView f58043d;

    /* renamed from: e */
    public TextView f58044e;

    /* renamed from: f */
    public TextView f58045f;

    /* renamed from: g */
    public TextView f58046g;

    /* renamed from: h */
    public TextView f58047h;

    /* renamed from: i */
    public SeekBar f58048i;

    /* renamed from: n */
    public boolean f58053n;

    /* renamed from: o */
    public boolean f58054o;

    /* renamed from: j */
    public String f58049j = null;

    /* renamed from: k */
    public String f58050k = null;

    /* renamed from: l */
    public int f58051l = 0;

    /* renamed from: m */
    public int f58052m = 0;

    /* renamed from: p */
    public long f58055p = 0;

    /* renamed from: q */
    public HandlerC30494b f58056q = new HandlerC16217a(this);

    /* renamed from: r */
    public View.OnClickListener f58057r = new ViewOnClickListenerC16218b();

    /* renamed from: s */
    public SeekBar.OnSeekBarChangeListener f58058s = new C16219c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.VideoPlayActivity$a */
    public class HandlerC16217a extends HandlerC30494b {
        public HandlerC16217a(Activity arg0) {
            super(arg0);
        }

        @Override // com.toofifi.mobile.base.HandlerC30494b, com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message msg, int what) {
            super.handleMessage(msg, what);
            if (what != 4098) {
                if (what != 4107) {
                    switch (what) {
                        case InterfaceC40426f.f147465Q /* 4297 */:
                            Log.e(VideoPlayActivity.f58039t, "START_MOVIE");
                            VideoPlayActivity.this.f58053n = true;
                            VideoPlayActivity.this.f58043d.setImageResource(C8207R.drawable.music_bottom_stop_selector);
                            VideoPlayActivity.this.f58047h.setText("播放中");
                            synchronized (C40421a.m164298a()) {
                                Log.e(VideoPlayActivity.f58039t, VideoPlayActivity.f58039t + " handleMessages() case What.START_MOVIE");
                                C40421a.m164298a().m164299b(1);
                                C40421a.m164298a().notify();
                            }
                            return;
                        case InterfaceC40426f.f147467R /* 4298 */:
                            VideoPlayActivity.this.finish();
                            Log.e(VideoPlayActivity.f58039t, "STOP_MOVIE");
                            synchronized (C40421a.m164298a()) {
                                Log.e(VideoPlayActivity.f58039t, VideoPlayActivity.f58039t + " handleMessages() case What.STOP_MOVIE");
                                C40421a.m164298a().m164299b(1);
                                C40421a.m164298a().notify();
                            }
                            return;
                        case InterfaceC40426f.f147469S /* 4299 */:
                            boolean zBooleanValue = ((Boolean) msg.obj).booleanValue();
                            Log.e(VideoPlayActivity.f58039t, "RESUME_MOVIE, isResumeOk=" + zBooleanValue);
                            VideoPlayActivity.this.f58053n = true;
                            VideoPlayActivity.this.f58043d.setImageResource(C8207R.drawable.music_bottom_stop_selector);
                            VideoPlayActivity.this.f58047h.setText("播放中");
                            return;
                        case InterfaceC40426f.f147471T /* 4300 */:
                            boolean zBooleanValue2 = ((Boolean) msg.obj).booleanValue();
                            Log.e(VideoPlayActivity.f58039t, "PAUSE_MOVIE, isPauseOk=" + zBooleanValue2);
                            VideoPlayActivity.this.f58053n = false;
                            VideoPlayActivity.this.f58043d.setImageResource(C8207R.drawable.music_bottom_play_selector);
                            VideoPlayActivity.this.f58047h.setText("已暂停播放");
                            return;
                        case InterfaceC40426f.f147473U /* 4301 */:
                            Log.e(VideoPlayActivity.f58039t, "VIDEONAME_TOO_LONG");
                            return;
                        default:
                            return;
                    }
                }
                VideoPlayActivity.this.f58052m = ((Integer) msg.obj).intValue();
                if (!VideoPlayActivity.this.f58054o) {
                    if (VideoPlayActivity.this.f58052m >= VideoPlayActivity.this.f58051l) {
                        VideoPlayActivity.this.f58044e.setText(C16265b.m62926f(VideoPlayActivity.this.f58051l));
                        VideoPlayActivity.this.f58048i.setProgress(VideoPlayActivity.this.f58051l);
                        return;
                    } else {
                        VideoPlayActivity.this.f58044e.setText(C16265b.m62926f(VideoPlayActivity.this.f58052m));
                        VideoPlayActivity.this.f58048i.setProgress(VideoPlayActivity.this.f58052m);
                        return;
                    }
                }
                return;
            }
            Log.e(VideoPlayActivity.f58039t, "REQUEST_TIMEOUT");
            synchronized (C40421a.m164298a()) {
                Log.e(VideoPlayActivity.f58039t, VideoPlayActivity.f58039t + " handleMessages() case What.START_MOVIE");
                C40421a.m164298a().m164299b(1);
                C40421a.m164298a().notify();
            }
            VideoPlayActivity.this.m62804Q4("接收端未响应");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.VideoPlayActivity$b */
    public class ViewOnClickListenerC16218b implements View.OnClickListener {
        public ViewOnClickListenerC16218b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == VideoPlayActivity.this.f58040a) {
                C41515b.m167933g().m167956W();
                VideoPlayActivity.this.finish();
            } else if (v11 == VideoPlayActivity.this.f58041b) {
                C41515b.m167933g().m167943J(0);
            } else if (v11 == VideoPlayActivity.this.f58042c) {
                C41515b.m167933g().m167943J(1);
            } else if (v11 == VideoPlayActivity.this.f58043d) {
                Log.e(VideoPlayActivity.f58039t, "video_play_stop_img, isPlaying=" + VideoPlayActivity.this.f58053n);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - VideoPlayActivity.this.f58055p >= C23470c.f86893b) {
                    VideoPlayActivity.this.f58055p = jCurrentTimeMillis;
                    if (VideoPlayActivity.this.f58053n) {
                        C41515b.m167933g().m167980r();
                    } else {
                        C41515b.m167933g().m167985w();
                    }
                } else {
                    C6518a.m23605j(VideoPlayActivity.this, C8207R.string.click_too_fast).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.VideoPlayActivity$c */
    public class C16219c implements SeekBar.OnSeekBarChangeListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.VideoPlayActivity$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                VideoPlayActivity.this.f58054o = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C16219c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (seekBar == VideoPlayActivity.this.f58048i) {
                VideoPlayActivity.this.f58044e.setText(C16265b.m62926f(progress));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (seekBar == VideoPlayActivity.this.f58048i) {
                VideoPlayActivity.this.f58054o = true;
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (seekBar == VideoPlayActivity.this.f58048i) {
                C41515b.m167933g().m167934A(seekBar.getProgress());
                VideoPlayActivity.this.f58056q.postDelayed(new a(), 1000L);
            }
        }
    }

    private void initView() {
        this.f58040a = (ImageView) findViewById(C8207R.id.iv_back);
        this.f58041b = (ImageView) findViewById(C8207R.id.video_vol_sub);
        this.f58042c = (ImageView) findViewById(C8207R.id.video_vol_add);
        this.f58043d = (ImageView) findViewById(C8207R.id.video_play_stop_img);
        this.f58040a.setOnClickListener(this.f58057r);
        this.f58041b.setOnClickListener(this.f58057r);
        this.f58042c.setOnClickListener(this.f58057r);
        this.f58043d.setOnClickListener(this.f58057r);
        this.f58047h = (TextView) findViewById(C8207R.id.video_play_status_text);
        this.f58044e = (TextView) findViewById(C8207R.id.video_cur_time_text);
        this.f58045f = (TextView) findViewById(C8207R.id.video_duration_text);
        this.f58046g = (TextView) findViewById(C8207R.id.video_play_name_text);
        this.f58044e.setText(C16265b.m62926f(this.f58052m));
        this.f58045f.setText(C16265b.m62926f(this.f58051l));
        this.f58046g.setText(this.f58050k);
        SeekBar seekBar = (SeekBar) findViewById(C8207R.id.video_progress_seekbar);
        this.f58048i = seekBar;
        seekBar.setOnSeekBarChangeListener(this.f58058s);
        this.f58048i.setProgress(0);
        this.f58048i.setMax(this.f58051l);
    }

    /* renamed from: u5 */
    private void m62768u5() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        this.f58049j = intent.getStringExtra("video_path");
        this.f58050k = intent.getStringExtra(C33688c.d.f128910c);
        this.f58051l = intent.getIntExtra("video_duration", 0);
        Log.e(f58039t, "initIntentValue() duration=" + this.f58051l);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C41515b.m167933g().m167956W();
        finish();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IOException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_video_play);
        m62768u5();
        initView();
        C30496d.m123640d().m123641a(C30496d.m123640d().m123642b(2), this.f58056q);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C30496d.m123640d().m123644e(this.f58056q);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Log.e(f58039t, "onPause");
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        synchronized (C40421a.m164298a()) {
            try {
                String str = f58039t;
                Log.e(str, str + " onResume()");
                C40421a.m164298a().m164299b(1);
                C40421a.m164298a().notify();
            } catch (Throwable th2) {
                NBSAppInstrumentation.activityResumeEndIns();
                throw th2;
            }
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        Log.e(f58039t, "onStop");
    }
}
