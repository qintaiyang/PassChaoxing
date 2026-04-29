package com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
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
import java.io.IOException;
import p886qi.C39289a;
import p886qi.C39290b;
import u20.InterfaceC40426f;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MusicPlayActivity extends BaseFeituActivity {

    /* renamed from: A */
    public static final String f57975A = "MusicPlayActivity";

    /* renamed from: a */
    public ImageView f57976a;

    /* renamed from: b */
    public ImageView f57977b;

    /* renamed from: c */
    public ImageView f57978c;

    /* renamed from: d */
    public ImageView f57979d;

    /* renamed from: e */
    public ImageView f57980e;

    /* renamed from: f */
    public ImageView f57981f;

    /* renamed from: g */
    public ImageView f57982g;

    /* renamed from: h */
    public TextView f57983h;

    /* renamed from: i */
    public TextView f57984i;

    /* renamed from: j */
    public TextView f57985j;

    /* renamed from: k */
    public TextView f57986k;

    /* renamed from: l */
    public SeekBar f57987l;

    /* renamed from: s */
    public boolean f57994s;

    /* renamed from: t */
    public boolean f57995t;

    /* renamed from: w */
    public boolean f57998w;

    /* renamed from: m */
    public String f57988m = null;

    /* renamed from: n */
    public String f57989n = null;

    /* renamed from: o */
    public String f57990o = null;

    /* renamed from: p */
    public int f57991p = 0;

    /* renamed from: q */
    public int f57992q = 0;

    /* renamed from: r */
    public int f57993r = 0;

    /* renamed from: u */
    public long f57996u = 0;

    /* renamed from: v */
    public long f57997v = 0;

    /* renamed from: x */
    public HandlerC30494b f57999x = new HandlerC16209a(this);

    /* renamed from: y */
    public View.OnClickListener f58000y = new ViewOnClickListenerC16210b();

    /* renamed from: z */
    public SeekBar.OnSeekBarChangeListener f58001z = new C16211c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MusicPlayActivity$a */
    public class HandlerC16209a extends HandlerC30494b {
        public HandlerC16209a(Activity arg0) {
            super(arg0);
        }

        @Override // com.toofifi.mobile.base.HandlerC30494b, com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message message, int what) {
            super.handleMessage(message, what);
            if (what != 4107) {
                switch (what) {
                    case InterfaceC40426f.f147465Q /* 4297 */:
                        MusicPlayActivity.this.f57994s = true;
                        MusicPlayActivity.this.f57995t = false;
                        MusicPlayActivity.this.f57981f.setImageResource(C8207R.drawable.music_stop_selector);
                        Log.e(MusicPlayActivity.f57975A, "handleMessages START_MOVIE");
                        break;
                    case InterfaceC40426f.f147467R /* 4298 */:
                        MusicPlayActivity.this.f57994s = false;
                        MusicPlayActivity.this.f57995t = true;
                        MusicPlayActivity.this.finish();
                        Log.e(MusicPlayActivity.f57975A, "handleMessages STOP_MOVIE");
                        break;
                    case InterfaceC40426f.f147469S /* 4299 */:
                        boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                        Log.e(MusicPlayActivity.f57975A, "handleMessages RESUME_MOVIE, isResumeOk=" + zBooleanValue);
                        MusicPlayActivity.this.f57994s = true;
                        MusicPlayActivity.this.f57981f.setImageResource(C8207R.drawable.music_stop_selector);
                        break;
                    case InterfaceC40426f.f147471T /* 4300 */:
                        boolean zBooleanValue2 = ((Boolean) message.obj).booleanValue();
                        Log.e(MusicPlayActivity.f57975A, "handleMessages PAUSE_MOVIE, isPauseOk=" + zBooleanValue2);
                        MusicPlayActivity.this.f57994s = false;
                        MusicPlayActivity.this.f57981f.setImageResource(C8207R.drawable.music_bottom_play_selector);
                        break;
                }
                return;
            }
            MusicPlayActivity.this.f57992q = ((Integer) message.obj).intValue();
            if (!MusicPlayActivity.this.f57998w) {
                if (MusicPlayActivity.this.f57992q > MusicPlayActivity.this.f57991p - 3000) {
                    MusicPlayActivity.this.f57983h.setText(C16265b.m62926f(MusicPlayActivity.this.f57991p));
                    MusicPlayActivity.this.f57987l.setProgress(MusicPlayActivity.this.f57991p);
                } else {
                    MusicPlayActivity.this.f57983h.setText(C16265b.m62926f(MusicPlayActivity.this.f57992q));
                    MusicPlayActivity.this.f57987l.setProgress(MusicPlayActivity.this.f57992q);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MusicPlayActivity$b */
    public class ViewOnClickListenerC16210b implements View.OnClickListener {
        public ViewOnClickListenerC16210b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == MusicPlayActivity.this.f57976a) {
                MusicPlayActivity.this.finish();
            } else if (v11 == MusicPlayActivity.this.f57978c) {
                C41515b.m167933g().m167943J(0);
            } else if (v11 == MusicPlayActivity.this.f57979d) {
                C41515b.m167933g().m167943J(1);
            } else if (v11 == MusicPlayActivity.this.f57980e) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - MusicPlayActivity.this.f57996u >= C23470c.f86893b) {
                    MusicPlayActivity.this.f57996u = jCurrentTimeMillis;
                    int i11 = MusicPlayActivity.this.f57993r - 1;
                    if (i11 >= 0) {
                        MusicPlayActivity.this.f57993r = i11;
                        MusicPlayActivity musicPlayActivity = MusicPlayActivity.this;
                        musicPlayActivity.m62721C5(musicPlayActivity.f57993r);
                    } else {
                        MusicPlayActivity.this.m62804Q4("已是第一首");
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                } else {
                    C6518a.m23606k(MusicPlayActivity.this, "点击过快").m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            } else if (v11 == MusicPlayActivity.this.f57982g) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - MusicPlayActivity.this.f57996u >= C23470c.f86893b) {
                    MusicPlayActivity.this.f57996u = jCurrentTimeMillis2;
                    int i12 = MusicPlayActivity.this.f57993r + 1;
                    if (i12 <= C39289a.f142838i.size() - 1) {
                        MusicPlayActivity.this.f57993r = i12;
                        MusicPlayActivity musicPlayActivity2 = MusicPlayActivity.this;
                        musicPlayActivity2.m62721C5(musicPlayActivity2.f57993r);
                    } else {
                        C6518a.m23606k(MusicPlayActivity.this, "没有更多了").m23623s();
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                } else {
                    C6518a.m23606k(MusicPlayActivity.this, "点击过快").m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            } else if (v11 == MusicPlayActivity.this.f57981f) {
                Log.e(MusicPlayActivity.f57975A, "video_play_stop_img, isPlaying=" + MusicPlayActivity.this.f57994s);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (jCurrentTimeMillis3 - MusicPlayActivity.this.f57997v >= C23470c.f86893b) {
                    MusicPlayActivity.this.f57997v = jCurrentTimeMillis3;
                    if (MusicPlayActivity.this.f57994s) {
                        C41515b.m167933g().m167980r();
                    } else {
                        C41515b.m167933g().m167985w();
                    }
                } else {
                    C6518a.m23606k(MusicPlayActivity.this, "点击过快").m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MusicPlayActivity$c */
    public class C16211c implements SeekBar.OnSeekBarChangeListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MusicPlayActivity$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MusicPlayActivity.this.f57998w = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C16211c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (seekBar == MusicPlayActivity.this.f57987l) {
                MusicPlayActivity.this.f57983h.setText(C16265b.m62926f(progress));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (seekBar == MusicPlayActivity.this.f57987l) {
                MusicPlayActivity.this.f57998w = true;
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (seekBar == MusicPlayActivity.this.f57987l) {
                int progress = seekBar.getProgress();
                Log.e(MusicPlayActivity.f57975A, "onStopTrackingTouch(), progress=" + progress);
                C41515b.m167933g().m167934A(progress);
                MusicPlayActivity.this.f57999x.postDelayed(new a(), 1000L);
            }
        }
    }

    private void initView() throws Resources.NotFoundException, IOException {
        int size = C39289a.f142838i.size();
        this.f57977b = (ImageView) findViewById(C8207R.id.music_artist_img);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, C8207R.anim.music_cover_anim);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        this.f57977b.startAnimation(animationLoadAnimation);
        this.f57976a = (ImageView) findViewById(C8207R.id.iv_back);
        this.f57978c = (ImageView) findViewById(C8207R.id.music_vol_sub);
        this.f57979d = (ImageView) findViewById(C8207R.id.music_vol_add);
        this.f57980e = (ImageView) findViewById(C8207R.id.music_previous_img);
        this.f57981f = (ImageView) findViewById(C8207R.id.music_play_stop_img);
        this.f57982g = (ImageView) findViewById(C8207R.id.music_next_img);
        if (this.f57994s) {
            this.f57981f.setImageResource(C8207R.drawable.music_stop_selector);
        } else {
            this.f57981f.setImageResource(C8207R.drawable.music_bottom_play_selector);
        }
        this.f57976a.setOnClickListener(this.f58000y);
        this.f57978c.setOnClickListener(this.f58000y);
        this.f57979d.setOnClickListener(this.f58000y);
        this.f57980e.setOnClickListener(this.f58000y);
        this.f57981f.setOnClickListener(this.f58000y);
        this.f57982g.setOnClickListener(this.f58000y);
        this.f57983h = (TextView) findViewById(C8207R.id.music_cur_time_text);
        this.f57984i = (TextView) findViewById(C8207R.id.music_duration_text);
        this.f57985j = (TextView) findViewById(C8207R.id.music_play_name_text);
        this.f57986k = (TextView) findViewById(C8207R.id.music_play_artist_text);
        this.f57983h.setText(C16265b.m62926f(this.f57992q));
        this.f57984i.setText(C16265b.m62926f(this.f57991p));
        this.f57985j.setText(this.f57988m);
        this.f57986k.setText(this.f57989n);
        SeekBar seekBar = (SeekBar) findViewById(C8207R.id.music_progress_seekbar);
        this.f57987l = seekBar;
        seekBar.setOnSeekBarChangeListener(this.f58001z);
        this.f57987l.setProgress(this.f57992q);
        this.f57987l.setMax(this.f57991p);
        if (2 > size) {
            this.f57980e.setEnabled(false);
            this.f57982g.setEnabled(false);
        } else {
            this.f57980e.setEnabled(true);
            this.f57982g.setEnabled(true);
        }
        C30496d.m123640d().m123641a(C30496d.m123640d().m123642b(2), this.f57999x);
    }

    /* renamed from: C5 */
    public final void m62721C5(int temp_pos) {
        String strM158992f = C39289a.f142838i.get(temp_pos).m158992f();
        String strM158989c = C39289a.f142838i.get(temp_pos).m158989c();
        String strM158988b = C39289a.f142838i.get(temp_pos).m158988b();
        if (strM158992f == null) {
            Log.e(f57975A, "callMusicPlay() failed. path == null");
            m62804Q4(getString(C8207R.string.music_play_failed));
            return;
        }
        int iM167949P = C41515b.m167933g().m167949P(2, strM158992f);
        if (iM167949P == 0) {
            this.f57985j.setText(strM158989c);
            this.f57986k.setText(strM158988b);
            int iM158990d = C39289a.f142838i.get(temp_pos).m158990d();
            this.f57991p = iM158990d;
            this.f57984i.setText(C16265b.m62926f(iM158990d));
            this.f57987l.setMax(this.f57991p);
            return;
        }
        C41515b.m167933g().m167956W();
        finish();
        Log.e(f57975A, "callMusicPlay() failed. callCode=" + iM167949P);
        m62804Q4(getString(C8207R.string.music_play_failed));
    }

    /* renamed from: E5 */
    private void m62696E5() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        this.f57988m = intent.getStringExtra("music_name");
        this.f57989n = intent.getStringExtra("music_artist");
        this.f57991p = intent.getIntExtra("music_duration", 0);
        this.f57992q = intent.getIntExtra("music_cur_pos", 0);
        this.f57993r = intent.getIntExtra("clicked_position", 0);
        this.f57994s = intent.getBooleanExtra("isPlaying", false);
        this.f57995t = false;
        this.f57990o = intent.getStringExtra("devIp");
        Log.e(f57975A, "initIntentValue() music_cur_pos=" + this.f57992q + "; clicked_position=" + this.f57993r + "; duration=" + this.f57991p);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException, IOException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_feitu_music_play);
        m62696E5();
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C30496d.m123640d().m123644e(this.f57999x);
        String str = f57975A;
        Log.e(str, "onDestroy enter. isPlaying=" + this.f57994s + ",isStoped=" + this.f57995t);
        Intent intent = new Intent();
        intent.setAction(C39290b.f142855P);
        intent.putExtra("cur_index", this.f57993r);
        intent.putExtra("b_isStoped", this.f57995t);
        sendBroadcast(intent);
        Log.e(str, "onDestroy, exit");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.common.BaseFeituActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Log.e(f57975A, "onPause");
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
        Log.e(f57975A, "onResume");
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
        Log.e(f57975A, "onStop");
    }
}
