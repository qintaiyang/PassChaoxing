package com.chaoxing.videoplayer.simple;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.StandardVideoPlayer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p791nt.C38014g;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class StandardPlayerActivity extends AppCompatActivity {

    /* renamed from: a */
    public StandardVideoPlayer f95369a;

    /* renamed from: b */
    public C41769g f95370b;

    /* renamed from: c */
    public VideoItem f95371c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.simple.StandardPlayerActivity$a */
    public class ViewOnClickListenerC25010a implements View.OnClickListener {
        public ViewOnClickListenerC25010a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            StandardPlayerActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.simple.StandardPlayerActivity$b */
    public class ViewOnClickListenerC25011b implements View.OnClickListener {
        public ViewOnClickListenerC25011b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            StandardPlayerActivity.this.f95370b.m168974y();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.simple.StandardPlayerActivity$c */
    public class C25012c extends C38014g {
        public C25012c() {
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: d */
        public void mo80639d(String url, Object... objects) {
            super.mo80639d(url, objects);
        }
    }

    /* renamed from: Q4 */
    public static void m102597Q4(Activity activity) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        Window window = activity.getWindow();
        window.clearFlags(201326592);
        window.getDecorView().setSystemUiVisibility(1792);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
    }

    /* renamed from: T4 */
    public static void m102598T4(Activity activity) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        Window window = activity.getWindow();
        window.clearFlags(134217728);
        window.getDecorView().setSystemUiVisibility(768);
        window.addFlags(Integer.MIN_VALUE);
        window.setNavigationBarColor(0);
    }

    private void init() {
        StandardVideoPlayer standardVideoPlayer = (StandardVideoPlayer) findViewById(C24946R.id.videoPlayer);
        this.f95369a = standardVideoPlayer;
        standardVideoPlayer.m102526M2(this.f95371c, CacheConfig.oneTimeCache(), this.f95371c.getName());
        if (!TextUtils.isEmpty(this.f95371c.getSubtitleUrl())) {
            this.f95369a.m102262V0(this.f95371c.getSubtitleUrl());
        }
        this.f95369a.setDismissControlTime(4000);
        this.f95369a.getTitleTextView().setVisibility(0);
        this.f95369a.getBackButton().setVisibility(0);
        this.f95369a.getSpeedButton().setVisibility(0);
        this.f95369a.setFullscreenButtonVisibility(0);
        this.f95369a.getWriteNoteButton().setVisibility(0);
        this.f95369a.getShotScreenButton().setVisibility(0);
        this.f95369a.getRewindNextButton().setVisibility(0);
        this.f95369a.getRewindPreButton().setVisibility(0);
        this.f95369a.getBackButton().setOnClickListener(new ViewOnClickListenerC25010a());
        this.f95370b = new C41769g(this, this.f95369a);
        this.f95369a.setFullscreenButtonListener(new ViewOnClickListenerC25011b());
        this.f95369a.setVideoAllCallBack(new C25012c());
        this.f95369a.setIsTouchWiget(true);
        this.f95369a.mo102327n0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f95369a.mo81228Z();
        super.onDestroy();
        C41769g c41769g = this.f95370b;
        if (c41769g != null) {
            c41769g.m168973x();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        C41769g c41769g = this.f95370b;
        if (c41769g != null && c41769g.m168965p() == 0) {
            this.f95369a.m102252K0();
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24946R.layout.layout_video_standard);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        VideoItem videoItem = (VideoItem) extras.getParcelable("videoItem");
        this.f95371c = videoItem;
        if (videoItem == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            init();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f95369a.mo81229a();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f95369a.mo81239n();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
