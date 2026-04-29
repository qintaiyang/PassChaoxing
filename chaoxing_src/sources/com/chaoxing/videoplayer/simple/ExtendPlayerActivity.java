package com.chaoxing.videoplayer.simple;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.danmu.DanmuSetting;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.ExtendVideoPlayer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p791nt.C38014g;
import p791nt.InterfaceC38008a;
import p791nt.InterfaceC38010c;
import tt.C40351b;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ExtendPlayerActivity extends AppCompatActivity {

    /* renamed from: a */
    public ExtendVideoPlayer f95356a;

    /* renamed from: b */
    public C41769g f95357b;

    /* renamed from: c */
    public VideoItem f95358c;

    /* renamed from: d */
    public boolean f95359d = false;

    /* renamed from: e */
    public Handler f95360e = new Handler();

    /* renamed from: f */
    public String f95361f = ClarityItem.f95265SD;

    /* renamed from: g */
    public int f95362g = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.simple.ExtendPlayerActivity$a */
    public class ViewOnClickListenerC25004a implements View.OnClickListener {
        public ViewOnClickListenerC25004a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ExtendPlayerActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.simple.ExtendPlayerActivity$b */
    public class ViewOnClickListenerC25005b implements View.OnClickListener {
        public ViewOnClickListenerC25005b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ExtendPlayerActivity.this.f95357b.m168974y();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.simple.ExtendPlayerActivity$c */
    public class C25006c implements InterfaceC38010c {
        public C25006c() {
        }

        @Override // p791nt.InterfaceC38010c
        /* renamed from: a */
        public void mo80643a(View view, boolean lock) {
            ExtendPlayerActivity.this.f95357b.m168958C(!lock);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.simple.ExtendPlayerActivity$d */
    public class C25007d extends C38014g {
        public C25007d() {
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            if (ExtendPlayerActivity.this.f95359d) {
                ExtendPlayerActivity.this.finish();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: d */
        public void mo80639d(String url, Object... objects) {
            if (ExtendPlayerActivity.this.f95362g < 3) {
                ExtendPlayerActivity.this.f95356a.setDefaultClarity(ExtendPlayerActivity.this.f95361f);
                ExtendPlayerActivity.this.f95356a.m102526M2(ExtendPlayerActivity.this.f95358c, CacheConfig.noCache(), ExtendPlayerActivity.this.f95358c.getName());
                ExtendPlayerActivity.this.f95356a.mo102327n0();
            } else {
                C6518a.m23605j(ExtendPlayerActivity.this, C24946R.string.play_error_tip).m23617m(1).m23623s();
            }
            ExtendPlayerActivity.m102592U4(ExtendPlayerActivity.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.simple.ExtendPlayerActivity$e */
    public class C25008e implements InterfaceC38008a {
        public C25008e() {
        }

        @Override // p791nt.InterfaceC38008a
        /* renamed from: a */
        public void mo80937a(ClarityItem currentClarity) {
        }

        @Override // p791nt.InterfaceC38008a
        /* renamed from: b */
        public void mo80938b(ClarityItem curClarity) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.simple.ExtendPlayerActivity$f */
    public class ViewOnClickListenerC25009f implements View.OnClickListener {
        public ViewOnClickListenerC25009f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ int m102592U4(ExtendPlayerActivity extendPlayerActivity) {
        int i11 = extendPlayerActivity.f95362g;
        extendPlayerActivity.f95362g = i11 + 1;
        return i11;
    }

    private void init() {
        ExtendVideoPlayer extendVideoPlayer = (ExtendVideoPlayer) findViewById(C24946R.id.videoPlayer);
        this.f95356a = extendVideoPlayer;
        extendVideoPlayer.getTitleTextView().setVisibility(0);
        this.f95356a.getBackButton().setVisibility(0);
        this.f95356a.getSpeedButton().setVisibility(0);
        this.f95356a.setFullscreenButtonVisibility(0);
        this.f95356a.getBackButton().setOnClickListener(new ViewOnClickListenerC25004a());
        this.f95357b = new C41769g(this, this.f95356a);
        this.f95356a.setFullscreenButtonListener(new ViewOnClickListenerC25005b());
        C40351b c40351b = new C40351b();
        c40351b.m163894f0(this.f95358c).m163900i0(this.f95358c.getName()).m163901j(4000).m163909p(true).m163915v(true).m163912s(false).m163864H(true).m163869M(true).m163872P(true).m163868L(true).m163911r(new C25006c());
        c40351b.m163892e0(new C25007d());
        c40351b.m163891e(true, true, false, new DanmuSetting());
        c40351b.m163885b(this.f95356a, CacheConfig.noCache());
        if (!TextUtils.isEmpty(this.f95358c.getSubtitleUrl())) {
            this.f95356a.m102262V0(this.f95358c.getSubtitleUrl());
        }
        this.f95356a.setClarityChangeListener(new C25008e());
        if (this.f95356a.getShareButton() != null) {
            this.f95356a.getShareButton().setVisibility(0);
            this.f95356a.getShareButton().setOnClickListener(new ViewOnClickListenerC25009f());
        }
        this.f95356a.mo102327n0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f95356a.mo81228Z();
        super.onDestroy();
        C41769g c41769g = this.f95357b;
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
        C41769g c41769g = this.f95357b;
        if (c41769g != null && c41769g.m168965p() == 0) {
            this.f95356a.m102252K0();
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24946R.layout.layout_video_extend);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f95358c = (VideoItem) extras.getParcelable("videoItem");
        this.f95359d = extras.getBoolean("videoCompleteExist", false);
        this.f95361f = extras.getString("clarityTypeByError", ClarityItem.f95265SD);
        if (this.f95358c == null) {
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
        this.f95356a.mo81229a();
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
        this.f95356a.mo81239n();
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
