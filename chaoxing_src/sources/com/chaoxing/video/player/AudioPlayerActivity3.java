package com.chaoxing.video.player;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.AudioChannelInfo;
import com.chaoxing.video.player.AudioPlayerService;
import com.chaoxing.video.player.C24932b;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.List;
import mt.C37816f;
import mt.GestureDetectorOnGestureListenerC37813c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AudioPlayerActivity3 extends DefaultActivity implements View.OnClickListener, AbsListView.OnScrollListener, ServiceConnection, AudioPlayerService.InterfaceC24917f, AudioPlayerService.InterfaceC24916e {

    /* renamed from: A */
    public C24935e f94756A;

    /* renamed from: B */
    public StringBuilder f94757B;

    /* renamed from: a */
    public boolean f94758a = false;

    /* renamed from: b */
    public RelativeLayout f94759b;

    /* renamed from: c */
    public RelativeLayout f94760c;

    /* renamed from: d */
    public TextView f94761d;

    /* renamed from: e */
    public GridView f94762e;

    /* renamed from: f */
    public ImageButton f94763f;

    /* renamed from: g */
    public ImageButton f94764g;

    /* renamed from: h */
    public ImageButton f94765h;

    /* renamed from: i */
    public View f94766i;

    /* renamed from: j */
    public View f94767j;

    /* renamed from: k */
    public ImageView f94768k;

    /* renamed from: l */
    public TextView f94769l;

    /* renamed from: m */
    public TextView f94770m;

    /* renamed from: n */
    public Button f94771n;

    /* renamed from: o */
    public SeekBar f94772o;

    /* renamed from: p */
    public ProgressBar f94773p;

    /* renamed from: q */
    public AudioChannelInfo f94774q;

    /* renamed from: r */
    public String f94775r;

    /* renamed from: s */
    public List<SSVideoPlayListBean> f94776s;

    /* renamed from: t */
    public C24932b f94777t;

    /* renamed from: u */
    public int f94778u;

    /* renamed from: v */
    public int f94779v;

    /* renamed from: w */
    public String f94780w;

    /* renamed from: x */
    public String f94781x;

    /* renamed from: y */
    public GestureDetector f94782y;

    /* renamed from: z */
    public AudioPlayerService.BinderC24913b f94783z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerActivity3$a */
    public class C24906a implements C24932b.b {
        public C24906a() {
        }

        @Override // com.chaoxing.video.player.C24932b.b
        /* renamed from: a */
        public boolean mo101876a(int position) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            if (position == AudioPlayerActivity3.this.f94783z.m101967r()) {
                return false;
            }
            AudioPlayerActivity3.this.m101865l5();
            AudioPlayerActivity3.this.m101872j5();
            AudioPlayerActivity3.this.f94783z.m101963g0(position);
            AudioPlayerActivity3 audioPlayerActivity3 = AudioPlayerActivity3.this;
            audioPlayerActivity3.m101874t5(audioPlayerActivity3.f94783z.m101966n());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerActivity3$b */
    public class C24907b extends GestureDetectorOnGestureListenerC37813c {
        public C24907b(Context context) {
            super(context);
        }

        @Override // mt.GestureDetectorOnGestureListenerC37813c
        /* renamed from: a */
        public void mo101877a() {
            AudioPlayerActivity3.this.f94758a = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerActivity3$c */
    public class ViewOnTouchListenerC24908c implements View.OnTouchListener {
        public ViewOnTouchListenerC24908c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            AudioPlayerActivity3.this.f94782y.onTouchEvent(event);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.AudioPlayerActivity3$d */
    public class RunnableC24909d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24909d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AudioPlayerActivity3.this.f94762e.setSelection(AudioPlayerActivity3.this.f94783z.m101967r());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.AudioPlayerActivity3$e */
    public class RunnableC24910e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24910e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AudioPlayerActivity3.this.f94779v <= -50) {
                AudioPlayerActivity3.m101864g5(AudioPlayerActivity3.this, 2);
            }
            AudioPlayerActivity3.this.f94762e.setSelection(AudioPlayerActivity3.this.f94778u + 50);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerActivity3$f */
    public class C24911f implements SeekBar.OnSeekBarChangeListener {
        public C24911f() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            AudioPlayerActivity3.this.m101867s5(progress);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (AudioPlayerActivity3.this.f94783z != null) {
                AudioPlayerActivity3.this.f94783z.m101958b0();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) throws IllegalStateException {
            if (AudioPlayerActivity3.this.f94783z != null) {
                AudioPlayerActivity3.this.f94783z.m101950T(seekBar.getProgress());
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        AudioPlayerService.BinderC24913b binderC24913b;
        AudioPlayerService.BinderC24913b binderC24913b2;
        if (totalItemCount > 0 && totalItemCount == visibleItemCount + firstVisibleItem && (binderC24913b2 = this.f94783z) != null && !binderC24913b2.m101943M() && this.f94783z.m101940J()) {
            this.f94760c.setVisibility(0);
            AudioPlayerService.BinderC24913b binderC24913b3 = this.f94783z;
            if (binderC24913b3 != null) {
                binderC24913b3.m101946P();
            }
        }
        if (totalItemCount <= 0 || firstVisibleItem != 0 || (binderC24913b = this.f94783z) == null || binderC24913b.m101943M() || !this.f94783z.m101941K() || !this.f94758a) {
            return;
        }
        this.f94758a = false;
        this.f94759b.setVisibility(0);
        AudioPlayerService.BinderC24913b binderC24913b4 = this.f94783z;
        if (binderC24913b4 != null) {
            binderC24913b4.m101947Q();
        }
    }

    /* renamed from: g5 */
    public static /* synthetic */ int m101864g5(AudioPlayerActivity3 audioPlayerActivity3, int i11) {
        int i12 = audioPlayerActivity3.f94778u + i11;
        audioPlayerActivity3.f94778u = i12;
        return i12;
    }

    private void initView() {
        this.f94761d = (TextView) findViewById(C25727R.id.video_tv_video_name);
        this.f94762e = (GridView) findViewById(C25727R.id.gvConten);
        this.f94763f = (ImageButton) findViewById(C25727R.id.video_ib_play_pause);
        this.f94769l = (TextView) findViewById(C25727R.id.video_tv_total_time);
        this.f94770m = (TextView) findViewById(C25727R.id.video_tv_current_time);
        this.f94772o = (SeekBar) findViewById(C25727R.id.video_sb_process_play);
        this.f94773p = (ProgressBar) findViewById(C25727R.id.video_pb_wait);
        findViewById(C25727R.id.video_pb_wait_left).setVisibility(8);
        this.f94760c = (RelativeLayout) findViewById(C25727R.id.rlWaitNext);
        this.f94759b = (RelativeLayout) findViewById(C25727R.id.rlWaitPrevious);
        ImageButton imageButton = (ImageButton) findViewById(C25727R.id.video_list_btn);
        this.f94764g = imageButton;
        imageButton.setEnabled(false);
        this.f94765h = (ImageButton) findViewById(C25727R.id.iv_screen_paly);
        this.f94766i = findViewById(C25727R.id.video_screen_paly);
        this.f94767j = findViewById(C25727R.id.video_list_view);
        ImageView imageView = (ImageView) findViewById(C25727R.id.video_iv_wait);
        this.f94768k = imageView;
        imageView.setImageResource(C25727R.drawable.audio_view_loading);
        Button button = (Button) findViewById(C25727R.id.btnBack);
        this.f94771n = button;
        button.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m101865l5() {
        this.f94780w = "00:00";
        this.f94770m.setText("00:00");
        this.f94769l.setText("00:00");
        this.f94772o.setProgress(0);
        this.f94772o.setEnabled(false);
        this.f94763f.setBackgroundResource(C25727R.drawable.video_view_play);
        this.f94763f.setEnabled(false);
        this.f94773p.setVisibility(0);
    }

    /* renamed from: q5 */
    private void m101866q5() {
        this.f94782y = new GestureDetector(this, new C24907b(this));
        this.f94762e.setOnTouchListener(new ViewOnTouchListenerC24908c());
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    /* renamed from: C1 */
    public void mo65812C1() {
        this.f94763f.setEnabled(true);
        this.f94763f.setBackgroundResource(C25727R.drawable.video_view_play);
        this.f94773p.setVisibility(8);
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    /* renamed from: K2 */
    public void mo65813K2(int totalLength) {
        this.f94772o.setMax(totalLength);
        String strM101870i5 = m101870i5(totalLength);
        if (strM101870i5 != null) {
            this.f94780w = strM101870i5;
        }
        this.f94773p.setVisibility(8);
        this.f94763f.setBackgroundResource(C25727R.drawable.video_view_pause);
        this.f94763f.setEnabled(true);
        this.f94772o.setEnabled(true);
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24916e
    /* renamed from: T0 */
    public void mo101868T0() {
        this.f94760c.setVisibility(8);
        this.f94777t.m102067f(this.f94783z.m101967r());
        this.f94777t.notifyDataSetChanged();
        m101874t5(this.f94783z.m101966n());
        if (this.f94783z.m101943M()) {
            return;
        }
        this.f94762e.smoothScrollToPosition(this.f94783z.m101967r());
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    /* renamed from: T3 */
    public void mo65814T3() {
        this.f94763f.setBackgroundResource(C25727R.drawable.video_view_pause);
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    /* renamed from: f */
    public void mo65815f() {
        this.f94773p.setVisibility(0);
    }

    /* renamed from: h5 */
    public void m101869h5() {
        this.f94776s = this.f94783z.m101970u();
        C24932b c24932b = new C24932b(this, this.f94776s);
        this.f94777t = c24932b;
        c24932b.m102066e(new C24906a());
        this.f94762e.setAdapter((ListAdapter) this.f94777t);
        this.f94762e.setOnScrollListener(this);
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24916e
    /* renamed from: j4 */
    public void mo101871j4() {
        this.f94759b.setVisibility(8);
        this.f94777t.m102067f(this.f94783z.m101967r());
        this.f94777t.notifyDataSetChanged();
        m101874t5(this.f94783z.m101966n());
        this.f94762e.post(new RunnableC24910e());
    }

    /* renamed from: j5 */
    public final void m101872j5() {
        this.f94783z.m101948R();
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    /* renamed from: l1 */
    public void mo65817l1(int episode) {
        Intent intent = new Intent(C37816f.f139618k);
        intent.putExtra("seriesId", this.f94783z.mo101972y());
        intent.putExtra("seriesName", this.f94774q.getName());
        intent.putExtra("audioId", this.f94774q.getDxid());
        intent.putExtra("episode", episode);
        sendBroadcast(intent);
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    /* renamed from: n3 */
    public void mo65818n3() {
        this.f94764g.setEnabled(true);
        this.f94764g.setBackgroundResource(C25727R.drawable.video_menu_catalog_nor);
        m101874t5(this.f94783z.m101966n());
    }

    /* renamed from: n5 */
    public final void m101873n5() {
        Intent intent = new Intent();
        intent.putExtra("episode", this.f94776s.size());
        intent.putExtra("uuid", this.f94774q.getDxid());
        setResult(-1, intent);
        finish();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f94767j.getVisibility() != 0) {
            m101873n5();
        } else {
            this.f94767j.setVisibility(8);
            this.f94764g.setBackgroundResource(C25727R.drawable.video_menu_catalog_nor);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (!this.f94783z.isPlaying()) {
            this.f94783z.stop();
            stopService(new Intent(this, (Class<?>) AudioPlayerService.class));
        }
        super.onDestroy();
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    public void onProgress(int progress) {
        this.f94772o.setProgress(progress);
        m101867s5(progress);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        if (scrollState == 0) {
            this.f94778u = this.f94762e.getFirstVisiblePosition();
            View childAt = this.f94762e.getChildAt(0);
            this.f94779v = childAt != null ? childAt.getTop() : 0;
            C6335d.m22919d().mo22909i("wsg", "position = " + this.f94778u + " , top== " + this.f94779v);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) throws IllegalStateException {
        AudioPlayerService.BinderC24913b binderC24913b = (AudioPlayerService.BinderC24913b) service;
        this.f94783z = binderC24913b;
        if (binderC24913b != null) {
            binderC24913b.m101957a0(this);
            this.f94783z.m101955Y(this);
            this.f94783z.m101960d0(null);
            this.f94783z.m101951U(this.f94774q);
            this.f94757B = new StringBuilder(this.f94774q.getName() + " ");
            AudioPlayerService.BinderC24913b binderC24913b2 = this.f94783z;
            if (binderC24913b2.m101939I(binderC24913b2.m101966n()) > 0) {
                m101874t5(this.f94783z.m101966n());
            } else {
                this.f94761d.setText(this.f94757B);
            }
            C6335d.m22919d().mo22910v("audio", "mBinder.getSeriesId() = " + this.f94783z.mo101972y());
            if (this.f94783z.mo101972y() == null || this.f94775r == null || !this.f94783z.mo101972y().equals(this.f94775r)) {
                if (this.f94783z.mo101972y() != null) {
                    this.f94783z.pause();
                }
                this.f94783z.m101956Z(this.f94756A);
                this.f94783z.m101959c0(this.f94775r);
                this.f94783z.m101949S();
                m101874t5(this.f94783z.m101966n());
                m101865l5();
            } else {
                C6335d.m22919d().mo22910v("audio", "播放该集。。。");
                if (this.f94783z.isPlaying()) {
                    mo65813K2(this.f94783z.m101969t());
                    this.f94763f.setBackgroundResource(C25727R.drawable.video_view_play);
                }
                mo65818n3();
            }
            m101869h5();
            this.f94777t.m102067f(this.f94783z.m101967r());
            this.f94777t.notifyDataSetChanged();
            this.f94762e.smoothScrollToPosition(this.f94783z.m101967r());
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        AudioPlayerService.BinderC24913b binderC24913b = this.f94783z;
        if (binderC24913b != null) {
            binderC24913b.m101957a0(null);
            this.f94783z.m101955Y(null);
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        this.f94782y.onTouchEvent(event);
        return super.onTouchEvent(event);
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    /* renamed from: p */
    public void mo65819p() {
        this.f94777t.m102067f(this.f94783z.m101967r());
        this.f94777t.notifyDataSetChanged();
        this.f94762e.smoothScrollToPosition(this.f94783z.m101967r());
    }

    /* renamed from: t5 */
    public final void m101874t5(int currentEpisode) {
        int iM101939I;
        if (currentEpisode > 0 && (iM101939I = this.f94783z.m101939I(currentEpisode)) > 0) {
            this.f94757B.append(String.format("第%d集", Integer.valueOf(iM101939I)));
            this.f94761d.setText(this.f94757B);
            this.f94757B = new StringBuilder(this.f94757B.substring(0, this.f94757B.indexOf(" 第")) + " ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m101867s5(int progress) {
        String str;
        String strM101870i5 = m101870i5(progress);
        this.f94781x = strM101870i5;
        if (strM101870i5 != null && (str = this.f94780w) != null && !str.equals("00:00")) {
            this.f94770m.setText(this.f94781x);
            this.f94769l.setText(this.f94780w);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final String m101870i5(int intLen) {
        return String.format("%02d:%02d", Integer.valueOf(intLen / 60000), Integer.valueOf((intLen % 60000) / 1000));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws IllegalStateException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.video_ib_play_pause) {
            if (this.f94783z.isPlaying()) {
                this.f94766i.setVisibility(0);
                this.f94763f.setBackgroundResource(C25727R.drawable.video_view_play);
                this.f94783z.pause();
            } else {
                this.f94766i.setVisibility(8);
                this.f94763f.setBackgroundResource(C25727R.drawable.video_view_pause);
                this.f94783z.play();
            }
        } else if (id2 == C25727R.id.iv_screen_paly) {
            this.f94766i.setVisibility(8);
            this.f94763f.setBackgroundResource(C25727R.drawable.video_view_play);
            this.f94783z.play();
        } else if (id2 == C25727R.id.video_list_btn) {
            if (this.f94767j.getVisibility() == 8) {
                this.f94767j.setVisibility(0);
                this.f94764g.setBackgroundResource(C25727R.drawable.video_menu_catalog_sel);
                this.f94762e.post(new RunnableC24909d());
            } else {
                this.f94767j.setVisibility(8);
                this.f94764g.setBackgroundResource(C25727R.drawable.video_menu_catalog_nor);
            }
        } else if (id2 == C25727R.id.btnBack) {
            m101873n5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    public void onCompleted() {
        m101865l5();
        m101874t5(this.f94783z.m101966n() + 1);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.audio_player3);
        initView();
        AudioChannelInfo audioChannelInfo = (AudioChannelInfo) getIntent().getSerializableExtra("audioInfo");
        this.f94774q = audioChannelInfo;
        if (audioChannelInfo != null) {
            this.f94775r = audioChannelInfo.getDxid();
            C6335d.m22919d().mo22909i("wsg", "dxid = " + this.f94775r);
        }
        this.f94763f.setOnClickListener(this);
        this.f94764g.setOnClickListener(this);
        this.f94765h.setOnClickListener(this);
        this.f94772o.setOnSeekBarChangeListener(new C24911f());
        m101865l5();
        this.f94756A = new C24935e(this.f94775r);
        m101866q5();
        startService(new Intent(this, (Class<?>) AudioPlayerService.class));
        C8104e.m30969l().m30972e(AudioPlayerService.class);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        bindService(new Intent(this, (Class<?>) AudioPlayerService.class), this, 0);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        unbindService(this);
        super.onStop();
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    /* renamed from: r3 */
    public void mo65820r3() {
        m101865l5();
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
    /* renamed from: l0 */
    public void mo65816l0() {
    }

    @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24916e
    /* renamed from: x0 */
    public void mo101875x0() {
    }
}
